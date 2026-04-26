package com.example.greensee.di

import com.example.greensee.data.repository.UrbanFarmingRepository
import com.example.greensee.data.repository.UrbanFarmingRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Application-level dependency injection module
 * Provides repository implementations
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    
    @Binds
    @Singleton
    abstract fun bindUrbanFarmingRepository(
        urbanFarmingRepositoryImpl: UrbanFarmingRepositoryImpl
    ): UrbanFarmingRepository
}




