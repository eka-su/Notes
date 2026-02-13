package com.example.notes.features.noteedit.presentation.viewmodel

data class NoteEditState(
    val title: String = "",
    val content: String = "",
    val tagId: Int? = null,
    val isTagDropdownExpanded: Boolean = false,
    val readOnly: Boolean = false,
    val isEditingExisting: Boolean = false,
)
