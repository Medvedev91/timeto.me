package me.timeto.app.ui.checklists.form

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import me.timeto.app.ui.c
import me.timeto.app.ui.rememberVm
import me.timeto.app.ui.Screen
import me.timeto.app.ui.form.button.FormButton
import me.timeto.app.ui.form.FormInput
import me.timeto.app.ui.form.FormSwitch
import me.timeto.app.ui.form.button.FormButtonSymbol
import me.timeto.app.ui.form.padding.FormPaddingTop
import me.timeto.app.ui.form.padding.FormPaddingSectionSection
import me.timeto.app.ui.header.Header
import me.timeto.app.ui.header.HeaderActionButton
import me.timeto.app.ui.header.HeaderCancelButton
import me.timeto.app.ui.navigation.LocalNavigationFs
import me.timeto.app.ui.navigation.LocalNavigationLayer
import me.timeto.app.ui.symbol.SymbolPickerFs
import me.timeto.shared.db.ChecklistDb
import me.timeto.shared.vm.checklists.form.ChecklistFormVm

@Composable
fun ChecklistFormFs(
    checklistDb: ChecklistDb?,
    onSave: (ChecklistDb) -> Unit,
    onDelete: () -> Unit,
) {

    val navigationFs = LocalNavigationFs.current
    val navigationLayer = LocalNavigationLayer.current

    val [vm, state] = rememberVm {
        ChecklistFormVm(
            checklistDb = checklistDb,
        )
    }

    Screen {

        val scrollState = rememberLazyListState()

        Header(
            title = state.title,
            scrollState = scrollState,
            actionButton = HeaderActionButton(
                text = state.doneText,
                isEnabled = state.isSaveEnabled,
                onClick = {
                    vm.save(
                        dialogsManager = navigationFs,
                        onSuccess = { newChecklistDb ->
                            onSave(newChecklistDb)
                            navigationLayer.close()
                        },
                    )
                },
            ),
            cancelButton = HeaderCancelButton(
                text = "Cancel",
                onClick = {
                    navigationLayer.close()
                },
            ),
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            state = scrollState,
            contentPadding = PaddingValues(bottom = 25.dp),
        ) {

            item {
                FormPaddingTop()
            }

            item {
                FormInput(
                    initText = state.name,
                    placeholder = state.namePlaceholder,
                    onChange = { newName ->
                        vm.setName(newName)
                    },
                    isFirst = true,
                    isLast = true,
                    isAutoFocus = true,
                    imeAction = ImeAction.Done,
                )
            }

            item {

                FormPaddingSectionSection()

                FormButtonSymbol(
                    title = state.iconTitle,
                    symbol = state.symbol,
                    color = c.secondaryText,
                    withArrow = true,
                    isFirst = true,
                    isLast = false,
                    onClick = {
                        navigationFs.push {
                            SymbolPickerFs(
                                onPick = { symbol ->
                                    vm.setSymbol(symbol)
                                },
                            )
                        }
                    },
                )

                FormSwitch(
                    title = state.onHomeTitle,
                    isEnabled = state.onHome,
                    isFirst = false,
                    isLast = false,
                    modifier = Modifier,
                    onChange = { newValue ->
                        vm.setOnHome(newValue)
                    },
                )

                FormSwitch(
                    title = "Reset at Start of Day",
                    isEnabled = state.isResetOnDayStarts,
                    isFirst = false,
                    isLast = true,
                    modifier = Modifier,
                    onChange = { newValue ->
                        vm.setIsResetOnDayStarts(newValue)
                    },
                )
            }

            if (checklistDb != null) {
                item {
                    FormPaddingSectionSection()
                    FormButton(
                        title = state.deleteText,
                        titleColor = c.red,
                        isFirst = true,
                        isLast = true,
                        onClick = {
                            vm.delete(
                                checklistDb = checklistDb,
                                dialogsManager = navigationFs,
                                onDelete = {
                                    onDelete()
                                    navigationLayer.close()
                                },
                            )
                        },
                    )
                }
            }
        }
    }
}
