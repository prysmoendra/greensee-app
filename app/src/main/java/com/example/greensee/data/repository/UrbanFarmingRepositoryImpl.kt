package com.example.greensee.data.repository

import com.example.greensee.data.model.UrbanFarmingData
import com.example.greensee.data.source.FirestoreDataSource
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of UrbanFarmingRepository
 * Coordinates data access through FirestoreDataSource
 */
@Singleton
class UrbanFarmingRepositoryImpl @Inject constructor(
    private val firestoreDataSource: FirestoreDataSource
) : UrbanFarmingRepository {
    
    override suspend fun getAllData(): List<UrbanFarmingData> {
        return firestoreDataSource.getAllUrbanFarmingData()
    }
    
    override suspend fun getDataByYear(year: Int): List<UrbanFarmingData> {
        return firestoreDataSource.getUrbanFarmingDataByYear(year)
    }
    
    override suspend fun getDataByYears(years: List<Int>): List<UrbanFarmingData> {
        return firestoreDataSource.getUrbanFarmingDataByYears(years)
    }
    
    override suspend fun getAvailableYears(): List<Int> {
        return firestoreDataSource.getAvailableYears()
    }
}




