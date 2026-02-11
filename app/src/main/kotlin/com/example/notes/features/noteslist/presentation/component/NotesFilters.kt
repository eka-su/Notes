package com.example.notes.features.noteslist.presentation.component

import androidx.compose.runtime.Composable
import org.threeten.bp.LocalDate

@Composable
fun NotesFilters(
    selectedDate: LocalDate?,
    today: LocalDate,
    selectedTagId: Int?,
    onDateSelected: (LocalDate) -> Unit,
    onTagSelected: (Int?) -> Unit
) {
    DateScroll(selectedDate, today, onDateSelected)
    TagsScroll(selectedTagId, onTagSelected)
}
