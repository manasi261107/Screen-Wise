package com.example.retrofit.API


import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory




object RetrofitInstance {

    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api: ApiServices by lazy{
        retrofit.create(ApiServices::class.java)
    }


    /*   val api: ApiService by lazy {
           retrofit.create(ApiService::class.java)
       }*/
}