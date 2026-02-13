package com.example.notes.core.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import com.example.notes.features.noteedit.data.repository.NoteEditRepositoryImpl
import com.example.notes.features.noteedit.domain.usecase.GetDraftUseCase
import com.example.notes.features.noteedit.presentation.viewmodel.NoteEditViewModel
import com.example.notes.features.noteslist.data.local.AppDatabase
import com.example.notes.features.noteslist.data.repository.NotesRepositoryImpl
import com.example.notes.features.noteslist.domain.repository.NotesRepository
import com.example.notes.features.noteslist.domain.usecase.DeleteNoteUseCase
import com.example.notes.features.noteslist.domain.usecase.GetNotesUseCase
import com.example.notes.features.noteedit.domain.usecase.SaveNoteUseCase
import com.example.notes.features.noteslist.presentation.viewmodel.NotesListViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import androidx.datastore.preferences.core.Preferences
import com.example.notes.features.noteedit.domain.usecase.GetNoteByIdUseCase
import com.example.notes.features.noteedit.domain.repository.NoteEditRepository
import com.example.notes.features.noteedit.domain.usecase.ClearDraftUseCase
import com.example.notes.features.noteedit.domain.usecase.SaveDraftUseCase

object AppModule {

    val Context.noteDraftDataStore: DataStore<Preferences> by
    preferencesDataStore(name = "note_draft")

    val databaseModule = module {
        single {
            Room.databaseBuilder(
                androidContext(),
                AppDatabase::class.java,
                "notes_database"
            ).build()
        }
        single { get<AppDatabase>().notesDao() }
    }

    val dataStoreModule = module {
        single<DataStore<Preferences>> { androidContext().noteDraftDataStore }
    }

    val repositoryModule = module {
        single<NotesRepository> { NotesRepositoryImpl(get()) }
        single<NoteEditRepository> { NoteEditRepositoryImpl(get()) }
    }

    val useCaseModule = module {
        factory { GetNotesUseCase(get()) }
        factory { SaveNoteUseCase(get()) }
        factory { DeleteNoteUseCase(get()) }

        factory { GetDraftUseCase(get()) }
        factory { SaveDraftUseCase(get()) }
        factory { ClearDraftUseCase(get()) }

        factory { GetNoteByIdUseCase(get()) }
    }

    val viewModelModule = module {

        viewModel {
            NoteEditViewModel(
                saveDraftUseCase = get(),
                getDraftUseCase = get(),
                saveNoteUseCase = get(),
                clearDraftUseCase = get(),
                getNoteByIdUseCase = get()
            )
        }

        viewModel {
            NotesListViewModel(
                getNotesUseCase = get(),
                deleteNoteUseCase = get()
            )
        }
    }

    val modules = listOf(
        databaseModule,
        dataStoreModule,
        repositoryModule,
        useCaseModule,
        viewModelModule
    )
}

