package com.sheeba.newandroidproject.model
data class UserResponse(
    val page: Int,
    val per_page: Int,
    val data: List<User>
)

data class User(
    val id: Int,
    val email: String,
    val first_name: String,
    val last_name: String,
    val avatar: String
)

data class NewUserRequest(val name: String, val job: String)
data class NewUserResponse(val id: String, val createdAt: String)

