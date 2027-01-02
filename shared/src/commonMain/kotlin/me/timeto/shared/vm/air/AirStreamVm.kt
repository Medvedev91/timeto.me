package me.timeto.shared.vm.air

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import me.timeto.shared.DayBarsUi
import me.timeto.shared.HomeButtonSort
import me.timeto.shared.UiException
import me.timeto.shared.UnixTime
import me.timeto.shared.db.KvDb
import me.timeto.shared.getString
import me.timeto.shared.launchEx
import me.timeto.shared.limitMax
import me.timeto.shared.limitMin
import me.timeto.shared.reportApi
import me.timeto.shared.time
import me.timeto.shared.toHms
import me.timeto.shared.vm.Vm
import me.timeto.shared.vm.home.buttons.HomeButtonSorted
import me.timeto.shared.vm.home.buttons.homeButtonsSorted
import me.timeto.shared.vm.summary.SummaryUi
import kotlin.Float
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.minutes
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class AirStreamVm(
    private val streamId: Int,
    private val width: Float,
    private val rowHeight: Float,
    private val spacing: Float,
) : Vm<AirStreamVm.State>() {

    data class State(
        val errorText: String?,
        val streamUi: StreamUi?,
        private val rowHeight: Float,
    ) {

        val height: Float =
            (streamUi?.airButtonsUi?.maxOfOrNull { it.sort.rowIdx }?.plus(1) ?: 0) * rowHeight
    }

    override val state = MutableStateFlow(
        State(
            errorText = null,
            streamUi = null,
            rowHeight = rowHeight,
        )
    )

    init {
        val scopeVm = scopeVm()
        scopeVm.launchEx {
            try {
                while (true) {
                    syncStream(streamId)
                    delay(1.minutes)
                }
            } catch (_: CancellationException) {
            }
        }
    }

    private fun updateError(text: String?) {
        state.update { it.copy(errorText = text) }
    }

    private suspend fun syncStream(streamId: Int) {
        updateError(null)
        try {
            HttpClient().use { client ->
                val token: String =
                    KvDb.selectTokenOrNullSafe() ?: ""
                val httpResponse: HttpResponse =
                    client.get("https://api.timeto.me/air/get_stream?id=$streamId&__token=$token")
                val rawJson: String =
                    httpResponse.bodyAsText()
                val j: JsonObject =
                    Json.parseToJsonElement(rawJson).jsonObject
                if (j.getString("status") == "error")
                    throw UiException(uiMessage = j.getString("message"))
                val jData: JsonObject =
                    j.jsonObject["data"]!!.jsonObject
                val airStreamData: AirStreamData =
                    AirStreamData.parse(jData["data"]!!.jsonObject)
                val activitiesData: List<SummaryUi.ActivityData> =
                    airStreamData.airActivitiesData.map { airActivityData ->
                        SummaryUi.ActivityData(
                            id = airActivityData.id,
                            name = airActivityData.name,
                            parentId = airActivityData.parentId,
                            colorRgba = airActivityData.colorRgba,
                        )
                    }

                val utcOffset: Int =
                    airStreamData.utcOffset
                val airIntervalsData: List<AirIntervalData> =
                    airStreamData.airIntervalsData
                val daysBarsUi: List<DayBarsUi> = DayBarsUi.buildList(
                    dayStart = airIntervalsData.minOf { it.time }.let { time ->
                        UnixTime(time = time, utcOffset = utcOffset).localDay
                    },
                    dayFinish = airIntervalsData.maxOf { it.time }.let { time ->
                        UnixTime(time = time, utcOffset = utcOffset).localDay
                    },
                    utcOffset = utcOffset,
                    barIntervalsDataAsc = airIntervalsData.map { airIntervalData ->
                        DayBarsUi.BarIntervalData(
                            time = airIntervalData.time,
                            activityId = airIntervalData.airActivityData.id,
                            colorRgba = airIntervalData.airActivityData.colorRgba,
                        )
                    },
                )

                state.update {
                    it.copy(
                        streamUi = StreamUi(
                            airButtonsUi = buildButtonsUi(
                                width = width,
                                rowHeight = rowHeight,
                                spacing = spacing,
                                activitiesData = airStreamData.airActivitiesData,
                            ),
                            historyDaysUi = buildHistoryDaysUi(
                                airStreamData = airStreamData,
                            ),
                            summaryUi = SummaryUi.build(
                                activitiesData = activitiesData,
                                daysBarsUi = daysBarsUi,
                            ),
                        )
                    )
                }
            }
        } catch (e: Throwable) {
            if (e is CancellationException)
                return
            updateError((e as? UiException)?.uiMessage ?: "Loading Error")
            reportApi("AirStreamVm.syncStream($streamId): ${e.message}")
        }
    }

    private fun buildButtonsUi(
        width: Float,
        rowHeight: Float,
        spacing: Float,
        activitiesData: List<AirActivityData>,
    ): List<AirButtonUi> {

        val buttonsNoSorted: List<HomeButtonSorted<AirActivityData>> = activitiesData.mapNotNull { activityData ->
            val sort: HomeButtonSort =
                activityData.homeButtonSort
            if (sort.rowIdx >= HomeButtonSort.visibleRows)
                return@mapNotNull null
            HomeButtonSorted(
                payload = activityData,
                sort = sort,
                fullWidth = width,
                rowHeight = rowHeight,
                spacing = spacing,
            )
        }

        return buttonsNoSorted.homeButtonsSorted().map { buttonSorted ->
            AirButtonUi.build(
                data = buttonSorted.payload,
                sort = buttonSorted.sort,
                fullWidth = buttonSorted.fullWidth,
                rowHeight = buttonSorted.rowHeight,
                spacing = buttonSorted.spacing,
            )
        }
    }

    ///

    data class StreamUi(
        val airButtonsUi: List<AirButtonUi>,
        val historyDaysUi: List<HistoryDayUi>,
        val summaryUi: SummaryUi,
    )

    data class HistoryDayUi(
        val unixDay: Int,
        val utcOffset: Int,
        val airIntervalsData: List<AirIntervalData>,
        val nextIntervalTimeStart: Int,
    ) {

        private val dayUnixTime: UnixTime = UnixTime.byLocalDay(
            localDay = unixDay,
            utcOffset = utcOffset,
        )
        private val dayTimeStart: Int =
            dayUnixTime.time
        private val dayTimeFinish: Int =
            dayTimeStart + 86_400 - 1

        val dayText: String = UnixTime.byLocalDay(localDay = unixDay, utcOffset = utcOffset).getStringByComponents(
            UnixTime.StringComponent.dayOfMonth,
            UnixTime.StringComponent.space,
            UnixTime.StringComponent.month,
            UnixTime.StringComponent.comma,
            UnixTime.StringComponent.space,
            UnixTime.StringComponent.dayOfWeek3,
        )

        val intervalsUi: List<HistoryIntervalUi> = airIntervalsData.mapIndexed { idx, airIntervalData ->
            val unixTime = UnixTime(
                time = airIntervalData.time,
                utcOffset = utcOffset,
            )

            val finishTime: Int =
                airIntervalsData.getOrNull(idx + 1)?.time ?: nextIntervalTimeStart
            val seconds: Int =
                finishTime - airIntervalData.time
            val barTimeFinish: Int =
                dayTimeFinish.limitMax(finishTime)

            HistoryIntervalUi(
                airIntervalData = airIntervalData,
                isStartsPrevDay = unixTime.localDay < unixDay,
                secondsForBar = barTimeFinish - dayTimeStart.limitMin(airIntervalData.time),
                timeString = unixTime.getStringByComponents(UnixTime.StringComponent.hhmm24),
                periodString = makePeriodString(seconds),
            )
        }
    }

    data class HistoryIntervalUi(
        val airIntervalData: AirIntervalData,
        val isStartsPrevDay: Boolean,
        val secondsForBar: Int,
        val timeString: String,
        val periodString: String,
    ) {

        @OptIn(ExperimentalUuidApi::class)
        val idx: String =
            Uuid.random().toString()
    }
}

