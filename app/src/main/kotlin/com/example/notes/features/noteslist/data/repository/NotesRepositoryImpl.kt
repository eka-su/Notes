package com.example.notes.features.noteslist.data.repository

import com.example.notes.features.noteslist.data.local.NotesDao
import com.example.notes.features.noteslist.data.mapper.toDomain
import com.example.notes.features.noteslist.data.mapper.toEntity
import com.example.notes.features.noteslist.domain.model.Note
import com.example.notes.features.noteslist.domain.repository.NotesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NotesRepositoryImpl(
    private val notesDao: NotesDao
) : NotesRepository {

    override fun getNotes(): Flow<List<Note>> =
        notesDao.getAllNotes()
            .map { entities ->
                entities.map { it.toDomain() }
            }

    override suspend fun getNoteById(id: Int): Note? =
        notesDao.getNoteById(id)?.toDomain()

    override suspend fun saveNote(note: Note) {
        notesDao.insertNote(note.toEntity())
    }

    override suspend fun deleteNote(note: Note) {
        notesDao.deleteNote(note.toEntity())
    }
}