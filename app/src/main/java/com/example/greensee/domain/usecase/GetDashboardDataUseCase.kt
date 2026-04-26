package com.example.greensee.domain.usecase

import com.example.greensee.data.model.UrbanFarmingData
import com.example.greensee.data.repository.UrbanFarmingRepository
import com.example.greensee.domain.model.DashboardStats
import com.example.greensee.domain.model.SubDistrictStats
import com.example.greensee.domain.model.YearTrend
import javax.inject.Inject

/**
 * Use case for calculating dashboard statistics
 * Contains business logic for KPI calculations
 */
class GetDashboardDataUseCase @Inject constructor(
    private val repository: UrbanFarmingRepository
) {
    
    suspend operator fun invoke(selectedYear: Int): DashboardStats {
        val currentYearData = repository.getDataByYear(selectedYear)
        val previousYearData = repository.getDataByYear(selectedYear - 1)
        val allYearsData = repository.getAllData()
        
        return DashboardStats(
            totalMembers = calculateTotalMembers(currentYearData),
            activeLocations = calculateActiveLocations(currentYearData),
            subDistricts = calculateSubDistricts(currentYearData),
            yearOverYearGrowth = calculateYearOverYearGrowth(currentYearData, previousYearData),
            topSubDistricts = calculateTopSubDistricts(currentYearData),
            yearOverYearTrend = calculateYearOverYearTrend(allYearsData)
        )
    }
    
    private fun calculateTotalMembers(data: List<UrbanFarmingData>): Int {
        return data.sumOf { it.jumlah_anggota }
    }
    
    private fun calculateActiveLocations(data: List<UrbanFarmingData>): Int {
        return data.distinctBy { it.lokasi_urban_farming }.size
    }
    
    private fun calculateSubDistricts(data: List<UrbanFarmingData>): Int {
        return data.distinctBy { it.kemendagri_nama_desa_kelurahan }.size
    }
    
    private fun calculateYearOverYearGrowth(
        currentYear: List<UrbanFarmingData>,
        previousYear: List<UrbanFarmingData>
    ): Double {
        val currentTotal = calculateTotalMembers(currentYear)
        val previousTotal = calculateTotalMembers(previousYear)
        
        return if (previousTotal > 0) {
            ((currentTotal - previousTotal).toDouble() / previousTotal) * 100
        } else {
            0.0
        }
    }
    
    private fun calculateTopSubDistricts(data: List<UrbanFarmingData>): List<SubDistrictStats> {
        return data
            .groupBy { it.kemendagri_nama_desa_kelurahan }
            .map { (kelurahan, records) ->
                val totalMembers = records.sumOf { it.jumlah_anggota }
                val kecamatan = records.firstOrNull()?.kemendagri_nama_kecamatan ?: ""
                SubDistrictStats(kelurahan, totalMembers, kecamatan)
            }
            .sortedByDescending { it.memberCount }
            .take(10)
    }
    
    private fun calculateYearOverYearTrend(data: List<UrbanFarmingData>): List<YearTrend> {
        return data
            .groupBy { it.year }
            .map { (year, records) ->
                YearTrend(year, calculateTotalMembers(records))
            }
            .sortedBy { it.year }
    }
}




