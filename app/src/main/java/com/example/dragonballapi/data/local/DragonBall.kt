package com.example.dragonballapi.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.dragonballapi.data.model.Character
import com.example.dragonballapi.data.model.Planet

// ==========================================
//               PERSONAJES
// ==========================================

@Entity(tableName = "characters")
data class CharacterEntity(
    @PrimaryKey
    val id: Long,
    val name: String,
    val image: String,
    val ki: String?,
    val maxKi: String?,
    val race: String?,
    val gender: String?,
    val description: String?,
    val affiliation: String?,
    val isFavorite: Boolean = false // <--- NUEVO
)

fun Character.toEntity() = CharacterEntity(
    id = id, name = name, image = image, ki = ki, maxKi = maxKi,
    race = race, gender = gender, description = description, affiliation = affiliation,
    isFavorite = isFavorite // <--- Mapear
)

fun CharacterEntity.toDomain() = Character(
    id = id, name = name, image = image, ki = ki, maxKi = maxKi,
    race = race, gender = gender, description = description, affiliation = affiliation,
    isFavorite = isFavorite // <--- Mapear
)

@JvmName("toDomainCharacterList")
fun List<CharacterEntity>.toDomain() = map { it.toDomain() }


// ==========================================
//                 PLANETAS
// ==========================================

@Entity(tableName = "planets")
data class PlanetEntity(
    @PrimaryKey
    val id: Long,
    val name: String,
    val isDestroyed: Boolean,
    val description: String,
    val image: String,
    val isFavorite: Boolean = false // <--- NUEVO
)

fun Planet.toEntity() = PlanetEntity(
    id = id, name = name, isDestroyed = isDestroyed,
    description = description, image = image,
    isFavorite = isFavorite // <--- Mapear
)

fun PlanetEntity.toDomain() = Planet(
    id = id, name = name, isDestroyed = isDestroyed,
    description = description, image = image,
    isFavorite = isFavorite // <--- Mapear
)

@JvmName("toDomainPlanetList")
fun List<PlanetEntity>.toDomain() = map { it.toDomain() }