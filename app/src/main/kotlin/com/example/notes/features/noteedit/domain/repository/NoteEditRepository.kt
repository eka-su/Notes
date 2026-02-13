package com.example.notes.features.noteedit.domain.repository

import com.example.notes.features.noteedit.data.local.NoteDraft
import kotlinx.coroutines.flow.Flow

interface NoteEditRepository {
    suspend fun saveDraft(draft: NoteDraft)
    fun getDraft(): Flow<NoteDraft>
    suspend fun clearDraft()
}