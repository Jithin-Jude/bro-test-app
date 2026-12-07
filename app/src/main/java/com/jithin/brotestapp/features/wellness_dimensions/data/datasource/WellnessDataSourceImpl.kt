package com.jithin.brotestapp.features.wellness_dimensions.data.datasource

import android.content.Context
import com.jithin.brotestapp.features.wellness_dimensions.WellnessUtils
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessArticle
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension

class WellnessDataSourceImpl(
    private val context: Context
) : WellnessDataSource {
    override fun getWellnessDimensions(): List<WellnessDimension> {
        return WellnessUtils.loadWellnessDimensionsFromAssets(context)
    }

    override fun getWellnessArticles(): List<WellnessArticle> {
        return WellnessUtils.loadWellnessArticlesFromAssets(context)
    }
}
