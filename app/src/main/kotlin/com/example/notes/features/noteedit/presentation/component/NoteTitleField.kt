package com.example.notes.features.noteedit.presentation.component

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NoteTitleField(value: String, onValueChange: (String) -> Unit, readOnly: Boolean) {
    val isDarkTheme = isSystemInDarkTheme()

    NoteTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        readOnly = readOnly,
        textStyle = TextStyle(
            color = if (value.isEmpty()) Color.Gray else if (isDarkTheme) Color.White else Color.Black,
            fontSize = 30.sp
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        placeholder = { Text("Название", color = Color.Gray, fontSize = 30.sp) }
    )
}
