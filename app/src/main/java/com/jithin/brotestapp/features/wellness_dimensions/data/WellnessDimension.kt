package com.jithin.brotestapp.features.wellness_dimensions.data

import androidx.compose.ui.graphics.vector.ImageVector


/*
 * --------------------------------------------------------------------------
 * File: WellnessDimension.dart
 * Developer: <Jithin/Jude>
 * Created: 04/12/26
 * Copyright © 2026. All rights reserved.
 * --------------------------------------------------------------------------
 */

data class WellnessDimension(
    val title: String,
    val route: String,
    val icon: ImageVector,
    val shortDescription: String,
    val longDescription: String
)