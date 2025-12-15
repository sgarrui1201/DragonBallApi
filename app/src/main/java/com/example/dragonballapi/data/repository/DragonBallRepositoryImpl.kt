package com.example.dragonballapi.data.repository

import com.example.dragonballapi.data.local.DragonBallLocalDataSource
import com.example.dragonballapi.data.model.Character
import com.example.dragonballapi.data.model.Planet
import com.example.dragonballapi.data.remote.CharacterDataSource
import com.example.dragonballapi.data.remote.PlanetDataSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject

// --- Personajes ---
class DragonBallRepositoryImpl @Inject constructor(
    private val remoteDataSource: CharacterDataSource,
    private val localDataSource: DragonBallLocalDataSource
) : DragonBallRepository {

    private var isInitialized = false

    override fun observeAll(): Flow<List<Character>> {
        if (!isInitialized) {
            CoroutineScope(Dispatchers.IO).launch {
                refresh()
                isInitialized = true
            }
        }
        return localDataSource.observeCharacters()
    }

    override fun search(query: String) = localDataSource.searchCharacters(query)
    override fun observeFavorites() = localDataSource.observeFavoriteCharacters()

    override suspend fun refresh() {
        try {
            val remoteCharacters = remoteDataSource.readAll()
            if (remoteCharacters.isNotEmpty()) {
                localDataSource.saveCharacters(remoteCharacters)
            }
        } catch (e: Exception) {
            // Si falla la red, no hacemos nada para que la app NO explote.
            // El usuario seguirá viendo los datos locales.
            e.printStackTrace()
        }
    }
    override suspend fun readOne(id: Long): Character? {
        val local = localDataSource.getCharacter(id)
        if (local != null) return local
        val remote = remoteDataSource.readOne(id)
        if (remote != null) localDataSource.saveCharacters(listOf(remote))
        return remote
    }

    override suspend fun toggleFavorite(character: Character) {
        val updated = character.copy(isFavorite = !character.isFavorite)
        localDataSource.updateCharacter(updated)
    }

    override suspend fun delete(id: Long) {
        localDataSource.deleteCharacter(id)
    }
}

// --- Planetas ---
class PlanetRepositoryImpl @Inject constructor(
    private val remoteDataSource: PlanetDataSource,
    private val localDataSource: DragonBallLocalDataSource
) : PlanetRepository {

    private var isInitialized = false

    override fun observeAll(): Flow<List<Planet>> {
        if (!isInitialized) {
            CoroutineScope(Dispatchers.IO).launch {
                refresh()
                isInitialized = true
            }
        }
        return localDataSource.observePlanets()
    }

    override fun search(query: String) = localDataSource.searchPlanets(query)
    override fun observeFavorites() = localDataSource.observeFavoritePlanets()
    override suspend fun refresh() {
        try {
            val remotePlanets = remoteDataSource.readAll()
            if (remotePlanets.isNotEmpty()) {
                localDataSource.savePlanets(remotePlanets)
            }
        } catch (e: Exception) {
            // Si falla la red, no hacemos nada para que la app NO explote.
            // El usuario seguirá viendo los datos locales.
            e.printStackTrace()
        }
    }

    override suspend fun readOne(id: Long): Planet? {
        val local = localDataSource.getPlanet(id)
        if (local != null) return local
        val remote = remoteDataSource.readOne(id)
        if (remote != null) localDataSource.savePlanets(listOf(remote))
        return remote
    }

    override suspend fun toggleFavorite(planet: Planet) {
        val updated = planet.copy(isFavorite = !planet.isFavorite)
        localDataSource.updatePlanet(updated)
    }

    override suspend fun delete(id: Long) {
        localDataSource.deletePlanet(id)
    }
}