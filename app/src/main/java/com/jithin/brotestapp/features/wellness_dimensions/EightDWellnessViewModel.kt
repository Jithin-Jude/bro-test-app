package com.jithin.brotestapp.features.wellness_dimensions

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.collections.firstOrNull

class EightDWellnessViewModel(application: Application) : AndroidViewModel(application) {
    private val _dimensions = MutableStateFlow<List<WellnessDimension>>(emptyList())
    val dimensions: StateFlow<List<WellnessDimension>> = _dimensions.asStateFlow()

    init {
        loadDimensions()
    }

    private fun loadDimensions() {
        _dimensions.value = WellnessUtils.loadWellnessDimensionsFromAssets(getApplication())
    }

    fun getDimension(id: String): WellnessDimension? {
        return _dimensions.value.find { it.id == id } ?: _dimensions.value.firstOrNull()
    }
}
