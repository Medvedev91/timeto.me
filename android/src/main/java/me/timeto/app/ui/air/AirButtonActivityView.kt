package me.timeto.app.ui.air

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import me.timeto.app.R
import me.timeto.app.toColor
import me.timeto.app.ui.HStack
import me.timeto.app.ui.ZStack
import me.timeto.app.ui.c
import me.timeto.app.ui.home.HomeScreen__barTextLineHeight
import me.timeto.app.ui.home.HomeScreen__itemCircleFontSize
import me.timeto.app.ui.home.HomeScreen__itemCircleFontWeight
import me.timeto.app.ui.home.HomeScreen__itemCircleHPadding
import me.timeto.app.ui.home.HomeScreen__itemCircleHeight
import me.timeto.app.ui.home.HomeScreen__itemHeight
import me.timeto.app.ui.roundedShape
import me.timeto.app.ui.symbol.SymbolView
import me.timeto.shared.Symbol
import me.timeto.shared.vm.air.AirActivityData
import me.timeto.shared.vm.air.AirButtonUi

@Composable
fun AirButtonActivityView(
    airButtonUi: AirButtonUi,
) {

    HStack(
        modifier = Modifier
            .height(HomeScreen__itemHeight),
        verticalAlignment = Alignment.CenterVertically,
    ) {

        ZStack(
            modifier = Modifier
                .height(HomeScreen__itemCircleHeight)
                .fillMaxWidth()
                .clip(roundedShape)
                .background(c.homeFg),
        ) {

            ZStack(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(airButtonUi.data.goalType.progressRatio)
                    .background(airButtonUi.data.colorRgba.toColor())
                    .clip(roundedShape)
                    .align(Alignment.CenterStart),
            )

            if (airButtonUi.sort.size == 1) {
                ZStack(
                    modifier = Modifier
                        .fillMaxSize(),
                ) {

                    val symbol: Symbol =
                        airButtonUi.data.symbol

                    SymbolView(
                        symbol = symbol,
                        color = c.white,
                        letterSize = HomeScreen__itemCircleFontSize,
                        iconSize = 15.dp,
                        emojiSize = HomeScreen__itemCircleFontSize,
                        modifier = Modifier
                            .padding(
                                start = when (symbol) {
                                    is Symbol.Letter -> 7.dp
                                    is Symbol.Icon -> 6.dp
                                    is Symbol.Emoji -> HomeScreen__itemCircleHPadding
                                },
                            )
                            .offset(
                                y = when (symbol) {
                                    is Symbol.Letter,
                                    is Symbol.Emoji -> (-1).dp
                                    is Symbol.Icon -> 0.dp
                                },
                            )
                            .align(Alignment.CenterStart),
                    )

                    ZStack(
                        modifier = Modifier
                            .align(Alignment.CenterEnd),
                    ) {
                        RightBarView(airActivityData = airButtonUi.data)
                    }
                }
            } else {
                HStack(
                    modifier = Modifier
                        .align(Alignment.CenterStart),
                    verticalAlignment = Alignment.CenterVertically,
                ) {

                    Text(
                        text = airButtonUi.data.leftText,
                        modifier = Modifier
                            .padding(start = HomeScreen__itemCircleHPadding)
                            .weight(1f),
                        color = c.white,
                        fontSize = HomeScreen__itemCircleFontSize,
                        fontWeight = HomeScreen__itemCircleFontWeight,
                        maxLines = 1,
                        overflow = TextOverflow.Clip,
                        lineHeight = HomeScreen__barTextLineHeight,
                    )

                    RightBarView(airActivityData = airButtonUi.data)
                }
            }
        }
    }
}

@Composable
private fun RightBarView(
    airActivityData: AirActivityData,
) {
    val goalType: AirActivityData.GoalType =
        airActivityData.goalType
    if (goalType.isCompleted) {
        ZStack(
            modifier = Modifier
                .size(HomeScreen__itemCircleHeight)
                .padding(3.dp)
                .clip(roundedShape)
                .background(c.white),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painterResource(id = R.drawable.sf_checkmark_medium_semibold),
                contentDescription = "Checklist completed",
                tint = airActivityData.colorRgba.toColor(),
                modifier = Modifier
                    .size(8.dp),
            )
        }
    } else {
        Text(
            text = goalType.rightText,
            modifier = Modifier
                .padding(end = HomeScreen__itemCircleHPadding),
            color = c.white,
            fontSize = HomeScreen__itemCircleFontSize,
            fontWeight = HomeScreen__itemCircleFontWeight,
            lineHeight = HomeScreen__barTextLineHeight,
        )
    }
}
