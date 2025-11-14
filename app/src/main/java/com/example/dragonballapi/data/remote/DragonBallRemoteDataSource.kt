package com.example.dragonballapi.data.remote

import com.example.dragonballapi.data.model.Character
import com.example.dragonballapi.data.model.Planet
import com.example.dragonballapi.data.remote.model.CharacterRemote
import com.example.dragonballapi.data.remote.model.CharacterListRemote
import com.example.dragonballapi.data.remote.model.PlanetRemote
import com.example.dragonballapi.data.remote.model.PlanetListRemote
import javax.inject.Inject

// --- Personajes ---
class DragonBallRemoteDataSource @Inject constructor(
    private val api: DragonBallApi
) : CharacterDataSource {

    override suspend fun readAll(): List<Character> {
        val response = api.readAll()
        return if (response.isSuccessful) {
            response.body()!!.items.map { it.toExternal() }
        } else {
            emptyList()
        }
    }

    override suspend fun readOne(id: Long): Character? {
        val response = api.readOne(id)
        return if (response.isSuccessful) {
            response.body()!!.toExternal()
        } else {
            null
        }
    }
}

fun CharacterRemote.toExternal(): Character {
    return Character(
        id = this.id,
        name = this.name,
        image = this.image,
        ki = this.ki,
        maxKi = this.maxKi,
        race = this.race,
        gender = this.gender,
        description = this.description,
        affiliation = this.affiliation
    )
}

// --- Planetas ---
class PlanetRemoteDataSource @Inject constructor(
    private val api: DragonBallApi
) : PlanetDataSource {

    override suspend fun readAll(): List<Planet> {
        val response = api.readAllPlanets()
        return if (response.isSuccessful) {
            response.body()!!.items.map { it.toExternal() }
        } else {
            emptyList()
        }
    }

    override suspend fun readOne(id: Long): Planet? {
        val response = api.readOnePlanet(id)
        return if (response.isSuccessful) {
            response.body()!!.toExternal()
        } else {
            null
        }
    }
}

fun PlanetRemote.toExternal(): Planet {
    return Planet(
        id = this.id,
        name = this.name,
        isDestroyed = this.isDestroyed,
        description = this.description,
        image = this.image
    )
}
