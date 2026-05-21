package com.example.myfirstapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstapp.data.local.entity.MovieEntity
import com.example.myfirstapp.data.repository.MovieRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MovieViewModel(
    private val repository: MovieRepository
) : ViewModel() {

    val movies = repository.getMovies()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun addMovie(movie: MovieEntity) {

        viewModelScope.launch {

            repository.insertMovie(movie)
        }
    }

    fun deleteMovie(movie: MovieEntity) {

        viewModelScope.launch {

            repository.deleteMovie(movie)
        }
    }
}