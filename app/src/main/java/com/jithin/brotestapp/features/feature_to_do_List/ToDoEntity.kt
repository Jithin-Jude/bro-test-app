package com.jithin.brotestapp.features.feature_to_do_List

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ToDoEntity(
    val id: String,
    val task: String,
    val isCompleted: Boolean,
) : Parcelable