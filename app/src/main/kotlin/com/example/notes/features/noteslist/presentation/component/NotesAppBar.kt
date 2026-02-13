package com.example.notes.features.noteslist.presentation.component

import androidx.compose.runtime.Composable

@Composable
fun NotesAppBar(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    onSettingsClick: () -> Unit
) {
    NotesTopBar(
        search = searchQuery,
        onSearchChange = onSearchChange,
        onSettingsClick = onSettingsClick
    )
}
