package com.example.day02

class UserRepository(private val userDao: UserDao) {

    suspend fun insertUser(user: User){
        userDao.insertUser(user)
    }

    suspend fun getAllUser(): List<User>{
        return userDao.getAllUser()
    }
}