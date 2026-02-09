package com.example.notes.core.di

import org.koin.dsl.module
import androidx.room.Room
import com.example.notes.features.noteslist.data.local.AppDatabase
import org.koin.android.ext.koin.androidContext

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

    private val viewModelModule = module {
    }

    private val useCaseModule = module {
    }

    val modules = listOf(
        databaseModule,
        appModule,
        viewModelModule,
        useCaseModule
    )
}