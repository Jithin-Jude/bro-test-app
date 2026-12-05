package com.jithin.brotestapp.features.wellness_dimensions.compose.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jithin.brotestapp.features.wellness_dimensions.EDWAppNavigationRoute
import com.jithin.brotestapp.features.wellness_dimensions.EDWBottomNavigationRoute
import com.jithin.brotestapp.features.wellness_dimensions.EightDWellnessViewModel
import com.jithin.brotestapp.features.wellness_dimensions.compose.widgets.EDWBottomBar
import com.jithin.brotestapp.features.wellness_dimensions.compose.widgets.EDWBottomNavItem
import com.jithin.brotestapp.features.wellness_dimensions.compose.widgets.EDWDrawerItem
import com.jithin.brotestapp.features.wellness_dimensions.compose.widgets.EDWNavigationDrawer
import com.jithin.brotestapp.features.wellness_dimensions.compose.widgets.WellnessDimensionsGrid
import kotlinx.coroutines.launch

private val BOTTOM_NAV_ITEMS = listOf(
    EDWBottomNavItem("Home", Icons.Default.Home, EDWBottomNavigationRoute.Home),
    EDWBottomNavItem("Discover", Icons.Default.Explore, EDWBottomNavigationRoute.Discover),
    EDWBottomNavItem("Journal", Icons.Default.Book, EDWBottomNavigationRoute.Journal),
    EDWBottomNavItem("Progress", Icons.Default.BarChart, EDWBottomNavigationRoute.Progress)
)

private val DRAWER_ITEMS = listOf(
    EDWDrawerItem("Settings", Icons.Default.Settings, EDWAppNavigationRoute.Settings),
    EDWDrawerItem("Privacy Policy", Icons.Default.Security, EDWAppNavigationRoute.PrivacyPolicy)
)

// Custom saver for EDWBottomNavigationRoute since we are using rememberSaveable.
private val EDWBottomNavigationRouteSaver: Saver<EDWBottomNavigationRoute, String> = Saver(
    save = { route ->
        when (route) {
            is EDWBottomNavigationRoute.Home -> "home"
            is EDWBottomNavigationRoute.Discover -> "discover"
            is EDWBottomNavigationRoute.Journal -> "journal"
            is EDWBottomNavigationRoute.Progress -> "progress"
        }
    },
    restore = { value ->
        when (value) {
            "discover" -> EDWBottomNavigationRoute.Discover
            "journal" -> EDWBottomNavigationRoute.Journal
            "progress" -> EDWBottomNavigationRoute.Progress
            else -> EDWBottomNavigationRoute.Home
        }
    }
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EightDWellnessHomeScreenView(
    modifier: Modifier = Modifier,
    viewModel: EightDWellnessViewModel = viewModel(),
    onNavigate: (EDWAppNavigationRoute) -> Unit = {}
) {
    val dimensions by viewModel.dimensions.collectAsStateWithLifecycle()

    var currentRoute by rememberSaveable(stateSaver = EDWBottomNavigationRouteSaver) {
        mutableStateOf(EDWBottomNavigationRoute.Home)
    }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()

    EDWNavigationDrawer(
        drawerState = drawerState,
        items = DRAWER_ITEMS,
        currentRoute = null,
        onItemClick = { item ->
            coroutineScope.launch {
                drawerState.close()
            }
            onNavigate(item.route)
        },
        modifier = modifier
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                if (currentRoute is EDWBottomNavigationRoute.Home) {
                    CenterAlignedTopAppBar(
                        title = {
                            Text(
                                text = "8Ds of Wellness",
                                fontWeight = FontWeight.Bold
                            )
                        },
                        navigationIcon = {
                            IconButton(
                                onClick = {
                                    coroutineScope.launch {
                                        drawerState.open()
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Menu,
                                    contentDescription = "Open Navigation Drawer"
                                )
                            }
                        }
                    )
                }
            },
            bottomBar = {
                EDWBottomBar(
                    items = BOTTOM_NAV_ITEMS,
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
                is EDWBottomNavigationRoute.Home -> {
                    WellnessDimensionsGrid(
                        dimensions = dimensions,
                        onDimensionClick = onNavigate,
                        modifier = contentModifier
                    )
                }
                is EDWBottomNavigationRoute.Discover -> {
                    EDWPlaceholderScreen(
                        title = "Discover",
                        modifier = contentModifier
                    )
                }
                is EDWBottomNavigationRoute.Journal -> {
                    EDWPlaceholderScreen(
                        title = "Journal",
                        modifier = contentModifier
                    )
                }
                is EDWBottomNavigationRoute.Progress -> {
                    EDWPlaceholderScreen(
                        title = "Progress",
                        modifier = contentModifier
                    )
                }
            }
        }
    }
}
