package com.example.notes.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.NotesList.route
    ) {

        composable(Screen.NotesList.route) {
            // NotesListScreen
        }

        composable(Screen.NoteDetail.route) { backStackEntry ->
            val noteId = backStackEntry.arguments
                ?.getString("noteId")
                ?.toInt() ?: return@composable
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