private fun buildHistoryDaysUi(
    airStreamData: AirStreamData,
): List<AirStreamVm.HistoryDayUi> {

    val utcOffset: Int =
        airStreamData.utcOffset
    val daysUi: MutableList<AirStreamVm.HistoryDayUi> =
        mutableListOf()

    val airIntervalsDataAsc: List<AirIntervalData> =
        airStreamData.airIntervalsData.sortedBy { it.time }
    val firstDay: Int = UnixTime(
        time = airIntervalsDataAsc.first().time,
        utcOffset = utcOffset
    ).localDay
    val lastDay: Int = UnixTime(
        time = airIntervalsDataAsc.last().time,
        utcOffset = utcOffset,
    ).localDay

    var currDay: Int = UnixTime(
        time = airIntervalsDataAsc.first().time,
        utcOffset = utcOffset,
    ).localDay
    var currAirIntervalsData =
        mutableListOf<AirIntervalData>()

    airIntervalsDataAsc.forEach { airIntervalData ->
        val intervalTime = UnixTime(
            time = airIntervalData.time,
            utcOffset = utcOffset,
        )
        if (currDay == intervalTime.localDay) {
            currAirIntervalsData.add(airIntervalData)
        } else {
            daysUi.add(
                AirStreamVm.HistoryDayUi(
                    unixDay = currDay,
                    utcOffset = utcOffset,
                    airIntervalsData = currAirIntervalsData,
                    nextIntervalTimeStart = airIntervalData.time,
                )
            )
            currDay = intervalTime.localDay
            // If the interval starts at 00:00 the tail from the previous day is not needed
            currAirIntervalsData = if (intervalTime.localDayStartTime() == intervalTime.time) {
                mutableListOf(airIntervalData)
            } else {
                mutableListOf(currAirIntervalsData.last(), airIntervalData)
            }
        }
    }

    if (currAirIntervalsData.isNotEmpty()) {
        daysUi.add(
            AirStreamVm.HistoryDayUi(
                unixDay = currDay,
                utcOffset = utcOffset,
                airIntervalsData = currAirIntervalsData,
                nextIntervalTimeStart = time(),
            )
        )
    }

    return (firstDay..lastDay).mapNotNull { day ->
        val dayTimeStart: Int = UnixTime.byLocalDay(
            localDay = day,
            utcOffset = utcOffset,
        ).localDayStartTime()
        val dayTimeFinish: Int =
            dayTimeStart + 86_400 - 1
        val dayUi: AirStreamVm.HistoryDayUi? =
            daysUi.firstOrNull { it.unixDay == day }
        if (dayUi != null)
            return@mapNotNull dayUi
        val intervalDataBefore: AirIntervalData =
            airIntervalsDataAsc.lastOrNull { it.time < dayTimeStart } ?: return@mapNotNull null
        val intervalDbAfter: AirIntervalData? =
            airIntervalsDataAsc.firstOrNull { it.time > dayTimeFinish }
        AirStreamVm.HistoryDayUi(
            unixDay = day,
            utcOffset = utcOffset,
            airIntervalsData = listOf(intervalDataBefore),
            nextIntervalTimeStart = (intervalDbAfter?.time ?: time()),
        )
    }
}

private fun makePeriodString(
    seconds: Int,
): String {
    if (seconds < 60)
        return "$seconds sec"
    if (seconds < 3_600)
        return "${seconds / 60} min"
    val (h, m, _) = seconds.toHms()
    if (m == 0)
        return "${h}h"
    return "${h}h ${m.toString().padStart(2, '0')}m"
}
