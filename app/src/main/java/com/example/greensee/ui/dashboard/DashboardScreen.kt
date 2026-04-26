package com.example.greensee.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.greensee.ui.dashboard.components.KpiCard
import com.example.greensee.ui.dashboard.components.YearFilterChips
import com.example.greensee.ui.dashboard.components.BarChartComponent
import com.example.greensee.ui.dashboard.components.LineChartComponent

/**
 * Dashboard screen displaying urban farming statistics
 * Shows KPIs, charts, and year-over-year trends
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val selectedYear by viewModel.selectedYear.collectAsState()
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "GreenSee Dashboard",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            YearFilterChips(
                selectedYear = selectedYear,
                onYearSelected = viewModel::onYearSelected
            )
        }
        
        if (uiState.isLoading) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
        
        uiState.error?.let { error ->
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = "Error: $error",
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        }
        
        uiState.stats?.let { stats ->
            // KPI Cards
            item {
                Text(
                    text = "Key Metrics",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Medium
                )
            }
            
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    KpiCard(
                        title = "Total Members",
                        value = stats.totalMembers.toString(),
                        modifier = Modifier.weight(1f)
                    )
                    KpiCard(
                        title = "Active Locations",
                        value = stats.activeLocations.toString(),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    KpiCard(
                        title = "Sub-districts",
                        value = stats.subDistricts.toString(),
                        modifier = Modifier.weight(1f)
                    )
                    KpiCard(
                        title = "YoY Growth",
                        value = "${String.format("%.1f", stats.yearOverYearGrowth)}%",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            // Bar Chart
            item {
                Text(
                    text = "Top Sub-districts by Members",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Medium
                )
            }
            
            item {
                BarChartComponent(
                    data = stats.topSubDistricts,
                    modifier = Modifier.height(300.dp)
                )
            }
            
            // Line Chart
            item {
                Text(
                    text = "Year-over-Year Trend",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Medium
                )
            }
            
            item {
                LineChartComponent(
                    data = stats.yearOverYearTrend,
                    modifier = Modifier.height(250.dp)
                )
            }
        }
    }
}




