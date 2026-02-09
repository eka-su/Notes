package com.example.notes.features.noteslist.domain.usecase

import com.example.notes.features.noteslist.domain.model.Note
import com.example.notes.features.noteslist.domain.repository.NotesRepository

class SaveNoteUseCase(
    private val repository: NotesRepository
) {
    suspend operator fun invoke(note: Note) {
        repository.saveNote(note)
    }
}