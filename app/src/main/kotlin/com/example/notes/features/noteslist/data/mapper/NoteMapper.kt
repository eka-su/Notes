package com.example.notes.features.noteslist.data.mapper

import com.example.notes.features.noteslist.data.local.NoteEntity
import com.example.notes.features.noteslist.domain.model.Note

fun NoteEntity.toDomain(): Note =
    Note(
        id = id,
        title = title,
        content = content,
        createdAt = createdAt,
        tagId = tagId,
        color = color
    )

fun Note.toEntity(): NoteEntity =
    NoteEntity(
        id = id,
        title = title,
        content = content,
        createdAt = createdAt,
        tagId = tagId,
        color = color
    )