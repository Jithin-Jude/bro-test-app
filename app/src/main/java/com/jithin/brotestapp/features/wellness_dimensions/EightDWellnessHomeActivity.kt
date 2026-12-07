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
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.EDWPrivacyPolicyScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.EDWSettingsScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.EightDWellnessHomeScreenView
import com.jithin.brotestapp.features.wellness_dimensions.compose.screens.WellnessDetailsScreenView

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
                viewModel = viewModel,
                onNavigate = { screen ->
                    navController.navigate(route = screen)
                }
            )
        }
        composable<EDWAppNavigationRoute.WellnessDetails> { backStackEntry ->
            val route = backStackEntry.toRoute<EDWAppNavigationRoute.WellnessDetails>()
            WellnessDetailsScreenView(
                viewModel = viewModel,
                id = route.id,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppNavigationRoute.Settings> {
            EDWSettingsScreenView(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<EDWAppNavigationRoute.PrivacyPolicy> {
            EDWPrivacyPolicyScreenView(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
