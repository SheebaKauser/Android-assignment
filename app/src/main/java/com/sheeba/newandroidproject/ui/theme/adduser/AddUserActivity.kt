package com.sheeba.newandroidproject.ui.theme.adduser

class AddUserActivity : AppCompatActivity() {
    private lateinit var db: AppDatabase
    private val api = RetrofitInstance.api

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_user)

        db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "app_db").build()

        val nameEt = findViewById<EditText>(R.id.nameEt)
        val jobEt = findViewById<EditText>(R.id.jobEt)
        val submitBtn = findViewById<Button>(R.id.submitBtn)

        submitBtn.setOnClickListener {
            val name = nameEt.text.toString()
            val job = jobEt.text.toString()

            lifecycleScope.launch {
                if (isOnline()) {
                    try {
                        api.addUser(NewUserRequest(name, job))
                        Toast.makeText(this@AddUserActivity, "User added online!", Toast.LENGTH_SHORT).show()
                    } catch (e: Exception) {
                        Toast.makeText(this@AddUserActivity, "Error", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    db.userDao().insertUser(UserEntity(name = name, job = job, isSynced = false))
                    Toast.makeText(this@AddUserActivity, "Saved offline!", Toast.LENGTH_SHORT).show()
                    WorkManager.getInstance(applicationContext).enqueue(
                        OneTimeWorkRequestBuilder<SyncWorker>().build()
                    )
                }
            }
        }
    }

    private fun isOnline(): Boolean {
        val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        return cm.activeNetworkInfo?.isConnectedOrConnecting == true
    }
}