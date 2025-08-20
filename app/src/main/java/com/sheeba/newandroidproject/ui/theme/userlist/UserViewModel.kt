package com.sheeba.newandroidproject.ui.theme.userlist


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.assignment.model.User
import com.example.assignment.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class UserViewModel(
    private val repository: UserRepository
) : ViewModel() {

    // For paging users from ReqRes API
    val users: Flow<PagingData<User>> =
        repository.getUsers().cachedIn(viewModelScope)

    // For add user response
    private val _addUserResult = MutableLiveData<Boolean>()
    val addUserResult: LiveData<Boolean> get() = _addUserResult

    fun addUser(name: String, job: String) {
        viewModelScope.launch {
            try {
                val success = repository.addUser(name, job)
                _addUserResult.value = success
            } catch (e: Exception) {
                e.printStackTrace()
                _addUserResult.value = false
            }
        }
    }
}