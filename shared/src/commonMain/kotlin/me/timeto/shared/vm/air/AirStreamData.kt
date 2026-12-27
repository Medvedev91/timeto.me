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
import me.timeto.shared.getInt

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
        ): AirStreamData {
            val airActivitiesDataMap: Map<Int, AirActivityData> = allActivitiesDb
                .map { AirActivityData.build(it) }
                .associateBy { it.id }
            return AirStreamData(
                name = name,
                airActivitiesData = airActivitiesDataMap.values.toList(),
                airIntervalsData = intervalsDb.map { intervalDb ->
                    AirIntervalData.build(
                        intervalDb = intervalDb,
                        airActivityData = airActivitiesDataMap[intervalDb.activityId]!!,
                    )
                }
            )
        }

        fun parse(j: JsonObject): AirStreamData {
            val airActivitiesDataMap: Map<Int, AirActivityData> = j["activities"]!!.jsonArray
                .map { AirActivityData.parse(it.jsonObject) }
                .associateBy { it.id }
            return AirStreamData(
                name = j["name"]!!.jsonPrimitive.content,
                airActivitiesData = airActivitiesDataMap.values.toList(),
                airIntervalsData = j["intervals"]!!.jsonArray.map { it.jsonObject }.map { jInterval ->
                    val activityId: Int = jInterval.getInt("activity_id")
                    AirIntervalData.parse(
                        j = jInterval.jsonObject,
                        airActivityData = airActivitiesDataMap[activityId]!!,
                    )
                },
            )
        }
    }

    fun toJsonElement(): JsonElement = JsonObject(
        mapOf(
            "name" to JsonPrimitive(name),
            "activities" to JsonArray(airActivitiesData.map { it.toJsonElement() }),
            "intervals" to JsonArray(airIntervalsData.map { it.toJsonElement() }),
        )
    )
}
