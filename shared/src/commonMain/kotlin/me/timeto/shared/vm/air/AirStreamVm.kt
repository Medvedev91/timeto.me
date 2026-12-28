package me.timeto.shared.vm.air

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import me.timeto.shared.HomeButtonSort
import me.timeto.shared.UiException
import me.timeto.shared.db.KvDb
import me.timeto.shared.getString
import me.timeto.shared.launchEx
import me.timeto.shared.reportApi
import me.timeto.shared.vm.Vm
import me.timeto.shared.vm.home.buttons.HomeButtonSorted
import me.timeto.shared.vm.home.buttons.homeButtonsSorted
import kotlin.Float
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.minutes

class AirStreamVm(
    private val streamId: Int,
    private val width: Float,
    private val rowHeight: Float,
    private val spacing: Float,
) : Vm<AirStreamVm.State>() {

    data class State(
        val errorText: String?,
        val streamUi: StreamUi?,
        private val rowHeight: Float,
    ) {

        val height: Float =
            (streamUi?.airButtonsUi?.maxOfOrNull { it.sort.rowIdx }?.plus(1) ?: 0) * rowHeight
    }

    override val state = MutableStateFlow(
        State(
            errorText = null,
            streamUi = null,
            rowHeight = rowHeight,
        )
    )

    init {
        val scopeVm = scopeVm()
        scopeVm.launchEx {
            try {
                while (true) {
                    syncStream(streamId)
                    delay(1.minutes)
                }
            } catch (_: CancellationException) {
            }
        }
    }

    private fun updateError(text: String?) {
        state.update { it.copy(errorText = text) }
    }

    private suspend fun syncStream(streamId: Int) {
        updateError(null)
        try {
            HttpClient().use { client ->
                val token: String =
                    KvDb.selectTokenOrNullSafe() ?: ""
                val httpResponse: HttpResponse =
                    client.get("https://api.timeto.me/air/get_stream?id=$streamId&__token=$token")
                val rawJson: String =
                    httpResponse.bodyAsText()
                val j: JsonObject =
                    Json.parseToJsonElement(rawJson).jsonObject
                if (j.getString("status") == "error")
                    throw UiException(uiMessage = j.getString("message"))
                val jData: JsonObject =
                    j.jsonObject["data"]!!.jsonObject
                val airStreamData: AirStreamData =
                    AirStreamData.parse(jData["data"]!!.jsonObject)
                state.update {
                    it.copy(
                        streamUi = StreamUi(
                            airButtonsUi = buildButtonsUi(
                                width = width,
                                rowHeight = rowHeight,
                                spacing = spacing,
                                activitiesData = airStreamData.airActivitiesData,
                            ),
                            lastAirIntervalData = airStreamData.airIntervalsData.last(),
                        )
                    )
                }
            }
        } catch (e: Throwable) {
            if (e is CancellationException)
                return
            updateError((e as? UiException)?.uiMessage ?: "Loading Error")
            reportApi("AirStreamVm.syncStream($streamId): ${e.message}")
        }
    }

    private fun buildButtonsUi(
        width: Float,
        rowHeight: Float,
        spacing: Float,
        activitiesData: List<AirActivityData>,
    ): List<AirButtonUi> {

        val buttonsNoSorted: List<HomeButtonSorted<AirActivityData>> = activitiesData.mapNotNull { activityData ->
            val sort: HomeButtonSort =
                activityData.homeButtonSort
            if (sort.rowIdx >= HomeButtonSort.visibleRows)
                return@mapNotNull null
            HomeButtonSorted(
                payload = activityData,
                sort = sort,
                fullWidth = width,
                rowHeight = rowHeight,
                spacing = spacing,
            )
        }

        return buttonsNoSorted.homeButtonsSorted().map { buttonSorted ->
            AirButtonUi.build(
                data = buttonSorted.payload,
                sort = buttonSorted.sort,
                fullWidth = buttonSorted.fullWidth,
                rowHeight = buttonSorted.rowHeight,
                spacing = buttonSorted.spacing,
            )
        }
    }

    ///

    data class StreamUi(
        val airButtonsUi: List<AirButtonUi>,
        val lastAirIntervalData: AirIntervalData,
    )
}
