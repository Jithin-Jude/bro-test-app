package com.jithin.brotestapp.features.wellness_dimensions.data

import androidx.compose.ui.graphics.vector.ImageVector
import com.jithin.brotestapp.features.wellness_dimensions.EDWAppNavigationRoute


/*
 * --------------------------------------------------------------------------
 * File: WellnessDimension.kt
 * Developer: <Jithin/Jude>
 * Created: 04/12/26
 * Copyright © 2026. All rights reserved.
 * --------------------------------------------------------------------------
 */

data class WellnessDimension(
    val id: String,
    val title: String,
    val route: EDWAppNavigationRoute,
    val icon: ImageVector,
    val shortDescription: String,
    val longDescription: String,
    val whyItMatters: String,
    val practices: List<PracticeItem>,
    val learnItems: List<LearnItem>
)

data class PracticeItem(
    val title: String,
    val description: String,
    val duration: String
)

data class LearnItem(
    val title: String,
    val readTime: String,
    val content: String
)
