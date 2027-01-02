package me.timeto.shared.vm.summary

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import me.timeto.shared.Cache
import me.timeto.shared.UnixTime
import me.timeto.shared.launchEx
import me.timeto.shared.localUtcOffset
import me.timeto.shared.DayBarsUi
import me.timeto.shared.db.ActivityDb
import me.timeto.shared.textFeatures
import me.timeto.shared.vm.Vm

class SummaryVm : Vm<SummaryVm.State>() {

    data class State(
        val pickerTimeStart: UnixTime,
        val pickerTimeFinish: UnixTime,
        val summaryUi: SummaryUi?,
    ) {

        val dateTitle: String = run {
            // Single Day
            if (pickerTimeStart.localDay == pickerTimeFinish.localDay)
                return@run pickerTimeStart.getStringByComponents(
                    UnixTime.StringComponent.dayOfMonth,
                    UnixTime.StringComponent.space,
                    UnixTime.StringComponent.month3,
                )
            // Inside Month
            val startMonth: Int = pickerTimeStart.month()
            val finishMonth: Int = pickerTimeFinish.month()
            if (startMonth == finishMonth) {
                return@run listOf(
                    pickerTimeStart.dayOfMonth().toString() + "-",
                    pickerTimeFinish.dayOfMonth().toString() + " ",
                    UnixTime.monthNames3[startMonth - 1],
                ).joinToString("")
            }
            // Different Months
            pickerTimeStart.getStringByComponents(
                UnixTime.StringComponent.dayOfMonth,
                UnixTime.StringComponent.space,
                UnixTime.StringComponent.month3,
            ) + " - " + pickerTimeFinish.getStringByComponents(
                UnixTime.StringComponent.dayOfMonth,
                UnixTime.StringComponent.space,
                UnixTime.StringComponent.month3,
            )
        }

        val minPickerTime: UnixTime = Cache.firstIntervalDb.unixTime()
        val maxPickerTime: UnixTime = UnixTime()

        val periodHints: List<PeriodHintUi> = run {
            val now = UnixTime()
            val yesterday = now.inDays(-1)
            listOf(
                PeriodHintUi(this, "Today", now, now),
                PeriodHintUi(this, "Yesterday", yesterday, yesterday),
                PeriodHintUi(this, "7d", yesterday.inDays(-6), yesterday),
                PeriodHintUi(this, "30d", yesterday.inDays(-29), yesterday),
            )
        }

        val isCustomPeriodSelected: Boolean = !periodHints.any {
            it.pickerTimeStart.localDay == pickerTimeStart.localDay &&
                    it.pickerTimeFinish.localDay == pickerTimeFinish.localDay
        }
    }

    override val state: MutableStateFlow<State>

    init {
        val now = UnixTime()
        state = MutableStateFlow(
            State(
                pickerTimeStart = now,
                pickerTimeFinish = now,
                summaryUi = null,
            )
        )
        setPeriod(
            pickerTimeStart = state.value.pickerTimeStart,
            pickerTimeFinish = state.value.pickerTimeFinish,
        )
    }

    ///

    fun setPeriodToday() {
        val nowUnixTime = UnixTime()
        setPeriod(nowUnixTime, nowUnixTime)
    }

    fun setPeriod(
        pickerTimeStart: UnixTime,
        pickerTimeFinish: UnixTime,
    ) {
        scopeVm().launchEx {
            val activitiesData: List<SummaryUi.ActivityData> =
                ActivityDb.selectAll().map { activityDb ->
                    SummaryUi.ActivityData(
                        id = activityDb.id,
                        name = activityDb.name.textFeatures().textUi(),
                        parentId = activityDb.parent_id,
                        colorRgba = activityDb.colorRgba,
                    )
                }
            val daysBarsUi: List<DayBarsUi> = DayBarsUi.buildListFromDb(
                dayStart = pickerTimeStart.localDay,
                dayFinish = pickerTimeFinish.localDay,
                utcOffset = localUtcOffset,
            )
            state.update {
                it.copy(
                    pickerTimeStart = pickerTimeStart,
                    pickerTimeFinish = pickerTimeFinish,
                    summaryUi = SummaryUi.build(
                        activitiesData = activitiesData,
                        daysBarsUi = daysBarsUi,
                    ),
                )
            }
        }
    }

    fun setPickerTimeStart(unixTime: UnixTime) {
        setPeriod(
            pickerTimeStart = unixTime,
            pickerTimeFinish = state.value.pickerTimeFinish,
        )
    }

    fun setPickerTimeFinish(unixTime: UnixTime) {
        setPeriod(
            pickerTimeStart = state.value.pickerTimeStart,
            pickerTimeFinish = unixTime,
        )
    }

    ///

    class PeriodHintUi(
        state: State,
        val title: String,
        val pickerTimeStart: UnixTime,
        val pickerTimeFinish: UnixTime,
    ) {
        val isActive: Boolean =
            state.pickerTimeStart.localDay == pickerTimeStart.localDay &&
                    state.pickerTimeFinish.localDay == pickerTimeFinish.localDay
    }
}
