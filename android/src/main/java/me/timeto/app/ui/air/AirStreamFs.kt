package me.timeto.app.ui.air

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.platform.WindowInfo
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import me.timeto.app.MainActivity
import me.timeto.app.ui.HStack
import me.timeto.app.ui.H_PADDING
import me.timeto.app.ui.Screen
import me.timeto.app.ui.VStack
import me.timeto.app.ui.ZStack
import me.timeto.app.ui.c
import me.timeto.app.ui.header.Header__titleFontSize
import me.timeto.app.ui.header.Header__titleFontWeight
import me.timeto.app.ui.home.buttons.homeButtonsButtonsHPadding
import me.timeto.app.ui.home.buttons.homeButtonsRowHeight
import me.timeto.app.ui.home.buttons.homeButtonsSpacing
import me.timeto.app.ui.pxToDp
import me.timeto.app.ui.rememberVm
import me.timeto.app.ui.squircleShape
import me.timeto.app.ui.summary.SummaryView
import me.timeto.shared.vm.air.AirButtonUi
import me.timeto.shared.vm.air.AirStreamVm

@Composable
fun AirStreamFs(
    streamId: Int,
    streamName: String,
) {

    val windowInfo: WindowInfo =
        LocalWindowInfo.current
    val screenWidthPx: Int =
        windowInfo.containerSize.width

    val mainActivity: MainActivity =
        LocalActivity.current as MainActivity
    val statusBarHeight: Dp =
        mainActivity.statusBarHeightFlow.collectAsState().value

    val [_, state] = rememberVm(screenWidthPx) {
        AirStreamVm(
            streamId = streamId,
            width = (pxToDp(screenWidthPx).dp.value - (homeButtonsButtonsHPadding.value * 2)),
            rowHeight = homeButtonsRowHeight.value,
            spacing = homeButtonsSpacing.value,
        )
    }

    Screen {

        val errorText: String? =
            state.errorText
        if (errorText != null) {
            Text(
                text = errorText,
                modifier = Modifier
                    .padding(top = statusBarHeight)
                    .fillMaxWidth()
                    .padding(horizontal = H_PADDING)
                    .padding(top = 12.dp)
                    .clip(squircleShape)
                    .background(c.red)
                    .padding(vertical = 6.dp),
                color = c.white,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold,
            )
        }

        Text(
            text = streamName,
            modifier = Modifier
                .padding(
                    start = H_PADDING,
                    top = statusBarHeight - 4.dp,
                    bottom = 16.dp,
                )
                .fillMaxWidth(),
            fontSize = Header__titleFontSize,
            fontWeight = Header__titleFontWeight,
            color = c.text,
            textAlign = TextAlign.Start,
        )

        val streamUi: AirStreamVm.StreamUi? =
            state.streamUi
        if (streamUi != null) {

            val airButtonsUi: List<AirButtonUi> =
                streamUi.airButtonsUi

            VStack(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {

                ZStack(
                    modifier = Modifier
                        .weight(1f),
                ) {

                    val isHistoryOrSummary =
                        remember { mutableStateOf(true) }

                    AirStreamHistoryView(
                        streamUi = streamUi,
                    )

                    if (!isHistoryOrSummary.value) {
                        SummaryView(
                            summaryUi = streamUi.summaryUi,
                        )
                    }

                    BottomMenu(
                        isHistoryOrSummary = isHistoryOrSummary,
                    )
                }

                ZStack(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = homeButtonsButtonsHPadding)
                        .navigationBarsPadding()
                        .height(state.height.dp),
                ) {
                    airButtonsUi.forEach { airButtonUi ->
                        key(airButtonUi.data.id) {
                            ZStack(
                                modifier = Modifier
                                    .size(width = airButtonUi.width.dp, height = homeButtonsRowHeight)
                                    .offset(x = airButtonUi.offsetX.dp, y = airButtonUi.offsetY.dp),
                            ) {
                                AirButtonActivityView(
                                    airButtonUi = airButtonUi,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private val bgBottomMenu: Color =
    c.black.copy(alpha = .8f)

@Composable
private fun BoxScope.BottomMenu(
    isHistoryOrSummary: MutableState<Boolean>,
) {
    HStack(
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .padding(bottom = 2.dp)
            .height(42.dp)
            .clip(squircleShape)
            .background(bgBottomMenu),
        verticalAlignment = Alignment.CenterVertically,
    ) {

        MenuButton(
            text = "History",
            isSelected = isHistoryOrSummary.value,
            onTap = {
                isHistoryOrSummary.value = true
            },
        )

        MenuButton(
            text = "Summary",
            isSelected = !isHistoryOrSummary.value,
            onTap = {
                isHistoryOrSummary.value = false
            },
        )
    }
}

@Composable
private fun MenuButton(
    text: String,
    isSelected: Boolean,
    onTap: () -> Unit,
) {
    Text(
        text = text,
        modifier = Modifier
            .clip(squircleShape)
            .clickable {
                onTap()
            }
            .padding(horizontal = 8.dp, vertical = 4.dp),
        color = if (isSelected) c.text else c.secondaryText,
        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
    )
}
