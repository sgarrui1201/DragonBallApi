package com.example.dragonballapi.data.local

import com.example.dragonballapi.data.model.Character
import com.example.dragonballapi.data.model.Planet
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DragonBallLocalDataSource @Inject constructor(
    private val dao: DragonBallDao
) {
    // --- Personajes ---
    fun observeCharacters(): Flow<List<Character>> = dao.observeAllCharacters().map { it.toDomain() }
    fun searchCharacters(query: String): Flow<List<Character>> = dao.searchCharacters(query).map { it.toDomain() }
    fun observeFavoriteCharacters(): Flow<List<Character>> = dao.getFavoriteCharacters().map { it.toDomain() }

    suspend fun getCharacter(id: Long): Character? = dao.getCharacterById(id)?.toDomain()
    suspend fun saveCharacters(characters: List<Character>) = dao.insertCharacters(characters.map { it.toEntity() })
    suspend fun updateCharacter(character: Character) = dao.updateCharacter(character.toEntity())
    suspend fun deleteCharacter(id: Long) = dao.deleteCharacterById(id)

    // --- Planetas ---
    fun observePlanets(): Flow<List<Planet>> = dao.observeAllPlanets().map { it.toDomain() }
    fun searchPlanets(query: String): Flow<List<Planet>> = dao.searchPlanets(query).map { it.toDomain() }
    fun observeFavoritePlanets(): Flow<List<Planet>> = dao.getFavoritePlanets().map { it.toDomain() }

    suspend fun getPlanet(id: Long): Planet? = dao.getPlanetById(id)?.toDomain()
    suspend fun savePlanets(planets: List<Planet>) = dao.insertPlanets(planets.map { it.toEntity() })
    suspend fun updatePlanet(planet: Planet) = dao.updatePlanet(planet.toEntity())
    suspend fun deletePlanet(id: Long) = dao.deletePlanetById(id)
}