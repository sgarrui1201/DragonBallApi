package com.example.dragonballapi.data.model

data class Character(
    val id: Long,
    val name: String,
    val image: String,
    val ki: String? = null,
    val maxKi: String? = null,
    val race: String? = null,
    val gender: String? = null,
    val description: String? = null,
    val affiliation: String? = null,
    val isFavorite: Boolean = false // <--- NUEVO
)

data class Planet(
    val id: Long,
    val name: String,
    val isDestroyed: Boolean,
    val description: String,
    val image: String,
    val isFavorite: Boolean = false // <--- NUEVO
)