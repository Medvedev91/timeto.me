package me.timeto.shared.vm.air

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import me.timeto.shared.ColorEnum
import me.timeto.shared.TimerStateUi
import me.timeto.shared.launchEx
import me.timeto.shared.time
import me.timeto.shared.vm.Vm
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.seconds

class AirStreamTimerVm(
    airIntervalData: AirIntervalData,
) : Vm<AirStreamTimerVm.State>() {

    data class State(
        val timerText: String,
        val timerColor: ColorEnum,
        val noteText: String,
        val noteColor: ColorEnum,
    )

    companion object {

        fun buildState(
            airIntervalData: AirIntervalData,
        ): State {
            val timerType: AirIntervalData.TimerType =
                airIntervalData.timerType
            val startTime: Int =
                airIntervalData.time
            val now: Int =
                time()
            val timerText: String = TimerStateUi.secondsToString(
                seconds = when (timerType) {
                    is AirIntervalData.TimerType.Timer ->
                        timerType.calcRemainingSeconds(startTime = startTime, now = now)
                    is AirIntervalData.TimerType.OverdueTimer ->
                        now - startTime + timerType.overdueSeconds
                    is AirIntervalData.TimerType.Stopwatch ->
                        now - startTime + timerType.startSeconds
                },
            )
            val isTimerAndFinished: Boolean = run {
                if (timerType is AirIntervalData.TimerType.OverdueTimer)
                    return@run true
                if (
                    (timerType is AirIntervalData.TimerType.Timer) &&
                    (timerType.calcRemainingSeconds(startTime = startTime, now = now) < 0)
                ) return@run true
                false
            }
            val isPause: Boolean =
                airIntervalData.isPause
            val timerColor: ColorEnum = when {
                timerType is AirIntervalData.TimerType.Stopwatch -> ColorEnum.white
                isTimerAndFinished -> ColorEnum.red
                isPause -> ColorEnum.green
                else -> ColorEnum.white
            }
            val noteColor: ColorEnum =
                if (isPause) ColorEnum.green else timerColor
            return State(
                timerText = timerText,
                timerColor = timerColor,
                noteText = if (isPause) "Break" else airIntervalData.airActivityData.name,
                noteColor = noteColor,
            )
        }
    }

    ///

    override val state = MutableStateFlow(
        buildState(airIntervalData)
    )

    init {
        val scopeVm = scopeVm()
        scopeVm.launchEx {
            try {
                while (true) {
                    delay(1.seconds)
                    state.update {
                        buildState(airIntervalData)
                    }
                }
            } catch (_: CancellationException) {
            }
        }
    }
}
