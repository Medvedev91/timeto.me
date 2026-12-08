package me.timeto.app.ui.doc

import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.buildAnnotatedString

@Composable
fun DocCollapseView(
    text: String,
    content: @Composable () -> Unit,
) {

    val isExpanded = remember { mutableStateOf(false) }

    DocTextView(
        text = buildAnnotatedString {
            docAppendBlueSemiBold(text + (if (isExpanded.value) " ▲" else " ▼"))
        },
        modifier = Modifier.clickable {
            isExpanded.value = !isExpanded.value
        },
    )

    if (isExpanded.value)
        content()
}
