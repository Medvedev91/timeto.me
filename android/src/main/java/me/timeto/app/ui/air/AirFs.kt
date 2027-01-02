package me.timeto.app.ui.air

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import me.timeto.app.toColor
import me.timeto.app.ui.H_PADDING
import me.timeto.app.ui.Screen
import me.timeto.app.ui.c
import me.timeto.app.ui.form.button.FormButton
import me.timeto.app.ui.form.padding.FormPaddingTop
import me.timeto.app.ui.header.Header
import me.timeto.app.ui.header.HeaderActionButton
import me.timeto.app.ui.navigation.LocalNavigationFs
import me.timeto.app.ui.rememberVm
import me.timeto.app.ui.squircleShape
import me.timeto.shared.vm.air.AirVm

@Composable
fun AirFs() {

    val navigationFs = LocalNavigationFs.current

    val [vm, state] = rememberVm {
        AirVm()
    }

    Screen {

        val scrollState = rememberLazyListState()

        Header(
            title = state.title,
            scrollState = scrollState,
            actionButton = HeaderActionButton(
                text = state.actionButtonText,
                isEnabled = !state.isLoading,
                color = state.actionButtonColorEnum.toColor(),
                onClick = {
                    if (state.onAir) {
                        vm.goOffTheAir()
                    } else {
                        navigationFs.dialog {
                            AirNameDialog(
                                title = state.nameDialogTitle,
                                initName = state.nameDialogInitName,
                                placeholder = state.nameDialogPlaceholder,
                                emptyNameErrorText = state.nameDialogEmptyNameErrorText,
                                buttonText = state.actionButtonText,
                                onSave = { name ->
                                    vm.goOnTheAir(name = name)
                                },
                            )
                        }
                    }
                },
            ),
            cancelButton = null,
        )

        val errorText: String? = state.errorText
        if (errorText != null) {
            Text(
                text = errorText,
                modifier = Modifier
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

        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            state = scrollState,
        ) {

            item {
                FormPaddingTop()
            }

            val streamsUi = state.streamsUi
            state.streamsUi.forEach { streamUi ->
                item {
                    FormButton(
                        title = streamUi.name,
                        isFirst = streamsUi.first() == streamUi,
                        isLast = streamsUi.last() == streamUi,
                        note = streamUi.note,
                        noteColor = c.secondaryText,
                        withArrow = true,
                        onClick = {
                            navigationFs.push {
                                AirStreamFs(
                                    streamId = streamUi.id,
                                    streamName = streamUi.name,
                                )
                            }
                        },
                    )
                }
            }
        }
    }
}
