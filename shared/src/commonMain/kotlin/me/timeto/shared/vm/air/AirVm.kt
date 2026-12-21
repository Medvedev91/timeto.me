package me.timeto.shared.vm.air

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.utils.io.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.update
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import me.timeto.shared.ColorEnum
import me.timeto.shared.NotificationsPermission
import me.timeto.shared.Ping
import me.timeto.shared.UiException
import me.timeto.shared.db.ActivityDb
import me.timeto.shared.db.IntervalDb
import me.timeto.shared.db.KvDb
import me.timeto.shared.db.KvDb.Companion.airName
import me.timeto.shared.db.KvDb.Companion.onAir
import me.timeto.shared.getString
import me.timeto.shared.ioScope
import me.timeto.shared.launchEx
import me.timeto.shared.reportApi
import me.timeto.shared.time
import me.timeto.shared.vm.Vm
import kotlin.time.Duration.Companion.milliseconds

class AirVm : Vm<AirVm.State>() {

    data class State(
        val onAir: Boolean,
        val streamsUi: List<StreamUi>,
        val errorText: String?,
        val nameDialogInitName: String,
        val isLoading: Boolean,
    ) {

        val title = "On-Air"
        val actionButtonText: String = when {
            isLoading -> "Loading.."
            onAir -> "Go Off"
            else -> "Go On the Air"
        }
        val actionButtonColorEnum: ColorEnum =
            if (onAir) ColorEnum.red else ColorEnum.green

        val nameDialogTitle = "Your Name"
        val nameDialogPlaceholder = "Your Name"
        val nameDialogEmptyNameErrorText = "Please enter your name"
    }

    override val state: MutableStateFlow<State> = MutableStateFlow(
        State(
            onAir = KvDb.KEY.ON_AIR.selectOrNullCached().onAir(),
            streamsUi = emptyList(),
            errorText = null,
            nameDialogInitName = KvDb.KEY.AIR_NAME.selectOrNullCached().airName(),
            isLoading = false,
        )
    )

    init {
        val scopeVm = scopeVm()
        scopeVm.launchEx {
            syncStreams()
        }
        combine(
            KvDb.KEY.ON_AIR.selectOrNullFlow(),
            KvDb.KEY.AIR_NAME.selectOrNullFlow(),
        ) { onAirKvDb, airNameKvDb ->
            state.update {
                it.copy(
                    onAir = onAirKvDb.onAir(),
                    nameDialogInitName = airNameKvDb.airName(),
                )
            }
        }.launchIn(scopeVm)
    }

    fun goOnTheAir(name: String) {
        loadingStart()
        updateError(null)

        ioScope().launchEx {
            KvDb.KEY.AIR_NAME.upsertString(name)
        }

        val scopeVm = scopeVm()
        scopeVm.launchEx {
            try {
                val token: String =
                    getTokenOrException()
                val sendDataResponse: AirUtils.SendDataResponse = AirUtils.sendData(
                    token = token,
                    name = name,
                    allActivitiesDb = ActivityDb.selectAll(),
                    intervalsDb = IntervalDb.selectBetweenTimeAsc(
                        timeStart = time() - (24 * 3_600),
                        timeFinish = Int.MAX_VALUE,
                        limit = Int.MAX_VALUE,
                    ),
                )
                when (sendDataResponse) {
                    is AirUtils.SendDataResponse.Success -> {}
                    is AirUtils.SendDataResponse.ServerError ->
                        throw UiException(sendDataResponse.uiMessage)
                    is AirUtils.SendDataResponse.UnknownError ->
                        throw UiException("Internet Connection Error")
                }
                syncStreams()
                KvDb.KEY.ON_AIR.upsertBoolean(true)
                // Для обновления ON_AIR в UI и только потом loadingFinish()
                delay(20.milliseconds)
            } catch (e: UiException) {
                updateError(e.uiMessage)
            } catch (_: Throwable) {
                updateError("Internal Error")
            }
            loadingFinish()
        }
    }

    fun goOffTheAir() {
        loadingStart()
        updateError(null)

        val scopeVm = scopeVm()
        scopeVm.launchEx {
            try {
                HttpClient().use { client ->
                    val token: String =
                        KvDb.selectTokenOrNullSafe() ?: throw Exception("Token is null")
                    val apiUrl = "https://api.timeto.me/air/stop_stream?__token=$token"
                    val httpResponse: HttpResponse =
                        client.get(apiUrl)
                    val plainJson: String =
                        httpResponse.bodyAsText()
                    val j: JsonObject =
                        Json.parseToJsonElement(plainJson).jsonObject
                    if (j.getString("status") != "success")
                        throw Exception("status != success\n$plainJson")
                    syncStreams()
                    KvDb.KEY.ON_AIR.upsertBoolean(false)
                }
            } catch (e: Throwable) {
                reportApi("AirUtils.goOffTheAir() exception:\n$e")
                updateError("Internal Error")
            }
            loadingFinish()
        }
    }

    private fun loadingStart() {
        state.update { it.copy(isLoading = true) }
    }

    private fun loadingFinish() {
        state.update { it.copy(isLoading = false) }
    }

    private fun updateError(text: String?) {
        state.update { it.copy(errorText = text) }
    }

    private suspend fun syncStreams() {
        updateError(null)
        try {
            HttpClient().use { client ->
                val token: String =
                    KvDb.selectTokenOrNullSafe() ?: ""
                val httpResponse: HttpResponse =
                    client.get("https://api.timeto.me/air/get_streams?__token=$token")
                val rawJson: String =
                    httpResponse.bodyAsText()
                val j: JsonObject =
                    Json.parseToJsonElement(rawJson).jsonObject
                if (j.getString("status") != "success")
                    throw Exception("status != success\n$rawJson")
                val jData: JsonObject =
                    j.jsonObject["data"]!!.jsonObject
                val streamsUi: List<StreamUi> = jData["streams"]!!.jsonArray
                    .map { it.jsonObject }
                    .map { jStream ->
                        StreamUi(
                            id = jStream["id"]!!.jsonPrimitive.int,
                            name = jStream["name"]!!.jsonPrimitive.content,
                            note = jStream["note"]!!.jsonPrimitive.content,
                        )
                    }
                state.update {
                    it.copy(streamsUi = streamsUi)
                }
            }
        } catch (e: Throwable) {
            if (e is CancellationException)
                return
            reportApi("AirVm.syncStreams(): ${e.message}")
            updateError("Loading Error")
        }
    }

    ///

    data class StreamUi(
        val id: Int,
        val name: String,
        val note: String,
    )
}

@Throws(UiException::class)
private suspend fun getTokenOrException(): String {
    val dbToken: String? =
        KvDb.selectTokenOrNullSafe()
    if (dbToken != null)
        return dbToken

    val notificationsPermission: NotificationsPermission? =
        NotificationsPermission.flow.value
    if (notificationsPermission == null) {
        reportApi("AirVm.kt getTokenOrException() null notificationsPermission")
        throw UiException(uiMessage = "Internal Error")
    }

    val result: Ping.Response =
        Ping.ping(notificationsPermission = notificationsPermission)
    when (result) {
        is Ping.Response.Success ->
            return result.token
        is Ping.Response.Error -> {
            reportApi("AirVm.kt getTokenOrException() ping error:${result.error}")
            throw UiException(uiMessage = "Internet Connection Error")
        }
    }
}
