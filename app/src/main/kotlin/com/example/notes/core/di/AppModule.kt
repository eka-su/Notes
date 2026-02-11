package com.example.notes.core.di

import androidx.room.Room
import com.example.notes.features.noteslist.data.local.AppDatabase
import com.example.notes.features.noteslist.data.repository.NotesRepositoryImpl
import com.example.notes.features.noteslist.domain.repository.NotesRepository
import com.example.notes.features.noteslist.domain.usecase.DeleteNoteUseCase
import com.example.notes.features.noteslist.domain.usecase.GetNotesUseCase
import com.example.notes.features.noteslist.domain.usecase.SaveNoteUseCase
import com.example.notes.features.noteslist.presentation.viewmodel.NotesListViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

object AppModule {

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

    private val appModule = module {
    }

    val viewModelModule = module {
        viewModel {
            NotesListViewModel(
                getNotesUseCase = get(),
                deleteNoteUseCase = get()
            )
        }
    }

    val repositoryModule = module {
        single<NotesRepository> {
            NotesRepositoryImpl(get())
        }
    }

    val useCaseModule = module {
        factory { GetNotesUseCase(get()) }
        factory { SaveNoteUseCase(get()) }
        factory { DeleteNoteUseCase(get()) }
    }

    val modules = listOf(
        databaseModule,
        repositoryModule,
        appModule,
        viewModelModule,
        useCaseModule
    )
}


