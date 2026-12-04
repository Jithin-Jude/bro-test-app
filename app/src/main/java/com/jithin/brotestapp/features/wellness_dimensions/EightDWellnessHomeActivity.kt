package com.jithin.brotestapp.features.wellness_dimensions

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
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
        "Emotional" to "emotional",
        "Occupational" to "occupational",
        "Intellectual" to "intellectual",
        "Environmental" to "environmental",
        "Financial" to "financial",
        "Physical" to "physical",
        "Social" to "social",
        "Spiritual" to "spiritual"
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("8D Wellness Home") }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            items(dimensions) { (title, route) ->
                Button(
                    onClick = { onNavigate(route) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text(title)
                }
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