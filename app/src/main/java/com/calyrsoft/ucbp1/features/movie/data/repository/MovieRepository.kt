package com.calyrsoft.ucbp1.features.movie.data.repository

import com.calyrsoft.ucbp1.features.movie.data.datasource.MovieLocalDataSource
import com.calyrsoft.ucbp1.features.movie.data.datasource.MovieRemoteDataSource
import com.calyrsoft.ucbp1.features.movie.domain.model.MovieModel
import com.calyrsoft.ucbp1.features.movie.domain.repository.IMoviesRepository

class MovieRepository(
    private val movieRemoteDataSource: MovieRemoteDataSource,
    private val movieLocalDataSource: MovieLocalDataSource
) : IMoviesRepository {
    override suspend fun fetchPopularMovies(): Result<List<MovieModel>> {
        val remoteResult = movieRemoteDataSource.fetchPopularMovies()
        remoteResult.onSuccess { movies ->
            movieLocalDataSource.savePopularMovies(movies)
        }
        return remoteResult
    }
}