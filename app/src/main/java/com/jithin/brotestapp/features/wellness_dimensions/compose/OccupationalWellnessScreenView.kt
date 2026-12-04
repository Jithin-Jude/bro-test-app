package com.jithin.brotestapp.features.wellness_dimensions.compose

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


/*
 * --------------------------------------------------------------------------
 * File: OccupationalWellnessScreenView.dart
 * Developer: <Jithin/Jude>
 * Created: 04/12/26
 * Copyright © 2026. All rights reserved.
 * --------------------------------------------------------------------------
 */

@Composable
fun OccupationalWellnessScreenView(modifier: Modifier = Modifier) {

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = modifier.padding(innerPadding)
        ) {
            Text("Occupational Wellness")
        }
    }
}