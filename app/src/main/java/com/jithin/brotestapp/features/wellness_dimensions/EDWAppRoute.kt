package com.jithin.brotestapp.features.wellness_dimensions

import kotlinx.serialization.Serializable

@Serializable
sealed interface EDWAppRoute {
    @Serializable
    data object Home : EDWAppRoute

    @Serializable
    data class Emotional(val id: String = "emotional") : EDWAppRoute

    @Serializable
    data class Occupational(val id: String = "occupational") : EDWAppRoute

    @Serializable
    data class Intellectual(val id: String = "intellectual") : EDWAppRoute

    @Serializable
    data class Environmental(val id: String = "environmental") : EDWAppRoute

    @Serializable
    data class Financial(val id: String = "financial") : EDWAppRoute

    @Serializable
    data class Physical(val id: String = "physical") : EDWAppRoute

    @Serializable
    data class Social(val id: String = "social") : EDWAppRoute

    @Serializable
    data class Spiritual(val id: String = "spiritual") : EDWAppRoute
}
