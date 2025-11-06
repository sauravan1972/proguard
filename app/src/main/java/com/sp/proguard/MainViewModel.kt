package com.sp.proguard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sp.proguard.dataModel.User
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val repository = UserRepository()

    private val _users = MutableLiveData<List<User>>(emptyList())
    val users: LiveData<List<User>> = _users

    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    fun fetchUsers(page: Int) {
        viewModelScope.launch {
            try {
                val response = repository.getUsers(page)
                _users.value = response.data
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}