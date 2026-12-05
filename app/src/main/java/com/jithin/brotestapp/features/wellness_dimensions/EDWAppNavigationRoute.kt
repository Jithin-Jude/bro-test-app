package com.jithin.brotestapp.features.wellness_dimensions

import kotlinx.serialization.Serializable

@Serializable
sealed interface EDWAppNavigationRoute {
    @Serializable
    data object Home : EDWAppNavigationRoute

    @Serializable
    data class WellnessDetails(val id: String) : EDWAppNavigationRoute

    @Serializable
    data object Settings : EDWAppNavigationRoute

    @Serializable
    data object PrivacyPolicy : EDWAppNavigationRoute
}
