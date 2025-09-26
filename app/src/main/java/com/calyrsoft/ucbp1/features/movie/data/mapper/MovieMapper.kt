package com.calyrsoft.ucbp1.features.movie.data.mapper

import com.calyrsoft.ucbp1.features.movie.data.database.entity.MovieEntity
import com.calyrsoft.ucbp1.features.movie.domain.model.MovieModel

fun MovieModel.toEntity(): MovieEntity {
    return MovieEntity(
        id = id,
        pathUrl = pathUrl,
        title = title
    )
}

fun MovieEntity.toModel(): MovieModel {
    return MovieModel(
        id = id,
        pathUrl = pathUrl,
        title = title
    )
}