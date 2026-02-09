package com.example.notes.features.noteslist.domain.usecase

import com.example.notes.features.noteslist.domain.model.Note
import com.example.notes.features.noteslist.domain.repository.NotesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch

class GetNotesUseCase(private val repository: NotesRepository) {
    operator fun invoke(): Flow<List<Note>> = repository.getNotes()
        .catch { emit(emptyList()) } //для пустой базы
}
