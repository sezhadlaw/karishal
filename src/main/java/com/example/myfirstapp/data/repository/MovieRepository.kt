package com.example.myfirstapp.data.repository

import com.example.myfirstapp.data.local.dao.MovieDao
import com.example.myfirstapp.data.local.entity.MovieEntity

class MovieRepository(
    private val dao: MovieDao
) {

    suspend fun insertMovie(movie: MovieEntity) {
        dao.insertMovie(movie)
    }
    suspend fun deleteMovie(movie: MovieEntity) {
        dao.deleteMovie(movie)
    }

    fun getMovies() = dao.getMovies()
}