package com.example.notes.features.noteedit.domain.usecase

import com.example.notes.features.noteedit.data.local.NoteDraft
import com.example.notes.features.noteedit.domain.repository.NoteEditRepository

class SaveDraftUseCase(
    private val repository: NoteEditRepository
) {
    suspend operator fun invoke(draft: NoteDraft) {
        repository.saveDraft(draft)
    }
}


