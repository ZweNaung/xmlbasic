package com.example.day02

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit

class UserViewModel(application: Application): AndroidViewModel(application) {

    private val repository: UserRepository

    private val _userList = MutableLiveData<List<User>>()
    val userList: LiveData<List<User>> get() = _userList

    init {
        val userDao = AppDatabase.getDatabase(application).userDao()
        val apiService = RetrofitClient.api
        repository = UserRepository(apiService, userDao)

        loadUser()
    }


    fun loadUser(){
        viewModelScope.launch {
            repository.refreshUser()

            _userList.value = repository.getLocalUser()
        }
    }


}