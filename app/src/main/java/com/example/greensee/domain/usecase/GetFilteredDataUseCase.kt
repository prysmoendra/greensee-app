package com.example.greensee.domain.usecase

import com.example.greensee.data.model.UrbanFarmingData
import com.example.greensee.data.repository.UrbanFarmingRepository
import javax.inject.Inject

/**
 * Use case for filtering urban farming data
 * Handles search and filter operations
 */
class GetFilteredDataUseCase @Inject constructor(
    private val repository: UrbanFarmingRepository
) {
    
    suspend operator fun invoke(
        years: List<Int>,
        searchQuery: String = ""
    ): List<UrbanFarmingData> {
        val data = if (years.isEmpty()) {
            repository.getAllData()
        } else {
            repository.getDataByYears(years)
        }
        
        return if (searchQuery.isBlank()) {
            data
        } else {
            data.filter { record ->
                record.kemendagri_nama_desa_kelurahan.contains(searchQuery, ignoreCase = true) ||
                record.kemendagri_nama_kecamatan.contains(searchQuery, ignoreCase = true) ||
                record.lokasi_urban_farming.contains(searchQuery, ignoreCase = true)
            }
        }
    }
}




