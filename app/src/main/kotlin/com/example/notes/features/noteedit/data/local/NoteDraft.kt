package com.example.notes.features.noteedit.data.local

data class NoteDraft(
    val title: String = "",
    val content: String = "",
    val tagId: Int? = null //тег не выбран
)

