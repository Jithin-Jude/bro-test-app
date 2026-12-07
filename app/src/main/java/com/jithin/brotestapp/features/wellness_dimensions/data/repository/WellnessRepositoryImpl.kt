package com.jithin.brotestapp.features.wellness_dimensions.data.repository

import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessArticle
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension
import com.jithin.brotestapp.features.wellness_dimensions.data.datasource.WellnessDataSource
import com.jithin.brotestapp.features.wellness_dimensions.domain.repository.WellnessRepository

class WellnessRepositoryImpl(
    private val dataSource: WellnessDataSource
) : WellnessRepository {
    override fun getWellnessDimensions(): List<WellnessDimension> {
        return dataSource.getWellnessDimensions()
    }

    override fun getWellnessArticles(): List<WellnessArticle> {
        return dataSource.getWellnessArticles()
    }
}
