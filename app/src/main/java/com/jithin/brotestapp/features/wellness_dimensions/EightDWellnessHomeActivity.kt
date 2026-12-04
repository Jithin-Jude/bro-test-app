package com.jithin.brotestapp.features.wellness_dimensions

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jithin.brotestapp.core.ui.theme.BroTestAppTheme
import com.jithin.brotestapp.features.wellness_dimensions.compose.EmotionalWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.EnvironmentalWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.FinancialWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.IntellectualWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.OccupationalWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.PhysicalWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.SocialWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.SpiritualWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension

class EightDWellnessHomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BroTestAppTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            EightDWellnessHomeScreenView(
                onNavigate = { route -> navController.navigate(route) }
            )
        }
        composable("emotional") {
            EmotionalWellnessScreenView()
        }
        composable("occupational") {
            OccupationalWellnessScreenView()
        }
        composable("intellectual") {
            IntellectualWellnessScreenView()
        }
        composable("environmental") {
            EnvironmentalWellnessScreenView()
        }
        composable("financial") {
            FinancialWellnessScreenView()
        }
        composable("physical") {
            PhysicalWellnessScreenView()
        }
        composable("social") {
            SocialWellnessScreenView()
        }
        composable("spiritual") {
            SpiritualWellnessScreenView()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EightDWellnessHomeScreenView(
    modifier: Modifier = Modifier,
    onNavigate: (String) -> Unit = {}
) {
    val dimensions = listOf(
        WellnessDimension(
            title = "Emotional",
            route = "emotional",
            icon = Icons.Default.Favorite,
            shortDescription = "Coping effectively with life & relationships"
        ),
        WellnessDimension(
            title = "Occupational",
            route = "occupational",
            icon = Icons.Default.Work,
            shortDescription = "Personal satisfaction & enrichment through work"
        ),
        WellnessDimension(
            title = "Intellectual",
            route = "intellectual",
            icon = Icons.Default.School,
            shortDescription = "Creative abilities & expanding knowledge"
        ),
        WellnessDimension(
            title = "Environmental",
            route = "environmental",
            icon = Icons.Default.Eco,
            shortDescription = "Good health in pleasant surroundings"
        ),
        WellnessDimension(
            title = "Financial",
            route = "financial",
            icon = Icons.Default.AttachMoney,
            shortDescription = "Satisfaction with financial situations"
        ),
        WellnessDimension(
            title = "Social",
            route = "social",
            icon = Icons.Default.People,
            shortDescription = "Connection, belonging, and support"
        ),
        WellnessDimension(
            title = "Physical",
            route = "physical",
            icon = Icons.Default.FitnessCenter,
            shortDescription = "Activity, nutrition, and adequate sleep"
        ),
        WellnessDimension(
            title = "Spiritual",
            route = "spiritual",
            icon = Icons.Default.SelfImprovement,
            shortDescription = "Meaning and purpose in life"
        )
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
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

@Composable
fun WellnessDimensionCard(
    dimension: WellnessDimension,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(170.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(44.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = dimension.icon,
                        contentDescription = dimension.title,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = dimension.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = dimension.shortDescription,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EightDWellnessHomeScreenViewPreview() {
    BroTestAppTheme {
        EightDWellnessHomeScreenView()
    }
}
