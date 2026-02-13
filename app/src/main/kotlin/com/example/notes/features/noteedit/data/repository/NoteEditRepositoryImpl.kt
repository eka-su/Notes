package com.example.notes.features.noteedit.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.notes.features.noteedit.data.local.NoteDraft
import com.example.notes.features.noteedit.domain.repository.NoteEditRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NoteEditRepositoryImpl(
    private val dataStore: DataStore<Preferences>
) : NoteEditRepository {

    companion object {
        private val DRAFT_TITLE = stringPreferencesKey("draft_title")
        private val DRAFT_CONTENT = stringPreferencesKey("draft_content")
        private val DRAFT_TAG = stringPreferencesKey("draft_tag")
    }

    override suspend fun saveDraft(draft: NoteDraft) {
        dataStore.edit { prefs ->
            prefs[DRAFT_TITLE] = draft.title
            prefs[DRAFT_CONTENT] = draft.content
            prefs[DRAFT_TAG] = draft.tagId?.toString() ?: ""
        }
    }

    override fun getDraft(): Flow<NoteDraft> =
        dataStore.data.map { prefs ->
            NoteDraft(
                title = prefs[DRAFT_TITLE] ?: "",
                content = prefs[DRAFT_CONTENT] ?: "",
                tagId = prefs[DRAFT_TAG]?.toIntOrNull()
            )
        }

    override suspend fun clearDraft() {
        dataStore.edit { prefs ->
            prefs.remove(DRAFT_TITLE)
            prefs.remove(DRAFT_CONTENT)
            prefs.remove(DRAFT_TAG)
        }
    }
}