package com.example.notes.features.noteedit.presentation.screen

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.notes.core.navigation.Router
import com.example.notes.features.noteedit.presentation.component.DateAndTagRow
import com.example.notes.features.noteedit.presentation.component.NoteTextField
import com.example.notes.features.noteedit.presentation.component.NoteTitleField
import com.example.notes.features.noteedit.presentation.component.TopBar
import com.example.notes.features.noteedit.presentation.viewmodel.NoteEditViewModel
import java.util.Date

@Composable
fun NoteEditScreen(viewModel: NoteEditViewModel, router: Router) {
    val state by viewModel.state.collectAsState()
    val isDarkTheme = isSystemInDarkTheme()
    val backgroundColor = if (isDarkTheme) Color(0xFF121212) else Color.White

    BackHandler {
        viewModel.saveDraft()
        router.back()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(horizontal = 22.dp)
    ) {
        Spacer(modifier = Modifier.height(18.dp))

        TopBar(
            viewModel = viewModel,
            router = router,
            readOnly = state.readOnly
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Заголовок
        NoteTitleField(
            value = state.title,
            onValueChange = viewModel::onTitleChange,
            readOnly = state.readOnly
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Дата создания и выбор тега
        DateAndTagRow(
            date = Date(),
            isDarkTheme = isDarkTheme,
            state = state,
            viewModel = viewModel,
            router = router
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Основной текст
        NoteTextField(
            value = state.content,
            onValueChange = viewModel::onContentChange,
            readOnly = state.readOnly,
            textStyle = TextStyle(
                color = if (isDarkTheme) Color.White else Color.Black,
                fontSize = 16.sp
            ),
            modifier = Modifier
                .weight(1f)
                .padding(4.dp),
        )
    }
}
