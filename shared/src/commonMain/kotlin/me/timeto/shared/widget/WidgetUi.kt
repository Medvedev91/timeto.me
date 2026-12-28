package me.timeto.shared.widget

import me.timeto.shared.Cache
import me.timeto.shared.IntervalUi
import me.timeto.shared.NoteFolderUi
import me.timeto.shared.TaskFolderUi
import me.timeto.shared.TaskUi
import me.timeto.shared.TextFeatures
import me.timeto.shared.TimerStateUi
import me.timeto.shared.db.ChecklistDb
import me.timeto.shared.db.ChecklistItemDb
import me.timeto.shared.db.EventDb
import me.timeto.shared.db.KvDb
import me.timeto.shared.db.NoteFolderDb
import me.timeto.shared.db.RepeatingDb
import me.timeto.shared.db.ShortcutDb
import me.timeto.shared.db.TaskDb
import me.timeto.shared.db.TaskFolderDb
import me.timeto.shared.vm.home.HomeMode
import me.timeto.shared.vm.home.HomeModePrototype
import me.timeto.shared.vm.home.HomeVm
import me.timeto.shared.vm.home.bar.HomeBarUi
import me.timeto.shared.vm.home.buttons.HomeButtonUi
import me.timeto.shared.vm.home.buttons.HomeButtonsVm
import me.timeto.shared.vm.home.tasks.homeTasksFoldersSorted

data class WidgetUi(
    val timerStateUi: TimerStateUi,
    val homeBarUi: HomeBarUi,
    val widgetChecklistUi: WidgetChecklistUi?,
    val homeButtonsUi: List<HomeButtonUi>,
    val height: Float,
) {

    companion object {

        suspend fun buildIos(
            width: Float,
            rowHeight: Float,
            spacing: Float,
        ): WidgetUi {
            Cache.init()
            return build(
                width = width,
                rowHeight = rowHeight,
                spacing = spacing,
            )
        }

        suspend fun build(
            width: Float,
            rowHeight: Float,
            spacing: Float,
        ): WidgetUi {

            val homeModePrototype: HomeModePrototype = HomeModePrototype.TaskFolder(
                taskFolderDb = Cache.todayTaskFolderDb,
            )

            val allTasksUi: List<TaskUi> = TaskDb.selectAsc().map { TaskUi(it) }
            val allRepeatingsDb: List<RepeatingDb> = RepeatingDb.selectAsc()
            val allEventsDb: List<EventDb> = EventDb.selectAscByTime()
            val allTaskFoldersUi: List<TaskFolderUi> = TaskFolderDb.selectAllSorted().map {
                TaskFolderUi(it, it.selectActivityDbOrNullCached())
            }
            val allChecklistsDb: List<ChecklistDb> = ChecklistDb.selectAsc()
            val allShortcutsDb: List<ShortcutDb> = ShortcutDb.selectAsc()
            val homeNoteFoldersUi: List<NoteFolderUi> = NoteFolderDb.selectAllSorted()
                .filter { it.onHome }
                .map { NoteFolderUi(it) }

            val lastIntervalDb = Cache.lastIntervalDb
            val timerStateUi = TimerStateUi(
                intervalUi = IntervalUi(
                    intervalDb = lastIntervalDb,
                    activityDb = lastIntervalDb.selectActivityDbCached(),
                ),
                todayTasksDb = allTasksUi.filter { it.taskDb.isToday }.map { it.taskDb },
                isPurple = false,
            )

            val homeMode: HomeMode = when (homeModePrototype) {
                is HomeModePrototype.TaskFolder -> HomeMode.TaskFolder(
                    taskFolderDb = homeModePrototype.taskFolderDb,
                    allTasksUi = allTasksUi,
                    allRepeatingsDb = allRepeatingsDb,
                    allEventsDb = allEventsDb,
                    allTaskFoldersUi = allTaskFoldersUi,
                    homeNoteFoldersUi = homeNoteFoldersUi,
                )
                is HomeModePrototype.NoteFolder -> HomeMode.NoteFolder(
                    noteFolderDb = homeModePrototype.noteFolderDb,
                )
            }

            val tfForTriggers: TextFeatures =
                timerStateUi.tfForTriggers
            val checklistDb: ChecklistDb? =
                tfForTriggers.checklistsDb.firstOrNull()
            val widgetChecklistUi: WidgetChecklistUi? =
                if (checklistDb == null) null
                else WidgetChecklistUi(
                    checklistDb = checklistDb,
                    itemsUi = ChecklistItemDb.selectSorted()
                        .filter { it.list_id == checklistDb.id }
                        .map { WidgetChecklistUi.ItemUi(it) },
                )

            val homeButtonsUi: List<HomeButtonUi> = HomeButtonsVm.buildButtonsUi(
                width = width,
                rowHeight = rowHeight,
                spacing = spacing,
            )

            return WidgetUi(
                timerStateUi = timerStateUi,
                homeBarUi = HomeBarUi(
                    homeMode = homeMode,
                    onAirOrNull = HomeVm.onAirOrNull(
                        onAirKvDb = KvDb.KEY.ON_AIR.selectOrNull(),
                        onAirOnHomeKvDb = KvDb.KEY.ON_AIR_ON_HOME.selectOrNull(),
                    ),
                    taskFoldersUi = allTaskFoldersUi.homeTasksFoldersSorted(),
                    noteFoldersUi = homeNoteFoldersUi,
                    checklistsDb = allChecklistsDb.filter { it.onHome },
                    shortcutsDb = allShortcutsDb.filter { it.onHome },
                ),
                widgetChecklistUi = widgetChecklistUi,
                homeButtonsUi = homeButtonsUi,
                height = (homeButtonsUi.maxOfOrNull { it.sort.rowIdx }?.plus(1) ?: 0) * rowHeight,
            )
        }
    }
}
