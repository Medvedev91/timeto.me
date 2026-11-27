package me.timeto.app.ui.doc

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import me.timeto.app.R
import me.timeto.app.askAQuestion
import me.timeto.app.ui.HStack
import me.timeto.app.ui.H_PADDING
import me.timeto.app.ui.ZStack
import me.timeto.app.ui.c
import me.timeto.app.ui.navigation.LocalNavigationLayer
import me.timeto.app.ui.roundedShape
import me.timeto.shared.vm.doc.DocVm

fun LazyListScope.DocRuView(
    vm: DocVm,
    state: DocVm.State,
    forceRead: Boolean,
) {

    if (forceRead) {
        item {

            DocForceTextView(
                text = "Пожалуйста, НЕ ПРОЛИСТЫВАЙТЕ!",
                modifier = Modifier
                    .padding(top = 20.dp),
            )

            DocForceTextView(
                text = "Я сделал всё чтобы вам было проще начать.",
            )

            DocSeparatorView()
        }
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Я делаю это приложение чтобы помочь себе двигаться к своим целям.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("Например:\n")
                append("- читать каждый день,\n")
                append("- заниматься спортом каждый день,\n")
                append("- заниматься музыкой каждый день,\n")
                append("- ничего не забывать,\n")
                append("- идти к долгосрочным целям.")
            }
        )

        // todo
        /*
        DocTextView(
            buildAnnotatedString {
                append("Мне ")
                docAppendRedSemiBold("НЕ ВАЖНО")
                append(" учитывать время или следить сколько я трачу впустую, ")
                docAppendGreenSemiBold("МНЕ ВАЖНО")
                append(" двигаться к своим целям!")
            }
        )
        */

        DocTextView(
            buildAnnotatedString {
//                append("Сейчас, на своем примере, я расскажу как сделать приложение частью своей жизни.")
                append("Сейчас, на своем примере, я покажу как приложение мне в этом помогает.")
            }
        )

        /*
        DocSeparatorView()

        DocTextView(
            buildAnnotatedString {
                docAppendBlueSemiBold("ВАЖНО!")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Главное - это ваша жизнь и ваши цели а не красивые графики в приложении!")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Поставьте цели, например у меня это ежедневные чтение, музыка, спорт.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Не бойтесь \"странных\" решений, если они ведут к цели - используйте. Я покажу это на своих примерах.")
            }
        )
        */
    }

    item {

        DocHeaderView("Активности")

        DocTextView(
            buildAnnotatedString {
                append("Первое что нужно сделать - ")
                docAppendGreenSemiBold("НАСТРОИТЬ АКТИВНОСТИ.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Так выглядят ")
                docAppendGreenSemiBold("МОИ АКТИВНОСТИ")
                append(" утром, как только проснусь:")
            }
        )

        DocScreenshotView(R.drawable.doc_activities_morning)
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("В течении дня они должны стать такими:")
            }
        )

        DocScreenshotView(R.drawable.doc_activities_evening)
    }

    item {

        // todo
        /*
        DocTextView(
            buildAnnotatedString {
                append("I ")
                docAppendGreenSemiBold("ONLY")
                append(" create activities to follow my ")
                docAppendGreenSemiBold("REAL-LIFE")
                append(" goals. I ")
                docAppendRedSemiBold("DO NOT")
                append(" create activities just to track, like commute, eating, etc.")
            }
        )
        */

        DocTextView(
            buildAnnotatedString {
                append("Каждая активность имеет ")
                docAppendGreenSemiBold("ПРАКТИЧЕСКИЙ")
                append(" смысл. Я ")
                docAppendRedSemiBold("НЕ СОЗДАЮ")
                append(" активностей просто чтобы отслеживать время, например на приём пищи, дорогу и т.д.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Сейчас я покажу как использую каждую из активностей.")
            }
        )
    }

    item {

        DocHeaderView("Утро (Morning)")

        DocTextView(
            buildAnnotatedString {
                append("Как только проснусь, я нажимаю на ")
                docAppendGreenSemiBold("Morning.")
                append(" Вот что я вижу:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_morning_start,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Два важных момента: ")
                docAppendGreenSemiBold("ТАЙМЕР")
                append(" и ")
                docAppendGreenSemiBold("СПИСОК.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("ТАЙМЕР")
                append(" помогает мне укладываться во время. Я задаю два часа на утренние дела, этого достаточно чтобы все сделать в спокойном режиме, но я не должен тратить больше.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("СПИСОК")
                append(" помогает мне ничего не забыть. Я просто делаю задачу за задачей.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Как только я выполню все задачи из списка, ")
                docAppendGreenSemiBold("Morning")
                append(" будет отмечен как выполненный:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_morning_completed,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Чтобы ")
                docAppendGreenSemiBold("Morning")
                append(" работал таким способом, его нужно настроить:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_morning_form,
            fraction = 0.7f,
        )
    }

    item {

        DocHeaderView("Спорт (Workout)")

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("Спорт")
                append(" работает совсем ")
                docAppendGreenSemiBold("ПО ДРУГОМУ.")
                append(" Как только я нажимаю на ")
                docAppendGreenSemiBold("Workout,")
                append(" я вижу это:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_workout_start,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Два различия:")
                docAppendGreenSemiBold("\n1. Workout")
                append(" отмечен ")
                docAppendGreenSemiBold("КАК ЗАВЕРШЕННЫЙ")
                append(" даже если список ")
                docAppendRedSemiBold("НЕ ВЫПОЛНЕННЫЙ;")
                docAppendGreenSemiBold("\n2.")
                append(" Вместо таймера ")
                docAppendRedSemiBold("(ОБРАТНЫЙ ОТЧЕТ)")
                append(" мы видим секундомер ")
                docAppendGreenSemiBold("(ОТЧЕТ ОТ 00:00).")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Почему это работает именно так? Как говорил выше, для меня важен только ")
                docAppendGreenSemiBold("ПРАКТИЧЕСКИЙ")
                append(" смысл. Я занимаюсь спортом чтобы быть здоровым. ")
                append("Я должен найти способ заниматься спортом ")
                docAppendGreenSemiBold("КАЖДЫЙ ДЕНЬ.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Мы знаем, самое сложное - это начать. Я просто нажимаю на ")
                docAppendGreenSemiBold("Workout")
                append(" (ощущается будто я сделал первый шаг), потом еду на тренировку, делаю ее, возвращаюсь, принимаю душ и ужинаю.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Обычно, все это занимает до четырех часов. ")
                docAppendRedSemiBold("МНЕ НЕ ВАЖНО")
                append(" отслеживать каждый из этапов. ")
                docAppendGreenSemiBold("МНЕ ВАЖНО")
                append(" заниматься спортом каждый день.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendRedSemiBold("Я НЕ ЗАСТАВЛЯЮ СЕБЯ")
                append(" заполнять список, устанавливать таймер и т.д.")
                append(" Именно такой подход помогает мне заниматься спортом каждый день.")
            }
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Настройки:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_workout_form,
            fraction = 0.7f,
        )
    }

    item {

        DocHeaderView("Мелкие задачи (Small Tasks)")

        DocTextView(
            buildAnnotatedString {
                append("У всех нас есть мелкие задачи которые мы постоянно откладываем.")
                append(" Напиример личные дела, дела по дому и т.д.")
                append(" Каждый день ")
                docAppendGreenSemiBold("Я ЗАСТАВЛЯЮ СЕБЯ")
                append(" тратить на это 30 минут.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Я просто нажимаю ")
                docAppendGreenSemiBold("Small Tasks")
                append(" и делаю эти задачи.")
                append(" Через 30 минут активность будет отмечена как завершенная.")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_small_tasks_progress,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Настройки:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_small_tasks_form,
            fraction = 0.7f,
        )
    }

    item {

        DocHeaderView("timeto.me")

        DocTextView(
            buildAnnotatedString {
                append("Как разработчик ")
                docAppendGreenSemiBold("timeto.me,")
                append(" я уделяю всё своё время на этот проект.")
                append(" Показываю как это устроено.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Нажимая на ")
                docAppendGreenSemiBold("timeto.me,")
                append(" я вижу это:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_timetome_start,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Видим ")
                docAppendGreenSemiBold("ТАЙМЕР, СПИСОК")
                append(" и ")
                docAppendGreenSemiBold("ЗАДАЧИ.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Расскажу о ")
                docAppendGreenSemiBold("ЗАДАЧАХ")
                append(" позже. Пока посмотрим на ")
                docAppendGreenSemiBold("СПИСОК")
                append(" и ")
                docAppendGreenSemiBold("ТАЙМЕР.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("СПИСОК.")
                append(" Каждый день я начинаю с ответов на вопросы пользователей.")
                append(" Потом отмечаю список как ")
                docAppendGreenSemiBold("ЗАВЕРШЕННЫЙ.")
                append(" И только потом начинаю работать над проектом.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Это может показаться ")
                docAppendRedSemiBold("НЕЛОГИЧНЫМ")
                append(" что я отмечаю ")
                docAppendGreenSemiBold("timeto.me")
                append(" завершенным и только потом начинаю над ним работать.")
                append(" Но это работает в ")
                docAppendGreenSemiBold("РЕАЛЬНОЙ ЖИЗНИ.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Это работает потому что я не знаю как много времени я смогу сегодня выделить на проект,")
                append(" и будет неприятно видеть одну из активностей постоянно незавершенной.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Я не забываю о важных задачах благодаря списку, потом я работаю столько, сколько смогу.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Таким способом у меня получается идти к долгосрочным целям как разработчику ")
                docAppendGreenSemiBold("timeto.me ")
                docAppendRedSemiBold("БЕЗ")
                append(" излишних \"ритуалов\" управлением временем и задачами.")
            }
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("ТАЙМЕР.")
                append(" Я использую что-то вроде техники ")
                docAppendGreenSemiBold("ПОМОДОРО.")
                append(" Устанавливаю таймер на 45 минут, потом отдыхаю и устанавливаю таймер снова.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Как только таймер заканчивается, он становтся красным:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_timetome_overdue,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Это ")
                docAppendRedSemiBold("НЕ ЗНАЧИТ")
                append(" что я немедленно иду отдыхать.")
                append(" Иногда я хочу продолжить работать. ")
                docAppendGreenSemiBold("ДЕРЖИТЕ В УМЕ:")
                append(" самое важное это ")
                docAppendGreenSemiBold("ПРАКТИЧЕСКИЙ СМЫСЛ.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Вы можете нажать на таймер чтобы начать ")
                docAppendGreenSemiBold("ПЕРЕРЫВ:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_timetome_break,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("ЧЕСТНО,")
                append(" я не часто использую эту функцию. После отдыха я просто нажимаю на ")
                docAppendGreenSemiBold("timeto.me")
                append(" чтобы запустить новый таймер на 45 минут.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Настройки:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_timetome_form,
            fraction = 0.7f,
        )
    }

    item {

        DocHeaderView("Option1")

        DocTextView(
            buildAnnotatedString {
                withLink(LinkAnnotation.Url(url = "https://option1.io")) {
                    docAppendBlueSemiBold("option1.io")
                }
                append(" это ещё один мой личный проект.")
                append(" В нём я стараюсь улучшить работу с окнами в macOS.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Настройки такие же как у ")
                docAppendGreenSemiBold("timeto.me.")
            }
        )
    }

    item {

        DocHeaderView("Работа (Work)")

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("Работа")
                append(" это еще один особенный случай.")
                append(" Работая разработчиком мне необходимо учитывать рабочие часы. Для этого есть набор функций.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Настройки:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_work_form,
            fraction = 0.7f,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("Total Stopwatch")
                append(" делает так, чтобы таймер отображал ")
                docAppendGreenSemiBold("ОБЩЕЕ ВРЕМЯ")
                append(" потраченное на работу ")
                docAppendGreenSemiBold("ЗА СЕГОДНЯ.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Другими словами, это обычный секундомер ")
                docAppendGreenSemiBold("(ОТЧЕТ ОТ 00:00),")
                append(" но он ")
                docAppendRedSemiBold("НЕ")
                append(" стартует каждый раз с ")
                docAppendRedSemiBold("00:00,")
                append(" а продолжается с момента завершения.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Таким способом я всегда вижу сколько времени ушло сегодня на работу.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Ещё одна функция, это добавление заметок для текущей задачи:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_work_note,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Нажав на кнопку редактирования, вы можете добавить заметку для задачи над которой работаете.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Потом, в истории, можно смотреть сколько времени было потрачено на каждую из задач:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_work_history,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Если вы ")
                docAppendGreenSemiBold("СОВА,")
                append(" т.е. работаете после ")
                docAppendGreenSemiBold("24:00,")
                append(" вы можете установить ")
                docAppendGreenSemiBold("ВРЕМЯ НАЧАЛА ДЛЯ")
                append(" в настройках, чтобы правильно учитывать рабочее время.")
                append(" Я советую устанавливать за 2 часа перед тем как вы просыпаетесь, чтобы обновлять активности и списки задач.")
            }
        )
    }

    item {

        DocHeaderView("Чтение")

        DocTextView(
            buildAnnotatedString {
                append("Кто-то ставит цель - читать один час в день. Для меня это ")
                docAppendRedSemiBold("НЕ РАБОТАЕТ.")
                append(" Для себя я нашел такой способ много читать - я сделал чтение ")
                docAppendGreenSemiBold("ОТДЫХОМ!")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_reading_progress,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                append("Я нажимаю на кнопку ")
                docAppendGreenSemiBold("Чтение")
                append(" и думаю: В какой бы обстановке почитать книгу? Может приготовить какой-нибудь напиток? Или идти читать в парке? Я никуда не спешу и ")
                docAppendGreenSemiBold("НЕ ОГРАНИЧИВАЮ")
                append(" себя во времени. По желанию могу читать пять минут, а может и целый час.")
                append(" Я не обращаю внимание на таймер, для меня это ")
                docAppendGreenSemiBold("отдых!")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Таким образом, чтение для меня становится не рутиной, а возможностью отдохнуть и необычно провести время. Я только и жду возможности этим заняться.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Технически это работает как счетчик. Оптимальный для меня вариант - три раза в день.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Настройки:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_reading_form,
            fraction = 0.7f,
        )

        DocTextView(
            buildAnnotatedString {
                append("Таймер ")
                docAppendRedSemiBold("НЕ ВАЖЕН.")
            }
        )
    }

    item {

        DocHeaderView("Музыка")

        DocTextView(
            buildAnnotatedString {
                append("С музыкой всё как и с чтением. Игру на гитаре или клавишах я сделал ")
                docAppendGreenSemiBold("ОТДЫХОМ!")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_music_progress,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                append("Настройки как у ")
                docAppendGreenSemiBold("чтения:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_music_form,
            fraction = 0.7f,
        )

        DocTextView(
            buildAnnotatedString {
                append("Таймер ")
                docAppendRedSemiBold("НЕ ВАЖЕН.")
            }
        )
    }

    item {

        DocHeaderView("Свободное время (Free Time)")

        DocTextView(
            buildAnnotatedString {
                append("Я использую ")
                docAppendGreenSemiBold("Free Time")
                append(" для активностей которые не надо отслеживать, например еда, дорога, встречи, прогулки т.д.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Обратите внимание на ")
                docAppendGreenSemiBold("ТРИ")
                append(" важных момента:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_free_time_start,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("1. ВСЕГДА ЗАВЕРШЕННЫЙ.")
                append(" Нет смысла устанавливать цель.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("2. СЕКУНДОМЕР (ОТЧЕТ ОТ 00:00).")
                append(" Показывает сколько времени я уже потратил на текущую задачу.")
                append(" По сути это как напоминание если я трачу на что-то слишком много.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("3. ВЛОЖЕННЫЕ СПИСКИ.")
                append(" Список для ")
                docAppendGreenSemiBold("Free Time")
                append(" может содержать в себе что угодно.")
                append(" Например ")
                docAppendGreenSemiBold("Shopping")
                append(" содержит вложенный список со списком покупок.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Настройки:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_free_time_form,
            fraction = 0.7f,
        )
    }

    item {

        DocHeaderView("Сон (Sleep)")

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("Sleep")
                append(" еще один особенный случай:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_sleep_start,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("1. ВСЕГДА ЗАВЕРШЕН.")
                append(" Поскольку в течении дня я стараюсь отметить все активности завершенными, неприятно если одна из них всегда остается незавершенной.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("2. СЕКУНДОМЕР (ОТЧЕТ ОТ 00:00).")
                append(" Кто-то предпочитает ставить таймер для сна, например 7 часов.")
                append(" Для меня это не работает.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Я сплю столько, сколько мне сегодня требуется.")
                append(" Мне удобнее использовать секундомер чтобы видеть сколько я спал.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Настройки:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_sleep_form,
            fraction = 0.7f,
        )
    }

    item {

        DocHeaderView("Самое главное правило!")

        DocTextView(
            buildAnnotatedString {
                append("Я не верю что могу дать совет который сможет изменить вашу жизнь. Все зависит только от вас! ")
                append("Но я убедительно прошу запомнить только одно правило, ")
                docAppendRedSemiBold("БЕЗ КОТОРОГО У МЕНЯ НИЧЕГО НЕ РАБОТАЕТ:")
            }
        )

        DocForceTextView(
            text = "Правдами и неправдами старайтесь выполнить все активности как можно раньше, желательно в первой половине дня!",
        )

        DocTextView(
            buildAnnotatedString {
                append("Нужно принять что в жизни все идет не по плану. ")
                docAppendGreenSemiBold("СОВЕРШЕННО НОРМАЛЬНО")
                append(" если сегодня у меня не получается выполнить какую-то из активностей.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Например, если сегодня не смогу сходить на тренировку, или понимаю что не получится почитать, я сразу отмечаю их ")
                docAppendGreenSemiBold("ЗАВЕРШЕННЫМИ")
                append(" и стараюсь завершить оставшиеся активности.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Если я оставляю что-то на вечер, как правило это так и остается не выполненным ")
                docAppendRedSemiBold("И ВСЯ СИСТЕМА РУШИТСЯ.")
                append(" Завершите все как можно раньше, а в свободное время вы сделаете еще много полезного!")
            }
        )
    }

    item {

        DocSeparatorView()

        DocTextView(
            buildAnnotatedString {
                append("Это все что я хотел сказать про активности. ")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("По умолчанию, в приложении настроены практически те же самые активности чтобы вам было проще начать.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Теперь перейдем к другим функциям.")
            }
        )
    }

    item {

        DocHeaderView("Timer")

        DocTextView(
            buildAnnotatedString {
                append("You may notice that every screenshot has a timer.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Timer is running ")
                docAppendGreenSemiBold("ALL THE TIME.")
                append(" There is ")
                docAppendRedSemiBold("NO STOP OPTION!")
                append(" To stop the current activity, you have to start the next one.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("This way I always remember what I have to do. Also, it provides 24/7 data on how long everything takes:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_timer_summary,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocHeaderView("Tasks")

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("TASKS")
                append(" is a big part of the app.")
                append(" Let's create a task:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_tasks_field,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                append("You can select an activity for this task.")
                append(" But ")
                docAppendGreenSemiBold("HONESTLY,")
                append(" I always keep the default ")
                docAppendGreenSemiBold("Free Time:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_tasks_form,
            fraction = 0.7f,
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("Nice!")
                append(" Now you will not forget to buy fruits:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_tasks_example1,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                append("You can tap it to start a stopwatch:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_tasks_started,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                append("But ")
                docAppendGreenSemiBold("HONESTLY,")
                append(" I never tap on tasks.")
                append(" I prefer to complete the task first, then just delete it by swiping left:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_tasks_delete,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocHeaderView("Task Folders")

        DocScreenshotView(
            resId = R.drawable.doc_folders_example,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("TODAY:")
                append(" Tasks you need to do today.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("TOMORROW:")
                append(" Tasks that will be moved to ")
                docAppendGreenSemiBold("TODAY")
                append(" folder tomorrow.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Let's schedule a call with Ann for tomorrow.")
                append(" Just tap the folder and add the task:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_folders_tomorrow,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                append("If you want to move it to another folder, like ")
                docAppendGreenSemiBold("TODAY,")
                append(" swipe right and tap the folder you need:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_folders_swipe,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("CUSTOM FOLDERS:")
                append(" I use a few folders:")
                append("\n- tasks and ideas for ")
                docAppendGreenSemiBold("timeto.me;")
                append("\n- other tasks and ideas.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Sometimes I create temporary folders. For example, while I was writing this guide, I created a folder to store the ideas.")
            }
        )
    }

    item {

        DocHeaderView("Conclusion")

        DocTextView(
            buildAnnotatedString {
                append("I want to give you ")
                docAppendGreenSemiBold("TWO TIPS")
                append(" dealing with ")
                docAppendGreenSemiBold("TASKS")
                append(" that are extremely important to me:")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendRedSemiBold("NEVER KEEP ANYTHING IN MIND!")
                append(" As soon as a task or idea comes to mind, leave it to the list.")
                append(" We get really tired when we try to keep everything in mind. ")
                docAppendGreenSemiBold("TRY TO EXPERIENCE")
                append(" the feeling when you don't need to remember anything. ")
                docAppendGreenSemiBold("EVERYTHING")
                append(" in the task list.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("ADD NEW TASKS ONLY TO THE TOMORROW FOLDER.")
                append(" If I add this to ")
                docAppendGreenSemiBold("TODAY,")
                append(" it breaks my plans and overwhelms me.")
            }
        )
    }

    item {

        DocHeaderView("Notes")

        DocScreenshotView(
            resId = R.drawable.doc_notes_button,
            fraction = 0.7f,
        )

        DocTextView(
            buildAnnotatedString {
                append("I use notes to keep interesting quotes from ")
                docAppendGreenSemiBold("books")
                append(" I've read.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("You can create as many note folders as you like.")
            }
        )
    }

    item {

        DocHeaderView("Repeating Tasks")

        DocTextView(
            buildAnnotatedString {
                append("There are many repeating tasks or events that we have to remember.")
                append(" Like birthdays, recurring payments, special dates, etc.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("I have about 30, and have no idea how to keep them all in mind. ")
                docAppendGreenSemiBold("EVERYTHING IN THE APP.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("You can create any kind of repeating task:")
                append("\n- Every Day;")
                append("\n- Every N Days;")
                append("\n- Days of the Week;")
                append("\n- Days of the Month;")
                append("\n- Days of the Year.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Let's create a birthday reminder:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_repeating_form_1,
            fraction = 0.7f,
        )
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Now, on ")
                docAppendGreenSemiBold("MARCH 30,")
                append(" this task will appear in ")
                docAppendGreenSemiBold("TODAY")
                append(" folder, so you can't miss it.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("One more example: paying for internet service at the ")
                docAppendGreenSemiBold("END OF THE MONTH.")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_repeating_form_2,
            fraction = 0.7f,
        )

        DocTextView(
            buildAnnotatedString {
                append("Also, these tasks will appear on the ")
                docAppendGreenSemiBold("CALENDAR.")
            }
        )
    }

    item {

        DocHeaderView("Calendar")

        DocScreenshotView(
            resId = R.drawable.doc_calendar_button,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                append("A regular calendar where you can schedule tasks. As I mentioned, repeating tasks are also here.")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_calendar_screen,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocHeaderView("Widgets")

        DocScreenshotView(
            resId = R.drawable.doc_widget_android,
            fraction = 0.7f,
        )
    }

    item {

        DocSeparatorView()

        DocHeaderView("Let's Go")

        DocTextView(
            buildAnnotatedString {
                append("I hope my app will lead you to what matters the most in your life.")
            },
        )

        DocTextView(
            buildAnnotatedString {
                append("Please feel free to ask me any questions - ")
                withLink(
                    link = LinkAnnotation.Clickable(
                        tag = "Asc a Question",
                        styles = TextLinkStyles(
                            style = SpanStyle(
                                fontStyle = FontStyle.Normal,
                            ),
                        ),
                        linkInteractionListener = {
                            askAQuestion(state.askQuestionSubject)
                        },
                    ),
                ) {
                    docAppendBlueSemiBold("Ask")
                    append("\u00A0") // Prevent line break
                    docAppendBlueSemiBold("a")
                    append("\u00A0") // Prevent line break
                    docAppendBlueSemiBold("Question.")
                }
            },
        )

        HStack(
            modifier = Modifier
                .padding(top = 16.dp, start = H_PADDING - 1.dp),
        ) {

            Image(
                painter = painterResource(id = R.drawable.my_photo),
                modifier = Modifier
                    .size(60.dp)
                    .clip(roundedShape),
                contentDescription = "Ivan's photo",
                contentScale = ContentScale.Fit,
            )

            DocTextView(
                buildAnnotatedString {
                    append("Wish you all the best,\n")
                    withLink(LinkAnnotation.Url(url = "https://github.com/Medvedev91")) {
                        docAppendBlueSemiBold("Ivan")
                    }
                },
            )
        }

        val navigationLayer = LocalNavigationLayer.current

        Text(
            text = "Go to the App",
            modifier = Modifier
                .padding(start = H_PADDING - 1.dp, top = 60.dp, bottom = 20.dp)
                .clip(roundedShape)
                .background(c.blue)
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clickable {
                    vm.onRead()
                    navigationLayer.close()
                },
            color = c.white,
            fontWeight = FontWeight.SemiBold,
        )
    }

    item {
        ZStack(Modifier.navigationBarsPadding())
    }
}
