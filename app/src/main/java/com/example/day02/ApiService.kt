package com.example.day02

import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUserFromApi(): List<User>
}