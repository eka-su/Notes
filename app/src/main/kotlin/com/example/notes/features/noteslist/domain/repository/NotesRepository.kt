package com.example.notes.features.noteslist.domain.repository

import com.example.notes.features.noteslist.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface NotesRepository {

    fun getNotes(): Flow<List<Note>>

    suspend fun getNoteById(id: Int): Note?

    suspend fun saveNote(note: Note)

    suspend fun deleteNote(note: Note)
}