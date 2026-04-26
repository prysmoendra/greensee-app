package com.example.greensee.ui.datatable.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Year filter chips for data table
 * Allows multi-select of years for filtering
 */
@Composable
fun YearFilterChips(
    selectedYears: List<Int>,
    onYearSelectionChanged: (List<Int>) -> Unit,
    modifier: Modifier = Modifier
) {
    val availableYears = listOf(2022, 2023)
    
    Column {
        Text(
            text = "Filter by Year",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = MaterialTheme.typography.titleMedium.fontWeight
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        LazyRow(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(availableYears) { year ->
                FilterChip(
                    onClick = {
                        val newSelection = if (selectedYears.contains(year)) {
                            selectedYears - year
                        } else {
                            selectedYears + year
                        }
                        onYearSelectionChanged(newSelection)
                    },
                    label = { Text(year.toString()) },
                    selected = selectedYears.contains(year),
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
        
        if (selectedYears.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            TextButton(
                onClick = { onYearSelectionChanged(emptyList()) }
            ) {
                Text("Clear Filters")
            }
        }
    }
}




