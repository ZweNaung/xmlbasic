package com.example.day02

class UserRepository(
    private val apiService: ApiService,
    private val userDao: UserDao
) {

    suspend fun getLocalUser():List<User>{
        return userDao.getUserFromDb()
    }

    suspend fun refreshUser(){

        try {
            val remoteUser = apiService.getUserFromApi()
            userDao.insertUser(remoteUser)
        }catch(e: Exception){

        }
    }

}