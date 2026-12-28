package me.timeto.app.ui.home.bar

import android.view.MotionEvent
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import me.timeto.app.R
import me.timeto.app.toColor
import me.timeto.app.ui.HStack
import me.timeto.app.ui.Screen
import me.timeto.app.ui.air.AirFs
import me.timeto.app.ui.navigation.LocalNavigationFs
import me.timeto.app.ui.task_form.TaskFormFs
import me.timeto.app.ui.c
import me.timeto.app.ui.calendar.CalendarTabsView
import me.timeto.app.ui.checklists.ChecklistScreen
import me.timeto.app.ui.home.HomeScreen__itemHeight
import me.timeto.app.ui.home.HomeScreen__primaryFontSize
import me.timeto.app.ui.home.tasks.homeTasksInnerHPadding
import me.timeto.app.ui.home.tasks.homeTasksOuterHPadding
import me.timeto.app.ui.notes.NoteFormFs
import me.timeto.app.ui.symbol.SymbolView
import me.timeto.shared.NoteFolderUi
import me.timeto.shared.TaskFolderUi
import me.timeto.shared.performUi
import me.timeto.shared.vm.home.HomeMode
import me.timeto.shared.vm.home.bar.HomeBarUi

private val defaultButtonColor: Color = c.gray2

@Composable
fun HomeBarView(
    homeBarUi: HomeBarUi,
    changeTaskFolder: (TaskFolderUi) -> Unit,
    changeNoteFolder: (NoteFolderUi) -> Unit,
) {
    val navigationFs = LocalNavigationFs.current

    HStack(
        modifier = Modifier
            .height(HomeScreen__itemHeight)
            .fillMaxWidth()
            .padding(start = homeTasksOuterHPadding),
        verticalAlignment = Alignment.CenterVertically,
    ) {

        HStack(
            modifier = Modifier
                .fillMaxHeight()
                .weight(1f)
                .padding(end = 8.dp)
                .motionEventSpy { event ->
                    if (event.action == MotionEvent.ACTION_DOWN) {
                        when (val homeMode = homeBarUi.homeMode) {
                            is HomeMode.TaskFolder -> {
                                navigationFs.push {
                                    TaskFormFs(
                                        strategy = homeMode.addTaskStrategy,
                                    )
                                }
                            }
                            is HomeMode.NoteFolder -> {
                                navigationFs.push {
                                    NoteFormFs(
                                        noteFormLogic = homeMode.addNoteLogic,
                                        onDelete = {},
                                    )
                                }
                            }
                        }
                    }
                }
                .padding(start = homeTasksInnerHPadding),
            verticalAlignment = Alignment.CenterVertically,
        ) {

            Text(
                text = when (homeBarUi.homeMode) {
                    is HomeMode.TaskFolder -> "Task.."
                    is HomeMode.NoteFolder -> "Note.."
                },
                color = c.secondaryText,
                fontSize = HomeScreen__primaryFontSize,
            )
        }

        homeBarUi.taskFoldersUi.forEach { taskFolderUi ->
            val activeFolderId: Int? =
                (homeBarUi.homeMode as? HomeMode.TaskFolder)?.taskFolderDb?.id
            HomeBarTaskFolderButton(
                taskFolderUi = taskFolderUi,
                color = when {
                    taskFolderUi.taskFolderDb.id != activeFolderId -> defaultButtonColor
                    else -> taskFolderUi.colorRgba.toColor()
                },
                modifier = Modifier,
                onClick = {
                    changeTaskFolder(taskFolderUi)
                },
            )
        }

        homeBarUi.noteFoldersUi.forEach { noteFolderUi ->
            val activeFolderId: Int? =
                (homeBarUi.homeMode as? HomeMode.NoteFolder)?.noteFolderDb?.id
            HomeBarNoteFolderButton(
                noteFolderUi = noteFolderUi,
                color = when {
                    noteFolderUi.noteFolderDb.id != activeFolderId -> defaultButtonColor
                    else -> c.blue
                },
                onClick = {
                    changeNoteFolder(noteFolderUi)
                },
            )
        }

        homeBarUi.checklistsDb.forEach { checklistDb ->
            HomeBarIconButton(
                onClick = {
                    navigationFs.push {
                        ChecklistScreen(
                            checklistDb = checklistDb,
                            withNavigationPadding = true,
                        )
                    }
                },
                modifier = Modifier,
            ) {
                SymbolView(
                    symbol = remember(checklistDb.symbol_raw) {
                        checklistDb.symbolOrDefault()
                    },
                    color = defaultButtonColor,
                    letterSize = homeBarLetterSize,
                    iconSize = homeBarIconSize,
                    emojiSize = homeBarLetterSize,
                    modifier = Modifier,
                )
            }
        }

        homeBarUi.shortcutsDb.forEach { shortcutDb ->
            HomeBarIconButton(
                onClick = {
                    shortcutDb.performUi()
                },
                modifier = Modifier,
            ) {
                SymbolView(
                    symbol = remember(shortcutDb.symbol_raw) {
                        shortcutDb.symbolOrDefault()
                    },
                    color = defaultButtonColor,
                    letterSize = homeBarLetterSize,
                    iconSize = homeBarIconSize,
                    emojiSize = homeBarLetterSize,
                    modifier = Modifier,
                )
            }
        }

        val onAirOrNull: Boolean? =
            homeBarUi.onAirOrNull
        if (onAirOrNull != null) {
            HomeBarIconButton(
                onClick = {
                    navigationFs.push {
                        AirFs()
                    }
                },
                modifier = Modifier
                    .padding(bottom = 1.dp),
                content = {
                    Icon(
                        painter = painterResource(
                            if (onAirOrNull) R.drawable.ms_wifi else R.drawable.ms_wifi_off
                        ),
                        contentDescription = "On-Air",
                        tint = defaultButtonColor,
                        modifier = Modifier
                            .size(homeBarIconSize),
                    )
                },
            )
        }

        HomeBarCalendarButton(
            color = defaultButtonColor,
            onClick = {
                navigationFs.push {
                    Screen {
                        CalendarTabsView()
                    }
                }
            },
        )
    }
}
