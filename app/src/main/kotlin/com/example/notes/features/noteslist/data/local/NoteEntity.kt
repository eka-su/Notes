package com.example.notes.features.noteslist.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String,

    val content: String,

    //Время создания / изменения
    val createdAt: Long,

    val tagId: Int,

    //Цвет карточки
    val color: Int
)