package com.jithin.brotestapp.features.wellness_dimensions.compose.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jithin.brotestapp.features.wellness_dimensions.EDWAppRoute
import com.jithin.brotestapp.features.wellness_dimensions.EightDWellnessViewModel
import com.jithin.brotestapp.features.wellness_dimensions.compose.widgets.WellnessDimensionCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EightDWellnessHomeScreenView(
    modifier: Modifier = Modifier,
    viewModel: EightDWellnessViewModel = viewModel(),
    onNavigate: (EDWAppRoute) -> Unit = {}
) {
    val dimensions by viewModel.dimensions.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "8Ds of Wellness",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(dimensions) { dimension ->
                WellnessDimensionCard(
                    dimension = dimension,
                    onClick = { onNavigate(dimension.route) }
                )
            }
        }
    }
}
