package me.timeto.app.ui.doc

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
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
) {

    item {

        DocForceTextView(
            text = "Пожалуйста, НЕ ПРОЛИСТЫВАЙТЕ!",
            modifier = Modifier
                .padding(top = 20.dp),
        )

        DocForceTextView(
            text = "В этом тексте только САМОЕ ВАЖНОЕ!",
        )

        DocSeparatorView()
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
                append("- ничего не забывать,\n")
                append("- идти к долгосрочным целям.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Сейчас покажу как приложение мне в этом помогает.")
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
                append("Вот ")
                docAppendGreenSemiBold("МОИ АКТИВНОСТИ")
                append(" как только проснусь:")
            }
        )

        DocScreenshotView(R.drawable.doc_activities_morning)
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("За день они должны стать такими:")
            }
        )

        DocScreenshotView(R.drawable.doc_activities_evening)
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Каждая активность имеет ")
                docAppendGreenSemiBold("ПРАКТИЧЕСКИЙ")
                append(" смысл. Я ")
                docAppendRedSemiBold("НЕ СОЗДАЮ")
                append(" активностей просто чтобы отслеживать время, например на еду, дорогу и т.д.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Сейчас покажу как их использовать.")
            }
        )
    }

    item {

        DocHeaderView("Утро (Morning)")

        DocTextView(
            buildAnnotatedString {
                append("Как только проснусь, нажимаю на ")
                docAppendGreenSemiBold("Morning.")
                append(" Вижу ")
                docAppendGreenSemiBold("ТАЙМЕР")
                append(" и ")
                docAppendGreenSemiBold("СПИСОК:")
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
                append("Мне нужно два часа на утренние дела. ")
                docAppendGreenSemiBold("Таймер")
                append(" помогает не тратить больше, ")
                docAppendGreenSemiBold("список")
                append(" - ничего не забыть.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Когда закончу, ")
                docAppendGreenSemiBold("Morning")
                append(" станет выполненным:")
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

        DocHeaderView("Работа (Work)")

        DocTextView(
            buildAnnotatedString {
                append("На работе я должен учитывать рабочие часы, поэтому ")
                docAppendGreenSemiBold("Работа")
                append(" настроена по-другому:")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Вместо обратного отчета, таймер показывает ")
                docAppendGreenSemiBold("ОБЩЕЕ ВРЕМЯ")
                append(" на работе за сегодня.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("В конце рабочего дня я учитываю время и отмечаю ")
                docAppendGreenSemiBold("работу")
                append(" выполненной:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_work_completed,
            fraction = 0.7f,
            innerPadding = 4.dp,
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

        DocHeaderView("Мелкие дела (Small Tasks)")

        DocTextView(
            buildAnnotatedString {
                append("Каждый день я выделяю 30 минут на мелкие дела. Например личные или дела по дому.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Я нажимаю ")
                docAppendGreenSemiBold("Small Tasks")
                append(" и делаю их.")
                append(" Через 30 минут активность станет выполенной.")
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

        DocHeaderView("Чтение")

        DocTextView(
            buildAnnotatedString {
                append("Чтобы много читать - я сделал чтение ")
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
                append("Я нажимаю на ")
                docAppendGreenSemiBold("Чтение,")
                append(" завариваю чай, шоколад. Никуда не спешу и ")
                docAppendGreenSemiBold("НЕ ОГРАНИЧИВАЮ")
                append(" себя во времени. Могу читать пять минут, могу час.")
                append(" Я не обращаю внимание на таймер, для меня это ")
                docAppendGreenSemiBold("отдых!")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Работает как счетчик. Оптимальный для меня вариант - два раза в день.")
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
                append("Самое сложное - это начать. Я просто нажимаю на ")
                docAppendGreenSemiBold("Workout")
                append(" (ощущается что я сделал первый шаг), потом еду на тренировку, делаю ее, возвращаюсь, принимаю душ и ужинаю.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Обычно, все это занимает до трех часов. ")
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
                append("Может показаться ")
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
                append("Технически это работает как счетчик. Оптимальный для меня вариант - два раза в день.")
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
                append("Я не верю что могу дать совет который изменит вашу жизнь. Все зависит только от вас! ")
                append("Но я убедительно прошу запомнить только одно правило ")
                docAppendRedSemiBold("БЕЗ КОТОРОГО У МЕНЯ НИЧЕГО НЕ РАБОТАЕТ:")
            }
        )

        MostImportantRule()

        DocTextView(
            buildAnnotatedString {
                append("Нужно принять что в жизни все идет не по плану. ")
                docAppendGreenSemiBold("СОВЕРШЕННО НОРМАЛЬНО")
                append(" если сегодня не получается выполнить какую-то из активностей.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Например, если сегодня я не смогу сходить на тренировку, или понимаю что не получится почитать, я сразу отмечаю их ")
                docAppendGreenSemiBold("ЗАВЕРШЕННЫМИ")
                append(" и стараюсь завершить оставшиеся активности.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Если я оставляю что-то на вечер, почти всегда это так и остается не выполненным ")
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
                append("По умолчанию, в приложении настроены те же активности чтобы вам было проще начать.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Теперь перейдем к другим функциям.")
            }
        )
    }

    item {

        DocHeaderView("Таймер")

        DocTextView(
            buildAnnotatedString {
                append("Вы могли заметить что на каждом снимке есть таймер.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Таймер запущен ")
                docAppendGreenSemiBold("ВСЕГДА.")
                append(" Остановить таймер ")
                docAppendRedSemiBold("НЕЛЬЗЯ!")
                append(" Чтобы остановить текущую активность, вам нужно начать следующую.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Теперь вы всегда помните чем должны сейчас заниматься. Еще вы будете знать куда уходит ")
                docAppendGreenSemiBold("ВСË ВАШЕ ВРЕМЯ 24/7:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_timer_summary,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocHeaderView("Задачи (Tasks)")

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("ЗАДАЧИ")
                append(" это отдельная функция.")
                append(" Давайте создадим задачу:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_tasks_field,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                append("Для задачи можно выбрать активность. Но ")
                docAppendGreenSemiBold("ЧЕСТНО,")
                append(" я всегда оставляю выбранным ")
                docAppendGreenSemiBold("Free Time:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_tasks_form,
            fraction = 0.7f,
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("Отлично! ")
                append("Теперь вы не забудете купить фрукты:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_tasks_example1,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                append("Нажатие на задачу запустит секундомер:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_tasks_started,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("ЧЕСТНО,")
                append(" я никогда не нажимаю на задачи.")
                append(" Мне удобнее выполнить задачу, а потом просто удалить смахнув ее влево:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_tasks_delete,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocHeaderView("Папки для задач")

        DocScreenshotView(
            resId = R.drawable.doc_folders_example,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("TODAY:")
                append(" Задачи, которые надо сделать сегодня.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("TOMORROW:")
                append(" Задачи, которые будут перемещены в папку ")
                docAppendGreenSemiBold("TODAY")
                append(" завтра.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Давайте запланируем звонок с Анной на завтра. ")
                append("Выбираем папку и создаем задачу:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_folders_tomorrow,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                append("Если нужно переместить задачу в другую папку, например в ")
                docAppendGreenSemiBold("TODAY,")
                append(" смахните вправо и нажмите на нужную папку:")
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
                append(" Папки которые вы можете создать сами. У меня это:")
                append("\n- задачи и идеи для ")
                docAppendGreenSemiBold("timeto.me;")
                append("\n- остальные задачи и идеи.")
            }
        )
    }

    item {

        DocHeaderView("Заметки (Notes)")

        DocScreenshotView(
            resId = R.drawable.doc_notes_button_ru,
            fraction = 0.7f,
        )

        DocTextView(
            buildAnnotatedString {
                append("Я использую заметки чтобы записывать интересные мысли и цитаты из ")
                docAppendGreenSemiBold("книг.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Вы можете создать нужные вам папки.")
            }
        )
    }

    item {

        DocHeaderView("Повторяющиеся задачи (Repeating Tasks)")

        DocTextView(
            buildAnnotatedString {
                append("У каждого есть множество повторяющихся задач которые нам нужно помнить. ")
                append("Например дни рождения, платежи за интернет, какие-то даты и т.д.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("У меня их около 30 и я не представляю как это все можно держать в голове. ")
                docAppendGreenSemiBold("ВСË В ПРИЛОЖЕНИИ.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Можно создавать разные типы повторяющихся задач:")
                append("\n- каждый день,")
                append("\n- каждые несколько дней,")
                append("\n- по дням недели,")
                append("\n- по дням мясяца,")
                append("\n- даты.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Создадим напоминание о дне рождения:")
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
                append("Теперь, каждое ")
                docAppendGreenSemiBold("30 МАРТА,")
                append(" эта задача будет добавляться в папку ")
                docAppendGreenSemiBold("TODAY.")
                append(" Вы никогда это не пропустите.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Еще один пример: оплата за интернет ")
                docAppendGreenSemiBold("В КОНЦЕ КАЖДОГО МЕСЯЦА.")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_repeating_form_2,
            fraction = 0.7f,
        )

        DocTextView(
            buildAnnotatedString {
                append("Дополнительно, эти задачи будут отображены в ")
                docAppendGreenSemiBold("КАЛЕНДАРЕ.")
            }
        )
    }

    item {

        DocHeaderView("Календарь")

        DocScreenshotView(
            resId = R.drawable.doc_calendar_button,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocTextView(
            buildAnnotatedString {
                append("Обычный календарь в который вы можете добавлять задачи.")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_calendar_screen,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocHeaderView("Виджеты")

        DocScreenshotView(
            resId = R.drawable.doc_widget_android,
            fraction = 0.7f,
        )
    }

    item {

        DocSeparatorView()

        DocHeaderView("Пора начинать!")

        DocTextView(
            buildAnnotatedString {
                append("Напоминаю самое главное правило:")
            },
        )

        MostImportantRule()

        DocTextView(
            buildAnnotatedString {
                append("Рад получить ваши отзывы и вопросы - ")
                withLink(
                    link = LinkAnnotation.Clickable(
                        tag = "Задать вопрос",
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
                    docAppendBlueSemiBold("задать")
                    append("\u00A0") // Prevent line break
                    docAppendBlueSemiBold("вопрос.")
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
                    append("Всего наилучшего,\n")
                    withLink(LinkAnnotation.Url(url = "https://github.com/Medvedev91")) {
                        docAppendBlueSemiBold("Иван")
                    }
                },
            )
        }

        val navigationLayer = LocalNavigationLayer.current

        Text(
            text = "Начать",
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

@Composable
private fun MostImportantRule() {
    DocForceTextView(
        text = "Правдами и неправдами старайтесь выполнить все активности как можно раньше, желательно в первой половине дня!",
    )
}
