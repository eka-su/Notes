package com.example.notes.features.noteedit.domain.usecase

import com.example.notes.features.noteedit.data.local.NoteDraft
import com.example.notes.features.noteedit.domain.repository.NoteEditRepository
import kotlinx.coroutines.flow.Flow

class GetDraftUseCase(
    private val repository: NoteEditRepository
) {
    operator fun invoke(): Flow<NoteDraft> =
        repository.getDraft()
}
