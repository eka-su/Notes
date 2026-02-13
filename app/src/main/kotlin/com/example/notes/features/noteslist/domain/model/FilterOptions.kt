package com.example.notes.features.noteslist.domain.model

import org.threeten.bp.LocalDate

data class FilterOptions(
    val searchQuery: String = "",
    val selectedTagId: Int? = null,
    val selectedDate: LocalDate? = LocalDate.now()
)