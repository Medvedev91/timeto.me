package me.timeto.shared.vm.summary

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import me.timeto.shared.PieChart
import me.timeto.shared.launchEx
import me.timeto.shared.vm.Vm

class SummaryChartVm(
    // activitiesUi: List<SummaryUi.ActivityUi>,
) : Vm<SummaryChartVm.State>() {

    data class State(
        val pieItems: List<PieChart.ItemData>,
    )

    override val state = MutableStateFlow(
        State(
            pieItems = emptyList(),
        )
    )

    init {
        scopeVm().launchEx {
            // todo
            /*
            val items = activitiesUi.map { activityUi ->
                val activityDb = activityUi.activityDb
                val seconds = activityUi.seconds
                PieChart.ItemData(
                    id = "${activityDb.id}",
                    value = seconds.toDouble(),
                    color = activityDb.colorRgba,
                    title = activityUi.title,
                    shortTitle = activityUi.title,
                    subtitleTop = "${(activityUi.ratio * 100).toInt()}%",
                    subtitleBottom = activityUi.totalTimeString,
                    customData = activityUi.perDayString,
                )
            }
            state.update {
                it.copy(pieItems = items)
            }
            */
        }
    }
}
