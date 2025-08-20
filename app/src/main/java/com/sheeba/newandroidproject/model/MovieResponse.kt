package com.sheeba.newandroidproject.model
data class MovieResponse(
    val page: Int,
    val results: List<Movie>
)

data class Movie(
    val id: Int,
    val title: String,
    val release_date: String,
    val poster_path: String
)

data class MovieDetail(
    val title: String,
    val overview: String,
    val release_date: String,
    val poster_path: String
)

