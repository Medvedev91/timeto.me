package me.timeto.shared

import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import me.timeto.shared.db.KvDb
import kotlin.time.Duration.Companion.minutes

object Ping {

    val triggerFlow = MutableStateFlow(0)

    suspend fun ping(
        notificationsPermission: NotificationsPermission,
    ): Response = try {
        HttpClient().use { client ->
            val apiUrl = "https://api.timeto.me/ping"
            val httpResponse: HttpResponse = client.post(apiUrl) {
                val token: String? = KvDb.selectTokenOrNullSafe()
                val password: String = getsertTokenPassword()
                url {
                    parameters.append("password", password)
                    parameters.append("notifications_permission", notificationsPermission.toUrlParam())
                    urlAppendSystemInfo(token)
                }
            }
            val plainJson: String =
                httpResponse.bodyAsText()
            val j: JsonObject =
                Json.parseToJsonElement(plainJson).jsonObject
            if (j.getString("status") != "success")
                throw Exception("status != success\n$plainJson")
            val jData: JsonObject =
                j.jsonObject["data"]!!.jsonObject
            val token: String =
                jData.getString("token")
            KvDb.KEY.TOKEN.upsertString(token)
            KvDb.KEY.FEEDBACK_SUBJECT.upsertString(jData.getString("feedback_subject"))
            Response.Success(token = token)
        }
    } catch (e: Throwable) {
        reportApi("ping() exception:\n$e")
        ioScope().launch {
            try {
                delay(10.minutes)
                triggerFlow.emit(triggerFlow.value + 1)
            } catch (_: CancellationException) {
                // On app close
            }
        }
        Response.Error(error = e)
    }

    ///

    sealed class Response {

        class Success(
            val token: String,
        ) : Response()

        class Error(
            val error: Throwable,
        ) : Response()
    }
}

private suspend fun getsertTokenPassword(): String {
    val oldPassword = KvDb.KEY.TOKEN_PASSWORD.selectStringOrNull()
    if (oldPassword != null)
        return oldPassword
    val chars = ('0'..'9') + ('a'..'z') + ('A'..'Z') + ("!@#%^&*()_+".toList())
    val newPassword = (1..15).map { chars.random() }.joinToString("")
    KvDb.KEY.TOKEN_PASSWORD.upsertString(newPassword)
    return newPassword
}

private fun NotificationsPermission.toUrlParam(): String = when (this) {
    NotificationsPermission.notAsked -> "not_asked"
    NotificationsPermission.denied -> "denied"
    NotificationsPermission.rationale -> "rationale"
    NotificationsPermission.granted -> "granted"
}
