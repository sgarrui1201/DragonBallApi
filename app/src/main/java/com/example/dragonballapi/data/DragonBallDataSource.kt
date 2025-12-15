package com.example.dragonballapi.data.remote

import com.example.dragonballapi.data.model.Character
import com.example.dragonballapi.data.model.Planet

// Definimos las interfaces que usan tus RemoteDataSources

interface CharacterDataSource {
    suspend fun readAll(): List<Character>
    suspend fun readOne(id: Long): Character?
}

interface PlanetDataSource {
    suspend fun readAll(): List<Planet>
    suspend fun readOne(id: Long): Planet?
}