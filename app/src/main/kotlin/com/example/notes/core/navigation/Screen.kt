package com.example.notes.core.navigation

sealed class Screen(val route: String) {

    object NotesList : Screen("notes_list")

    object NoteDetail : Screen("note_detail/{noteId}") {
        fun createRoute(noteId: Int): String {
            return "note_detail/$noteId"
        }
    }

    object NoteEdit : Screen("note_edit?noteId={noteId}") {
        fun createRoute(noteId: Int? = null): String {
            return if (noteId == null) {
                "note_edit"
            } else {
                "note_edit?noteId=$noteId"
            }
        }
    }

    object Settings : Screen("settings")

    object Tags : Screen("tags")
}