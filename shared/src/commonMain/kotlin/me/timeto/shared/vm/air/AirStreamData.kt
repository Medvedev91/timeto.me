package me.timeto.shared.vm.air

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import me.timeto.shared.db.ActivityDb
import me.timeto.shared.db.IntervalDb

data class AirStreamData(
    val name: String,
    val airActivitiesData: List<AirActivityData>,
    val airIntervalsData: List<AirIntervalData>,
) {

    companion object {

        suspend fun build(
            name: String,
            allActivitiesDb: List<ActivityDb>,
            intervalsDb: List<IntervalDb>,
        ) = AirStreamData(
            name = name,
            airActivitiesData = allActivitiesDb.map { AirActivityData.build(it) },
            airIntervalsData = intervalsDb.map { AirIntervalData.build(it) }
        )

        fun parse(j: JsonObject) = AirStreamData(
            name = j["name"]!!.jsonPrimitive.content,
            airActivitiesData = j["activities"]!!.jsonArray.map { AirActivityData.parse(it.jsonObject) },
            airIntervalsData = j["intervals"]!!.jsonArray.map { AirIntervalData.parse(it.jsonObject) },
        )
    }

    fun toJsonElement(): JsonElement = JsonObject(
        mapOf(
            "name" to JsonPrimitive(name),
            "activities" to JsonArray(airActivitiesData.map { it.toJsonElement() }),
            "intervals" to JsonArray(airIntervalsData.map { it.toJsonElement() }),
        )
    )
}
