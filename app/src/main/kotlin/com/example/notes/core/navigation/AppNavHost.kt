package com.example.notes.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.notes.features.noteedit.presentation.screen.NoteEditScreen
import com.example.notes.features.noteedit.presentation.viewmodel.NoteEditViewModel
import com.example.notes.features.noteslist.presentation.screen.NotesListScreen
import com.example.notes.features.noteslist.presentation.viewmodel.NotesListViewModel
import com.example.notes.features.settings.presentation.screen.SettingsScreen
import com.example.notes.features.tags.presentation.screen.TagsScreen
import org.koin.androidx.compose.koinViewModel

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val router = remember { Router(navController) }

    NavHost(
        navController = navController,
        startDestination = Screen.NotesList.route
    ) {
        composable(Screen.NotesList.route) {
            val viewModel: NotesListViewModel = koinViewModel()
            NotesListScreen(
                viewModel = viewModel,
                router = router,
                onAddNote = { router.openNoteEdit() },
                onOpenSettings = { router.openSettings() }
            )
        }

        composable(Screen.NoteDetail.route) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getString("noteId")?.toIntOrNull()
            if (noteId != null) {
                val viewModel: NoteEditViewModel = koinViewModel()
                LaunchedEffect(noteId) {
                    viewModel.loadNote(noteId)
                }
                NoteEditScreen(viewModel = viewModel, router = router)
            }
        }

        composable(Screen.NoteEdit.route) { backStackEntry ->
            val viewModel: NoteEditViewModel = koinViewModel()
            val noteId = backStackEntry.arguments?.getString("noteId")?.toIntOrNull()
            NoteEditScreen(viewModel = viewModel, router = router)
        }

        composable(Screen.Settings.route) {
            SettingsScreen(router = router)
        }

        composable(Screen.Tags.route) {
            TagsScreen(router = router)
        }
    }
}

