package me.timeto.app.ui.header

import androidx.compose.ui.graphics.Color

data class HeaderActionButton(
    val text: String,
    val isEnabled: Boolean,
    val color: Color? = null,
    val onClick: () -> Unit,
)
