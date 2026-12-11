import SwiftUI
import MessageUI
import shared

struct DocEnView: View {
    
    let vm: DocVm
    let state: DocVm.State
    
    ///
    
    @Environment(\.dismiss) private var dismiss
    @Environment(Navigation.self) private var navigation
    
    @State private var mailViewResult: Result<MFMailComposeResult, Error>? = nil
    
    var body: some View {
        
        List {
            
            DocTextView {
                
                VStack {
                    
                    Text("Please, READ THIS!")
                        .docTextForceText()
                        .textAlign(.leading)
                        .padding(.top, 16)
                    
                    Text("Only THE MOST IMPORTANT here!")
                        .docTextForceText()
                        .textAlign(.leading)
                        .padding(.top, 16)
                    
                    Text("Will take 5 minutes!")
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
                Text("I built this app to help myself follow my goals.")
            }
            
            DocTextView {
                Text("Examples:\n")
                    .docTextGreenSemiBold() +
                Text("- read every day,\n") +
                Text("- exercise every day,\n") +
                Text("- not to forget anything,\n") +
                Text("- follow my long-term goals.")
            }
            
            DocTextView {
                Text("Let me show how it works.")
            }
            
            DocHeaderView("Activities")
            
            DocTextView {
                Text("In the morning, the app looks like this:")
            }
            
            DocScreenshotView("doc_activities_morning", width: .infinity)
            
            DocTextView {
                Text("During the day, I have to turn it into this:")
            }
            
            DocScreenshotView("doc_activities_evening", width: .infinity)
            
            DocTextView {
                Text("Let's look at every ") +
                Text("ACTIVITY:")
                    .docTextGreenSemiBold()
            }
            
            DocHeaderView("Morning")
            
            DocTextView {
                Text("Right after waking up, I tap the ") +
                Text("Morning")
                    .docTextGreenSemiBold() +
                Text(" activity. I see ") +
                Text("TIMER")
                    .docTextGreenSemiBold() +
                Text(" and ") +
                Text("CHECKLIST:")
                    .docTextGreenSemiBold()
            }
            
            DocScreenshotView("doc_morning_start")
            
            DocTextView {
                Text("I need two hours for morning routine. ") +
                Text("Timer")
                    .docTextGreenSemiBold() +
                Text(" helps me limit the time, ") +
                Text("checklist")
                    .docTextGreenSemiBold() +
                Text(" - don't forget anything.")
            }
            
            DocTextView {
                Text("Once I finish, ") +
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
            
            DocHeaderView("Work")
            
            DocTextView {
                Text("At work, I have to track my working hours, so instead of a countdown, the timer shows the ") +
                Text("TOTAL TIME")
                    .docTextGreenSemiBold() +
                Text(" I've worked today.")
            }
            
            DocTextView {
                Text("At the end of the workday, I track my time and mark ") +
                Text("Work")
                    .docTextGreenSemiBold() +
                Text(" as completed.")
            }
            
            DocScreenshotView("doc_work_completed")
            
            DocCollapseView("Settings") {
                DocScreenshotView("doc_work_form")
            }
            
            DocHeaderView("Small Tasks")
            
            DocTextView {
                Text("Every day, I spend 30 minutes on small tasks. Like personal matters, housework, etc.")
            }
            
            DocTextView {
                Text("I just tap ") +
                Text("Small Tasks")
                    .docTextGreenSemiBold() +
                Text(" and do these tasks.") +
                Text(" After 30 minutes, the activity will be complete.")
            }
            
            DocScreenshotView("doc_small_tasks_progress")
            
            DocTextView {
                Text("Settings:")
            }
            
            DocScreenshotView("doc_small_tasks_form")
            
            DocHeaderView("Reading")
            
            DocTextView {
                Text("My way to read a lot: ") +
                Text("2 TIMES A DAY,")
                    .docTextGreenSemiBold() +
                Text(" I take a book and read ") +
                Text("AS LONG AS I WANT!")
                    .docTextGreenSemiBold() +
                Text(" It might be one sentence, or even an hour.")
            }
            
            DocScreenshotView("doc_reading_progress")
            
            DocTextView {
                Text("Settings:")
            }
            
            DocScreenshotView("doc_reading_form")
            
            DocHeaderView("Workout")
            
            DocTextView {
                Text("I was looking for a way to exercise every day. ") +
                Text("The most difficult is getting started. I just tap ") +
                Text("Workout")
                    .docTextGreenSemiBold() +
                Text(" (feels like I've done the first step), commute, workout, come back, shower, dinner.")
            }
            
            DocTextView {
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
                Text(" completing checklists, setting timer, etc.")
            }
            
            DocScreenshotView("doc_workout_start")
            
            DocTextView {
                Text("Settings:")
            }
            
            DocScreenshotView("doc_workout_form")
            
            DocHeaderView("Sleep")
            
            DocTextView {
                Text("I'm curious to know how much time ") +
                Text("I actually")
                    .docTextGreenSemiBold() +
                Text(" spend sleeping.")
            }
            
            DocTextView {
                Text("Before I go to bed, I press ") +
                Text("Sleep.")
                    .docTextGreenSemiBold() +
                Text(" In the morning, I see how much time I spent.")
            }
            
            DocTextView {
                Text("During the day I try to complete all activities, it’s frustrating if one of them always remains uncompleted. So ") +
                Text("Sleep always completed.")
                    .docTextGreenSemiBold()
            }
            
            DocScreenshotView("doc_sleep_start")
            
            DocTextView {
                Text("Settings:")
            }
            
            DocScreenshotView("doc_sleep_form")
            
            DocHeaderView("Free Time")
            
            DocTextView {
                Text("I use ") +
                Text("Free Time")
                    .docTextGreenSemiBold() +
                Text(" for activities I don't need to track, like eating, walking, meeting, etc.")
            }
            
            DocScreenshotView("doc_free_time_start")
            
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
                Text("This way provides ") +
                Text("24/7")
                    .docTextGreenSemiBold() +
                Text(" data on how long everything takes:")
            }
            
            DocScreenshotView("doc_timer_summary")
            
            DocHeaderView("Conclusion")
            
            DocTextView {
                Text("During the day, you have to complete all activities so they look like this:")
            }
            
            DocScreenshotView("doc_activities_evening")
            
            DocTextView {
                Text("The app comes with the same activities and settings.") +
                Text(" You can use this setup.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("My advice:")
                    .docTextBlueSemiBold()
            }
            
            DocTextView {
                Text("1. Self-improvement is an endless series of disappointments. ") +
                Text("Please accept this.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("2. Unexpected things happen every day. ") +
                Text("IT'S OKAY")
                    .docTextGreenSemiBold() +
                Text(" if you can't do some activity today.") +
                Text(" For example, if I can't do my workout today, I mark it ") +
                Text("AS COMPLETED")
                    .docTextGreenSemiBold() +
                Text(" and move on.")
            }
            
            DocTextView {
                Text("3. Create activities only for what is ") +
                Text("important to you:")
                    .docTextGreenSemiBold() +
                Text(" sport, reading, music, etc. ") +
                Text("DO NOT")
                    .docTextRedSemiBold() +
                Text(" create activities for commute, eating, etc.")
            }
            
            Divider()
                .fillMaxWidth()
                .frame(height: 1)
                .background(.separator)
            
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
    }
}
