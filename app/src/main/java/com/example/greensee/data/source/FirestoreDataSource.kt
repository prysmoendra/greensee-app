package com.example.greensee.data.source

import com.example.greensee.data.model.UrbanFarmingData
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Data source for Firebase Firestore operations
 * Handles all direct database interactions
 */
@Singleton
class FirestoreDataSource @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    
    companion object {
        private const val COLLECTION_NAME = "urban_farming_bandung"
    }
    
    /**
     * Fetch all urban farming data from Firestore
     * @return List of UrbanFarmingData documents
     */
    suspend fun getAllUrbanFarmingData(): List<UrbanFarmingData> {
        return try {
            firestore.collection(COLLECTION_NAME)
                .get()
                .await()
                .toObjects(UrbanFarmingData::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    /**
     * Fetch urban farming data filtered by year
     * @param year The year to filter by
     * @return List of UrbanFarmingData documents for the specified year
     */
    suspend fun getUrbanFarmingDataByYear(year: Int): List<UrbanFarmingData> {
        return try {
            firestore.collection(COLLECTION_NAME)
                .whereEqualTo("year", year)
                .orderBy("jumlah_anggota", Query.Direction.DESCENDING)
                .get()
                .await()
                .toObjects(UrbanFarmingData::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    /**
     * Fetch urban farming data for multiple years
     * @param years List of years to fetch data for
     * @return List of UrbanFarmingData documents for the specified years
     */
    suspend fun getUrbanFarmingDataByYears(years: List<Int>): List<UrbanFarmingData> {
        return try {
            firestore.collection(COLLECTION_NAME)
                .whereIn("year", years)
                .orderBy("year", Query.Direction.ASCENDING)
                .orderBy("jumlah_anggota", Query.Direction.DESCENDING)
                .get()
                .await()
                .toObjects(UrbanFarmingData::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    /**
     * Get available years in the dataset
     * @return List of unique years in ascending order
     */
    suspend fun getAvailableYears(): List<Int> {
        return try {
            firestore.collection(COLLECTION_NAME)
                .get()
                .await()
                .toObjects(UrbanFarmingData::class.java)
                .map { it.year }
                .distinct()
                .sorted()
        } catch (e: Exception) {
            emptyList()
        }
    }
}




