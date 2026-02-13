package com.example.notes.features.noteedit.presentation.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle

@Composable
fun NoteTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = TextStyle(),
    singleLine: Boolean = false,
    placeholder: @Composable (() -> Unit)? = null,
    readOnly: Boolean = false
) {
    Box(modifier) {
        if (value.isEmpty()) placeholder?.invoke()
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = singleLine,
            textStyle = textStyle,
            readOnly = readOnly,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
