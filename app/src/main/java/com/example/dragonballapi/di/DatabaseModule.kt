package com.example.dragonballapi.di

import android.content.Context
import androidx.room.Room
import com.example.dragonballapi.data.local.DragonBallDao
import com.example.dragonballapi.data.local.DragonBallDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): DragonBallDatabase {
        return Room.databaseBuilder(
            context,
            DragonBallDatabase::class.java,
            "dragonball_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideDragonBallDao(database: DragonBallDatabase): DragonBallDao {
        return database.dragonBallDao()
    }
}