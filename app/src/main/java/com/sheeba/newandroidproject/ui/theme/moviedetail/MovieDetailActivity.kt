package com.sheeba.newandroidproject.ui.theme.moviedetail

class MovieDetailActivity : AppCompatActivity() {
    private val apiKey = "YOUR_API_KEY"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movie_detail)

        val movieId = intent.getIntExtra("movie_id", -1)
        val titleTv = findViewById<TextView>(R.id.title)
        val descTv = findViewById<TextView>(R.id.desc)
        val dateTv = findViewById<TextView>(R.id.date)
        val posterIv = findViewById<ImageView>(R.id.poster)

        lifecycleScope.launch {
            try {
                val movie = RetrofitInstance.api.getMovieDetail(movieId, apiKey)
                titleTv.text = movie.title
                descTv.text = movie.overview
                dateTv.text = movie.release_date
                posterIv.load("https://image.tmdb.org/t/p/w185${movie.poster_path}")
            } catch (e: Exception) {
                Toast.makeText(this@MovieDetailActivity, "Error loading details", Toast.LENGTH_SHORT).show()
            }
        }
    }
}