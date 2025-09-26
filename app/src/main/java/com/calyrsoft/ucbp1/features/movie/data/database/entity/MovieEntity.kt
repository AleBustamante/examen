package com.calyrsoft.ucbp1.features.movie.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "popular_movies")
data class MovieEntity(
    @PrimaryKey
    val id: Int,
    val pathUrl: String,
    val title: String
)