package com.sheeba.newandroidproject.ui.theme.movies


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.assignment.model.Movie
import com.example.assignment.model.MovieDetail
import com.example.assignment.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MovieViewModel(
    private val repository: MovieRepository,
    private val apiKey: String
) : ViewModel() {

    // Expose paginated movies
    val movies: Flow<PagingData<Movie>> =
        repository.getMovies(apiKey).cachedIn(viewModelScope)

    // For movie details
    private val _movieDetail = MutableStateFlow<MovieDetail?>(null)
    val movieDetail: StateFlow<MovieDetail?> = _movieDetail

    suspend fun fetchMovieDetail(movieId: Int) {
        try {
            val detail = repository.getMovieDetail(movieId, apiKey)
            _movieDetail.value = detail
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
