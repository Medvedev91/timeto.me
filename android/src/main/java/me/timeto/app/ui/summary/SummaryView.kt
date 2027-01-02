package me.timeto.app.ui.summary

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.timeto.app.toColor
import me.timeto.app.ui.Divider
import me.timeto.app.ui.HStack
import me.timeto.app.ui.VStack
import me.timeto.app.ui.ZStack
import me.timeto.app.ui.c
import me.timeto.app.ui.roundedShape
import me.timeto.shared.vm.summary.SummaryUi

private val barsHeaderHeight: Dp =
    35.dp
private val hPadding: Dp =
    8.dp

@Composable
fun SummaryView(
    summaryUi: SummaryUi,
) {

    HStack(
        modifier = Modifier
            .fillMaxSize()
            .background(c.black),
    ) {

        //
        // Left Part

        ZStack(
            modifier = Modifier
                .weight(1f)
                .padding(end = 12.dp, bottom = 56.dp),
        ) {

            //
            // Bars Time Sheet

            VStack(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = barsHeaderHeight),
            ) {
                summaryUi.barsTimeRows.forEach { barString ->
                    VStack(
                        modifier = Modifier
                            .padding(start = hPadding, end = 4.dp)
                            .weight(1f),
                        verticalArrangement = Arrangement.Bottom,
                    ) {
                        Text(
                            text = barString,
                            color = c.secondaryText,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Light,
                        )
                        Divider()
                    }
                }
            }

            //
            // Bars

            HStack {

                val scrollState = rememberLazyListState()

                LazyRow(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 28.dp),
                    state = scrollState,
                    reverseLayout = true,
                ) {

                    summaryUi.daysBarsUi.forEach { dayBarsUi ->

                        item {

                            VStack(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .width(16.dp),
                            ) {

                                ZStack(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(barsHeaderHeight),
                                ) {

                                    Text(
                                        text = dayBarsUi.dayString,
                                        modifier = Modifier
                                            .align(Alignment.BottomCenter),
                                        color = c.secondaryText,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Light,
                                        overflow = TextOverflow.Clip,
                                        maxLines = 1,
                                    )
                                }

                                VStack(
                                    modifier = Modifier
                                        .padding(start = 4.dp, end = 4.dp)
                                        .clip(roundedShape),
                                ) {
                                    dayBarsUi.barsUi.filter { it.ratio > 0 }.forEach { barUi ->
                                        ZStack(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .weight(barUi.ratio)
                                                .background(barUi.colorRgba?.toColor() ?: c.gray5),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        //
        // Right Part

        val activitiesScrollState = rememberScrollState()

        VStack(
            modifier = Modifier
                .weight(1f)
                .padding(end = hPadding)
                .verticalScroll(state = activitiesScrollState),
        ) {

            summaryUi.activitiesUi.forEach { activityUi ->
                ActivityView(activityUi)
            }

            ZStack(
                modifier = Modifier
                    .height(56.dp),
            )
        }
    }
}

@Composable
private fun ActivityView(
    activityUi: SummaryUi.ActivityUi,
) {
    val activityColor: Color =
        activityUi.activityData.colorRgba.toColor()

    VStack(
        modifier = Modifier
            .padding(top = 16.dp),
    ) {

        HStack {

            ActivitySecondaryText(activityUi.perDayString, Modifier.weight(1f))

            ActivitySecondaryText(activityUi.totalTimeString)
        }

        HStack(
            modifier = Modifier
                .padding(top = 4.dp),
            verticalAlignment = Alignment.Bottom,
        ) {

            Text(
                text = activityUi.activityData.name,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 4.dp),
                color = c.text,
                fontSize = 14.sp,
                lineHeight = 14.sp,
                fontWeight = FontWeight.Medium,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
            )

            ActivitySecondaryText(activityUi.percentageString)
        }

        HStack(
            modifier = Modifier
                .padding(top = 6.dp)
        ) {

            ZStack(
                modifier = Modifier
                    .weight(1f)
                    .clip(roundedShape)
                    .background(c.gray5),
            ) {

                ZStack(
                    modifier = Modifier
                        .fillMaxWidth(activityUi.ratio)
                        .height(8.dp)
                        .background(activityColor)
                        .clip(roundedShape),
                )
            }

            ZStack(
                modifier = Modifier
                    .padding(start = 4.dp)
                    .size(8.dp)
                    .clip(roundedShape)
                    .background(activityColor)
            )
        }
    }

    if (activityUi.children.isNotEmpty()) {
        HStack(
            modifier = Modifier
                .height(IntrinsicSize.Min), // To use fillMaxHeight() inside
        ) {

            VStack(
                modifier = Modifier
                    .width(2.dp)
                    .fillMaxHeight()
                    .padding(top = 18.dp)
                    .clip(roundedShape)
                    .background(activityColor),
            ) {}

            VStack(
                modifier = Modifier
                    .padding(start = 12.dp),
            ) {
                activityUi.children.forEach { childrenActivityUi ->
                    ActivityView(childrenActivityUi)
                }
            }
        }
    }
}

@Composable
private fun ActivitySecondaryText(
    text: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        modifier = modifier,
        color = c.secondaryText,
        fontSize = 12.sp,
        lineHeight = 14.sp,
        fontWeight = FontWeight.Light,
        maxLines = 1,
    )
}
