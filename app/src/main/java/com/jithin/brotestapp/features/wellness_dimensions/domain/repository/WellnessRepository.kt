package com.jithin.brotestapp.features.wellness_dimensions.domain.repository

import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessArticle
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension

interface WellnessRepository {
    fun getWellnessDimensions(): List<WellnessDimension>
    fun getWellnessArticles(): List<WellnessArticle>
}
