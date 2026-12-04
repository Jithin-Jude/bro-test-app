package com.jithin.brotestapp.features.wellness_dimensions

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.jithin.brotestapp.core.ui.theme.BroTestAppTheme

class EightDWellnessHomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BroTestAppTheme {
                EightDWellnessHomeScreenView()
            }
        }
    }
}

@Composable
fun EightDWellnessHomeScreenView(modifier: Modifier = Modifier) {

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = modifier.padding(innerPadding)
        ) {
            Text("Hello World")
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