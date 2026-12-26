package me.timeto.shared.vm.air

import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonObject
import me.timeto.shared.db.ActivityDb
import me.timeto.shared.db.IntervalDb
import me.timeto.shared.getString
import me.timeto.shared.reportApi
import me.timeto.shared.textFeatures
import me.timeto.shared.time

object AirUtils {

    suspend fun sendData(
        token: String,
        name: String,
        allActivitiesDb: List<ActivityDb>,
        intervalsDb: List<IntervalDb>,
    ): SendDataResponse = try {
        HttpClient().use { client ->
            val apiUrl = "https://api.timeto.me/air/update_stream?__token=$token"
            val json: JsonElement = buildSendDataJson(
                name = name,
                allActivitiesDb = allActivitiesDb,
                intervalsDb = intervalsDb,
            )
            val httpResponse: HttpResponse = client.post(apiUrl) {
                setBody(json.toString())
            }
            val plainJson: String =
                httpResponse.bodyAsText()
            val j: JsonObject =
                Json.parseToJsonElement(plainJson).jsonObject
            if (j.getString("status") == "error")
                return SendDataResponse.ServerError(uiMessage = j.getString("message"))
            SendDataResponse.Success
        }
    } catch (e: Throwable) {
        reportApi("AirUtils.sendData() exception:\n$e")
        SendDataResponse.UnknownError(error = e)
    }

    suspend fun selectIntervalsDbToSend(): List<IntervalDb> {
        return IntervalDb.selectBetweenTimeAsc(
            timeStart = timeStartForIntervals(),
            timeFinish = Int.MAX_VALUE,
            limit = Int.MAX_VALUE,
        )
    }

    fun selectIntervalsDbToSendFlow(): Flow<List<IntervalDb>> {
        return IntervalDb.selectBetweenTimeAscFlow(
            timeStart = timeStartForIntervals(),
            timeFinish = Int.MAX_VALUE,
            limit = Int.MAX_VALUE,
        )
    }

    private fun timeStartForIntervals(): Int =
        time() - (24 * 3_600)

    ///

    sealed class SendDataResponse {

        object Success : SendDataResponse()

        class ServerError(
            val uiMessage: String,
        ) : SendDataResponse()

        class UnknownError(
            val error: Throwable,
        ) : SendDataResponse()
    }
}

private fun buildSendDataJson(
    name: String,
    allActivitiesDb: List<ActivityDb>,
    intervalsDb: List<IntervalDb>,
): JsonElement {
    return JsonObject(
        mapOf(
            "name" to JsonPrimitive(name),
            "activities" to JsonArray(
                allActivitiesDb.map { activityDb ->
                    JsonObject(
                        mapOf(
                            "id" to JsonPrimitive(activityDb.id),
                            "name" to JsonPrimitive(activityDb.name.textFeatures().textNoFeatures),
                        )
                    )
                }
            ),
            "intervals" to JsonArray(
                intervalsDb.map { intervalDb ->
                    JsonObject(
                        mapOf(
                            "time" to JsonPrimitive(intervalDb.time),
                            "activity_id" to JsonPrimitive(intervalDb.activityId),
                        )
                    )
                }
            ),
        )
    )
}
