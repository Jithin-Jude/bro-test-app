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
import com.jithin.brotestapp.features.wellness_dimensions.data.LearnItem
import com.jithin.brotestapp.features.wellness_dimensions.data.PracticeItem
import com.jithin.brotestapp.features.wellness_dimensions.data.WellnessArticle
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
                val whyItMatters = jsonObject.optString("whyItMatters", "Nurturing this dimension creates balance, resilience, and an overall higher quality of life.")

                val practicesList = mutableListOf<PracticeItem>()
                val practicesArray = jsonObject.optJSONArray("practices")
                if (practicesArray != null) {
                    for (j in 0 until practicesArray.length()) {
                        val pObj = practicesArray.getJSONObject(j)
                        practicesList.add(
                            PracticeItem(
                                title = pObj.getString("title"),
                                description = pObj.getString("description"),
                                duration = pObj.getString("duration")
                            )
                        )
                    }
                }

                val learnItemsList = mutableListOf<LearnItem>()
                val learnArray = jsonObject.optJSONArray("learnItems")
                if (learnArray != null) {
                    for (j in 0 until learnArray.length()) {
                        val lObj = learnArray.getJSONObject(j)
                        learnItemsList.add(
                            LearnItem(
                                title = lObj.getString("title"),
                                readTime = lObj.getString("readTime"),
                                content = lObj.getString("content")
                            )
                        )
                    }
                }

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

                val edwAppNavigationRoute = if (id.isNotBlank()) {
                    EDWAppNavigationRoute.WellnessDetails(id)
                } else {
                    EDWAppNavigationRoute.Home
                }

                dimensions.add(
                    WellnessDimension(
                        id = id,
                        title = title,
                        route = edwAppNavigationRoute,
                        icon = icon,
                        shortDescription = shortDescription,
                        longDescription = longDescription,
                        whyItMatters = whyItMatters,
                        practices = practicesList,
                        learnItems = learnItemsList
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return dimensions
    }

    fun loadWellnessArticlesFromAssets(context: Context): List<WellnessArticle> {
        val articles = mutableListOf<WellnessArticle>()
        try {
            val jsonString = context.assets.open("wellness_articles.json").bufferedReader().use { it.readText() }
            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val jsonObject = jsonArray.getJSONObject(i)
                articles.add(
                    WellnessArticle(
                        title = jsonObject.getString("title"),
                        subtitle = jsonObject.getString("subtitle"),
                        link = jsonObject.getString("link")
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return articles
    }
}
