package com.sheeba.newandroidproject.repository
class UserRepository(private val api: ApiService) {
    fun getUsers(): Pager<Int, User> {
        return Pager(PagingConfig(pageSize = 6)) {
            UserPagingSource(api)
        }
    }.flow
}
