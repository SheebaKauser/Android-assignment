package com.sheeba.newandroidproject.data.api.db
@Dao
interface UserDao {
    @Insert
    suspend fun insertUser(user: UserEntity)

    @Query("SELECT * FROM users WHERE isSynced = 0")
    suspend fun getPendingUsers(): List<UserEntity>

    @Update
    suspend fun updateUser(user: UserEntity)
}
