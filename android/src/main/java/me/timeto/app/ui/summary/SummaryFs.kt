package me.timeto.app.ui.summary

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import me.timeto.app.*
import me.timeto.app.ui.Screen
import me.timeto.app.ui.ZStack
import me.timeto.shared.vm.summary.SummaryUi
import me.timeto.shared.vm.summary.SummaryVm

@Composable
fun SummaryFs(
    state: SummaryVm.State,
) {

    val mainActivity: MainActivity =
        LocalActivity.current as MainActivity
    val statusBarHeight: Dp =
        mainActivity.statusBarHeightFlow.collectAsState().value

    Screen {

        ZStack(
            modifier = Modifier
                .padding(top = statusBarHeight)
                .fillMaxWidth()
                .weight(1f),
        ) {

            val summaryUi: SummaryUi? =
                state.summaryUi
            if (summaryUi != null) {
                SummaryView(summaryUi = summaryUi)
            }
        }
    }
}
