package com.jithin.brotestapp.features.wellness_dimensions

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension
import com.jithin.brotestapp.features.wellness_dimensions.data.datasource.WellnessDataSourceImpl
import com.jithin.brotestapp.features.wellness_dimensions.data.repository.WellnessRepositoryImpl
import com.jithin.brotestapp.features.wellness_dimensions.domain.usecase.GetWellnessDimensionByIdUseCase
import com.jithin.brotestapp.features.wellness_dimensions.domain.usecase.GetWellnessDimensionsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class EightDWellnessViewModel(
    application: Application,
    private val getWellnessDimensionsUseCase: GetWellnessDimensionsUseCase,
    private val getWellnessDimensionByIdUseCase: GetWellnessDimensionByIdUseCase
) : AndroidViewModel(application) {

    constructor(application: Application) : this(
        application = application,
        getWellnessDimensionsUseCase = GetWellnessDimensionsUseCase(
            WellnessRepositoryImpl(WellnessDataSourceImpl(application))
        ),
        getWellnessDimensionByIdUseCase = GetWellnessDimensionByIdUseCase(
            WellnessRepositoryImpl(WellnessDataSourceImpl(application))
        )
    )

    private val _dimensions = MutableStateFlow<List<WellnessDimension>>(emptyList())
    val dimensions: StateFlow<List<WellnessDimension>> = _dimensions.asStateFlow()

    init {
        loadDimensions()
    }

    private fun loadDimensions() {
        _dimensions.value = getWellnessDimensionsUseCase()
    }

    fun getDimension(id: String): WellnessDimension? {
        return getWellnessDimensionByIdUseCase(id)
    }
}
