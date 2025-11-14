package com.example.dragonballapi.data.repository

import com.example.dragonballapi.data.model.Character
import com.example.dragonballapi.data.model.Planet

// --- Personajes ---
interface DragonBallRepository {
    suspend fun readAll(): List<Character>
    suspend fun readOne(id: Long): Character?
}

// --- Planetas ---
interface PlanetRepository {
    suspend fun readAll(): List<Planet>
    suspend fun readOne(id: Long): Planet?
}
