package com.jithin.brotestapp.features.wellness_dimensions

import kotlinx.serialization.Serializable

@Serializable
sealed interface EDWBottomNavigationRoute {
    @Serializable
    data object Home : EDWBottomNavigationRoute

    @Serializable
    data object Discover : EDWBottomNavigationRoute

    @Serializable
    data object Journal : EDWBottomNavigationRoute

    @Serializable
    data object Progress : EDWBottomNavigationRoute
}
