package com.example.notes.features.noteedit.presentation.component

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.notes.R
import com.example.notes.core.navigation.Router
import com.example.notes.features.noteedit.presentation.viewmodel.NoteEditViewModel
@Composable
fun TopBar(
    viewModel: NoteEditViewModel,
    readOnly: Boolean,
    router: Router
) {
    val isDarkTheme = isSystemInDarkTheme()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 60.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // кнопка назад
        BackButton(viewModel = viewModel, readOnly = readOnly, router = router, isDarkTheme = isDarkTheme)

        // режим чтения/редактирования
        Row(verticalAlignment = Alignment.CenterVertically) {
            EditModeToggleButton(viewModel = viewModel, readOnly = readOnly, isDarkTheme = isDarkTheme)

            // кнопка сохранения, только в режиме редактирования
            if (!readOnly) {
                SaveButton(viewModel = viewModel, router = router, isDarkTheme = isDarkTheme)
            }
        }
    }
}

@Composable
fun BackButton(
    viewModel: NoteEditViewModel,
    readOnly: Boolean,
    router: Router,
    isDarkTheme: Boolean
) {
    IconButton(
        onClick = {
            if (!readOnly) viewModel.saveDraft()
            router.back()
        },
        modifier = Modifier.offset(x = (-12).dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_back),
            contentDescription = "Назад",
            modifier = Modifier.size(30.dp),
            tint = if (isDarkTheme) Color.White else Color.Black
        )
    }
}

@Composable
fun EditModeToggleButton(
    viewModel: NoteEditViewModel,
    readOnly: Boolean,
    isDarkTheme: Boolean
) {
    IconButton(
        onClick = {
            if (!readOnly) viewModel.saveDraft()
            viewModel.setReadOnly(!readOnly)
        },
        modifier = Modifier.offset(x = 0.dp)
    ) {
        Icon(
            painter = painterResource(
                id = if (readOnly) R.drawable.ic_edit else R.drawable.ic_read
            ),
            contentDescription = if (readOnly) "Только чтение" else "Редактирование",
            modifier = Modifier.size(30.dp),
            tint = if (isDarkTheme) Color.White else Color.Black
        )
    }
}

@Composable
fun SaveButton(
    viewModel: NoteEditViewModel,
    router: Router,
    isDarkTheme: Boolean
) {
    IconButton(
        onClick = {
            viewModel.saveNote { router.openNotesList() }
        },
        modifier = Modifier.offset(x = 12.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_save),
            contentDescription = "Сохранить",
            modifier = Modifier.size(30.dp),
            tint = if (isDarkTheme) Color.White else Color.Black
        )
    }
}

