package com.example.dragonballapi.di

import com.example.dragonballapi.data.remote.CharacterDataSource
import com.example.dragonballapi.data.remote.DragonBallRemoteDataSource
import com.example.dragonballapi.data.remote.PlanetDataSource
import com.example.dragonballapi.data.remote.PlanetRemoteDataSource
import com.example.dragonballapi.data.repository.DragonBallRepository
import com.example.dragonballapi.data.repository.DragonBallRepositoryImpl
import com.example.dragonballapi.data.repository.PlanetRepository
import com.example.dragonballapi.data.repository.PlanetRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    // --- Personajes ---
    @Binds
    @Singleton
    abstract fun bindCharacterDataSource(
        ds: DragonBallRemoteDataSource
    ): CharacterDataSource

    @Binds
    @Singleton
    abstract fun bindCharacterRepository(
        repo: DragonBallRepositoryImpl
    ): DragonBallRepository

    // --- Planetas ---
    @Binds
    @Singleton
    abstract fun bindPlanetDataSource(
        ds: PlanetRemoteDataSource
    ): PlanetDataSource

    @Binds
    @Singleton
    abstract fun bindPlanetRepository(
        repo: PlanetRepositoryImpl
    ): PlanetRepository
}
