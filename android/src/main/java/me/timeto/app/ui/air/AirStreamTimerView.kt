package me.timeto.app.ui.air

import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.timeto.app.toColor
import me.timeto.app.ui.H_PADDING
import me.timeto.app.ui.rememberVm
import me.timeto.app.ui.timerFont
import me.timeto.shared.vm.air.AirIntervalData
import me.timeto.shared.vm.air.AirStreamTimerVm

@Composable
fun AirStreamTimerView(
    lastAirIntervalData: AirIntervalData,
) {

    val [_, state] = rememberVm(lastAirIntervalData) {
        AirStreamTimerVm(
            airIntervalData = lastAirIntervalData,
        )
    }

    Text(
        text = state.noteText,
        modifier = Modifier
            .padding(bottom = 4.dp)
            .padding(horizontal = H_PADDING),
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = remember(state.noteColor) { state.noteColor.toColor() },
        textAlign = TextAlign.Center,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )

    val timerText: String =
        state.timerText
    val timerFontSize: TextUnit = run {
        val len: Int = timerText.count()
        when {
            len <= 5 -> 40.sp
            len <= 7 -> 35.sp
            else -> 28.sp
        }
    }

    Text(
        text = timerText,
        modifier = Modifier
            .padding(vertical = 4.dp),
        fontSize = timerFontSize,
        fontFamily = timerFont,
        color = remember(state.timerColor) { state.timerColor.toColor() },
    )
}
