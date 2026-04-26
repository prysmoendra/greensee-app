package com.example.greensee.domain.model

/**
 * Domain model representing dashboard statistics
 * Contains calculated KPIs for the dashboard screen
 */
data class DashboardStats(
    val totalMembers: Int = 0,
    val activeLocations: Int = 0,
    val subDistricts: Int = 0,
    val yearOverYearGrowth: Double = 0.0,
    val topSubDistricts: List<SubDistrictStats> = emptyList(),
    val yearOverYearTrend: List<YearTrend> = emptyList()
)

/**
 * Statistics for a specific sub-district
 */
data class SubDistrictStats(
    val kelurahanName: String,
    val memberCount: Int,
    val kecamatanName: String
)

/**
 * Year-over-year trend data point
 */
data class YearTrend(
    val year: Int,
    val totalMembers: Int
)




