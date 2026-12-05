package com.jithin.brotestapp.features.wellness_dimensions

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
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
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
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
    private val viewModel: EightDWellnessViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BroTestAppTheme {
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun AppNavigation(viewModel: EightDWellnessViewModel) {
    val navController = rememberNavController()
    val dimensions by viewModel.dimensions.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = EDWAppRoute.Home,

        enterTransition = {
            slideInHorizontally(
                animationSpec = tween(1000),
                initialOffsetX = { fullWidth -> fullWidth }
            )
        },

        exitTransition = {
            ExitTransition.None
        },

        popEnterTransition = {
            EnterTransition.None
        },

        popExitTransition = {
            slideOutHorizontally(
                animationSpec = tween(1000),
                targetOffsetX = { fullWidth -> fullWidth }
            )
        }
    ) {
        composable<EDWAppRoute.Home> {
            EightDWellnessHomeScreenView(
                dimensions = dimensions,
                onNavigate = { screen ->
                    navController.navigate(route = screen)
                }
            )
        }
        composable<EDWAppRoute.Emotional> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppRoute.Emotional>()
            EmotionalWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppRoute.Occupational> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppRoute.Occupational>()
            OccupationalWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppRoute.Intellectual> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppRoute.Intellectual>()
            IntellectualWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppRoute.Environmental> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppRoute.Environmental>()
            EnvironmentalWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppRoute.Financial> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppRoute.Financial>()
            FinancialWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppRoute.Physical> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppRoute.Physical>()
            PhysicalWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppRoute.Social> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppRoute.Social>()
            SocialWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppRoute.Spiritual> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppRoute.Spiritual>()
            SpiritualWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EightDWellnessHomeScreenView(
    dimensions: List<WellnessDimension>,
    modifier: Modifier = Modifier,
    onNavigate: (EDWAppRoute) -> Unit = {}
) {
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
        EightDWellnessHomeScreenView(dimensions = emptyList())
    }
}
