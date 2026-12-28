package me.timeto.app.ui.home

import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.flow.filterNotNull
import me.timeto.app.ui.VStack
import me.timeto.app.ui.c
import me.timeto.app.ui.pxToDp
import me.timeto.app.ui.rememberVm
import me.timeto.app.ui.roundedShape
import me.timeto.app.ui.checklists.ChecklistView
import me.timeto.app.ui.Padding
import me.timeto.app.ui.Screen
import me.timeto.app.ui.SpacerW1
import me.timeto.app.ui.air.AirFs
import me.timeto.app.ui.calendar.CalendarTabsView
import me.timeto.app.ui.checklists.ChecklistScreen
import me.timeto.app.ui.doc.DocFs
import me.timeto.app.ui.donations.DonationsFs
import me.timeto.app.ui.home.bar.HomeBarView
import me.timeto.app.ui.home.buttons.HomeButtonsView
import me.timeto.app.ui.home.tasks.HomeTasksView
import me.timeto.app.ui.navigation.LocalNavigationFs
import me.timeto.app.ui.privacy.PrivacyFs
import me.timeto.app.ui.task_form.TaskFormFs
import me.timeto.app.ui.whats_new.WhatsNewFs
import me.timeto.app.widget.MyWidgetOpenApp
import me.timeto.shared.db.ChecklistDb
import me.timeto.shared.db.ShortcutDb
import me.timeto.shared.performUi
import me.timeto.shared.vm.home.HomeMode
import me.timeto.shared.vm.home.HomeVm

val HomeScreen__primaryFontSize = 16.sp

val HomeScreen__hPadding = 8.dp
val HomeScreen__itemHeight = 36.dp
val HomeScreen__itemCircleHPadding = 6.dp
val HomeScreen__itemCircleHeight = 24.dp
val HomeScreen__itemCircleFontSize = 13.sp
val HomeScreen__itemCircleFontWeight = FontWeight.SemiBold
val HomeScreen__itemCircleMarginTrailing = 8.dp
val HomeScreen__barTextLineHeight = 18.sp

