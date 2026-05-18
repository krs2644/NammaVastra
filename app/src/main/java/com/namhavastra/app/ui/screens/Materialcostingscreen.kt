package com.namhavastra.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

@Composable
fun MaterialCostingScreen() {
    var materialCost by remember { mutableStateOf("") }
    var weavingHours by remember { mutableStateOf("") }
    var labourRate by remember { mutableStateOf("50") }
    var profitMargin by remember { mutableStateOf("30") }
    var calculatedPrice by remember { mutableStateOf<Double?>(null) }
    var breakdown by remember { mutableStateOf<CostBreakdown?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDF6EE))
            .verticalScroll(rememberScrollState())
    ) {
        // ── Header ────────────────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Color(0xFF2D5A27), Color(0xFF4CAF50))
                    )
                )
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            Column {
                Text(
                    text = "💰  Material Costing",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Know your worth — set a fair retail price",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }

        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {

            // ── Inputs ────────────────────────────────────────────────────────
            SectionLabel("Material Cost")
            CostingTextField(
                value = materialCost,
                onValueChange = { materialCost = it },
                label = "Raw material cost (₹)",
                hint = "e.g. Silk yarn, dyes, etc."
            )

            SectionLabel("Weaving Labour")
            CostingTextField(
                value = weavingHours,
                onValueChange = { weavingHours = it },
                label = "Total weaving hours"
            )
            CostingTextField(
                value = labourRate,
                onValueChange = { labourRate = it },
                label = "Labour rate per hour (₹)",
                hint = "Default: ₹50/hr"
            )

            SectionLabel("Profit Margin")
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Profit: ${profitMargin.toIntOrNull() ?: 30}%",
                    color = Color(0xFF2D5A27),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = "Fair minimum: 25%",
                    fontSize = 11.sp,
                    color = Color(0xFF7A9E76)
                )
            }
            Slider(
                value = profitMargin.toFloatOrNull() ?: 30f,
                onValueChange = { profitMargin = it.roundToInt().toString() },
                valueRange = 10f..60f,
                steps = 49,
                colors = SliderDefaults.colors(
                    thumbColor = Color(0xFF2D5A27),
                    activeTrackColor = Color(0xFF4CAF50),
                    inactiveTrackColor = Color(0xFFB8DDB5)
                )
            )

            // ── Calculate Button ──────────────────────────────────────────────
            Button(
                onClick = {
                    val mat = materialCost.toDoubleOrNull() ?: 0.0
                    val hours = weavingHours.toDoubleOrNull() ?: 0.0
                    val rate = labourRate.toDoubleOrNull() ?: 50.0
                    val profit = profitMargin.toDoubleOrNull() ?: 30.0
                    val result = calculateRetailPrice(mat, hours, rate, profit)
                    calculatedPrice = result.retailPrice
                    breakdown = result
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2D5A27))
            ) {
                Text(
                    text = "Calculate Fair Price",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }

            // ── Result Card ───────────────────────────────────────────────────
            breakdown?.let { b ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF0FFF0)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Price Breakdown",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B5E20)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        BreakdownRow("Raw Material Cost", "₹${b.materialCost.toInt()}")
                        BreakdownRow("Labour Cost (${weavingHours}h × ₹${labourRate})", "₹${b.labourCost.toInt()}")
                        BreakdownRow("Overhead (15%)", "₹${b.overhead.toInt()}")
                        BreakdownRow("Profit (${profitMargin}%)", "₹${b.profit.toInt()}")
                        Divider(modifier = Modifier.padding(vertical = 8.dp), color = Color(0xFFA5D6A7))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "✅ Fair Retail Price",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Color(0xFF1B5E20)
                            )
                            Text(
                                text = "₹${b.retailPrice.toInt()}",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 22.sp,
                                color = Color(0xFF2D5A27)
                            )
                        }
                    }
                }

                // Tip card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1))
                ) {
                    Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(text = "💡", fontSize = 24.sp)
                        Text(
                            text = "This price ensures you earn fairly for your craft. Wholesalers often buy at 40-50% of retail — selling directly gives you the full value!",
                            fontSize = 12.sp,
                            color = Color(0xFF795548),
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SectionLabel(text: String) {
    Text(
        text = text,
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color(0xFF2D5A27)
    )
}

@Composable
fun CostingTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    hint: String = ""
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, fontSize = 13.sp) },
        placeholder = if (hint.isNotBlank()) ({ Text(hint, fontSize = 12.sp) }) else null,
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        shape = RoundedCornerShape(10.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF4CAF50),
            unfocusedBorderColor = Color(0xFFB8DDB5),
            focusedLabelColor = Color(0xFF2D5A27),
            cursorColor = Color(0xFF2D5A27)
        )
    )
}

@Composable
fun BreakdownRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 13.sp, color = Color(0xFF4A7A47))
        Text(text = value, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = Color(0xFF2D5A27))
    }
}

// ── Price Calculator Logic ────────────────────────────────────────────────────

data class CostBreakdown(
    val materialCost: Double,
    val labourCost: Double,
    val overhead: Double,
    val profit: Double,
    val retailPrice: Double
)

fun calculateRetailPrice(
    materialCost: Double,
    weavingHours: Double,
    labourRatePerHour: Double = 50.0,
    profitPercent: Double = 30.0
): CostBreakdown {
    val labourCost = weavingHours * labourRatePerHour
    val subtotal = materialCost + labourCost
    val overhead = subtotal * 0.15                         // 15% overhead
    val base = subtotal + overhead
    val profit = base * (profitPercent / 100.0)
    val retailPrice = base + profit
    return CostBreakdown(materialCost, labourCost, overhead, profit, retailPrice)
}
