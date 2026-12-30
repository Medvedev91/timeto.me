package me.timeto.shared.vm.air

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import me.timeto.shared.db.IntervalDb
import me.timeto.shared.getBoolean
import me.timeto.shared.getInt
import me.timeto.shared.textFeatures

class AirIntervalData(
    val time: Int,
    val airActivityData: AirActivityData,
    val isPause: Boolean,
) {

    companion object {

        fun build(
            intervalDb: IntervalDb,
            airActivityData: AirActivityData,
        ) = AirIntervalData(
            time = intervalDb.time,
            airActivityData = airActivityData,
            isPause = run {
                if (!airActivityData.isOther)
                    return@run false
                intervalDb.note?.textFeatures()?.pause != null
            },
        )

        fun parse(
            j: JsonObject,
            airActivityData: AirActivityData,
        ) = AirIntervalData(
            time = j.getInt("time"),
            airActivityData = airActivityData,
            isPause = j.getBoolean("is_pause"),
        )
    }

    fun toJsonElement(): JsonElement = JsonObject(
        mapOf(
            "time" to JsonPrimitive(time),
            "activity_id" to JsonPrimitive(airActivityData.id),
            "is_pause" to JsonPrimitive(isPause),
        )
    )
}
