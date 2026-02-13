package com.example.notes.features.noteedit.domain.usecase

import com.example.notes.features.noteedit.domain.repository.NoteEditRepository


class ClearDraftUseCase(private val repository: NoteEditRepository) {
    suspend operator fun invoke() = repository.clearDraft()
}

