package com.example.notes.features.noteedit.domain.usecase

import com.example.notes.features.noteslist.domain.model.Note
import com.example.notes.features.noteslist.domain.repository.NotesRepository

class GetNoteByIdUseCase(private val repository: NotesRepository) {
    suspend operator fun invoke(noteId: Int): Note? {
        return repository.getNoteById(noteId)
    }
}