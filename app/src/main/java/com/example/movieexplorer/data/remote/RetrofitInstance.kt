package com.example.movieexplorer.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
// creez clientul Retrofit pt comunicarea cu omdb api
object RetrofitInstance {

    private const val BASE_URL = "https://www.omdbapi.com"

    val api: MovieApiService by lazy { // API-ul se creează doar când este folosit prima dată
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // transformă răspunsul JSON primit de la API în obiecte Kotlin
            .build()
            .create(MovieApiService::class.java) // Retrofit creează implementarea pentru interfața MovieApiService
    }
}