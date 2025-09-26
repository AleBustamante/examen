package com.calyrsoft.ucbp1.features.movie.data.datasource

import com.calyrsoft.ucbp1.features.movie.data.database.dao.IMovieDao
import com.calyrsoft.ucbp1.features.movie.data.mapper.toEntity
import com.calyrsoft.ucbp1.features.movie.domain.model.MovieModel

class MovieLocalDataSource(private val movieDao: IMovieDao) {
    suspend fun savePopularMovies(movies: List<MovieModel>) {
        movieDao.upsertMovies(movies.map { it.toEntity() })
    }
}