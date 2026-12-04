package com.jithin.brotestapp.features.wellness_dimensions

import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen {
    @Serializable
    data object Home : Screen

    @Serializable
    data object Emotional : Screen

    @Serializable
    data object Occupational : Screen

    @Serializable
    data object Intellectual : Screen

    @Serializable
    data object Environmental : Screen

    @Serializable
    data object Financial : Screen

    @Serializable
    data object Physical : Screen

    @Serializable
    data object Social : Screen

    @Serializable
    data object Spiritual : Screen
}
