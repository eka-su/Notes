package com.example.notes.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.notes.features.noteslist.presentation.screen.NotesListScreen
import com.example.notes.features.noteslist.presentation.viewmodel.NotesListViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.NotesList.route
    ) {

        composable(Screen.NotesList.route) {
            val viewModel: NotesListViewModel = koinViewModel()

            NotesListScreen(
                viewModel = viewModel,
                onAddNote = { navController.navigate(Screen.NoteEdit.route) },
                onOpenSettings = { navController.navigate(Screen.Settings.route) }
            )
        }

        composable(Screen.NoteDetail.route) { backStackEntry ->
            val noteId = backStackEntry.arguments
                ?.getString("noteId")
                ?.toInt() ?: return@composable
            // NoteDetailScreen(noteId)
        }

        composable(Screen.NoteEdit.route) {
            // NoteEditScreen
        }

        composable(Screen.Settings.route) {
            // SettingsScreen
        }

        composable(Screen.Tags.route) {
            // TagsScreen
        }
    }
}

