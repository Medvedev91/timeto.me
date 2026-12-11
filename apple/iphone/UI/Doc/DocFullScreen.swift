import SwiftUI
import MessageUI
import shared

struct DocFullScreen: View {
    
    private let forceRead: Bool
    private let docLanguage: DocLanguage
    
    init(forceRead: Bool) {
        self.forceRead = forceRead
        // Language
        self.docLanguage = {
            let languageRaw: String = Locale.preferredLanguages[0]
            if languageRaw.starts(with: "ru-") { return .ru }
            return .en
        }()
    }
    
    var body: some View {
        VmView({
            DocVm()
        }) { vm, state in
            let state = vm.state.value as! DocVm.State
            DocFullScreenInner(
                vm: vm,
                state: state,
                forceRead: forceRead,
                docLanguage: docLanguage,
            )
        }
        .onAppear {
            OrientationManager.instance.startForcePortrait()
        }
        .onDisappear {
            OrientationManager.instance.stopForcePortrait()
        }
    }
}

private struct DocFullScreenInner: View {
    
    let vm: DocVm
    let state: DocVm.State
    
    let forceRead: Bool
    let docLanguage: DocLanguage
    
    ///
    
    @Environment(\.dismiss) private var dismiss
    @Environment(Navigation.self) private var navigation
    
    @State private var mailViewResult: Result<MFMailComposeResult, Error>? = nil
    
