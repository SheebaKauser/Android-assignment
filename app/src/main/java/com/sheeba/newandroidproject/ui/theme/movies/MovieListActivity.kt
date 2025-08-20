package com.sheeba.newandroidproject.ui.theme.movies

class MovieListActivity : AppCompatActivity() {
    private val apiKey = "b31e7f194f8c4d31029e22616f8f9950"
    private val viewModel by viewModels<MovieViewModel> {
        MovieViewModelFactory(MovieRepository(RetrofitInstance.api, apiKey))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movie_list)

        val adapter = MovieAdapter { movie ->
            val intent = Intent(this, MovieDetailActivity::class.java)
            intent.putExtra("movie_id", movie.id)
            startActivity(intent)
        }

        findViewById<RecyclerView>(R.id.recyclerView).adapter = adapter

        lifecycleScope.launch {
            viewModel.movies.collectLatest {
                adapter.submitData(it)
            }
        }
    }
}