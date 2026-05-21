package com.example.myfirstapp.di

import androidx.room.Room
import com.example.myfirstapp.App
import com.example.myfirstapp.data.local.MovieDatabase
import com.example.myfirstapp.data.repository.AuthRepository
import com.example.myfirstapp.data.repository.MovieRepository
import com.example.myfirstapp.presentation.login.viewmodel.LoginViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import com.example.myfirstapp.presentation.home.MovieViewModel

val appModule = module {

    single {

        Room.databaseBuilder(
            androidContext(),
            MovieDatabase::class.java,
            "movie_db"
        )
            .addMigrations(MovieDatabase.MIGRATION_1_2)
            .build()
    }

    single {
        get<MovieDatabase>().movieDao()
    }

    single {
        MovieRepository(get())
    }

    single {
        AuthRepository()
    }

    viewModel {
        LoginViewModel(get())
    }
    viewModel {
        MovieViewModel(get())
    }
}