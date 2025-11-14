package com.example.dragonballapi.data.remote

import com.example.dragonballapi.data.remote.model.CharacterListRemote
import com.example.dragonballapi.data.remote.model.CharacterRemote
import com.example.dragonballapi.data.remote.model.PlanetListRemote
import com.example.dragonballapi.data.remote.model.PlanetRemote
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface DragonBallApi {

    // --- Personajes ---
    @GET("/api/characters")
    suspend fun readAll(): Response<CharacterListRemote>

    @GET("/api/characters/{id}")
    suspend fun readOne(@Path("id") id: Long): Response<CharacterRemote>

    // --- Planetas ---
    @GET("/api/planets")
    suspend fun readAllPlanets(): Response<PlanetListRemote>

    @GET("/api/planets/{id}")
    suspend fun readOnePlanet(@Path("id") id: Long): Response<PlanetRemote>
}
