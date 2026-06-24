package com.example.day02

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class UserViewModel(application: Application): AndroidViewModel(application) {

    private val repository: UserRepository


    private val  _userList = MutableLiveData<List<User>>()
    val userList : LiveData<List<User>> get() = _userList

    init {
        val userDao = AppDatabase.getDataBase(application).userDao()
        repository = UserRepository(userDao)

        loadAllUser()
    }

    fun  loadAllUser(){
        viewModelScope.launch {
            val users = repository.getAllUser()
            _userList.value = users
        }
    }

    fun  addUser(name: String, age: Int){
        viewModelScope.launch {
            val newUser = User(
                name = name,
                age = age
            )
            repository.insertUser(newUser)
            loadAllUser()
        }
    }
}