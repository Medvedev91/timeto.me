import SwiftUI
import shared

let HomeScreen__primaryFontSize: CGFloat = 18

let HomeScreen__hPadding: CGFloat = 8
let HomeScreen__itemHeight: CGFloat = 38
let HomeScreen__itemCircleHPadding: CGFloat = 7
let HomeScreen__itemCircleHeight: CGFloat = 26
let HomeScreen__itemCircleFontSize: CGFloat = 15
let HomeScreen__itemCircleFontWeight: Font.Weight = .semibold
let HomeScreen__itemCircleMarginTrailing: CGFloat = 8
let HomeScreen__secondaryColor: Color = MainTabsVm.companion.menuSecondaryColorDark.toColor()

struct HomeScreen: View {
    
    var body: some View {
        VmView({
            HomeVm()
        }) { vm, state in
            let state = vm.state.value as! HomeVm.State
            HomeScreenLocal(
                vm: vm,
                state: state,
            )
        }
    }
}

///

private struct HomeScreenLocal: View {
    
    let vm: HomeVm
    let state: HomeVm.State
    
    ///
    
    @Environment(Navigation.self) private var navigation
    
    var body: some View {
        
        let isTodayTaskFolder: Bool = (state.homeMode as? HomeMode.TaskFolder)?.taskFolderDb.isToday == true
        
        VStack {
            
            let checklistDb: ChecklistDb? = state.checklistDb
            
            if isTodayTaskFolder {
                
                HomeTimerView(vm: vm, state: state)
                
                if let whatsNewMessage = state.whatsNewMessage {
                    MessageButton(
                        title: whatsNewMessage,
                        onTap: {
                            navigation.push(.whatsNew)
                        },
                    )
                }
                
                if let privacyMessage = state.privacyMessage {
                    MessageButton(
                        title: privacyMessage,
                        onTap: {
                            navigation.fullScreen {
                                PrivacyScreen(
                                    toForceChoice: true,
                                    titleDisplayMode: .large,
                                    scrollBottomMargin: MainTabsView__HEIGHT,
                                )
                            }
                        },
                    )
                }
                
                if let checklistHintUi = state.checklistHintUi {
                    HomeChecklistHintView(hintUi: checklistHintUi)
                }
            }
            
            GeometryReader { geometry in
                
                let _ = vm.upListsContainerSize(
                    totalHeight: Float(geometry.size.height),
                    itemHeight: Float(HomeScreen__itemHeight)
                )
                
                VStack {
                    
                    if let homeMode = state.homeMode as? HomeMode.TaskFolder {
                        
                        let isToday: Bool = homeMode.taskFolderDb.isToday
                        let isMainListItemsExists: Bool = !homeMode.homeTasksItemsUi.isEmpty
                        
                        if let checklistDb = checklistDb, isToday {
                            VStack {
                                ChecklistView(
                                    checklistDb: checklistDb,
                                    maxLines: 1,
                                    fullHeight: true,
                                    withAddButton: false,
                                    onDelete: {},
                                )
                            }
                            .frame(height: CGFloat(state.listsSizes.checklist))
                        }
                        
                        if isMainListItemsExists || !isToday {
                            HomeTasksView(
                                homeModeTaskFolder: homeMode,
                            )
                            .frame(height: !isToday ? .infinity : CGFloat(state.listsSizes.mainTasks))
                        }
                        
                        Spacer()
                    } else if let homeMode = state.homeMode as? HomeMode.NoteFolder {
                        HomeNotesView(
                            noteFolderDb: homeMode.noteFolderDb,
                        )
                    } else {
                        // todo sealed
                    }
                }
            }
            
            if let notificationsPermissionUi = state.notificationsPermissionUi {
                HomeNotificationsView(notificationsPermissionUi: notificationsPermissionUi)
            }
            
            if state.showRate {
                HomeRateView(
                    homeVm: vm,
                    homeState: state,
                )
            }
            
            HomeBarView(
                homeBarUi: state.homeBarUi,
                changeTaskFolder: { taskFolderUi in
                    vm.updateTaskFolder(taskFolderUi: taskFolderUi)
                },
                changeNoteFolder: { noteFolderUi in
                    vm.updateNoteFolder(noteFolderUi: noteFolderUi)
                },
            )
            
            HomeButtonsView()
            
            Padding(vertical: 10.0)
        }
        .padding(.bottom, MainTabsView__HEIGHT)
        .onChange(of: state.forceOpenDoc, initial: true) { _, newValue in
            if newValue {
                navigation.fullScreen(withAnimation: false) {
                    DocFullScreen(
                        forceRead: true,
                    )
                }
            }
        }
        .onOpenURL { url in
            guard let widgetLink = WidgetLink.parse(url) else {
                return
            }
            switch widgetLink {
            case .Toggle:
                Task {
                    try await TimerStateUi.companion.togglePomodoroStatic()
                }
            case .ActivityButton(let activityId):
                Task {
                    let buttonTypes: [HomeButtonType] =
                    try await HomeButtonsVm.companion.buildButtonsUi(width: 100, rowHeight: 10, spacing: 4).map { $0.type }
                    
                    let activity: HomeButtonType.Activity? = buttonTypes
                        .compactMap { $0 as? HomeButtonType.Activity }
                        .first { $0.activityDb.id.toInt() == activityId }
                    
                    if let activity = activity {
                        HomeButtonActivityView.onClick(
                            activity: activity,
                            navigation: navigation,
                        )
                    }
                }
            case .ChecklistItem(let itemId):
                Task {
                    let checklistItemDb: ChecklistItemDb? =
                    try await ChecklistItemDb.companion.selectSorted().first { $0.id.toInt() == itemId }
                    if let checklistItemDb = checklistItemDb {
                        try await checklistItemDb.toggle()
                    }
                }
            case .NewTask:
                navigation.showTaskForm(strategy: state.widgetNewTaskFormLogic)
            case .TaskFolder(let taskFolderId):
                vm.updateTaskFolderById(taskFolderId: taskFolderId.toInt32())
            case .NoteFolder(let noteFolderId):
                vm.updateNoteFolderById(noteFolderId: noteFolderId.toInt32())
            case .Checklist(let checklistId):
                Task {
                    let checklistDb: ChecklistDb? =
                    try await ChecklistDb.companion.selectAsc().first { $0.id.toInt() == checklistId }
                    if let checklistDb = checklistDb {
                        navigation.push(.checklist(checklistDb: checklistDb, maxLines: 999, onDelete: {}))
                    }
                }
            case .Shortcut(let shortcutId):
                Task {
                    let shortcutDb: ShortcutDb? =
                    try await ShortcutDb.companion.selectAsc().first { $0.id.toInt() == shortcutId }
                    shortcutDb?.performUi()
                }
            case .Calendar:
                navigation.fullScreen {
                    CalendarTabsView()
                }
            }
        }
    }
}

private struct MessageButton: View {
    
    let title: String
    let onTap: () -> Void
    
    var body: some View {
        Button(
            action: {
                onTap()
            },
            label: {
                Text(title)
                    .foregroundColor(.white)
                    .padding(.horizontal, 12)
                    .padding(.vertical, 8)
                    .font(.system(size: 17, weight: .medium))
                    .background(roundedShape.fill(.red))
                    .padding(.vertical, 8)
            }
        )
    }
}
