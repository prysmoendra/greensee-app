package com.example.greensee.ui.dashboard.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.greensee.domain.model.YearTrend
import com.example.greensee.ui.theme.GreenSeeChartPrimary
import kotlin.math.max
import kotlin.math.min

/**
 * Line chart component for displaying year-over-year trends
 * Shows growth trajectory across years
 */
@Composable
fun LineChartComponent(
    data: List<YearTrend>,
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
                        text = "No trend data available",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LineChart(
                    data = data,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )
            }
        }
    }
}

@Composable
private fun LineChart(
    data: List<YearTrend>,
    modifier: Modifier = Modifier
) {
    val maxValue = data.maxOfOrNull { it.totalMembers } ?: 1
    val minValue = data.minOfOrNull { it.totalMembers } ?: 0
    
    Canvas(modifier = modifier) {
        val canvasWidth = size.width
        val canvasHeight = size.height
        val padding = 40f
        
        val chartWidth = canvasWidth - (padding * 2)
        val chartHeight = canvasHeight - (padding * 2)
        
        // Draw grid lines
        drawGridLines(
            canvasWidth = canvasWidth,
            canvasHeight = canvasHeight,
            padding = padding
        )
        
        // Draw line chart
        if (data.size > 1) {
            drawLineChart(
                data = data,
                maxValue = maxValue,
                minValue = minValue,
                chartWidth = chartWidth,
                chartHeight = chartHeight,
                padding = padding
            )
        }
        
        // Draw data points
        drawDataPoints(
            data = data,
            maxValue = maxValue,
            minValue = minValue,
            chartWidth = chartWidth,
            chartHeight = chartHeight,
            padding = padding
        )
    }
}

private fun DrawScope.drawGridLines(
    canvasWidth: Float,
    canvasHeight: Float,
    padding: Float
) {
    val gridColor = Color.Gray.copy(alpha = 0.3f)
    val strokeWidth = 1.dp.toPx()
    
    // Horizontal grid lines
    for (i in 0..4) {
        val y = padding + (canvasHeight - padding * 2) * i / 4
        drawLine(
            color = gridColor,
            start = Offset(padding, y),
            end = Offset(canvasWidth - padding, y),
            strokeWidth = strokeWidth
        )
    }
    
    // Vertical grid lines
    for (i in 0..4) {
        val x = padding + (canvasWidth - padding * 2) * i / 4
        drawLine(
            color = gridColor,
            start = Offset(x, padding),
            end = Offset(x, canvasHeight - padding),
            strokeWidth = strokeWidth
        )
    }
}

private fun DrawScope.drawLineChart(
    data: List<YearTrend>,
    maxValue: Int,
    minValue: Int,
    chartWidth: Float,
    chartHeight: Float,
    padding: Float
) {
    val points = data.mapIndexed { index, item ->
        val x = padding + (chartWidth * index / (data.size - 1))
        val y = padding + chartHeight * (1f - (item.totalMembers - minValue).toFloat() / (maxValue - minValue))
        Offset(x, y)
    }
    
    for (i in 0 until points.size - 1) {
        drawLine(
            color = GreenSeeChartPrimary,
            start = points[i],
            end = points[i + 1],
            strokeWidth = 3.dp.toPx()
        )
    }
}

private fun DrawScope.drawDataPoints(
    data: List<YearTrend>,
    maxValue: Int,
    minValue: Int,
    chartWidth: Float,
    chartHeight: Float,
    padding: Float
) {
    data.forEachIndexed { index, item ->
        val x = padding + (chartWidth * index / (data.size - 1))
        val y = padding + chartHeight * (1f - (item.totalMembers - minValue).toFloat() / (maxValue - minValue))
        
        drawCircle(
            color = GreenSeeChartPrimary,
            radius = 6.dp.toPx(),
            center = Offset(x, y)
        )
    }
}




