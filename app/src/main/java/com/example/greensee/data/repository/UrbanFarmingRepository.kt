package com.example.greensee.data.repository

import com.example.greensee.data.model.UrbanFarmingData

/**
 * Repository interface for urban farming data operations
 * Abstracts data access layer from domain layer
 */
interface UrbanFarmingRepository {
    suspend fun getAllData(): List<UrbanFarmingData>
    suspend fun getDataByYear(year: Int): List<UrbanFarmingData>
    suspend fun getDataByYears(years: List<Int>): List<UrbanFarmingData>
    suspend fun getAvailableYears(): List<Int>
}




