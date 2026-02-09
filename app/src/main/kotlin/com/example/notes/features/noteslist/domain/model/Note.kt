package com.example.notes.features.noteslist.domain.model

data class Note(
    val id: Int,
    val title: String,
    val content: String,
    val createdAt: Long,
    val tagId: Int,
    val color: Int
)