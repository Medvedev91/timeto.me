import SwiftUI

enum WidgetLink {
    
    static func parse(_ url: URL) -> WidgetLink? {
        guard let host: String = url.host else {
            reportApi("WidgetLink.parse() no host in \(url)")
            return nil
        }
        if host == "toggle" {
            return .Toggle
        }
        if host == "activity_button" {
            guard let rawActivityId: String = getParameter(url: url.absoluteString, param: "activity_id"),
                  let activityId: Int = Int(rawActivityId) else {
                reportApi("WidgetLink.parse() activity button nil activity id in \(url)")
                return nil
            }
            return .ActivityButton(activityId: activityId)
        }
        if host == "checklist_item" {
            guard let rawItemId: String = getParameter(url: url.absoluteString, param: "item_id"),
                  let itemId: Int = Int(rawItemId) else {
                reportApi("WidgetLink.parse() checklist item id nil in \(url)")
                return nil
            }
            return .ChecklistItem(itemId: itemId)
        }
        if host == "new_task" {
            return .NewTask
        }
        if host == "task_folder" {
            guard let rawTaskFolderId: String = getParameter(url: url.absoluteString, param: "task_folder_id"),
                  let taskFolderId: Int = Int(rawTaskFolderId) else {
                reportApi("WidgetLink.parse() task folder id nil in \(url)")
                return nil
            }
            return .TaskFolder(taskFolderId: taskFolderId)
        }
        if host == "note_folder" {
            guard let rawNoteFolderId: String = getParameter(url: url.absoluteString, param: "note_folder_id"),
                  let noteFolderId: Int = Int(rawNoteFolderId) else {
                reportApi("WidgetLink.parse() note folder id nil in \(url)")
                return nil
            }
            return .NoteFolder(noteFolderId: noteFolderId)
        }
        if host == "checklist" {
            guard let rawChecklistId: String = getParameter(url: url.absoluteString, param: "checklist_id"),
                  let checklistId: Int = Int(rawChecklistId) else {
                reportApi("WidgetLink.parse() checklist id nil in \(url)")
                return nil
            }
            return .Checklist(checklistId: checklistId)
        }
        if host == "shortcut" {
            guard let rawShortcutId: String = getParameter(url: url.absoluteString, param: "shortcut_id"),
                  let shortcutId: Int = Int(rawShortcutId) else {
                reportApi("WidgetLink.parse() shortcut id nil in \(url)")
                return nil
            }
            return .Shortcut(shortcutId: shortcutId)
        }
        if host == "calendar" {
            return .Calendar
        }
        reportApi("WidgetLink.parse() nil in \(url)")
        return nil
    }
    
    func buildUrl() -> URL {
        let path: String = switch self {
        case .Toggle:
            "toggle"
        case .ActivityButton(let activityId):
            "activity_button?activity_id=\(activityId)"
        case .ChecklistItem(let itemId):
            "checklist_item?item_id=\(itemId)"
        case .NewTask:
            "new_task"
        case .TaskFolder(let taskFolderId):
            "task_folder?task_folder_id=\(taskFolderId)"
        case .NoteFolder(let noteFolderId):
            "note_folder?note_folder_id=\(noteFolderId)"
        case .Checklist(let checklistId):
            "checklist?checklist_id=\(checklistId)"
        case .Shortcut(let shortcutId):
            "shortcut?shortcut_id=\(shortcutId)"
        case .Calendar:
            "calendar"
        }
        return URL(string: "timeto.me://\(path)")!
    }
    
    ///
    
    case Toggle
    case ActivityButton(activityId: Int)
    case ChecklistItem(itemId: Int)
    case NewTask
    case TaskFolder(taskFolderId: Int)
    case NoteFolder(noteFolderId: Int)
    case Checklist(checklistId: Int)
    case Shortcut(shortcutId: Int)
    case Calendar
}

private func getParameter(url: String, param: String) -> String? {
    guard let url = URLComponents(string: url) else {
        return nil
    }
    return url.queryItems?.first(where: { $0.name == param })?.value
}
