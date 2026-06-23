package com.example.day02

import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
//room
    @GET("posts/{id}")
    suspend fun getPostById(@Path("id") postId: Int) : Post
}