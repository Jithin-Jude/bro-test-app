package com.jithin.brotestapp.features.wellness_dimensions

import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen {
    @Serializable
    data object Home : Screen

    @Serializable
    data class Emotional(val id: String = "emotional") : Screen

    @Serializable
    data class Occupational(val id: String = "occupational") : Screen

    @Serializable
    data class Intellectual(val id: String = "intellectual") : Screen

    @Serializable
    data class Environmental(val id: String = "environmental") : Screen

    @Serializable
    data class Financial(val id: String = "financial") : Screen

    @Serializable
    data class Physical(val id: String = "physical") : Screen

    @Serializable
    data class Social(val id: String = "social") : Screen

    @Serializable
    data class Spiritual(val id: String = "spiritual") : Screen
}
