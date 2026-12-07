package com.jithin.brotestapp.features.wellness_dimensions.compose.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jithin.brotestapp.features.wellness_dimensions.EDWAppNavigationRoute
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension

@Composable
fun WellnessDimensionsGrid(
    dimensions: List<WellnessDimension>,
    onDimensionClick: (EDWAppNavigationRoute) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 170.dp),
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(dimensions) { dimension ->
            WellnessDimensionCard(
                dimension = dimension,
                onClick = { onDimensionClick(dimension.route) }
            )
        }
    }
}
