package com.example.notes.features.noteedit.presentation.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.example.notes.core.navigation.Router
import com.example.notes.features.noteedit.presentation.viewmodel.NoteEditState
import com.example.notes.features.noteedit.presentation.viewmodel.NoteEditViewModel

import java.util.Date

@Composable
fun DateAndTagRow(date: Date, isDarkTheme: Boolean, state: NoteEditState, viewModel: NoteEditViewModel, router: Router) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SmartDateBadge(date = date, isDarkTheme = isDarkTheme)
        Spacer(modifier = Modifier.width(10.dp))

        TagDropdown(
            selectedTagId = state.tagId,
            isExpanded = state.isTagDropdownExpanded,
            onOpen = { viewModel.setTagDropdownExpanded(true) },
            onClose = { viewModel.setTagDropdownExpanded(false) },
            onTagSelected = { viewModel.onTagChange(it) },
            router = router
        )
    }
}
