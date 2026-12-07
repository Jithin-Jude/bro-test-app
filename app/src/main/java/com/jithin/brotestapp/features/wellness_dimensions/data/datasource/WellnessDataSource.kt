package com.jithin.brotestapp.features.wellness_dimensions.data.datasource

import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessArticle
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension

interface WellnessDataSource {
    fun getWellnessDimensions(): List<WellnessDimension>
    fun getWellnessArticles(): List<WellnessArticle>
}