@Composable
fun HomeScreen() {

    val navigationFs = LocalNavigationFs.current

    val [vm, state] = rememberVm {
        HomeVm()
    }

    val isTodayTaskFolder: Boolean =
        (state.homeMode as? HomeMode.TaskFolder)?.taskFolderDb?.isToday == true

    BackHandler(!isTodayTaskFolder) {
        vm.setTodayTaskFolder()
    }

    val forceOpenDoc = state.forceOpenDoc
    LaunchedEffect(forceOpenDoc) {
        if (forceOpenDoc) {
            navigationFs.push {
                DocFs(forceRead = true)
            }
        }
    }

    val checklistDb = state.checklistDb
    VStack(
        modifier = Modifier
            .fillMaxSize()
            .background(c.black),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        if (isTodayTaskFolder) {

            HomeTimerView(
                vm = vm,
                state = state,
            )

            HomeExtraTriggersView(
                extraTriggers = state.extraTriggers,
                modifier = Modifier.padding(top = 10.dp),
                contentPadding = PaddingValues(horizontal = 50.dp),
            )

            val privacyMessage = state.privacyMessage
            if (privacyMessage != null) {
                MessageButton(
                    title = privacyMessage,
                    onClick = {
                        navigationFs.push {
                            PrivacyFs(toForceChoice = true)
                        }
                    },
                )
            }

            val whatsNewMessage = state.whatsNewMessage
            if (whatsNewMessage != null) {
                MessageButton(
                    title = whatsNewMessage,
                    onClick = {
                        navigationFs.push {
                            WhatsNewFs()
                        }
                    },
                )
            }

            val donationsMessage = state.donationsMessage
            if (donationsMessage != null) {
                MessageButton(
                    title = donationsMessage,
                    onClick = {
                        navigationFs.push {
                            DonationsFs()
                        }
                    },
                )
            }

            val checklistHintUi = state.checklistHintUi
            if (checklistHintUi != null) {
                HomeChecklistHintView(hintUi = checklistHintUi)
            }
        }

        //
        // Checklist + Main Tasks

        VStack(
            modifier = Modifier
                .weight(1f)
                .onGloballyPositioned { coords ->
                    val totalHeight = coords.size.height
                    vm.upListsContainerSize(
                        totalHeight = pxToDp(totalHeight),
                        itemHeight = HomeScreen__itemHeight.value,
                    )
                },
        ) {

            when (val homeMode = state.homeMode) {

                is HomeMode.TaskFolder -> {

                    val checklistScrollState = rememberLazyListState()

                    val isToday: Boolean = homeMode.taskFolderDb.isToday
                    val isMainListItemsExists: Boolean = homeMode.homeTasksItemsUi.isNotEmpty()
                    val listSizes = state.listsSizes

                    if (checklistDb != null && isToday) {
                        ChecklistView(
                            checklistDb = checklistDb,
                            modifier = Modifier
                                .height(listSizes.checklist.dp),
                            scrollState = checklistScrollState,
                            maxLines = 1,
                            fullHeight = true,
                            withAddButton = false,
                            topPadding = 0.dp,
                            bottomPadding = 0.dp,
                            withNavigationPadding = false,
                        )
                    }

                    if (isMainListItemsExists || !isToday) {
                        HomeTasksView(
                            homeModeTaskFolder = homeMode,
                            modifier =
                                if (!isToday)
                                    Modifier.weight(1f)
                                else
                                    Modifier.height(listSizes.mainTasks.dp)
                        )
                    }

                    if (!isMainListItemsExists && checklistDb == null)
                        SpacerW1()
                }

                is HomeMode.NoteFolder -> {
                    HomeNotesView(
                        noteFolderDb = homeMode.noteFolderDb,
                    )
                }
            }
        }

        val notificationsPermissionUi = state.notificationsPermissionUi
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            notificationsPermissionUi != null
        ) {
            HomeNotificationsView(notificationsPermissionUi)
        }

        if (state.showRate) {
            HomeRateView(
                homeVm = vm,
                homeState = state,
            )
        }

        HomeBarView(
            homeBarUi = state.homeBarUi,
            changeTaskFolder = { taskFolderUi ->
                vm.updateTaskFolder(taskFolderUi)
            },
            changeNoteFolder = { noteFolderUi ->
                vm.updateNoteFolder(noteFolderUi)
            },
        )

        LaunchedEffect(Unit) {
            MyWidgetOpenApp.flow.filterNotNull().collect { appAction ->
                when (appAction) {
                    is MyWidgetOpenApp.AppAction.NewTask -> {
                        navigationFs.push {
                            TaskFormFs(
                                strategy = state.widgetNewTaskFormLogic,
                            )
                        }
                    }
                    is MyWidgetOpenApp.AppAction.OpenCalendar -> {
                        navigationFs.push {
                            Screen {
                                CalendarTabsView()
                            }
                        }
                    }
                    is MyWidgetOpenApp.AppAction.OpenOnAir -> {
                        navigationFs.push {
                            AirFs()
                        }
                    }
                    is MyWidgetOpenApp.AppAction.OpenTaskFolder -> {
                        vm.updateTaskFolderById(appAction.taskFolderId)
                    }
                    is MyWidgetOpenApp.AppAction.OpenNoteFolder -> {
                        vm.updateNoteFolderById(appAction.noteFolderId)
                    }
                    is MyWidgetOpenApp.AppAction.OpenChecklist -> {
                        val checklistDb: ChecklistDb? = ChecklistDb.selectAsc()
                            .firstOrNull { it.id == appAction.checklistId }
                        if (checklistDb != null) {
                            navigationFs.push {
                                ChecklistScreen(
                                    checklistDb = checklistDb,
                                    withNavigationPadding = true,
                                )
                            }
                        }
                    }
                    is MyWidgetOpenApp.AppAction.OpenShortcut -> {
                        val shortcutDb: ShortcutDb? = ShortcutDb.selectAsc()
                            .firstOrNull { it.id == appAction.shortcutId }
                        shortcutDb?.performUi()
                    }
                }
                MyWidgetOpenApp.emitFlow(null)
            }
        }

        HomeButtonsView()

        Padding(vertical = 8.dp)
    }
}

///

@Composable
private fun MessageButton(
    title: String,
    onClick: () -> Unit,
) {
    Text(
        text = title,
        modifier = Modifier
            .padding(vertical = 6.dp)
            .clip(roundedShape)
            .clickable {
                onClick()
            }
            .background(c.red)
            .padding(horizontal = 10.dp)
            .padding(vertical = 4.dp),
        color = c.white,
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
    )
}
