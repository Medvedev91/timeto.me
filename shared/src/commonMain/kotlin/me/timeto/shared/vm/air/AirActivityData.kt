package me.timeto.shared.vm.air

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import me.timeto.shared.ColorRgba
import me.timeto.shared.DayBarsUi
import me.timeto.shared.HomeButtonSort
import me.timeto.shared.Symbol
import me.timeto.shared.db.ActivityDb
import me.timeto.shared.db.ChecklistItemDb
import me.timeto.shared.db.IntervalDb
import me.timeto.shared.getBoolean
import me.timeto.shared.getInt
import me.timeto.shared.getIntOrNull
import me.timeto.shared.getString
import me.timeto.shared.textFeatures
import me.timeto.shared.time
import me.timeto.shared.vm.home.buttons.HomeButtonType

data class AirActivityData(
    val id: Int,
    val name: String,
    val isOther: Boolean,
    val parentId: Int?,
    val leftText: String,
    val symbol: Symbol,
    val colorRgba: ColorRgba,
    val goalType: GoalType,
    val homeButtonSort: HomeButtonSort,
    val activityTimer: ActivityTimer,
) {

    companion object {

        suspend fun build(activityDb: ActivityDb): AirActivityData {
            val homeButtonSort: HomeButtonSort =
                HomeButtonSort.parseOrNull(activityDb.home_button_sort) ?: HomeButtonSort(0, 0, 0)

            val activityName: String =
                activityDb.name.textFeatures().textNoFeatures

            val allBarsUi: DayBarsUi =
                DayBarsUi.buildToday()
            val barsActivityStats: DayBarsUi.ActivityStats =
                allBarsUi.buildActivityStats(activityDb)
            val lastIntervalDb: IntervalDb? =
                IntervalDb.selectLastOneOrNull()
            val activityTimer = ActivityTimer(
                activityName = activityName,
                elapsedSecondsOnSend = barsActivityStats.calcElapsedSeconds(),
                isActiveTimeStart = if (lastIntervalDb?.activityId == activityDb.id) time() else null,
            )

            val buttonData1 = HomeButtonType.Activity.ButtonData1.build(
                text = activityName,
                elapsedSeconds = activityTimer.elapsedWithIsActiveSeconds,
                sort = homeButtonSort,
            )

            return AirActivityData(
                id = activityDb.id,
                name = activityName,
                isOther = activityDb.isOther,
                parentId = activityDb.parent_id,
                leftText = buttonData1.leftText,
                symbol = activityDb.symbolOrDefault(),
                colorRgba = activityDb.colorRgba,
                goalType = GoalType.build(
                    activityDb = activityDb,
                    activityTimer = activityTimer,
                    barsActivityStats = barsActivityStats,
                    sort = homeButtonSort,
                ),
                homeButtonSort = homeButtonSort,
                activityTimer = activityTimer,
            )
        }

        fun parse(j: JsonObject): AirActivityData {
            val homeButtonSort: HomeButtonSort =
                HomeButtonSort.parseOrNull(j.getString("home_button_sort")) ?: HomeButtonSort(0, 0, 0)
            val activityName: String =
                j.getString("name")
            val activityTimer = ActivityTimer(
                activityName = activityName,
                elapsedSecondsOnSend = j.getInt("elapsed_seconds_on_send"),
                isActiveTimeStart = j.getIntOrNull("is_active_time_start"),
            )
            val buttonData1 = HomeButtonType.Activity.ButtonData1.build(
                text = activityName,
                elapsedSeconds = activityTimer.elapsedWithIsActiveSeconds,
                sort = homeButtonSort,
            )
            return AirActivityData(
                id = j.getInt("id"),
                name = activityName,
                isOther = j.getBoolean("is_other"),
                parentId = j.getIntOrNull("parent_id"),
                leftText = buttonData1.leftText,
                symbol = Symbol.fromRawOrNull(j.getString("symbol")) ?: Symbol.Icon.IconEnum.question.toIcon(),
                colorRgba = ColorRgba.fromRgbaStringEx(j.getString("color_rgba")),
                goalType = GoalType.parse(
                    string = j.getString("goal"),
                    activityTimer = activityTimer,
                    sort = homeButtonSort,
                ),
                homeButtonSort = homeButtonSort,
                activityTimer = activityTimer,
            )
        }
    }

    fun toJsonElement(): JsonElement = JsonObject(
        mapOf(
            "id" to JsonPrimitive(id),
            "name" to JsonPrimitive(name),
            "is_other" to JsonPrimitive(isOther),
            "parent_id" to JsonPrimitive(parentId),
            "symbol" to JsonPrimitive(symbol.raw),
            "color_rgba" to JsonPrimitive(colorRgba.toRgbaString()),
            "goal" to JsonPrimitive(goalType.raw),
            "home_button_sort" to JsonPrimitive(homeButtonSort.raw),
            "elapsed_seconds_on_send" to JsonPrimitive(activityTimer.elapsedSecondsOnSend),
            "is_active_time_start" to JsonPrimitive(activityTimer.isActiveTimeStart),
        )
    )

    ///

    data class ActivityTimer(
        val activityName: String,
        val elapsedSecondsOnSend: Int,
        val isActiveTimeStart: Int?,
    ) {
        // time() т.к. calcElapsedSeconds() считает ДО текущего момента,
        // соответственно дополнительное время нужно считать ОТ текущего момента.
        val elapsedWithIsActiveSeconds: Int =
            elapsedSecondsOnSend + (if (isActiveTimeStart != null) (time() - isActiveTimeStart) else 0)
    }

    sealed class GoalType {

        abstract val isCompleted: Boolean
        abstract val progressRatio: Float
        abstract val rightText: String
        abstract val raw: String

        ///

        data class Timer(
            val goalSeconds: Int,
            val activityTimer: ActivityTimer,
            private val sort: HomeButtonSort,
        ) : GoalType() {

            override val isCompleted: Boolean
            override val progressRatio: Float
            override val rightText: String

            override val raw: String =
                "timer:$goalSeconds"

            init {
                val data = HomeButtonType.Activity.ButtonData2.buildForTimer(
                    goalSeconds = goalSeconds,
                    elapsedSeconds = activityTimer.elapsedWithIsActiveSeconds,
                    sort = sort,
                )
                isCompleted = data.isCompleted
                progressRatio = data.progressRatio
                rightText = data.rightText
            }
        }

        data class Counter(
            val goalCount: Int,
            val completedCount: Int,
            private val sort: HomeButtonSort,
        ) : GoalType() {

            override val isCompleted: Boolean
            override val progressRatio: Float
            override val rightText: String

            override val raw: String =
                "counter:$goalCount:$completedCount"

            init {
                val data = HomeButtonType.Activity.ButtonData2.buildForCounter(
                    goalCount = goalCount,
                    completedCount = completedCount,
                    sort = sort,
                )
                isCompleted = data.isCompleted
                progressRatio = data.progressRatio
                rightText = data.rightText
            }
        }

        data class Checklist(
            val totalCount: Int,
            val completedCount: Int,
        ) : GoalType() {

            override val isCompleted: Boolean
            override val progressRatio: Float
            override val rightText: String

            override val raw: String =
                "checklist:$totalCount:$completedCount"

            init {
                val data = HomeButtonType.Activity.ButtonData2.buildForChecklist(
                    totalCount = totalCount,
                    completedCount = completedCount,
                )
                isCompleted = data.isCompleted
                progressRatio = data.progressRatio
                rightText = data.rightText
            }
        }

        object None : GoalType() {

            override val isCompleted: Boolean
            override val progressRatio: Float
            override val rightText: String

            override val raw: String =
                ""

            init {
                val data = HomeButtonType.Activity.ButtonData2.buildForNull()
                isCompleted = data.isCompleted
                progressRatio = data.progressRatio
                rightText = data.rightText
            }
        }

        ///

        companion object {

            fun build(
                activityDb: ActivityDb,
                activityTimer: ActivityTimer,
                barsActivityStats: DayBarsUi.ActivityStats,
                sort: HomeButtonSort,
            ): GoalType {
                val activityGoalType: ActivityDb.GoalType? =
                    activityDb.buildGoalTypeOrNull()
                return when (activityGoalType) {
                    is ActivityDb.GoalType.Timer -> {
                        Timer(
                            goalSeconds = activityGoalType.seconds,
                            activityTimer = activityTimer,
                            sort = sort,
                        )
                    }
                    is ActivityDb.GoalType.Counter -> {
                        Counter(
                            goalCount = activityGoalType.count,
                            completedCount = barsActivityStats.barsCount,
                            sort = sort,
                        )
                    }
                    is ActivityDb.GoalType.Checklist -> {
                        val checklistItemsDb: List<ChecklistItemDb> =
                            activityDb.name.textFeatures().checklistsDb.flatMap { it.getItemsCached() }
                        Checklist(
                            totalCount = checklistItemsDb.size,
                            completedCount = checklistItemsDb.count { it.isChecked },
                        )
                    }
                    null -> None
                }
            }

            fun parse(
                string: String,
                activityTimer: ActivityTimer,
                sort: HomeButtonSort,
            ): GoalType {
                val parts: List<String> = string.split(":")
                return when (parts[0]) {
                    "timer" -> Timer(
                        goalSeconds = parts[1].toInt(),
                        activityTimer = activityTimer,
                        sort = sort,
                    )
                    "counter" -> Counter(
                        goalCount = parts[1].toInt(),
                        completedCount = parts[2].toInt(),
                        sort = sort,
                    )
                    "checklist" -> Checklist(
                        totalCount = parts[1].toInt(),
                        completedCount = parts[2].toInt(),
                    )
                    else -> None
                }
            }
        }
    }
}
