package com.example.maipoints.data.network

import android.util.Log
import okio.IOException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create


// ivanova.as@student.mai.demo
// 48551f405991d27f01b63787b055ea66fe90e5e699b536d1364c7a2c2b4d6490
object RetrofitClient {
    private val retrofit = Retrofit.Builder()
        .baseUrl("http://127.0.0.1:8081/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService = retrofit.create<ApiService>()

}
