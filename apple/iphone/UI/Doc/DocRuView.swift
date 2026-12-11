import SwiftUI
import MessageUI
import shared

struct DocRuView: View {
    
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
                    
                    Text("Пожалуйста, ПРОЧИТАЙТЕ ЭТО!")
                        .docTextForceText()
                        .textAlign(.leading)
                        .padding(.top, 16)
                    
                    Text("Тут только САМОЕ ВАЖНОЕ!")
                        .docTextForceText()
                        .textAlign(.leading)
                        .padding(.top, 16)
                    
                    Text("Займет 5 минут!")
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
                Text("Я делаю это приложение чтобы помочь себе двигаться к своим целям.")
            }
            
            DocTextView {
                Text("Например:\n")
                    .docTextGreenSemiBold() +
                Text("- читать каждый день,\n") +
                Text("- заниматься спортом каждый день,\n") +
                Text("- ничего не забывать,\n") +
                Text("- идти к долгосрочным целям.")
            }
            
            DocTextView {
                Text("Сейчас покажу как это работает.")
            }
            
            DocHeaderView("Активности")
            
            DocTextView {
                Text("Утром приложение выглядит так:")
            }
            
            DocScreenshotView("doc_activities_morning", width: .infinity)
            
            DocTextView {
                Text("За день должно стать таким:")
            }
            
            DocScreenshotView("doc_activities_evening", width: .infinity)
            
            DocTextView {
                Text("Пройдем по каждой ") +
                Text("АКТИВНОСТИ:")
                    .docTextGreenSemiBold()
            }
            
            DocHeaderView("Утро (Morning)")
            
            DocTextView {
                Text("Как только проснусь, нажимаю на ") +
                Text("Morning.")
                    .docTextGreenSemiBold() +
                Text(" Вижу ") +
                Text("ТАЙМЕР")
                    .docTextGreenSemiBold() +
                Text(" и ") +
                Text("СПИСОК:")
                    .docTextGreenSemiBold()
            }
            
            DocScreenshotView("doc_morning_start")
            
            DocTextView {
                Text("Мне нужно два часа на утренние дела. ") +
                Text("Таймер")
                    .docTextGreenSemiBold() +
                Text(" помогает не тратить больше, ") +
                Text("список")
                    .docTextGreenSemiBold() +
                Text(" - ничего не забыть.")
            }
            
            DocTextView {
                Text("Когда закончу, ") +
                Text("Morning")
                    .docTextGreenSemiBold() +
                Text(" станет выполненным:")
            }
            
            DocScreenshotView("doc_morning_completed")
            
            DocTextView {
                Text("Чтобы ") +
                Text("Morning")
                    .docTextGreenSemiBold() +
                Text(" работал таким способом, его надо настроить:")
            }
            
            DocScreenshotView("doc_morning_form")
            
            DocHeaderView("Работа (Work)")
            
            DocTextView {
                Text("На работе я должен учитывать рабочие часы, поэтому таймер показывает не обратный отчет а ") +
                Text("ОБЩЕЕ ВРЕМЯ")
                    .docTextGreenSemiBold() +
                Text(" на работе за сегодня.")
            }
            
            DocTextView {
                Text("В конце рабочего дня я учитываю время и отмечаю ") +
                Text("работу")
                    .docTextGreenSemiBold() +
                Text(" выполненной:")
            }
            
            DocScreenshotView("doc_work_completed")
            
            DocCollapseView("Настройки") {
                DocScreenshotView("doc_work_form")
            }
            
            DocHeaderView("Мелкие дела (Small Tasks)")
            
            DocTextView {
                Text("Каждый день я выделяю 30 минут на мелкие дела. Например личные или дела по дому.")
            }
            
            DocTextView {
                Text("Я нажимаю ") +
                Text("Small Tasks")
                    .docTextGreenSemiBold() +
                Text(" и делаю их.") +
                Text(" Через 30 минут активность станет выполенной.")
            }
            
            DocScreenshotView("doc_small_tasks_progress")
            
            DocCollapseView("Настройки") {
                DocScreenshotView("doc_small_tasks_form")
            }
            
            DocHeaderView("Чтение")
            
            DocTextView {
                Text("Мой способ много читать: ") +
                Text("ДВА РАЗА")
                    .docTextGreenSemiBold() +
                Text(" в день беру книгу и читаю ") +
                Text("СКОЛЬКО ЗАХОЧУ!")
                    .docTextGreenSemiBold() +
                Text(" Могу один абзац, могу целый час.")
            }
            
            DocScreenshotView("doc_reading_progress")
            
            DocCollapseView("Настройки") {
                DocScreenshotView("doc_reading_form")
            }
            
            DocHeaderView("Спорт (Workout)")
            
            DocTextView {
                Text("Я искал способ заниматься спортом каждый день. ") +
                Text("Самое сложное - это начать. По этому просто нажимаю на ") +
                Text("Workout")
                    .docTextGreenSemiBold() +
                Text(" (ощущается что я сделал первый шаг), собираюсь, еду на тренировку, делаю ее, возвращаюсь, душ, ужин.")
            }
            
            DocTextView {
                Text("МНЕ НЕ ВАЖНО")
                    .docTextRedSemiBold() +
                Text(" отслеживать каждый из этапов. ") +
                Text("МНЕ ВАЖНО")
                    .docTextGreenSemiBold() +
                Text(" заниматься спортом каждый день.")
            }
            
            DocTextView {
                Text("Я НЕ ЗАСТАВЛЯЮ СЕБЯ")
                    .docTextRedSemiBold() +
                Text(" заполнять список, устанавливать таймер и т.д.")
            }
            
            DocScreenshotView("doc_workout_start")
            
            DocCollapseView("Настройки") {
                DocScreenshotView("doc_workout_form")
            }
            
            DocHeaderView("Сон (Sleep)")
            
            DocTextView {
                Text("Мне интересно сколько я ") +
                Text("реально")
                    .docTextGreenSemiBold() +
                Text(" трачу на сон.")
            }
            
            DocTextView {
                Text("Перед тем как ложусь спать я нажимаю на ") +
                Text("Sleep.")
                    .docTextGreenSemiBold() +
                Text(" Утром вижу сколько прошло времени.")
            }
            
            DocTextView {
                Text("Я стараюсь выполнить все активности, неприятно если до конца дня одна остается невыполненной. Поэтому ") +
                Text("Sleep всегда выполнен.")
                    .docTextGreenSemiBold()
            }
            
            DocScreenshotView("doc_sleep_start")
            
            DocCollapseView("Настройки") {
                DocScreenshotView("doc_sleep_form")
            }
            
            DocHeaderView("Свободное время (Free Time)")
            
            DocTextView {
                Text("Free Time")
                    .docTextGreenSemiBold() +
                Text(" нужен для всего остального: еда, дорога, встречи, прогулки т.д.")
            }
            
            DocScreenshotView("doc_free_time_start")
            
            DocHeaderView("Таймер")
            
            DocTextView {
                Text("Вы могли заметить что на каждом снимке есть таймер.")
            }
            
            DocTextView {
                Text("Таймер запущен ") +
                Text("ВСЕГДА.")
                    .docTextGreenSemiBold() +
                Text(" Остановить таймер ") +
                Text("НЕЛЬЗЯ!")
                    .docTextRedSemiBold() +
                Text(" Чтобы остановить текущую активность, вам нужно начать следующую.")
            }
            
            DocTextView {
                Text("Теперь вы будете знать куда уходит ") +
                Text("ВСË ВАШЕ ВРЕМЯ 24/7:")
                    .docTextGreenSemiBold()
            }
            
            DocScreenshotView("doc_timer_summary")
            
            DocHeaderView("Итог")
            
            DocTextView {
                Text("За день вам нужно выполнить все активности чтобы они стали такими:")
            }
            
            DocScreenshotView("doc_activities_evening", width: .infinity)
            
            DocTextView {
                Text("В приложении уже настроены те же активности чтобы вам было проще начать.")
            }
            
            DocTextView {
                Text("Мои советы:")
                    .docTextBlueSemiBold()
            }
            
            DocTextView {
                Text("1. Работа над собой это бесконечные разочарования. ") +
                Text("Примите это.")
                    .docTextGreenSemiBold()
            }
            
            DocTextView {
                Text("2. В жизни все идет не по плану. ") +
                Text("Это нормально")
                    .docTextGreenSemiBold() +
                Text(" если сегодня не получается выполнить какую-то активность.") +
                Text(" Например, если не могу сходить на тренировку, я сразу отмечаю ее ") +
                Text("выполненной")
                    .docTextGreenSemiBold() +
                Text(" и иду дальше.")
            }
            
            DocTextView {
                Text("3. Создавайте активности только для того что ") +
                Text("важно для вас:")
                    .docTextGreenSemiBold() +
                Text(" спорт, чтение, музыка и т.д. ") +
                Text("НЕ НАДО")
                    .docTextRedSemiBold() +
                Text(" активностей для еды, дороги и т.д.")
            }
            
            Divider()
                .fillMaxWidth()
                .frame(height: 1)
                .background(.separator)
            
            DocTextView {
                Text("Рад получить ваши отзывы и вопросы - ") +
                // U+00A0 to prevent line break.
                // mailto:.. is a fallback.
                Text("[задать\u{00A0}вопрос.](mailto:ivan@timeto.me)")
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
                    Text("Всего наилучшего,\n") +
                    Text("[Ivan](https://github.com/Medvedev91)")
                        .underline()
                        .docTextBlueSemiBold()
                }
                .padding(.leading, H_PADDING)
            }
            .padding(.top, 4)
            .padding(.bottom, 36)
            .listRowSeparator(.hidden)
            
            Text("Начать")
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
