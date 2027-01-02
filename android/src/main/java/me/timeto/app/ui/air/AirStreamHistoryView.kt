package me.timeto.app.ui.air

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.timeto.app.limitMin
import me.timeto.app.toColor
import me.timeto.app.ui.HStack
import me.timeto.app.ui.H_PADDING
import me.timeto.app.ui.H_PADDING_HALF
import me.timeto.app.ui.ZStack
import me.timeto.app.ui.c
import me.timeto.app.ui.roundedShape
import me.timeto.app.ui.squircleShape
import me.timeto.shared.vm.air.AirStreamVm

private const val barPxSecondsRatio: Int =
    80

@Composable
fun AirStreamHistoryView(
    streamUi: AirStreamVm.StreamUi,
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        reverseLayout = true,
        contentPadding = PaddingValues(
            top = 8.dp,
            bottom = 45.dp,
        ),
    ) {

        streamUi.historyDaysUi.reversed().forEach { historyDayUi ->

            historyDayUi.intervalsUi.reversed().forEach { intervalUi ->

                item(key = "interval_${intervalUi.idx}") {

                    val timeHeight: Dp =
                        (intervalUi.secondsForBar / barPxSecondsRatio).dp

                    HStack(
                        modifier = Modifier
                            .padding(horizontal = H_PADDING_HALF)
                            .clip(squircleShape),
                    ) {

                        Text(
                            text = intervalUi.timeString,
                            modifier = Modifier
                                .padding(vertical = 2.dp)
                                .padding(start = H_PADDING_HALF, end = H_PADDING),
                            color = if (intervalUi.isStartsPrevDay) c.transparent else c.text,
                            fontWeight = FontWeight.Medium,
                        )

                        ZStack(
                            modifier = Modifier
                                .padding(vertical = 4.dp)
                                .width(10.dp)
                                .height(10.dp.limitMin(timeHeight))
                                .align(Alignment.CenterVertically)
                                .clip(roundedShape)
                                .background(intervalUi.airIntervalData.airActivityData.colorRgba.toColor())
                        )

                        val isPause: Boolean =
                            intervalUi.airIntervalData.isPause
                        Text(
                            text = if (isPause) "Break" else intervalUi.airIntervalData.airActivityData.name,
                            modifier = Modifier
                                .padding(start = H_PADDING)
                                .weight(1f)
                                .padding(vertical = 2.dp),
                            color = if (isPause) c.green else c.white,
                            fontWeight = FontWeight.Medium,
                        )

                        Text(
                            text = intervalUi.periodString,
                            modifier = Modifier
                                .padding(start = H_PADDING, end = H_PADDING_HALF)
                                .padding(vertical = 2.dp),
                            color = c.secondaryText,
                            fontWeight = FontWeight.Light,
                        )
                    }
                }
            }

            //
            // Header

            item(key = "day_${historyDayUi.unixDay}") {

                HStack(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = historyDayUi.dayText,
                        modifier = Modifier
                            .clip(roundedShape)
                            .background(c.blue)
                            .padding(horizontal = 9.dp)
                            .padding(top = 2.dp, bottom = 1.dp),
                        color = c.white,
                        fontSize = 14.sp,
                    )
                }
            }
        }
    }
}
