package com.jithin.brotestapp.features.wellness_dimensions.compose.screens

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.jithin.brotestapp.features.wellness_dimensions.WellnessUtils
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessArticle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/*
 * --------------------------------------------------------------------------
 * File: DiscoverScreenViewViewModel.kt
 * Developer: <Jithin/Jude>
 * Created: 04/12/26
 * Copyright © 2026. All rights reserved.
 * --------------------------------------------------------------------------
 */

class DiscoverScreenViewViewModel(application: Application) : AndroidViewModel(application) {
    private val _articles = MutableStateFlow<List<WellnessArticle>>(emptyList())
    val articles: StateFlow<List<WellnessArticle>> = _articles.asStateFlow()

    init {
        loadArticles()
    }

    private fun loadArticles() {
        _articles.value = WellnessUtils.loadWellnessArticlesFromAssets(getApplication())
    }
}
