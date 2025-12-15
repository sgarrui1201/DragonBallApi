package com.example.dragonballapi.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface DragonBallDao {

    // --- PERSONAJES ---
    @Query("SELECT * FROM characters")
    fun observeAllCharacters(): Flow<List<CharacterEntity>>

    @Query("SELECT * FROM characters WHERE name LIKE '%' || :query || '%'")
    fun searchCharacters(query: String): Flow<List<CharacterEntity>> // <--- BUSCAR

    @Query("SELECT * FROM characters WHERE isFavorite = 1")
    fun getFavoriteCharacters(): Flow<List<CharacterEntity>> // <--- FILTRAR

    @Query("SELECT * FROM characters WHERE id = :id")
    suspend fun getCharacterById(id: Long): CharacterEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacters(characters: List<CharacterEntity>)

    @Update
    suspend fun updateCharacter(character: CharacterEntity) // <--- ACTUALIZAR (FAV)

    @Query("DELETE FROM characters WHERE id = :id")
    suspend fun deleteCharacterById(id: Long) // <--- BORRAR UNO

    @Query("DELETE FROM characters")
    suspend fun clearCharacters()

    // --- PLANETAS ---
    @Query("SELECT * FROM planets")
    fun observeAllPlanets(): Flow<List<PlanetEntity>>

    @Query("SELECT * FROM planets WHERE name LIKE '%' || :query || '%'")
    fun searchPlanets(query: String): Flow<List<PlanetEntity>> // <--- BUSCAR

    @Query("SELECT * FROM planets WHERE isFavorite = 1")
    fun getFavoritePlanets(): Flow<List<PlanetEntity>> // <--- FILTRAR

    @Query("SELECT * FROM planets WHERE id = :id")
    suspend fun getPlanetById(id: Long): PlanetEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlanets(planets: List<PlanetEntity>)

    @Update
    suspend fun updatePlanet(planet: PlanetEntity) // <--- ACTUALIZAR

    @Query("DELETE FROM planets WHERE id = :id")
    suspend fun deletePlanetById(id: Long) // <--- BORRAR UNO

    @Query("DELETE FROM planets")
    suspend fun clearPlanets()
}