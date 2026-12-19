package me.timeto.app.ui.air

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.LocalTextStyle
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import me.timeto.app.ui.HStack
import me.timeto.app.ui.H_PADDING
import me.timeto.app.ui.H_PADDING_HALF
import me.timeto.app.ui.ZStack
import me.timeto.app.ui.c
import me.timeto.app.ui.form.form__itemMinHeight
import me.timeto.app.ui.header.Header__buttonFontSize
import me.timeto.app.ui.header.Header__titleFontWeight
import me.timeto.app.ui.navigation.LocalNavigationFs
import me.timeto.app.ui.navigation.LocalNavigationLayer
import me.timeto.app.ui.roundedShape
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun AirNameDialog(
    title: String,
    initName: String,
    placeholder: String,
    emptyNameErrorText: String,
    buttonText: String,
    onSave: (name: String) -> Unit,
) {

    val navigationFs = LocalNavigationFs.current
    val navigationLayer = LocalNavigationLayer.current

    // region Input

    val textField = remember {
        mutableStateOf(TextFieldValue(initName, TextRange(initName.length)))
    }
    val text: String =
        textField.value.text
    val focusRequester =
        remember { FocusRequester() }

    Text(
        text = title,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, start = 8.dp, bottom = 8.dp),
        color = c.white,
        fontSize = 22.sp,
        fontWeight = FontWeight.SemiBold,
    )

    BasicTextField(
        value = textField.value,
        onValueChange = { newValue ->
            textField.value = newValue
        },
        modifier = Modifier
            .focusRequester(focusRequester),
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Words,
            imeAction = ImeAction.Done,
        ),
        cursorBrush = SolidColor(c.blue),
        textStyle = LocalTextStyle.current.copy(
            color = c.text,
            fontSize = 16.sp,
        ),
        decorationBox = { innerTextField ->
            ZStack(
                modifier = Modifier
                    .fillMaxWidth()
                    .sizeIn(minHeight = form__itemMinHeight)
                    .padding(all = H_PADDING_HALF),
                contentAlignment = Alignment.CenterStart,
            ) {
                if (text.isEmpty()) {
                    Text(
                        text = placeholder,
                        style = LocalTextStyle.current.copy(
                            color = c.text.copy(alpha = 0.3f),
                            fontSize = 16.sp
                        )
                    )
                }
                innerTextField()
            }
        },
    )

    // endregion

    HStack(
        Modifier
            .fillMaxWidth()
            .padding(top = H_PADDING),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically,
    ) {

        Text(
            text = buttonText,
            modifier = Modifier
                .clip(roundedShape)
                .background(c.green)
                .clickable {
                    val validatedText: String =
                        text.trim()
                    if (validatedText.isBlank()) {
                        navigationFs.alert(emptyNameErrorText)
                        return@clickable
                    }
                    onSave(validatedText)
                    navigationLayer.close()
                }
                .padding(
                    horizontal = 12.dp,
                    vertical = 4.dp,
                ),
            color = c.text,
            fontSize = Header__buttonFontSize,
            fontWeight = Header__titleFontWeight,
        )
    }

    // Auto-Focus
    LaunchedEffect(Unit) {
        delay(100.milliseconds) // Otherwise does not work for dialogs
        focusRequester.requestFocus()
    }
}
