package com.jithin.brotestapp.features.wellness_dimensions

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.jithin.brotestapp.core.ui.theme.BroTestAppTheme
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.EightDWellnessHomeScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.EmotionalWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.EnvironmentalWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.FinancialWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.IntellectualWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.OccupationalWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.PhysicalWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.SocialWellnessScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.SpiritualWellnessScreenView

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
