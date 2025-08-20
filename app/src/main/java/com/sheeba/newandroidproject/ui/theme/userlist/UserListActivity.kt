package com.sheeba.newandroidproject.ui.theme.userlist
class UserListActivity : AppCompatActivity() {
    private val viewModel: UserViewModel by viewModels {
        UserViewModelFactory(UserRepository(RetrofitInstance.api))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_list)

        val adapter = UserAdapter()
        findViewById<RecyclerView>(R.id.recyclerView).adapter =
            adapter.withLoadStateFooter(footer = LoadingAdapter { adapter.retry() })

        lifecycleScope.launch {
            viewModel.users.collectLatest { pagingData ->
                adapter.submitData(pagingData)
            }
        }

        // FAB for add user form
        findViewById<FloatingActionButton>(R.id.fab).setOnClickListener {
            startActivity(Intent(this, AddUserActivity::class.java))
        }
    }
}