    var body: some View {
        
        List {
            
            DocTextView {
                
                VStack {
                    
                    Text("I force you to read this guide.")
                        .docTextForceText()
                        .textAlign(.leading)
                        .padding(.top, 16)
                    
                    Text("Please DO NOT SKIP!")
                        .docTextForceText()
                        .textAlign(.leading)
                        .padding(.top, 16)
                    
                    Text("I did my best to help you get started.")
                        .docTextForceText()
                        .textAlign(.leading)
                        .padding(.top, 16)
                }
            }
            
            Divider()
                .fillMaxWidth()
                .frame(height: 1)
                .background(.separator)
            
            DocTextView {
                Text("I built this app to manage my productivity.")
            }
            
            DocTextView {
                Text("Here, I will ") +
                Text("SHARE")
                    .docTextGreenSemiBold() +
                Text(" my productivity system and how I use the app.")
            }
            
            DocTextView {
                Text("My system ") +
                Text("IS NOT")
                    .docTextRedSemiBold() +
                Text(" about time tracking, ") +
                Text("IS NOT")
                    .docTextRedSemiBold() +
                Text(" about getting nice activity charts, ") +
                Text("IS NOT")
                    .docTextRedSemiBold() +
                Text(" about reducing wasted time.")
            }
            
            DocTextView {
                Text("My system ") +
                Text("IS ALL ABOUT")
                    .docTextGreenSemiBold() +
                Text(" achieving my ") +
                Text("REAL-LIFE")
                    .docTextGreenSemiBold() +
                Text(" goals.")
            }
            
            DocTextView {
                Text("For example, ") +
                Text("I DO NOT")
                    .docTextRedSemiBold() +
                Text(" care how much time I waste, but ") +
                Text("I CARE")
                    .docTextGreenSemiBold() +
                Text(" if I read a book every day, ") +
                Text("I CARE")
                    .docTextGreenSemiBold() +
                Text(" if I exercise every day, ") +
                Text("I CARE")
                    .docTextGreenSemiBold() +
                Text(" if I don't forget anything, ") +
                Text("I CARE")
                    .docTextGreenSemiBold() +
                Text(" if I constantly follow my long-term goals.")
            }
            
            DocTextView {
                Text("Now I will show ") +
                Text("MY PERSONAL")
                    .docTextGreenSemiBold() +
                Text(" app setup with ") +
                Text("REAL-LIFE")
                    .docTextGreenSemiBold() +
                Text(" scenarios.")
            }
            
            DocTextView {
                Text("IMPORTANT!")
                    .docTextBlueSemiBold() +
                Text(" Life is hard, life is tricky. No way to have a perfect app or system.") +
                Text(" Some solutions seem strange, but they work, they help me achieve my ") +
                Text("REAL-LIFE")
                    .docTextGreenSemiBold() +
                Text(" goals.")
            }
            
            DocHeaderView("Activities")
            
            DocTextView {
                Text("The first thing you have to do is ") +
                Text("SET UP ACTIVITIES.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("This is how ") +
                Text("MY ACTIVITIES")
                    .docTextGreenSemiBold() +
                Text(" look in the morning, right after I wake up:")
            }
            
            DocScreenshotView("doc_activities_morning", width: .infinity)
            
            DocTextView {
                Text("During the day, I have to turn it into this:")
            }
            
            DocScreenshotView("doc_activities_evening", width: .infinity)
            
            DocTextView {
                Text("I ") +
                Text("ONLY")
                    .docTextGreenSemiBold() +
                Text(" create activities to follow my ") +
                Text("REAL-LIFE")
                    .docTextGreenSemiBold() +
                Text(" goals. I ") +
                Text("DO NOT")
                    .docTextRedSemiBold() +
                Text(" create activities just to track, like commute, eating, etc.")
            }
            
            DocTextView {
                Text("Every activity has ") +
                Text("PRACTICAL")
                    .docTextGreenSemiBold() +
                Text(" value. Now I'll show how I use each activity.")
            }
            
            DocHeaderView("Morning")
            
            DocTextView {
                Text("Right after waking up, I tap the ") +
                Text("Morning")
                    .docTextGreenSemiBold() +
                Text(" activity. This is what I see:")
            }
            
            DocScreenshotView("doc_morning_start")
            
            DocTextView {
                Text("Two important things: ")  +
                Text("TIMER")
                    .docTextGreenSemiBold() +
                Text(" and ") +
                Text("CHECKLIST.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("TIMER")
                    .docTextGreenSemiBold() +
                Text(" helps me limit my morning routine time. I set 2 hours, it's enough to do everything smoothly, but I don't have to spend more time.")
            }
            
            DocTextView {
                Text("CHECKLIST")
                    .docTextGreenSemiBold() +
                Text(" helps me make sure I don't forget anything. I'm just doing step by step.")
            }
            
            DocTextView {
                Text("Once I finish the checklist, ") +
                Text("Morning")
                    .docTextGreenSemiBold() +
                Text(" will be marked as complete:")
            }
            
            DocScreenshotView("doc_morning_completed")
            
            DocTextView {
                Text("To make ") +
                Text("Morning")
                    .docTextGreenSemiBold() +
                Text(" works this way, you have to set up two options:")
            }
            
            DocScreenshotView("doc_morning_form")
            
            DocHeaderView("Workout")
            
            DocTextView {
                Text("Workout")
                    .docTextGreenSemiBold() +
                Text(" works absolutely ") +
                Text("DIFFERENT.")
                    .docTextGreenSemiBold() +
                Text(" Just after tapping ") +
                Text("Workout,")
                    .docTextGreenSemiBold() +
                Text(" I see this:")
            }
            
            DocScreenshotView("doc_workout_start")
            
            DocTextView {
                Text("Two differences:") +
                Text("\n1. Workout")
                    .docTextGreenSemiBold() +
                Text(" marked ") +
                Text("AS COMPLETED")
                    .docTextGreenSemiBold() +
                Text(" even if a checklist ") +
                Text("IS NOT")
                    .docTextRedSemiBold() +
                Text(" completed;") +
                Text("\n2.")
                    .docTextGreenSemiBold() +
                Text(" Instead of timer ") +
                Text("(COUNT DOWN)")
                    .docTextRedSemiBold() +
                Text(" we see a stopwatch ") +
                Text("(COUNT UP FROM 00:00).")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("Why it works this way? As I said, I focus on ") +
                Text("PRACTICAL")
                    .docTextGreenSemiBold() +
                Text(" value. I exercise to stay healthy. ") +
                Text("I have to find a way to exercise ") +
                Text("EVERY DAY.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("We know, the most difficult thing is getting started. ") +
                Text("I just tap ") +
                Text("Workout")
                    .docTextGreenSemiBold() +
                Text(" (feels like I've done the first step), then commute to the place, do my workout, come back, take a shower, and have dinner.")
            }
            
            DocTextView {
                Text("Usually, it takes up to 4 hours. ") +
                Text("I DO NOT")
                    .docTextRedSemiBold() +
                Text(" care about tracking every single step, but ") +
                Text("I CARE")
                    .docTextGreenSemiBold() +
                Text(" I do workout every day.")
            }
            
            DocTextView {
                Text("I DO NOT FORCE MYSELF")
                    .docTextRedSemiBold() +
                Text(" completing checklists, setting timer, etc.") +
                Text(" Only this way works best for me for ") +
                Text("Workout.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("Let's see the ") +
                Text("Workout's")
                    .docTextGreenSemiBold() +
                Text(" settings:")
            }
            
            DocScreenshotView("doc_workout_form")
            
            DocHeaderView("Small Tasks")
            
            DocTextView {
                Text("We all have plenty of non-urgent tasks that we constantly postpone.") +
                Text(" It could be personal matters, housework, etc.") +
                Text(" Every day, ") +
                Text("I FORCE MYSELF")
                    .docTextGreenSemiBold() +
                Text(" to spend 30 minutes for that.")
            }
            
            DocTextView {
                Text("I just tap ") +
                Text("Small Tasks")
                    .docTextGreenSemiBold() +
                Text(" and do these tasks.") +
                Text(" After 30 minutes, the activity will be marked as complete.")
            }
            
            DocScreenshotView("doc_small_tasks_progress")
            
            DocTextView {
                Text("Settings:")
            }
            
            DocScreenshotView("doc_small_tasks_form")
            
            DocHeaderView("timeto.me")
            
            DocTextView {
                Text("As a ") +
                Text("timeto.me")
                    .docTextGreenSemiBold() +
                Text(" developer, I dedicate all the time I can to the project.") +
                Text(" Here's how I manage that.")
            }
            
            DocTextView {
                Text("Tapping the ") +
                Text("timeto.me,")
                    .docTextGreenSemiBold() +
                Text(" I see this:")
            }
            
            DocScreenshotView("doc_timetome_start")
            
            DocTextView {
                Text("We see") +
                Text(" TIMER, CHECKLIST,")
                    .docTextGreenSemiBold() +
                Text(" and ") +
                Text("TASKS.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("I will talk about ") +
                Text("TASKS")
                    .docTextGreenSemiBold() +
                Text(" later. Let's see the ") +
                Text("CHECKLIST")
                    .docTextGreenSemiBold() +
                Text(" and ") +
                Text("TIMER")
                    .docTextGreenSemiBold() +
                Text(" for now.")
            }
            
            DocTextView {
                Text("CHECKLIST.")
                    .docTextGreenSemiBold() +
                Text(" Every day, I start by answering user questions.") +
                Text(" Then mark the checklist ") +
                Text("AS COMPLETED.")
                    .docTextGreenSemiBold() +
                Text(" And only then start working.")
            }
            
            DocTextView {
                Text("It may seem ") +
                Text("ILLOGICAL")
                    .docTextRedSemiBold() +
                Text(" that I mark ") +
                Text("timeto.me")
                    .docTextGreenSemiBold() +
                Text(" as completed and only then start working on it.") +
                Text(" But it works in ") +
                Text("REAL-LIFE.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("It works because, I don't know how much work I'll be able to get done today,") +
                Text(" and it's really frustrating that one of the activities will always remain uncompleted.")
            }
            
            DocTextView {
                Text("I don't forget the essential tasks thanks the checklist, then I work whatever hours I can.")
            }
            
            DocTextView {
                Text("This way, I can constantly follow my long-term plans as a ") +
                Text("timeto.me")
                    .docTextGreenSemiBold() +
                Text(" developer, ") +
                Text("WITHOUT")
                    .docTextRedSemiBold() +
                Text(" overwhelming by \"Task Management\" rituals.")
            }
            
            DocTextView {
                Text("TIMER.")
                    .docTextGreenSemiBold() +
                Text(" I use a ") +
                Text("POMODORO-LIKE")
                    .docTextGreenSemiBold() +
                Text(" technique. I set the timer for 45 minutes, then take a break, and set the timer again.")
            }
            
            DocTextView {
                Text("After the timer ends, it turns red and display the overdue time:")
            }
            
            DocScreenshotView("doc_timetome_overdue")
            
            DocTextView {
                Text("It ") +
                Text("DOES NOT")
                    .docTextRedSemiBold() +
                Text(" mean I'm taking a break immediately.") +
                Text(" Sometimes I want to continue working. ") +
                Text("KEEP IN MIND:")
                    .docTextGreenSemiBold() +
                Text(" the most important is ") +
                Text("PRACTICAL VALUE.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("You can tap the timer to start a ") +
                Text("BREAK")
                    .docTextGreenSemiBold() +
                Text(" timer:")
            }
            
            DocScreenshotView("doc_timetome_break")
            
            DocTextView {
                Text("But ") +
                Text("HONESTLY,")
                    .docTextGreenSemiBold() +
                Text(" I don't use this feature. After the break, I just tap ") +
                Text("timeto.me")
                    .docTextGreenSemiBold() +
                Text(" again to start a new 45 min timer.")
            }
            
            DocTextView {
                Text("Settings:")
            }
            
            DocScreenshotView("doc_timetome_form")
            
            DocHeaderView("Option1")
            
            DocTextView {
                Text("[option1.io](https://option1.io)")
                    .underline()
                    .docTextBlueSemiBold() +
                Text(" is also my personal project.") +
                Text(" Here, I'm building a pragmatic window manager for macOS.")
            }
            
            DocTextView {
                Text("Settings are the same as for ") +
                Text("timeto.me.")
                    .docTextGreenSemiBold()
            }
            
            DocHeaderView("Work")
            
            DocTextView {
                Text("Work")
                    .docTextGreenSemiBold() +
                Text(" is a special case.") +
                Text(" Working as a developer, I have to track my working hours, there are a set of features for that.")
            }
            
            DocTextView {
                Text("Let's see the settings:")
            }
            
            DocScreenshotView("doc_work_form")
            
            DocTextView {
                Text("Total Stopwatch")
                    .docTextGreenSemiBold() +
                Text(" makes the timer display ") +
                Text("TOTAL TIME")
                    .docTextGreenSemiBold() +
                Text(" spent on work ") +
                Text("FOR TODAY.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("In other words, it's a regular stopwatch ") +
                Text("(COUNT UP),")
                    .docTextGreenSemiBold() +
                Text(" but it ") +
                Text("DOES NOT")
                    .docTextRedSemiBold() +
                Text(" start from ") +
                Text("00:00,")
                    .docTextRedSemiBold() +
                Text(" it continues for the activity.")
            }
            
            DocTextView {
                Text("This way, I can always see how much time I've spent on work today.")
            }
            
            DocTextView {
                Text("Another feature is adding notes to the current task:")
            }
            
            DocScreenshotView("doc_work_note")
            
            DocTextView {
                Text("Tap the edit icon to make a note about the task you're working on.")
            }
            
            DocTextView {
                Text("Then, in the history, you can see how much time you spent on each task:")
            }
            
            DocScreenshotView("doc_work_history")
            
            DocTextView {
                Text("If you're a ") +
                Text("NIGHT OWL")
                    .docTextGreenSemiBold() +
                Text(" and work after ") +
                Text("12:00 AM,")
                    .docTextGreenSemiBold() +
                Text(" you can set a ") +
                Text("DAY START TIME")
                    .docTextGreenSemiBold() +
                Text(" setting, to track the working time right.") +
                Text(" I suggest set it for 2 hours before you wake up to refresh activities while you sleep.")
            }
            
            DocHeaderView("Reading")
            
            DocTextView {
                Text("I don't know how it works, but I see that constant reading ") +
                Text("MAKES PEOPLE BETTER.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("Some people set a goal to read for a hour a day. It ") +
                Text("DOES NOT")
                    .docTextRedSemiBold() +
                Text(" work for me.")
            }
            
            DocTextView {
                Text("I like to read a fixed number of chapters per day. In the book I'm reading now, I read ") +
                Text("FIVE")
                    .docTextGreenSemiBold() +
                Text(" chapters a day.")
            }
            
            DocScreenshotView("doc_reading_progress")
            
            DocTextView {
                Text("Technically, it works like a counter. In practice, I tap ") +
                Text("Reading")
                    .docTextGreenSemiBold() +
                Text(" and start reading. Then I count how many chapters I've read.")
            }
            
            DocTextView {
                Text("Settings:")
            }
            
            DocScreenshotView("doc_reading_form")
            
            DocTextView {
                Text("Timer ") +
                Text("DOES NOT")
                    .docTextRedSemiBold() +
                Text(" matter.")
            }
            
            DocHeaderView("Music")
            
            DocTextView {
                Text("Music")
                    .docTextGreenSemiBold() +
                Text(" is my hobby. I try to play the piano twice a day.")
            }
            
            DocScreenshotView("doc_music_progress")
            
            DocTextView {
                Text("Settings are very similar to ") +
                Text("Reading:")
                    .docTextGreenSemiBold()
            }
            
            DocScreenshotView("doc_music_form")
            
            DocTextView {
                Text("Timer ") +
                Text("DOES NOT")
                    .docTextRedSemiBold() +
                Text(" matter.")
            }
            
            DocHeaderView("Free Time")
            
            DocTextView {
                Text("I use ") +
                Text("Free Time")
                    .docTextGreenSemiBold() +
                Text(" for activities I don't need to track, like eating, walking, meeting, etc.")
            }
            
            DocTextView {
                Text("I would like to highlight ") +
                Text("THREE")
                    .docTextGreenSemiBold() +
                Text(" key points:")
            }
            
            DocScreenshotView("doc_free_time_start")
            
            DocTextView {
                Text("1. ALWAYS COMPLETED.")
                    .docTextGreenSemiBold() +
                Text(" No sense in setting goals.")
            }
            
            DocTextView {
                Text("2. STOPWATCH (COUNT UP FROM 00:00).")
                    .docTextGreenSemiBold() +
                Text(" Helps me control the time I spend on different tasks.") +
                Text(" Sometimes it's useful to notice that I spend too much time on something.")
            }
            
            DocTextView {
                Text("3. NESTED CHECKLISTS.")
                    .docTextGreenSemiBold() +
                Text(" The ") +
                Text("Free Time")
                    .docTextGreenSemiBold() +
                Text(" checklist contains all sorts of things.") +
                Text(" For example, the ") +
                Text("Shopping")
                    .docTextGreenSemiBold() +
                Text(" item contains a nested checklist with a list of goods I have to buy.")
            }
            
            DocTextView {
                Text("Settings:")
            }
            
            DocScreenshotView("doc_free_time_form")
            
            DocHeaderView("Sleep")
            
            DocTextView {
                Text("Sleep")
                    .docTextGreenSemiBold() +
                Text(" is another special case:")
            }
            
            DocScreenshotView("doc_sleep_start")
            
            DocTextView {
                Text("1. ALWAYS COMPLETED.")
                    .docTextGreenSemiBold() +
                Text(" Since during the day I try to mark all activities as completed, it’s really frustrating that one of them will always remain uncompleted.")
            }
            
            DocTextView {
                Text("That is why, despite the checklist, it's better when ") +
                Text("Sleep")
                    .docTextGreenSemiBold() +
                Text(" is always completed.")
            }
            
            DocTextView {
                Text("2. STOPWATCH (COUNT UP FROM 00:00).")
                    .docTextGreenSemiBold() +
                Text(" Some people prefer to set a timer for sleep, for example, for 7 hours.") +
                Text(" That doesn't work for me.")
            }
            
            DocTextView {
                Text("I sleep as much as I feel I need to today.") +
                Text(" I prefer to use a stopwatch to check in the morning how long I slept.")
            }
            
            DocTextView {
                Text("Settings:")
            }
            
            DocScreenshotView("doc_sleep_form")
            
            DocHeaderView("Conclusion")
            
            DocTextView {
                Text("That is all the activities I use.") +
                Text(" By default, the app comes with almost the same activities and settings.") +
                Text(" You can use this setup.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("I want to give you ") +
                Text("THREE TIPS")
                    .docTextGreenSemiBold() +
                Text(" dealing with activities that are extremely important to me: ") +
                Text("PROCRASTINATION, ")
                    .docTextGreenSemiBold() +
                Text("PRIORITIES,")
                    .docTextGreenSemiBold() +
                Text(" and ") +
                Text("FLEXIBILITY.")
                    .docTextGreenSemiBold()
            }
            
            DocHeaderView("Procrastination")
            
            DocTextView {
                Text("All of us have been there - when it's crystal clear what we should do, but we just don't do it.")
            }
            
            DocTextView {
                Text("I solve it simply: I open the app, see uncompleted activity, and tap on it without thinking.")
            }
            
            DocTextView {
                Text("DO NOT THINK!")
                    .docTextRedSemiBold() +
                Text(" JUST TAP THE ACTIVITY IMMEDIATELY!")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("ONCE AGAIN:")
                    .docTextBlueSemiBold() +
                Text(" OPEN THE APP AND TAP ON UNCOMPLETED ACTIVITY WITHOUT THINKING!")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("The most difficult is to get started.") +
                Text(" Tapping the activity feels like you've made the first step.") +
                Text(" If you start thinking, you will continue procrastinating.")
            }
            
            DocTextView {
                Text("It always works for me. For example, I open the app, see an uncompleted ") +
                Text("Piano,")
                    .docTextGreenSemiBold() +
                Text(" tap it immediately, make some tea, and start practicing.")
            }
            
            DocTextView {
                Text("I hope you get the idea. Just tap ") +
                Text("WITHOUT THINKING.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("IMPORTANT:")
                    .docTextBlueSemiBold() +
                Text(" You should trust your activities. Only important things should be here. Otherwise, you will be overwhelmed and fail.")
            }
            
            DocHeaderView("Priorities")
            
            DocTextView {
                Text("We usually start the day with the most urgent tasks and ") +
                Text("SACRIFICE")
                    .docTextRedSemiBold() +
                Text(" long-term goals, because long-term goals are not usually urgent.")
            }
            
            DocTextView {
                Text("NO MATTER")
                    .docTextGreenSemiBold() +
                Text(" what happens, I try to start my day focusing only on what really ") +
                Text("MATTERS TO ME.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("My perfect day: after the morning routine, I read, then practice the piano, then work on my personal projects, and only then I get to work.")
            }
            
            DocTextView {
                Text("Only this way I'm able to keep developing this app for years.")
            }
            
            DocTextView {
                Text("It's very difficult, but you have to remember what is really ") +
                Text("IMPORTANT TO YOU.")
                    .docTextGreenSemiBold()
            }
            
            DocHeaderView("Flexibility")
            
            DocTextView {
                Text("Unexpected things happen every day. We have to accept this fact.") +
                Text(" It's ") +
                Text("ABSOLUTELY OKAY")
                    .docTextGreenSemiBold() +
                Text(" if we can't do some activity today.")
            }
            
            DocTextView {
                Text("For example, I have a meeting today, so I don't have time to ") +
                Text("Workout.")
                    .docTextGreenSemiBold() +
                Text(" It's absolutely okay. ") +
                Text("I JUST MARK WORKOUT AS COMPLETED")
                    .docTextGreenSemiBold() +
                Text(" and move to other activities.")
            }
            
            DocTextView {
                Text("It may seem strange that I mark ") +
                Text("Workout")
                    .docTextGreenSemiBold() +
                Text(" as completed even if ") +
                Text("I HAVEN'T")
                    .docTextRedSemiBold() +
                Text(" done it, but I just don't want to get distracted by uncompleted activity.")
            }
            
            DocTextView {
                Text("NOTE: ")
                    .docTextBlueSemiBold() +
                Text("I have the same activities for every day, even if ") +
                Text("I DON'T")
                    .docTextRedSemiBold() +
                Text(" need ") +
                Text("Work")
                    .docTextGreenSemiBold() +
                Text(" activity on weekends.") +
                Text(" There is an option to hide activities on selected days, but ") +
                Text("HONESTLY,")
                    .docTextGreenSemiBold() +
                Text(" I don't use it.") +
                Text(" On weekends, every morning, while planning my day, I just mark ") +
                Text("Work")
                    .docTextGreenSemiBold() +
                Text(" as complete and focus on the remaining activities.")
            }
            
            DocTextView {
                Text("KEEP IN MIND:")
                    .docTextBlueSemiBold() +
                Text(" the most important is ") +
                Text("REAL-LIFE")
                    .docTextGreenSemiBold() +
                Text(" and ") +
                Text("PRACTICAL VALUE.")
                    .docTextGreenSemiBold()
            }
            
            DocHeaderView("DO NOT RUSH")
            
            DocTextView {
                Text("I believe we do more when we don't rush.")
            }
            
            DocTextView {
                Text("In the ") +
                Text("Procrastination")
                    .docTextGreenSemiBold() +
                Text(" section, I suggest to start an activity without thinking, it's right, but it doesn't mean you have to immediately jump into action.")
            }
            
            DocTextView {
                Text("For example, I open the app, see an uncompleted ") +
                Text("Reading,")
                    .docTextGreenSemiBold() +
                Text(" and tap it immediately.") +
                Text(" Then I go to the park with a book and start reading there.")
            }
            
            DocTextView {
                Text("Stay calm and start slowly.")
                    .docTextGreenSemiBold()
            }
            
            Divider()
                .fillMaxWidth()
                .frame(height: 1)
                .background(.separator)
            
            DocTextView {
                Text("That's all for ") +
                Text("Activities.")
                    .docTextGreenSemiBold() +
                Text(" Let's move to other features.")
            }
            
            DocHeaderView("Timer")
            
            DocTextView {
                Text("You may notice that every screenshot has a timer.")
            }
            
            DocTextView {
                Text("Timer is running ") +
                Text("ALL THE TIME.")
                    .docTextGreenSemiBold() +
                Text(" There is ") +
                Text("NO STOP OPTION!")
                    .docTextRedSemiBold() +
                Text(" To stop the current activity, you have to start the next one.")
            }
            
            DocTextView {
                Text("This way I always remember what I have to do. Also, it provides 24/7 data on how long everything takes:")
            }
            
            DocScreenshotView("doc_timer_summary")
            
            DocHeaderView("Tasks")
            
            DocTextView {
                Text("TASKS")
                    .docTextGreenSemiBold() +
                Text(" is a big part of the app.") +
                Text(" Let's create a task:")
            }
            
            DocScreenshotView("doc_tasks_field")
            
            DocTextView {
                Text("You can select an activity for this task.") +
                Text(" But ") +
                Text("HONESTLY,")
                    .docTextGreenSemiBold() +
                Text(" I always keep the default ") +
                Text("Free Time:")
                    .docTextGreenSemiBold()
            }
            
            DocScreenshotView("doc_tasks_form")
            
            DocTextView {
                Text("Nice!")
                    .docTextGreenSemiBold() +
                Text(" Now you will not forget to buy fruits:")
            }
            
            DocScreenshotView("doc_tasks_example1")
            
            DocTextView {
                Text("You can tap it to start a stopwatch:")
            }
            
            DocScreenshotView("doc_tasks_started")
            
            DocTextView {
                Text("But ") +
                Text("HONESTLY,")
                    .docTextGreenSemiBold() +
                Text(" I never tap on tasks.") +
                Text(" I prefer to complete the task first, then just delete it by swiping left:")
            }
            
            DocScreenshotView("doc_tasks_delete")
            
            DocHeaderView("Task Folders")
            
            DocScreenshotView("doc_folders_example")
            
            DocTextView {
                Text("TODAY:")
                    .docTextGreenSemiBold() +
                Text(" Tasks you need to do today.")
            }
            
            DocTextView {
                Text("TOMORROW:")
                    .docTextGreenSemiBold() +
                Text(" Tasks that will be moved to ") +
                Text("TODAY")
                    .docTextGreenSemiBold() +
                Text(" folder tomorrow.")
            }
            
            DocTextView {
                Text("Let's schedule a call with Ann for tomorrow.") +
                Text(" Just tap the folder and add the task:")
            }
            
            DocScreenshotView("doc_folders_tomorrow")
            
            DocTextView {
                Text("If you want to move it to another folder, like ") +
                Text("TODAY,")
                    .docTextGreenSemiBold() +
                Text(" swipe right and tap the folder you need:")
            }
            
            DocScreenshotView("doc_folders_swipe")
            
            DocTextView {
                Text("CUSTOM FOLDERS:")
                    .docTextGreenSemiBold() +
                Text(" I use a few folders:") +
                Text("\n- tasks and ideas for ") +
                Text("timeto.me;")
                    .docTextGreenSemiBold() +
                Text("\n- other tasks and ideas.")
                
            }
            
            DocTextView {
                Text("Sometimes I create temporary folders. For example, while I was writing this guide, I created a folder to store the ideas.")
            }
            
            DocHeaderView("Conclusion")
            
            DocTextView {
                Text("I want to give you ") +
                Text("TWO TIPS")
                    .docTextGreenSemiBold() +
                Text(" dealing with ") +
                Text("TASKS")
                    .docTextGreenSemiBold() +
                Text(" that are extremely important to me:")
            }
            
            DocTextView {
                Text("NEVER KEEP ANYTHING IN MIND!")
                    .docTextRedSemiBold() +
                Text(" As soon as a task or idea comes to mind, leave it to the list.") +
                Text(" We get really tired when we try to keep everything in mind. ") +
                Text("TRY TO EXPERIENCE")
                    .docTextGreenSemiBold() +
                Text(" the feeling when you don't need to remember anything. ") +
                Text("EVERYTHING")
                    .docTextGreenSemiBold() +
                Text(" in the task list.")
            }
            
            DocTextView {
                Text("ADD NEW TASKS ONLY TO THE TOMORROW FOLDER.")
                    .docTextGreenSemiBold() +
                Text(" If I add this to ") +
                Text("TODAY,")
                    .docTextGreenSemiBold() +
                Text(" it breaks my plans and overwhelms me.")
            }
            
            DocHeaderView("Notes")
            
            DocScreenshotView("doc_notes_button")
            
            DocTextView {
                Text("I use notes to keep interesting quotes from ") +
                Text("books")
                    .docTextGreenSemiBold() +
                Text(" I've read.")
            }
            
            DocTextView {
                Text("You can create as many note folders as you like.")
            }
            
            DocHeaderView("Repeating Tasks")
            
            DocTextView {
                Text("There are many repeating tasks or events that we have to remember.") +
                Text(" Like birthdays, recurring payments, special dates, etc.")
            }
            
            DocTextView {
                Text("I have about 30, and have no idea how to keep them all in mind. ") +
                Text("EVERYTHING IN THE APP.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("You can create any kind of repeating task:") +
                Text("\n- Every Day;") +
                Text("\n- Every N Days;") +
                Text("\n- Days of the Week;") +
                Text("\n- Days of the Month;") +
                Text("\n- Days of the Year.")
            }
            
            DocTextView {
                Text("Let's create a birthday reminder:")
            }
            
            DocScreenshotView("doc_repeating_form_1")
            
            DocTextView {
                Text("Now, on ") +
                Text("MARCH 30,")
                    .docTextGreenSemiBold() +
                Text(" this task will appear in ") +
                Text("TODAY")
                    .docTextGreenSemiBold() +
                Text(" folder, so you can't miss it.")
            }
            
            DocTextView {
                Text("One more example: paying for internet service at the ") +
                Text("END OF THE MONTH.")
                    .docTextGreenSemiBold()
            }
            
            DocScreenshotView("doc_repeating_form_2")
            
            DocTextView {
                Text("Also, these tasks will appear on the ") +
                Text("CALENDAR.")
                    .docTextGreenSemiBold()
            }
            
            DocHeaderView("Calendar")
            
            DocScreenshotView("doc_calendar_button")
            
            DocTextView {
                Text("A regular calendar where you can schedule tasks. As I mentioned, repeating tasks are also here.")
            }
            
            DocScreenshotView("doc_calendar_screen")
            
            DocHeaderView("Widgets")
            
            DocScreenshotView("doc_widget_ios")
            
            Divider()
                .fillMaxWidth()
                .frame(height: 1)
                .background(.separator)
            
            DocHeaderView("Let's Go")
            
            DocTextView {
                Text("I hope my app will lead you to what matters the most in your life.")
            }
            
            DocTextView {
                Text("Please feel free to ask me any questions - ") +
                // U+00A0 to prevent line break.
                // mailto:.. is a fallback.
                Text("[Ask\u{00A0}a\u{00A0}Question.](mailto:ivan@timeto.me)")
                    .docTextBlueSemiBold()
            }
            .environment(\.openURL, OpenURLAction { url in
                AskQuestionUtils.sendEmail(
                    navigation: navigation,
                    subject: state.askQuestionSubject,
                    mailViewResult: $mailViewResult,
                )
                return .handled
            })
            
            HStack {
                
                Image("my_photo")
                    .resizable()
                    .cornerRadius(30)
                    .frame(width: 60, height: 60)
                
                DocTextView {
                    Text("Wish you all the best,\n") +
                    Text("[Ivan](https://github.com/Medvedev91)")
                        .underline()
                        .docTextBlueSemiBold()
                }
                .padding(.leading, H_PADDING)
            }
            .padding(.top, 4)
            .padding(.bottom, 36)
            .listRowSeparator(.hidden)
            
            Text("Go to the App")
                .foregroundColor(.white)
                .fontWeight(.semibold)
                .padding(.horizontal, 16)
                .padding(.vertical, 8)
                .background(roundedShape.fill(.blue))
                .listRowSeparator(.hidden)
                .onTapGesture {
                    vm.onRead()
                    dismiss()
                }
        }
        .listStyle(.plain)
        .navigationTitle("How to Use the App")
        .toolbar {
            if !forceRead {
                ToolbarItem(placement: .cancellationAction) {
                    Button("Close") {
                        dismiss()
                    }
                }
            }
        }
    }
}

private enum DocLanguage {
    case ru
    case en
}
