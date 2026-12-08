package me.timeto.app.ui.doc

import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import me.timeto.app.ui.c

@Composable
fun DocCollapseView(
    text: String,
    content: @Composable () -> Unit,
) {

    val isExpanded = remember { mutableStateOf(false) }

    DocTextView(
        text = buildAnnotatedString {
            withStyle(style = SpanStyle(color = c.blue)) {
                append(text)
            }
        },
        modifier = Modifier.clickable {
            isExpanded.value = !isExpanded.value
        },
    )

    if (isExpanded.value)
        content()
}
