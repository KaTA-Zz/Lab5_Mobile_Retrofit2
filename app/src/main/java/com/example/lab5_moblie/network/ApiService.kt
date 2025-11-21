package com.example.lab5_moblie.network

import com.example.lab5_moblie.model.Category
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("categories.php")
    fun getCategoryAll(): Call<List<Category>>
}
