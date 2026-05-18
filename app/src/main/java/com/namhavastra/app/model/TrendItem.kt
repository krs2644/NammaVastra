package com.namhavastra.app.model

import com.google.firebase.firestore.Exclude
import com.google.firebase.firestore.IgnoreExtraProperties

/**
 * Data model for a fashion trend item shown on the Trend Board.
 */
@IgnoreExtraProperties
data class TrendItem(
    @get:Exclude val id: String = "",
    val title: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val category: String = "",
    val month: String = "",
    val colorPalette: List<ColorSwatch> = emptyList(),
    val tags: List<String> = emptyList()
)

/**
 * Represents a single color in a trend's color palette.
 */
data class ColorSwatch(
    val name: String = "",
    val hexCode: String = ""
)
