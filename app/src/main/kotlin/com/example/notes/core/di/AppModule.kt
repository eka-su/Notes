package com.example.notes.core.di

import org.koin.dsl.module

object AppModule {

    private val appModule = module {
    }

    private val viewModelModule = module {
    }

    private val useCaseModule = module {
    }
    val modules = listOf(
        appModule,
        viewModelModule,
        useCaseModule
    )
}

