package com.example.retrofit.API


import com.example.retrofit.model.User
import retrofit2.http.GET


interface ApiServices {
    @GET("users")
    suspend fun getUsers(): List<User>
}