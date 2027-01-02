package me.timeto.shared

import me.timeto.shared.db.ActivityDb
import me.timeto.shared.db.IntervalDb
import kotlin.math.absoluteValue

class DayBarsUi(
    val unixDay: Int,
    val barsUi: List<BarUi>,
    dayStringFormat: DAY_STRING_FORMAT,
) {

    val dayString: String =
        if ((dayStringFormat == DAY_STRING_FORMAT.ALL) || ((unixDay % 2) == 0))
            "${UnixTime.byLocalDay(unixDay).dayOfMonth()}"
        else ""

    fun buildActivityStats(
        activityDb: ActivityDb,
    ): ActivityStats {
        val recursiveActivitiesDb: Map<Int, List<ActivityDb>> =
            ActivityDb.selectChildrenRecursiveMapCached()
        val activityBarsUi: List<BarUi> = barsUi
            .filter { barUi ->
                val barActivityId: Int? =
                    barUi.barIntervalData?.activityId
                if (barActivityId == null)
                    return@filter false
                val recursiveIds: List<Int> =
                    recursiveActivitiesDb[activityDb.id]!!.map { it.id } + activityDb.id
                barActivityId in recursiveIds
            }

        val intervalsSeconds: Int =
            activityBarsUi.sumOf { it.seconds }

        val lastBarUiWithActivity: BarUi? =
            barsUi.lastOrNull { it.barIntervalData != null }
        val activeTimeFrom: Int? =
            if ((lastBarUiWithActivity != null) && (lastBarUiWithActivity == activityBarsUi.lastOrNull()))
                lastBarUiWithActivity.timeFinish
            else null

        return ActivityStats(
            activityDb = activityDb,
            intervalsSeconds = intervalsSeconds,
            activeTimeFrom = activeTimeFrom,
            barsCount = activityBarsUi.size,
        )
    }

    ///

    class BarUi(
        val barIntervalData: BarIntervalData?,
        val timeStart: Int,
        val seconds: Int,
        val colorRgba: ColorRgba?,
    ) {
        val ratio: Float =
            seconds.toFloat() / 86_400
        val timeFinish: Int =
            timeStart + seconds
    }

    data class BarIntervalData(
        val time: Int,
        val activityId: Int,
        val colorRgba: ColorRgba,
    )

    data class ActivityStats(
        val activityDb: ActivityDb,
        val intervalsSeconds: Int,
        val activeTimeFrom: Int?,
        val barsCount: Int,
    ) {

        fun calcElapsedSeconds(): Int =
            intervalsSeconds + (activeTimeFrom?.let { time() - it } ?: 0)

        fun calcRestOfGoalTfTimerType(): TextFeatures.TimerType {
            val timerGoal: ActivityDb.GoalType.Timer? =
                activityDb.buildGoalTypeOrNull() as? ActivityDb.GoalType.Timer
            if (timerGoal == null) {
                reportApi("DayBarsUi.ActivityStats.calcRestOfGoalTfTimerType() Not Timer")
                return TextFeatures.TimerType.Stopwatch(startSeconds = 0)
            }
            val secondsLeft: Int =
                timerGoal.seconds - calcElapsedSeconds()
            if (secondsLeft > 0)
                return TextFeatures.TimerType.Timer(secondsLeft)
            return TextFeatures.TimerType.OverdueTimer(secondsLeft.absoluteValue)
        }
    }

    enum class DAY_STRING_FORMAT {
        ALL, EVEN,
    }

    ///

    companion object {

        suspend fun buildToday(): DayBarsUi {
            val utcOffset: Int =
                DayStartOffsetUtils.getLocalUtcOffsetCached()
            val todayDS: Int =
                UnixTime(utcOffset = utcOffset).localDay
            val barsUi: List<DayBarsUi> = buildListFromDb(
                dayStart = todayDS,
                dayFinish = todayDS,
                utcOffset = utcOffset,
            )
            return barsUi.first()
        }

        suspend fun buildListFromDb(
            dayStart: Int,
            dayFinish: Int,
            utcOffset: Int,
        ): List<DayBarsUi> {

            val timeStart: Int =
                UnixTime.byLocalDay(dayStart, utcOffset).time
            val timeFinish: Int =
                UnixTime.byLocalDay(dayFinish + 1, utcOffset).time - 1

            //
            // Preparing the intervals list

            val barIntervalsDataAsc: MutableList<BarIntervalData> = IntervalDb
                .selectBetweenTimeDesc(timeStart = timeStart, timeFinish = timeFinish)
                .map { it.toBarIntervalData() }
                .reversed()
                .toMutableList()

            // Previous interval
            IntervalDb.selectBetweenTimeDesc(
                timeStart = 0,
                timeFinish = (timeStart - 1),
                limit = 1,
            ).firstOrNull()?.let { prevIntervalDb ->
                barIntervalsDataAsc.add(0, prevIntervalDb.toBarIntervalData()) // 0 idx - to start
            }

            return buildList(
                dayStart = dayStart,
                dayFinish = dayFinish,
                utcOffset = utcOffset,
                barIntervalsDataAsc = barIntervalsDataAsc,
            )
        }

        fun buildList(
            dayStart: Int,
            dayFinish: Int,
            utcOffset: Int,
            barIntervalsDataAsc: List<BarIntervalData>,
        ): List<DayBarsUi> {

            val now = time()
            val barDayFormat: DAY_STRING_FORMAT =
                if (dayStart == dayFinish) DAY_STRING_FORMAT.ALL else DAY_STRING_FORMAT.EVEN
            val daysBarsUi: List<DayBarsUi> = (dayStart..dayFinish).map { barUiDay: Int ->
                val dayTimeStart: Int =
                    UnixTime.byLocalDay(barUiDay, utcOffset).time
                val dayTimeFinish: Int =
                    dayTimeStart + 86_400
                val dayMaxTimeFinish: Int =
                    dayTimeFinish.limitMax(now)

                if ((now <= dayTimeStart) ||
                    barIntervalsDataAsc.isEmpty() ||
                    (dayTimeFinish <= barIntervalsDataAsc.first().time)
                ) {
                    return@map DayBarsUi(
                        unixDay = barUiDay,
                        barsUi = listOf(
                            BarUi(
                                barIntervalData = null,
                                timeStart = dayTimeStart,
                                seconds = 86_400,
                                colorRgba = null,
                            ),
                        ),
                        dayStringFormat = barDayFormat,
                    )
                }

                val firstBarIntervalData: BarIntervalData =
                    barIntervalsDataAsc.first()

                val dayBarsUi = mutableListOf<BarUi>()
                val dayBarIntervalsData: List<BarIntervalData> =
                    barIntervalsDataAsc.filter { it.time >= dayTimeStart && it.time < dayTimeFinish }

                // Adding leading section. Relevant for the beginning of history.
                if (firstBarIntervalData.time > dayTimeStart)
                    dayBarsUi.add(
                        BarUi(
                            barIntervalData = null,
                            timeStart = dayTimeStart,
                            seconds = firstBarIntervalData.time - dayTimeStart,
                            colorRgba = null,
                        ),
                    )
                else {
                    val todayFirstIntervalOrNull: BarIntervalData? =
                        dayBarIntervalsData.firstOrNull()
                    if ((todayFirstIntervalOrNull == null) || (todayFirstIntervalOrNull.time > dayTimeStart)) {
                        val prevIntervalData: BarIntervalData =
                            barIntervalsDataAsc.last { it.time < dayTimeStart }
                        val seconds: Int =
                            (todayFirstIntervalOrNull?.time ?: dayMaxTimeFinish) - dayTimeStart
                        dayBarsUi.add(
                            BarUi(
                                barIntervalData = prevIntervalData,
                                timeStart = dayTimeStart,
                                seconds = seconds,
                                colorRgba = prevIntervalData.colorRgba,
                            ),
                        )
                    }
                }

                // Adding other sections
                dayBarIntervalsData.forEachIndexed { idx, barIntervalData ->
                    val nextIntervalTime: Int =
                        dayBarIntervalsData.getOrNull(idx + 1)?.time ?: dayMaxTimeFinish
                    val seconds: Int =
                        nextIntervalTime - barIntervalData.time
                    dayBarsUi.add(
                        BarUi(
                            barIntervalData = barIntervalData,
                            timeStart = barIntervalData.time,
                            seconds = seconds,
                            colorRgba = barIntervalData.colorRgba,
                        ),
                    )
                }

                // For today
                val trailingPadding: Int =
                    dayTimeFinish - dayMaxTimeFinish
                if (trailingPadding > 0)
                    dayBarsUi.add(
                        BarUi(
                            barIntervalData = null,
                            timeStart = dayMaxTimeFinish,
                            seconds = trailingPadding,
                            colorRgba = null,
                        ),
                    )

                DayBarsUi(barUiDay, dayBarsUi, barDayFormat)
            }

            return daysBarsUi
        }
    }
}

private fun IntervalDb.toBarIntervalData() = DayBarsUi.BarIntervalData(
    time = this.time,
    activityId = this.activityId,
    colorRgba = this.selectActivityDbCached().colorRgba,
)
