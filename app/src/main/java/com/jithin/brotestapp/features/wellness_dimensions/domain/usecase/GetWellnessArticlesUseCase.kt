package com.jithin.brotestapp.features.wellness_dimensions.domain.usecase

import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessArticle
import com.jithin.brotestapp.features.wellness_dimensions.domain.repository.WellnessRepository

class GetWellnessArticlesUseCase(
    private val repository: WellnessRepository
) {
    operator fun invoke(): List<WellnessArticle> {
        return repository.getWellnessArticles()
    }
}
