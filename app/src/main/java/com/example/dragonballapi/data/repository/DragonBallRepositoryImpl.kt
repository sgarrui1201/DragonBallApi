package com.example.dragonballapi.data.repository

import com.example.dragonballapi.data.model.Character
import com.example.dragonballapi.data.model.Planet
import com.example.dragonballapi.data.remote.CharacterDataSource
import com.example.dragonballapi.data.remote.PlanetDataSource
import javax.inject.Inject

// --- Personajes ---
class DragonBallRepositoryImpl @Inject constructor(
    private val dataSource: CharacterDataSource
) : DragonBallRepository {

    override suspend fun readAll(): List<Character> {
        return dataSource.readAll().map {
            Character(id = it.id, name = it.name, image = it.image)
        }
    }

    override suspend fun readOne(id: Long): Character? {
        return dataSource.readOne(id)
    }
}

// --- Planetas ---
class PlanetRepositoryImpl @Inject constructor(
    private val dataSource: PlanetDataSource
) : PlanetRepository {

    override suspend fun readAll(): List<Planet> {
        return dataSource.readAll()
    }

    override suspend fun readOne(id: Long): Planet? {
        return dataSource.readOne(id)
    }
}
