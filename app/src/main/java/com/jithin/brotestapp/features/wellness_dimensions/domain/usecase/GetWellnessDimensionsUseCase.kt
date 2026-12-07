package com.jithin.brotestapp.features.wellness_dimensions.domain.usecase

import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension
import com.jithin.brotestapp.features.wellness_dimensions.domain.repository.WellnessRepository

class GetWellnessDimensionsUseCase(
    private val repository: WellnessRepository
) {
    operator fun invoke(): List<WellnessDimension> {
        return repository.getWellnessDimensions()
    }
}
