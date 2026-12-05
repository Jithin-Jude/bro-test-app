package com.jithin.brotestapp.features.wellness_dimensions

import android.content.Context
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Work
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessDimension
import org.json.JSONArray


/*
 * --------------------------------------------------------------------------
 * File: WellnessUtils.kt
 * Developer: <Jithin/KJose>
 * Created: 04/12/26
 * Copyright © 2026. All rights reserved.
 * --------------------------------------------------------------------------
 */

object WellnessUtils {

    fun loadWellnessDimensionsFromAssets(context: Context): List<WellnessDimension> {
        val dimensions = mutableListOf<WellnessDimension>()
        try {
            val jsonString = context.assets.open("wellness_dimensions.json").bufferedReader().use { it.readText() }
            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val jsonObject = jsonArray.getJSONObject(i)
                val id = jsonObject.getString("id")
                val title = jsonObject.getString("title")
                val iconName = jsonObject.getString("icon")
                val shortDescription = jsonObject.getString("shortDescription")
                val longDescription = jsonObject.getString("longDescription")

                val icon = when (iconName.lowercase()) {
                    "favorite" -> Icons.Default.Favorite
                    "work" -> Icons.Default.Work
                    "school" -> Icons.Default.School
                    "eco" -> Icons.Default.Eco
                    "attachmoney" -> Icons.Default.AttachMoney
                    "people" -> Icons.Default.People
                    "fitnesscenter" -> Icons.Default.FitnessCenter
                    "selfimprovement" -> Icons.Default.SelfImprovement
                    else -> Icons.Default.Favorite
                }

                val screen = when (id.lowercase()) {
                    "emotional" -> Screen.Emotional(id)
                    "occupational" -> Screen.Occupational(id)
                    "intellectual" -> Screen.Intellectual(id)
                    "environmental" -> Screen.Environmental(id)
                    "financial" -> Screen.Financial(id)
                    "physical" -> Screen.Physical(id)
                    "social" -> Screen.Social(id)
                    "spiritual" -> Screen.Spiritual(id)
                    else -> Screen.Home
                }

                dimensions.add(
                    WellnessDimension(
                        id = id,
                        title = title,
                        route = screen,
                        icon = icon,
                        shortDescription = shortDescription,
                        longDescription = longDescription
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return dimensions
    }
}
