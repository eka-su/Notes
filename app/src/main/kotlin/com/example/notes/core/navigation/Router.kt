package com.example.notes.core.navigation

import androidx.navigation.NavController

class Router(
    private val navController: NavController
) {

    fun openNotesList() {
        navController.navigate(Screen.NotesList.route) {
            popUpTo(0)
        }
    }

    fun openNoteDetail(noteId: Int) {
        navController.navigate(Screen.NoteDetail.createRoute(noteId))
    }

    fun openNoteEdit(noteId: Int? = null) {
        navController.navigate(Screen.NoteEdit.createRoute(noteId))
    }

    fun openSettings() {
        navController.navigate(Screen.Settings.route)
    }

    fun openTags() {
        navController.navigate(Screen.Tags.route)
    }

    fun back() {
        navController.popBackStack()
    }
}