package com.jithin.brotestapp.features.wellness_dimensions.compose.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jithin.brotestapp.features.wellness_dimensions.EDWAppRoute
import com.jithin.brotestapp.features.wellness_dimensions.EightDWellnessViewModel
import com.jithin.brotestapp.features.wellness_dimensions.compose.widgets.EDWBottomBar
import com.jithin.brotestapp.features.wellness_dimensions.compose.widgets.EDWBottomNavItem
import com.jithin.brotestapp.features.wellness_dimensions.compose.widgets.WellnessDimensionsGrid

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EightDWellnessHomeScreenView(
    modifier: Modifier = Modifier,
    viewModel: EightDWellnessViewModel = viewModel(),
    onNavigate: (EDWAppRoute) -> Unit = {}
) {
    val dimensions by viewModel.dimensions.collectAsStateWithLifecycle()

    val bottomNavItems = listOf(
        EDWBottomNavItem("Home", Icons.Default.Home, "home"),
        EDWBottomNavItem("Discover", Icons.Default.Explore, "discover"),
        EDWBottomNavItem("Journal", Icons.Default.Book, "journal"),
        EDWBottomNavItem("Progress", Icons.Default.BarChart, "progress")
    )

    var currentRoute by rememberSaveable { mutableStateOf("home") }

    val currentTitle = when (currentRoute) {
        "home" -> "8Ds of Wellness"
        "discover" -> "Discover"
        "journal" -> "Journal"
        "progress" -> "Progress"
        else -> "8Ds of Wellness"
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = currentTitle,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        },
        bottomBar = {
            EDWBottomBar(
                items = bottomNavItems,
                currentRoute = currentRoute,
                onItemClick = { item ->
                    currentRoute = item.route
                }
            )
        }
    ) { innerPadding ->
        val contentModifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)

        when (currentRoute) {
            "home" -> {
                WellnessDimensionsGrid(
                    dimensions = dimensions,
                    onDimensionClick = onNavigate,
                    modifier = contentModifier
                )
            }
            "discover" -> {
                EDWPlaceholderScreen(
                    title = "Discover",
                    modifier = contentModifier
                )
            }
            "journal" -> {
                EDWPlaceholderScreen(
                    title = "Journal",
                    modifier = contentModifier
                )
            }
            "progress" -> {
                EDWPlaceholderScreen(
                    title = "Progress",
                    modifier = contentModifier
                )
            }
        }
    }
}
