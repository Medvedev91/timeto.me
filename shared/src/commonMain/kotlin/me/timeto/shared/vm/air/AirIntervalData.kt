package me.timeto.shared.vm.air

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import me.timeto.shared.db.IntervalDb
import me.timeto.shared.getInt
import me.timeto.shared.getString

class AirIntervalData(
    val time: Int,
    val airActivityData: AirActivityData,
    val timerType: TimerType,
) {

    companion object {

        fun build(
            intervalDb: IntervalDb,
            airActivityData: AirActivityData,
        ) = AirIntervalData(
            time = intervalDb.time,
            airActivityData = airActivityData,
            timerType = TimerType.build(
                timerType = intervalDb.buildTimerType(),
            ),
        )

        fun parse(
            j: JsonObject,
            airActivityData: AirActivityData,
        ) = AirIntervalData(
            time = j.getInt("time"),
            airActivityData = airActivityData,
            timerType = TimerType.parse(
                raw = j.getString("timer"),
            )
        )
    }

    fun toJsonElement(): JsonElement = JsonObject(
        mapOf(
            "time" to JsonPrimitive(time),
            "activity_id" to JsonPrimitive(airActivityData.id),
            "timer" to JsonPrimitive(timerType.raw),
        )
    )

    ///

    sealed class TimerType {

        abstract val raw: String

        ///

        data class Timer(
            val timer: Int,
        ) : TimerType() {

            override val raw: String =
                "timer:$timer"

            fun calcRemainingSeconds(
                startTime: Int,
                now: Int,
            ): Int {
                return startTime + timer - now
            }
        }

        data class OverdueTimer(
            val overdueSeconds: Int,
        ) : TimerType() {

            override val raw: String =
                "overdue_timer:$overdueSeconds"
        }

        data class Stopwatch(
            val startSeconds: Int,
        ) : TimerType() {

            override val raw: String =
                "stopwatch:$startSeconds"
        }

        ///

        companion object {

            fun build(timerType: IntervalDb.TimerType): TimerType = when (timerType) {
                is IntervalDb.TimerType.Timer -> Timer(
                    timer = timerType.timer,
                )
                is IntervalDb.TimerType.OverdueTimer -> OverdueTimer(
                    overdueSeconds = timerType.overdueSeconds,
                )
                is IntervalDb.TimerType.Stopwatch -> Stopwatch(
                    startSeconds = timerType.startSeconds,
                )
            }

            fun parse(raw: String): TimerType {
                val parts: List<String> =
                    raw.split(":")
                return when (parts[0]) {
                    "timer" -> Timer(timer = parts[1].toInt())
                    "overdue_timer" -> OverdueTimer(overdueSeconds = parts[1].toInt())
                    "stopwatch" -> Stopwatch(startSeconds = parts[1].toInt())
                    else -> throw Exception()
                }
            }
        }
    }
}
