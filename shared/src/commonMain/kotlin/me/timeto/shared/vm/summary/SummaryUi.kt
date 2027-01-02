package me.timeto.shared.vm.summary

import me.timeto.shared.ActivityUtils
import me.timeto.shared.ColorRgba
import me.timeto.shared.DayBarsUi
import me.timeto.shared.toHms

data class SummaryUi(
    val daysBarsUi: List<DayBarsUi>,
    val activitiesUi: List<ActivityUi>,
) {

    val barsTimeRows: List<String> =
        ((2..22) + 0).filter { (it % 2) == 0 }.map { "$it".padStart(2, '0') }

    data class ActivityUi(
        val activityData: ActivityData,
        val seconds: Int,
        val ratio: Float,
        val children: MutableList<ActivityUi>,
        val secondsPerDay: Int,
    ) {

        val percentageString: String =
            "${(ratio * 100).toInt()}%"
        val perDayString: String =
            prepTimeString(secondsPerDay) + " / day"
        val totalTimeString: String =
            prepTimeString(seconds)

        companion object {

            private fun prepTimeString(seconds: Int): String {
                val (h, m, _) = seconds.toHms(roundToNextMinute = true)
                val items = mutableListOf<String>()
                if (h > 0) items.add("${h}h")
                if (m > 0) items.add("${m}m")
                return items.joinToString(" ")
            }
        }
    }

    data class ActivityData(
        val id: Int,
        val name: String,
        val parentId: Int?,
        val colorRgba: ColorRgba,
    )

    companion object {

        fun build(
            activitiesData: List<ActivityData>,
            daysBarsUi: List<DayBarsUi>,
        ): SummaryUi {
            return SummaryUi(
                daysBarsUi = daysBarsUi.reversed(),
                activitiesUi = buildActivitiesUi(
                    activitiesData = activitiesData,
                    daysBarsUi = daysBarsUi,
                ),
            )
        }
    }
}

private fun buildActivitiesUi(
    activitiesData: List<SummaryUi.ActivityData>,
    daysBarsUi: List<DayBarsUi>
): List<SummaryUi.ActivityUi> {

    val activeDaysCount: Int =
        daysBarsUi.count { it.barsUi.any { it.barIntervalData != null } }
    val barsUiWithInterval: List<DayBarsUi.BarUi> =
        daysBarsUi.flatMap { it.barsUi }.filter { it.barIntervalData != null }
    val activeTotalSeconds: Int =
        barsUiWithInterval.last().timeFinish - barsUiWithInterval.first().timeStart

    val mapActivitySeconds: MutableMap<Int, Int> =
        mutableMapOf()
    daysBarsUi.forEach { dayBarsUi ->
        dayBarsUi.barsUi.forEach { barUi ->
            val activityId: Int? =
                barUi.barIntervalData?.activityId
            if (activityId != null)
                mapActivitySeconds.incOrSet(activityId, barUi.seconds)
        }
    }

    val recursiveActivityChildrenMap: Map<Int, List<SummaryUi.ActivityData>> = ActivityUtils.buildRecursiveChildrenMap(
        allRecursivesData = activitiesData.map { activityData ->
            ActivityUtils.RecursiveData(
                id = activityData.id,
                parentId = activityData.parentId,
                item = activityData,
            )
        }
    )
    val recursiveActivitySecondsMap: MutableMap<Int, Int> =
        mutableMapOf()
    recursiveActivityChildrenMap.forEach { (activityId, childrenActivitiesData) ->
        val totalSeconds: Int =
            (mapActivitySeconds[activityId] ?: 0) + childrenActivitiesData.sumOf { mapActivitySeconds[it.id] ?: 0 }
        if (totalSeconds > 0)
            recursiveActivitySecondsMap[activityId] = totalSeconds
    }

    // Step 1 - Build with empty children
    val allActivitiesUi: List<SummaryUi.ActivityUi> = recursiveActivitySecondsMap
        .map { (activityId, seconds) ->
            val activityData: SummaryUi.ActivityData =
                activitiesData.first { it.id == activityId }
            SummaryUi.ActivityUi(
                activityData = activityData,
                seconds = seconds,
                ratio = seconds.toFloat() / activeTotalSeconds,
                children = mutableListOf(),
                secondsPerDay = seconds / activeDaysCount,
            )
        }
        .sortedByDescending { it.seconds }
    // Step 2 - Fill children
    allActivitiesUi.forEach { activityUi ->
        val parentActivityId: Int =
            activityUi.activityData.parentId ?: return@forEach
        val parentActivityUi: SummaryUi.ActivityUi =
            allActivitiesUi.first { it.activityData.id == parentActivityId }
        parentActivityUi.children.add(activityUi)
    }
    // Step 3 - Filter only parents
    return allActivitiesUi
        .filter { it.activityData.parentId == null }
}

private fun <T> MutableMap<T, Int>.incOrSet(key: T, value: Int) {
    set(key, (get(key) ?: 0) + value)
}
