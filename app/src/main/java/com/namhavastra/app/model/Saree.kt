package com.namhavastra.app.model

import com.google.firebase.firestore.Exclude
import com.google.firebase.firestore.IgnoreExtraProperties

/**
 * Data model for a Saree item in the Loom Gallery.
 */
@IgnoreExtraProperties
data class Saree(
    @get:Exclude val id: String = "",
    val title: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val price: Double = 0.0,
    val material: String = "",
    val patternType: String = "",
    val colors: List<String> = emptyList(),
    val weaverName: String = "",
    val weaverPhone: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
