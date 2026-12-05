package com.jithin.brotestapp.features.wellness_dimensions

import kotlinx.serialization.Serializable

@Serializable
sealed interface EDWAppNavigationRoute {
    @Serializable
    data object Home : EDWAppNavigationRoute

    @Serializable
    data class Emotional(val id: String = "emotional") : EDWAppNavigationRoute

    @Serializable
    data class Occupational(val id: String = "occupational") : EDWAppNavigationRoute

    @Serializable
    data class Intellectual(val id: String = "intellectual") : EDWAppNavigationRoute

    @Serializable
    data class Environmental(val id: String = "environmental") : EDWAppNavigationRoute

    @Serializable
    data class Financial(val id: String = "financial") : EDWAppNavigationRoute

    @Serializable
    data class Physical(val id: String = "physical") : EDWAppNavigationRoute

    @Serializable
    data class Social(val id: String = "social") : EDWAppNavigationRoute

    @Serializable
    data class Spiritual(val id: String = "spiritual") : EDWAppNavigationRoute
}
