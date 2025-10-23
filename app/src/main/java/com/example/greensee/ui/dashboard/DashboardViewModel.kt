package com.example.greensee.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.greensee.domain.model.DashboardStats
import com.example.greensee.domain.usecase.GetDashboardDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for Dashboard screen
 * Manages dashboard state and data loading
 */
@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getDashboardDataUseCase: GetDashboardDataUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()
    
    private val _selectedYear = MutableStateFlow(2023)
    val selectedYear: StateFlow<Int> = _selectedYear.asStateFlow()
    
    init {
        // Load mock data initially to avoid Firebase issues
        loadMockData()
    }
    
    fun onYearSelected(year: Int) {
        _selectedYear.value = year
        loadMockData()
    }
    
    private fun loadMockData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Create mock data for testing
                val mockStats = DashboardStats(
                    totalMembers = 1250,
                    activeLocations = 45,
                    subDistricts = 12,
                    yearOverYearGrowth = 15.5,
                    topSubDistricts = listOf(
                        com.example.greensee.domain.model.SubDistrictStats("Batununggal", 150, "Bandung Kidul"),
                        com.example.greensee.domain.model.SubDistrictStats("Cijaura", 120, "Bandung Kidul"),
                        com.example.greensee.domain.model.SubDistrictStats("Mengger", 100, "Bandung Kidul")
                    ),
                    yearOverYearTrend = listOf(
                        com.example.greensee.domain.model.YearTrend(2022, 1080),
                        com.example.greensee.domain.model.YearTrend(2023, 1250)
                    )
                )
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    stats = mockStats,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error occurred"
                )
            }
        }
    }
    
    fun refreshData() {
        loadMockData()
    }
}

data class DashboardUiState(
    val isLoading: Boolean = false,
    val stats: DashboardStats? = null,
    val error: String? = null
)
