package com.namhavastra.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.namhavastra.app.model.ColorSwatch

/**
 * Displays a single color swatch with its name below it.
 * Used in the TrendBoard screen to show curated palettes.
 */
@Composable
fun ColorPaletteChip(
    swatch: ColorSwatch,
    modifier: Modifier = Modifier
) {
    val color = runCatching {
        Color(android.graphics.Color.parseColor(swatch.hexCode))
    }.getOrElse { Color(0xFFCCCCCC) }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(width = 56.dp, height = 56.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(color)
                .border(1.dp, Color(0xFFD4B896), RoundedCornerShape(12.dp))
        )
        Text(
            text = swatch.name,
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF6D4C2A),
            maxLines = 2,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        Text(
            text = swatch.hexCode,
            fontSize = 9.sp,
            color = Color(0xFF9E7C5C)
        )
    }
}

/**
 * A full color palette row showing multiple swatches for a trend item.
 */
@Composable
fun ColorPaletteRow(
    swatches: List<ColorSwatch>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top
    ) {
        swatches.take(5).forEach { swatch ->
            ColorPaletteChip(
                swatch = swatch,
                modifier = Modifier.width(60.dp)
            )
        }
    }
}