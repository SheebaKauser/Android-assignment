package com.sheeba.newandroidproject.data.api
interface ApiService {
    // Reqres users
    @GET("users")
    suspend fun getUsers(@Query("page") page: Int): UserResponse

    // Add user
    @POST("users")
    suspend fun addUser(@Body user: NewUserRequest): NewUserResponse

    // TMDB movies
    @GET("trending/movie/day")
    suspend fun getMovies(
        @Query("language") lang: String = "en-US",
        @Query("page") page: Int,
        @Query("api_key") apiKey: String
    ): MovieResponse

    // Movie details
    @GET("movie/{id}")
    suspend fun getMovieDetail(
        @Path("id") id: Int,
        @Query("api_key") apiKey: String
    ): MovieDetail
}
