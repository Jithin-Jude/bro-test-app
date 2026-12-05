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
        startDestination = EDWAppNavigationRoute.Home,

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
        composable<EDWAppNavigationRoute.Home> {
            EightDWellnessHomeScreenView(
                onNavigate = { screen ->
                    navController.navigate(route = screen)
                }
            )
        }
        composable<EDWAppNavigationRoute.Emotional> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppNavigationRoute.Emotional>()
            EmotionalWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppNavigationRoute.Occupational> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppNavigationRoute.Occupational>()
            OccupationalWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppNavigationRoute.Intellectual> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppNavigationRoute.Intellectual>()
            IntellectualWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppNavigationRoute.Environmental> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppNavigationRoute.Environmental>()
            EnvironmentalWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppNavigationRoute.Financial> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppNavigationRoute.Financial>()
            FinancialWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppNavigationRoute.Physical> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppNavigationRoute.Physical>()
            PhysicalWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppNavigationRoute.Social> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppNavigationRoute.Social>()
            SocialWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppNavigationRoute.Spiritual> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppNavigationRoute.Spiritual>()
            SpiritualWellnessScreenView(
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
