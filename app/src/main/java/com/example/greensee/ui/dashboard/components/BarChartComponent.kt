package com.example.greensee.ui.dashboard.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.greensee.domain.model.SubDistrictStats
import com.example.greensee.ui.theme.GreenSeeChartPrimary

/**
 * Bar chart component for displaying sub-district statistics
 * Shows top sub-districts by member count
 */
@Composable
fun BarChartComponent(
    data: List<SubDistrictStats>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            if (data.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No data available",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(data.take(10)) { item ->
                        BarChartItem(
                            label = item.kelurahanName,
                            value = item.memberCount,
                            maxValue = data.maxOfOrNull { it.memberCount } ?: 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BarChartItem(
    label: String,
    value: Int,
    maxValue: Int,
    modifier: Modifier = Modifier
) {
    val progress = if (maxValue > 0) value.toFloat() / maxValue.toFloat() else 0f
    
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = value.toString(),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = GreenSeeChartPrimary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )
    }
}




