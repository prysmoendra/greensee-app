package com.example.greensee.ui.onboarding

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greensee.ui.theme.GreenSeePrimary

/**
 * Walkthrough screen with 3 tutorial pages
 * Introduces users to main app features
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun WalkthroughScreen(
    onWalkthroughCompleted: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    
    val pages = listOf(
        WalkthroughPage(
            title = "Dashboard Overview",
            description = "View key metrics and statistics about urban farming initiatives in Bandung",
            icon = "📊"
        ),
        WalkthroughPage(
            title = "Data Filtering",
            description = "Search and filter data by year, location, and other criteria to find specific information",
            icon = "🔍"
        ),
        WalkthroughPage(
            title = "Export Capabilities",
            description = "Export filtered data to CSV format for external analysis and research",
            icon = "📤"
        )
    )
    
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Skip button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(
                onClick = onWalkthroughCompleted
            ) {
                Text("Skip")
            }
        }
        
        // Pager content
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f)
        ) { page ->
            WalkthroughPageContent(
                page = pages[page],
                modifier = Modifier.fillMaxSize()
            )
        }
        
        // Page indicators
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(3) { index ->
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(8.dp)
                        .background(
                            color = if (index == pagerState.currentPage) GreenSeePrimary else MaterialTheme.colorScheme.outline,
                            shape = MaterialTheme.shapes.small
                        )
                )
            }
        }
        
        // Get Started button
        Button(
            onClick = onWalkthroughCompleted,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("Get Started")
        }
    }
}

@Composable
private fun WalkthroughPageContent(
    page: WalkthroughPage,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = page.icon,
            fontSize = 80.sp
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = page.title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = page.description,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

data class WalkthroughPage(
    val title: String,
    val description: String,
    val icon: String
)
