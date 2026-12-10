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

fun LazyListScope.DocEnView(
    vm: DocVm,
    state: DocVm.State,
) {

    item {

        DocForceTextView(
            text = "Please, READ THIS!",
            modifier = Modifier
                .padding(top = 20.dp),
        )

        DocForceTextView(
            text = "Only THE MOST IMPORTANT here!",
        )

        DocForceTextView(
            text = "Will take 5 minutes!",
        )

        DocSeparatorView()
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("I built this app to help myself follow my goals.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendGreenSemiBold("Examples:\n")
                append("- read every day,\n")
                append("- exercise every day,\n")
                append("- not to forget anything,\n")
                append("- follow my long-term goals.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Let me show how it works.")
            }
        )
    }

    item {

        DocHeaderView("Activities")

        DocTextView(
            buildAnnotatedString {
                append("In the morning, the app looks like this:")
            }
        )

        DocScreenshotView(R.drawable.doc_activities_morning)
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("During the day, I have to turn it into this:")
            }
        )

        DocScreenshotView(R.drawable.doc_activities_evening)
    }

    item {

        DocTextView(
            buildAnnotatedString {
                append("Let's look at every ")
                docAppendGreenSemiBold("ACTIVITY:")
            }
        )
    }

    item {

        DocHeaderView("Morning")

        DocTextView(
            buildAnnotatedString {
                append("Right after waking up, I tap the ")
                docAppendGreenSemiBold("Morning")
                append(" activity. I see ")
                docAppendGreenSemiBold("TIMER")
                append(" and ")
                docAppendGreenSemiBold("CHECKLIST:")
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
                append("I need two hours for morning routine. ")
                docAppendGreenSemiBold("Timer")
                append(" helps me limit the time, ")
                docAppendGreenSemiBold("checklist")
                append(" - don't forget anything.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Once I finish, ")
                docAppendGreenSemiBold("Morning")
                append(" will be marked as complete:")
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
                append("To make ")
                docAppendGreenSemiBold("Morning")
                append(" works this way, you have to set up two options:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_morning_form,
            fraction = 0.7f,
        )
    }

    item {

        DocHeaderView("Work")

        DocTextView(
            buildAnnotatedString {
                append("At work, I have to track my working hours, so instead of a countdown, the timer shows the ")
                docAppendGreenSemiBold("TOTAL TIME")
                append(" I've worked today.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("At the end of the workday, I track my time and mark ")
                docAppendGreenSemiBold("Work")
                append(" as completed.")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_work_completed,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocCollapseView(
            text = "Settings",
            content = {
                DocScreenshotView(
                    resId = R.drawable.doc_work_form,
                    fraction = 0.7f,
                )
            },
        )
    }

    item {

        DocHeaderView("Small Tasks")

        DocTextView(
            buildAnnotatedString {
                append("Every day, I spend 30 minutes on small tasks. Like personal matters, housework, etc.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("I just tap ")
                docAppendGreenSemiBold("Small Tasks")
                append(" and do these tasks.")
                append(" After 30 minutes, the activity will be complete.")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_small_tasks_progress,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocCollapseView(
            text = "Settings",
            content = {
                DocScreenshotView(
                    resId = R.drawable.doc_small_tasks_form,
                    fraction = 0.7f,
                )
            },
        )
    }

    item {

        DocHeaderView("Reading")

        DocTextView(
            buildAnnotatedString {
                append("My way to read a lot: ")
                docAppendGreenSemiBold("2 TIMES A DAY,")
                append(" I take a book and read ")
                docAppendGreenSemiBold("AS LONG AS I WANT!")
                append(" It might be one sentence, or even an hour.")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_reading_progress,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )

        DocCollapseView(
            text = "Settings",
            content = {
                DocScreenshotView(
                    resId = R.drawable.doc_reading_form,
                    fraction = 0.7f,
                )
            },
        )
    }

    item {

        DocHeaderView("Workout")

        DocTextView(
            buildAnnotatedString {
                append("I was looking for a way to exercise every day. ")
                append("The most difficult is getting started. I just tap ")
                docAppendGreenSemiBold("Workout")
                append(" (feels like I've done the first step), commute, workout, come back, take a shower, have dinner.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendRedSemiBold("I DO NOT")
                append(" care about tracking every single step, but ")
                docAppendGreenSemiBold("I CARE")
                append(" I do workout every day.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendRedSemiBold("I DO NOT FORCE MYSELF")
                append(" completing checklists, setting timer, etc.")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_workout_start,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocCollapseView(
            text = "Settings",
            content = {
                DocScreenshotView(
                    resId = R.drawable.doc_workout_form,
                    fraction = 0.7f,
                )
            },
        )
    }

    item {

        DocHeaderView("Sleep")

        DocTextView(
            buildAnnotatedString {
                append("I'm curious to know how much time ")
                docAppendGreenSemiBold("I actually")
                append(" spend sleeping.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Before I go to bed, I press ")
                docAppendGreenSemiBold("Sleep.")
                append(" In the morning, I see how much time has passed.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("Since during the day I try to mark all activities as completed, it’s really frustrating that one of them will always remain uncompleted. So ")
                docAppendGreenSemiBold("Sleep always completed.")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_sleep_start,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocCollapseView(
            text = "Settings",
            content = {
                DocScreenshotView(
                    resId = R.drawable.doc_sleep_form,
                    fraction = 0.7f,
                )
            },
        )
    }

    item {

        DocHeaderView("Free Time")

        DocTextView(
            buildAnnotatedString {
                append("I use ")
                docAppendGreenSemiBold("Free Time")
                append(" for activities I don't need to track, like eating, walking, meeting, etc.")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_free_time_start,
            fraction = 0.7f,
            innerPadding = 4.dp,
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
                append("This way provides ")
                docAppendGreenSemiBold("24/7")
                append(" data on how long everything takes:")
            }
        )

        DocScreenshotView(
            resId = R.drawable.doc_timer_summary,
            fraction = 0.7f,
            innerPadding = 4.dp,
        )
    }

    item {

        DocHeaderView("Conclusion")

        DocTextView(
            buildAnnotatedString {
                append("During the day, you have to complete all activities so they look like this:")
            },
        )

        DocScreenshotView(R.drawable.doc_activities_evening)

        DocTextView(
            buildAnnotatedString {
                append("The app comes with the same activities and settings.")
                docAppendGreenSemiBold(" You can use this setup.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                docAppendBlueSemiBold("My advice:")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("1. Self-improvement is an endless series of disappointments. ")
                docAppendGreenSemiBold("Please accept this.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("2. Unexpected things happen every day. ")
                docAppendGreenSemiBold("IT'S OKAY")
                append(" if you can't do some activity today.")
                append(" For example, if I can't do my workout today, I mark it ")
                docAppendGreenSemiBold("AS COMPLETED")
                append(" and move on.")
            }
        )

        DocTextView(
            buildAnnotatedString {
                append("3. Create activities only for what is ")
                docAppendGreenSemiBold("important to you:")
                append(" sport, reading, music, etc. ")
                docAppendRedSemiBold("DO NOT")
                append(" create activities for commute, eating, etc.")
            }
        )
    }

    item {

        DocSeparatorView()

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
