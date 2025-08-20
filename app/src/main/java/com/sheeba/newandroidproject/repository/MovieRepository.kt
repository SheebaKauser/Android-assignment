package com.sheeba.newandroidproject.repository


import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.assignment.model.Movie
import com.example.assignment.model.MovieDetail
import com.example.assignment.ui.movies.MoviePagingSource
import com.example.assignment.data.api.RetrofitInstance
import kotlinx.coroutines.flow.Flow

class MovieRepository {

    // Paging (Trending Movies)
    fun getMovies(apiKey: String): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { MoviePagingSource(RetrofitInstance.tmdbApi, apiKey) }
        ).flow
    }

    // Movie Detail
    suspend fun getMovieDetail(movieId: Int, apiKey: String): MovieDetail {
        return RetrofitInstance.tmdbApi.getMovieDetail(movieId, apiKey)
    }
}
