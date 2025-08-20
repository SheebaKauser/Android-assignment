package com.sheeba.newandroidproject.ui.theme.adduser

class SyncWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "app_db").build()
        val api = RetrofitInstance.api
        val pending = db.userDao().getPendingUsers()

        for (user in pending) {
            try {
                api.addUser(NewUserRequest(user.name, user.job))
                db.userDao().updateUser(user.copy(isSynced = true))
            } catch (e: Exception) {
                return Result.retry()
            }
        }
        return Result.success()
    }
}