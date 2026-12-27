package me.timeto.shared.vm.air

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import me.timeto.shared.db.IntervalDb
import me.timeto.shared.getInt

class AirIntervalData(
    val time: Int,
    val activityId: Int,
) {

    companion object {

        fun build(intervalDb: IntervalDb) = AirIntervalData(
            time = intervalDb.time,
            activityId = intervalDb.activityId,
        )

        fun parse(j: JsonObject) = AirIntervalData(
            time = j.getInt("time"),
            activityId = j.getInt("activity_id"),
        )
    }

    fun toJsonElement(): JsonElement = JsonObject(
        mapOf(
            "time" to JsonPrimitive(time),
            "activity_id" to JsonPrimitive(activityId),
        )
    )
}
