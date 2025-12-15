package com.example.dragonballapi.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [CharacterEntity::class, PlanetEntity::class],
    version = 1,
    exportSchema = false
)
abstract class DragonBallDatabase : RoomDatabase() {
    abstract fun dragonBallDao(): DragonBallDao
}