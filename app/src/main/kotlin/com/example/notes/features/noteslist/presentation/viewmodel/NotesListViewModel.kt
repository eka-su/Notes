package com.example.notes.features.noteslist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notes.features.noteslist.domain.model.FilterOptions
import com.example.notes.features.noteslist.domain.model.Note
import com.example.notes.features.noteslist.domain.usecase.DeleteNoteUseCase
import com.example.notes.features.noteslist.domain.usecase.GetNotesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.threeten.bp.LocalDate
import org.threeten.bp.Instant
import org.threeten.bp.ZoneId

class NotesListViewModel(
    getNotesUseCase: GetNotesUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase
) : ViewModel() {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    private val _filters = MutableStateFlow(FilterOptions())

    val filters: StateFlow<FilterOptions> = _filters.asStateFlow()
    val today: LocalDate = LocalDate.now()

    init {
        getNotesUseCase()
            .onEach { _notes.value = it }
            .launchIn(viewModelScope)
    }

    val notes: StateFlow<List<Note>> = combine(_notes, _filters) { notes, filters ->
        notes
            .let { filterBySearch(it, filters.searchQuery) }
            .let { filterByTag(it, filters.selectedTagId) }
            .let { filterByDate(it, filters.selectedDate) }
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        emptyList()
    )

    fun onSearchChange(query: String) {
        _filters.update { it.copy(searchQuery = query) }
    }

    fun onTagSelected(tagId: Int?) {
        _filters.update {
            if (it.selectedTagId == tagId) it.copy(selectedTagId = null)
            else it.copy(selectedTagId = tagId)
        }
    }

    fun onDateSelected(date: LocalDate) {
        _filters.update {
            if (it.selectedDate == date) it.copy(selectedDate = null)
            else it.copy(selectedDate = date)
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            deleteNoteUseCase(note)
        }
    }

    private fun filterBySearch(notes: List<Note>, query: String): List<Note> =
        if (query.isBlank()) notes
        else notes.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.content.contains(query, ignoreCase = true)
        }

    private fun filterByTag(notes: List<Note>, tagId: Int?): List<Note> =
        if (tagId == null) notes
        else notes.filter { it.tagId == tagId }

    private fun filterByDate(notes: List<Note>, selectedDate: LocalDate?): List<Note> =
        if (selectedDate == null) notes
        else notes.filter { note ->
            val noteDate = Instant.ofEpochMilli(note.createdAt)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
            noteDate == selectedDate
        }
}
