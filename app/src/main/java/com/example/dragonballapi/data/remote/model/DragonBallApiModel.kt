package com.example.dragonballapi.data.remote.model

// --- Personajes ---
data class CharacterListRemote(
    val items: List<CharacterRemote>,
    val meta: MetaRemote,
    val links: LinksRemote
)

data class CharacterRemote(
    val id: Long,
    val name: String,
    val ki: String,
    val maxKi: String,
    val race: String,
    val gender: String,
    val description: String,
    val image: String,
    val affiliation: String,
    val deletedAt: String
)

data class MetaRemote(
    val totalItems: Int,
    val itemCount: Int,
    val itemsPerPage: Int,
    val totalPages: Int,
    val currentPage: Int
)

data class LinksRemote(
    val first: String?,
    val previous: String?,
    val next: String?,
    val last: String?
)

// --- Planetas ---
data class PlanetListRemote(
    val items: List<PlanetRemote>,
    val meta: MetaRemote,
    val links: LinksRemote
)

data class PlanetRemote(
    val id: Long,
    val name: String,
    val isDestroyed: Boolean,
    val description: String,
    val image: String,
    val deletedAt: String?
)
