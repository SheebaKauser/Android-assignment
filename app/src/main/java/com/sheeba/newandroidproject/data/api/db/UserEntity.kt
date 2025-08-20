package com.sheeba.newandroidproject.data.api.db
@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val localId: Int = 0,
    val name: String,
    val job: String,
    val isSynced: Boolean = false
)
