package com.jithin.brotestapp.features.wellness_dimensions.domain.usecase

import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension
import com.jithin.brotestapp.features.wellness_dimensions.domain.repository.WellnessRepository

class GetWellnessDimensionByIdUseCase(
    private val repository: WellnessRepository
) {
    operator fun invoke(id: String): WellnessDimension? {
        val dimensions = repository.getWellnessDimensions()
        return dimensions.find { it.id == id } ?: dimensions.firstOrNull()
    }
}
