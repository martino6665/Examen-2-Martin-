package com.example.examen.data

import retrofit2.http.GET

interface BobsBurgersApiService {
    @GET("characters")
    suspend fun getCharacters(): List<Character>
}