package com.example.notes.features.noteslist.presentation.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notes.core.navigation.Router
import com.example.notes.features.noteslist.domain.model.FilterOptions
import com.example.notes.features.noteslist.presentation.component.FloatingAddButton
import com.example.notes.features.noteslist.presentation.component.NotesAppBar
import com.example.notes.features.noteslist.presentation.component.NotesFilters
import com.example.notes.features.noteslist.presentation.component.NotesGrid
import com.example.notes.features.noteslist.presentation.viewmodel.NotesListViewModel

@Composable
fun NotesListScreen(
    viewModel: NotesListViewModel,
    router: Router,
    onAddNote: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val notesState = viewModel.notes.collectAsState(initial = emptyList())
    val filtersState = viewModel.filters.collectAsState(initial = FilterOptions())

    val notes = notesState.value
    val filters = filtersState.value

    Scaffold(
        topBar = { NotesAppBar(filters.searchQuery, viewModel::onSearchChange, onOpenSettings) },
        floatingActionButton = { FloatingAddButton(onAddNote) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            NotesFilters(
                selectedDate = filters.selectedDate,
                today = viewModel.today,
                selectedTagId = filters.selectedTagId,
                onDateSelected = viewModel::onDateSelected,
                onTagSelected = viewModel::onTagSelected
            )

            Spacer(modifier = Modifier.height(18.dp))

            NotesGrid(
                notes = notes,
                onDelete = { note -> viewModel.deleteNote(note) },
                onNoteClick = { note ->
                    router.openNoteDetail(note.id)}
            )

        }
    }
}