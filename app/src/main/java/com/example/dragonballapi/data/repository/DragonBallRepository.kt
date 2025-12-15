package com.example.dragonballapi.data.repository

import com.example.dragonballapi.data.model.Character
import com.example.dragonballapi.data.model.Planet
import kotlinx.coroutines.flow.Flow

interface DragonBallRepository {
    fun observeAll(): Flow<List<Character>>
    fun search(query: String): Flow<List<Character>>
    fun observeFavorites(): Flow<List<Character>>
    suspend fun readOne(id: Long): Character?
    suspend fun refresh()
    suspend fun toggleFavorite(character: Character)
    suspend fun delete(id: Long)
}

interface PlanetRepository {
    fun observeAll(): Flow<List<Planet>>
    fun search(query: String): Flow<List<Planet>>
    fun observeFavorites(): Flow<List<Planet>>
    suspend fun readOne(id: Long): Planet?
    suspend fun refresh()
    suspend fun toggleFavorite(planet: Planet)
    suspend fun delete(id: Long)
}