package com.jithin.brotestapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.google.android.material.expandable.ExpandableWidget
import com.jithin.brotestapp.core.ui.theme.BroTestAppTheme

class BroReviewActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BroTestAppTheme {
                BroReviewActivityScreenView()
            }
        }
    }
}

@Composable
fun BroReviewActivityScreenView(modifier: Modifier = Modifier) {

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
fun BroReviewActivityScreenViewPreview() {
    BroTestAppTheme {
        BroReviewActivityScreenView()
    }
}