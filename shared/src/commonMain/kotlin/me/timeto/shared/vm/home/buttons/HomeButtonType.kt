package me.timeto.shared.vm.home.buttons

import me.timeto.shared.ColorRgba
import me.timeto.shared.DayBarsUi
import me.timeto.shared.HomeButtonSort
import me.timeto.shared.TextFeatures
import me.timeto.shared.db.ActivityDb
import me.timeto.shared.db.ChecklistItemDb
import me.timeto.shared.launchExIo
import me.timeto.shared.textFeatures
import me.timeto.shared.timeMls
import me.timeto.shared.toHms
import me.timeto.shared.toTimerHintNote
import me.timeto.shared.vm.task_form.TaskFormStrategy
import kotlin.math.absoluteValue

sealed class HomeButtonType {

    data class Activity(
        val isActive: Boolean,
        val activityDb: ActivityDb,
        val activityTf: TextFeatures,
        val bgColor: ColorRgba,
        val barsActivityStats: DayBarsUi.ActivityStats,
        val sort: HomeButtonSort,
        val timerHintUi: List<TimerHintUi>,
        val childActivitiesUi: List<ChildActivityUi>,
        val newTaskTodayFormStrategy: TaskFormStrategy.NewTask,
        val newTaskTomorrowFormStrategy: TaskFormStrategy.NewTask,
        val update: Long = timeMls(),
    ) : HomeButtonType() {

        val elapsedSeconds: Int =
            barsActivityStats.calcElapsedSeconds()

        val goalType: ActivityDb.GoalType? =
            activityDb.buildGoalTypeOrNull()

        val isCompleted: Boolean

        val timerPickerTitle: String =
            activityTf.textNoFeatures

        val fullText: String

        val leftText: String

        val rightText: String

        val progressRatio: Float

        val restOfGoalUi: RestOfGoalUi? = run {
            val goalTimer = (goalType as? ActivityDb.GoalType.Timer) ?: return@run null
            val restOfGoalSeconds: Int = goalTimer.seconds - elapsedSeconds
            RestOfGoalUi(
                title = listOf(
                    if (restOfGoalSeconds < 0) "Overdue by " else "Rest of Goal - ",
                    restOfGoalSeconds.absoluteValue.toTimerHintNote(isShort = false)
                ).joinToString(""),
                goalTimer = goalTimer,
            )
        }

        init {
            val buttonData1: ButtonData1 = ButtonData1.build(
                text = activityTf.textNoFeatures,
                elapsedSeconds = elapsedSeconds,
                sort = sort,
            )
            fullText = buttonData1.fullText
            leftText = buttonData1.leftText

            val buttonData2: ButtonData2 = when (goalType) {
                is ActivityDb.GoalType.Timer -> ButtonData2.buildForTimer(
                    goalSeconds = goalType.seconds,
                    elapsedSeconds = elapsedSeconds,
                    sort = sort,
                )
                is ActivityDb.GoalType.Counter -> ButtonData2.buildForCounter(
                    goalCount = goalType.count,
                    completedCount = barsActivityStats.barsCount,
                    sort = sort,
                )
                is ActivityDb.GoalType.Checklist -> {
                    val checklistItemsDb: List<ChecklistItemDb> =
                        activityTf.checklistsDb.flatMap { it.getItemsCached() }
                    val totalCount: Int =
                        checklistItemsDb.size
                    val completedCount: Int =
                        checklistItemsDb.count { it.isChecked }
                    ButtonData2.buildForChecklist(
                        totalCount = totalCount,
                        completedCount = completedCount,
                    )
                }
                null -> ButtonData2.buildForNull()
            }

            isCompleted = buttonData2.isCompleted
            progressRatio = buttonData2.progressRatio
            rightText = buttonData2.rightText
        }

        fun recalculateUiIfNeeded(): Activity? {
            if (barsActivityStats.activeTimeFrom == null)
                return null
            return this.copy(update = timeMls())
        }

        fun onBarPressedOrNeedTimerPicker(): Boolean {
            return onBarPressedOrNeedTimerPickerLocal(
                activityDb = activityDb,
                onRestOfGoal = {
                    activityDb.startTfTimer(barsActivityStats.calcRestOfGoalTfTimerType())
                },
                onStopwatchDaily = {
                    activityDb.startStopwatch(startSeconds = barsActivityStats.calcElapsedSeconds())
                },
            )
        }

        fun startForSeconds(seconds: Int) {
            launchExIo {
                activityDb.startTimer(seconds)
            }
        }

        fun startRestOfGoal() {
            launchExIo {
                activityDb.startTfTimer(barsActivityStats.calcRestOfGoalTfTimerType())
            }
        }

        ///

        data class ButtonData1(
            val fullText: String,
            val leftText: String,
        ) {
            companion object {

                fun build(
                    text: String,
                    elapsedSeconds: Int,
                    sort: HomeButtonSort,
                ): ButtonData1 {
                    val fullText =
                        "$text ${prepTimerStringFor1hPlus(elapsedSeconds)}"
                    val leftText: String = run {
                        if (elapsedSeconds <= 0)
                            return@run text
                        if (sort.size <= 2)
                            return@run text
                        if (elapsedSeconds < 60)
                            return@run "$text ${elapsedSeconds}${if (sort.size >= 4) " sec" else "s"}"
                        if (elapsedSeconds < 3_600)
                            return@run "$text ${elapsedSeconds / 60}${if (sort.size >= 4) " min" else "m"}"
                        fullText
                    }
                    return ButtonData1(
                        fullText = fullText,
                        leftText = leftText,
                    )
                }
            }
        }

        data class ButtonData2(
            val isCompleted: Boolean,
            val progressRatio: Float,
            val rightText: String,
        ) {

            companion object {

                fun buildForTimer(
                    goalSeconds: Int,
                    elapsedSeconds: Int,
                    sort: HomeButtonSort,
                ): ButtonData2 {
                    val secondsLeft: Int =
                        goalSeconds - elapsedSeconds
                    val isCompleted: Boolean =
                        secondsLeft <= 0
                    return ButtonData2(
                        isCompleted = isCompleted,
                        progressRatio =
                            if (isCompleted || (elapsedSeconds >= goalSeconds)) 1f
                            else elapsedSeconds.toFloat() / goalSeconds,
                        rightText = run {
                            if (secondsLeft <= 0)
                                return@run ""
                            if (secondsLeft < 60)
                                return@run "${secondsLeft}${if (sort.size >= 4) " sec" else "s"}"
                            if (secondsLeft < 3_600)
                                return@run "${secondsLeft / 60}${if (sort.size >= 4) " min" else ""}"
                            prepTimerStringFor1hPlus(secondsLeft)
                        },
                    )
                }

                fun buildForCounter(
                    goalCount: Int,
                    completedCount: Int,
                    sort: HomeButtonSort,
                ): ButtonData2 {
                    val isCompleted: Boolean =
                        completedCount >= goalCount
                    return ButtonData2(
                        isCompleted = isCompleted,
                        progressRatio = run {
                            if (goalCount <= 0)
                                return@run 1f
                            if (completedCount >= goalCount)
                                return@run 1f
                            completedCount.toFloat() / goalCount.toFloat()
                        },
                        rightText = run {
                            if (isCompleted || (sort.size > 1 && goalCount == 1))
                                return@run ""
                            "$completedCount/$goalCount"
                        },
                    )
                }

                fun buildForChecklist(
                    totalCount: Int,
                    completedCount: Int,
                ): ButtonData2 {
                    val isCompleted: Boolean =
                        completedCount >= totalCount
                    return ButtonData2(
                        isCompleted = isCompleted,
                        progressRatio = if (isCompleted) 1f else completedCount.toFloat() / totalCount,
                        rightText = if (isCompleted) "" else "$completedCount/$totalCount",
                    )
                }

                fun buildForNull(): ButtonData2 = ButtonData2(
                    isCompleted = true,
                    progressRatio = 1f,
                    rightText = "",
                )
            }
        }

        data class ChildActivityUi(
            val activityDb: ActivityDb,
        ) {

            val title: String =
                activityDb.name.textFeatures().textNoFeatures

            fun startOrNeedTimerPicker(): Boolean {
                return onBarPressedOrNeedTimerPickerLocal(
                    activityDb = activityDb,
                    onRestOfGoal = {
                        activityDb.startTfTimer(
                            DayBarsUi.buildToday().buildActivityStats(activityDb).calcRestOfGoalTfTimerType()
                        )
                    },
                    onStopwatchDaily = {
                        activityDb.startStopwatch(
                            startSeconds = DayBarsUi.buildToday().buildActivityStats(activityDb).calcElapsedSeconds(),
                        )
                    },
                )
            }

            fun startForSeconds(seconds: Int) {
                launchExIo {
                    activityDb.startTimer(seconds)
                }
            }
        }

        data class TimerHintUi(
            val activityDb: ActivityDb,
            val timer: Int,
        ) {

            val title: String =
                timer.toTimerHintNote(isShort = false)

            fun onTap() {
                launchExIo {
                    activityDb.startTimer(timer)
                }
            }
        }

        data class RestOfGoalUi(
            val title: String,
            val goalTimer: ActivityDb.GoalType.Timer,
        )
    }
}

