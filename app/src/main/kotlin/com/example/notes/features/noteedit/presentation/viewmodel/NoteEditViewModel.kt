package com.example.notes.features.noteedit.presentation.viewmodel

import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notes.core.theme.TagBlue
import com.example.notes.core.theme.TagGreen
import com.example.notes.core.theme.TagLavender
import com.example.notes.core.theme.TagMint
import com.example.notes.core.theme.TagOrange
import com.example.notes.core.theme.TagPeach
import com.example.notes.core.theme.TagPink
import com.example.notes.core.theme.TagPurple
import com.example.notes.core.theme.TagSky
import com.example.notes.core.theme.TagYellow
import com.example.notes.features.noteedit.domain.usecase.GetNoteByIdUseCase
import com.example.notes.features.noteedit.data.local.NoteDraft
import com.example.notes.features.noteedit.domain.usecase.ClearDraftUseCase
import com.example.notes.features.noteedit.domain.usecase.GetDraftUseCase
import com.example.notes.features.noteedit.domain.usecase.SaveDraftUseCase
import com.example.notes.features.noteslist.domain.model.Note
import com.example.notes.features.noteedit.domain.usecase.SaveNoteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class NoteEditViewModel(
    private val saveDraftUseCase: SaveDraftUseCase,
    private val getDraftUseCase: GetDraftUseCase,
    private val saveNoteUseCase: SaveNoteUseCase,
    private val clearDraftUseCase: ClearDraftUseCase,
    private val getNoteByIdUseCase: GetNoteByIdUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(NoteEditState())
    val state: StateFlow<NoteEditState> = _state

    init {
        observeDraft()
    }

    //draft

    private fun observeDraft() {
        viewModelScope.launch {
            getDraftUseCase().collect { draft ->
                if (_state.value.isEditingExisting) return@collect

                _state.value = _state.value.copy(
                    title = draft.title,
                    content = draft.content,
                    tagId = draft.tagId
                )
            }
        }
    }

    private fun saveDraftInternal() {
        val current = _state.value
        viewModelScope.launch {
            saveDraftUseCase(
                NoteDraft(
                    title = current.title,
                    content = current.content,
                    tagId = current.tagId
                )
            )
        }
    }

    fun saveDraft() = saveDraftInternal()

    //edit

    fun onTitleChange(title: String) {
        _state.value = _state.value.copy(title = title)
        if (!_state.value.readOnly) saveDraftInternal()
    }

    fun onContentChange(content: String) {
        _state.value = _state.value.copy(content = content)
        if (!_state.value.readOnly) saveDraftInternal()
    }

    fun onTagChange(tagId: Int?) {
        _state.value = _state.value.copy(
            tagId = tagId,
            isTagDropdownExpanded = false
        )
        if (!_state.value.readOnly) saveDraftInternal()
    }

    fun setTagDropdownExpanded(expanded: Boolean) {
        _state.value = _state.value.copy(isTagDropdownExpanded = expanded)
    }

    fun setReadOnly(value: Boolean) {
        _state.value = _state.value.copy(readOnly = value)
    }

    //load note

    fun loadNote(noteId: Int) {
        viewModelScope.launch {
            val note = getNoteByIdUseCase(noteId) ?: return@launch

            _state.value = NoteEditState(
                title = note.title,
                content = note.content,
                tagId = note.tagId,
                readOnly = true,
                isEditingExisting = true
            )
        }
    }

    // save note

    fun saveNote(onSaved: () -> Unit = {}) {
        val current = _state.value

        viewModelScope.launch {
            saveNoteUseCase(
                Note(
                    id = 0,
                    title = if (current.title.isBlank()) "Без названия" else current.title,
                    content = current.content,
                    tagId = current.tagId ?: 0,
                    createdAt = System.currentTimeMillis(),
                    color = generateTagColor(current.tagId)
                )
            )

            clearDraftUseCase()
            _state.value = NoteEditState()
            onSaved()
        }
    }

    //пока так, нужна номральаня логика тег/цвет
    //убрать в утилиту
    private fun generateTagColor(tagId: Int?): Int {
        return when(tagId) {
            1 -> TagBlue.toArgb()     // голубой
            2 -> TagPink.toArgb()     // розовый
            3 -> TagYellow.toArgb()   // желтый
            4 -> TagGreen.toArgb()    // светло-зеленый
            5 -> TagOrange.toArgb()   // пастельный оранжевый
            6 -> TagPurple.toArgb()   // пастельный фиолетовый
            7 -> TagMint.toArgb()     // мятный
            8 -> TagPeach.toArgb()    // персиковый
            9 -> TagLavender.toArgb()// лавандовый
            10 -> TagSky.toArgb()     // небесно-голубой
            else -> TagBlue.toArgb()  // по умолчанию голубой
        }
    }

}

