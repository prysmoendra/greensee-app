package com.example.greensee.ui.datatable

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.greensee.data.model.UrbanFarmingData
import com.example.greensee.domain.usecase.GetFilteredDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for Data Table screen
 * Manages data filtering, search, and export operations
 */
@HiltViewModel
class DataTableViewModel @Inject constructor(
    private val getFilteredDataUseCase: GetFilteredDataUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(DataTableUiState())
    val uiState: StateFlow<DataTableUiState> = _uiState.asStateFlow()
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    private val _selectedYears = MutableStateFlow(listOf(2023))
    val selectedYears: StateFlow<List<Int>> = _selectedYears.asStateFlow()
    
    init {
        loadMockData()
    }
    
    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        loadMockData()
    }
    
    fun onYearSelectionChanged(years: List<Int>) {
        _selectedYears.value = years
        loadMockData()
    }
    
    fun clearFilters() {
        _searchQuery.value = ""
        _selectedYears.value = listOf(2023)
        loadMockData()
    }
    
    private fun loadMockData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Create mock data for testing
                val mockData = listOf(
                    UrbanFarmingData(
                        id = "1",
                        year = 2023,
                        kemendagri_nama_kecamatan = "Bandung Kidul",
                        kemendagri_nama_desa_kelurahan = "Batununggal",
                        lokasi_urban_farming = "Jl. Merdeka No. 123",
                        jumlah_anggota = 150,
                        satuan = "orang"
                    ),
                    UrbanFarmingData(
                        id = "2",
                        year = 2023,
                        kemendagri_nama_kecamatan = "Bandung Kidul",
                        kemendagri_nama_desa_kelurahan = "Cijaura",
                        lokasi_urban_farming = "Jl. Cijaura No. 45",
                        jumlah_anggota = 120,
                        satuan = "orang"
                    ),
                    UrbanFarmingData(
                        id = "3",
                        year = 2023,
                        kemendagri_nama_kecamatan = "Bandung Kidul",
                        kemendagri_nama_desa_kelurahan = "Mengger",
                        lokasi_urban_farming = "Jl. Mengger No. 67",
                        jumlah_anggota = 100,
                        satuan = "orang"
                    ),
                    UrbanFarmingData(
                        id = "4",
                        year = 2022,
                        kemendagri_nama_kecamatan = "Bandung Kidul",
                        kemendagri_nama_desa_kelurahan = "Batununggal",
                        lokasi_urban_farming = "Jl. Merdeka No. 123",
                        jumlah_anggota = 130,
                        satuan = "orang"
                    )
                )
                
                // Filter mock data based on search and year selection
                val filteredData = mockData.filter { data ->
                    val matchesYear = _selectedYears.value.isEmpty() || _selectedYears.value.contains(data.year)
                    val matchesSearch = _searchQuery.value.isBlank() || 
                        data.kemendagri_nama_desa_kelurahan.contains(_searchQuery.value, ignoreCase = true) ||
                        data.kemendagri_nama_kecamatan.contains(_searchQuery.value, ignoreCase = true) ||
                        data.lokasi_urban_farming.contains(_searchQuery.value, ignoreCase = true)
                    
                    matchesYear && matchesSearch
                }
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    data = filteredData,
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

data class DataTableUiState(
    val isLoading: Boolean = false,
    val data: List<UrbanFarmingData> = emptyList(),
    val error: String? = null
)