private fun onBarPressedOrNeedTimerPickerLocal(
    activityDb: ActivityDb,
    onRestOfGoal: suspend () -> Unit,
    onStopwatchDaily: suspend () -> Unit,
): Boolean {
    when (val timerType = activityDb.buildTimerType()) {
        ActivityDb.TimerType.TimerPicker -> {
            return false
        }
        ActivityDb.TimerType.RestOfGoal -> {
            launchExIo { onRestOfGoal() }
            return true
        }
        ActivityDb.TimerType.StopwatchZero -> {
            launchExIo { activityDb.startStopwatch(0) }
            return true
        }
        ActivityDb.TimerType.StopwatchDaily -> {
            launchExIo { onStopwatchDaily() }
            return true
        }
        is ActivityDb.TimerType.FixedTimer -> {
            launchExIo { activityDb.startTimer(timerType.timer) }
            return true
        }
        is ActivityDb.TimerType.Daytime -> {
            launchExIo { activityDb.startTimer(timerType.dayTimeUi.calcTimer().seconds) }
            return true
        }
    }
}

private fun prepTimerStringFor1hPlus(seconds: Int): String {
    val (h, m, _) = seconds.toHms()
    return when {
        m == 0 -> "${h}h"
        else -> "${h}:${m.toString().padStart(2, '0')}"
    }
}
