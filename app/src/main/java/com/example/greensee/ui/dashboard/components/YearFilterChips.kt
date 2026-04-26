package com.example.greensee.ui.dashboard.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Year filter chips for selecting data year
 * Allows users to switch between different years
 */
@Composable
fun YearFilterChips(
    selectedYear: Int,
    onYearSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val availableYears = listOf(2022, 2023)
    
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(availableYears) { year ->
            FilterChip(
                onClick = { onYearSelected(year) },
                label = { Text(year.toString()) },
                selected = selectedYear == year,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
    }
}




