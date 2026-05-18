package com.namhavastra.app.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.namhavastra.app.model.Saree

@Composable
fun SareeCard(
    saree: Saree,
    modifier: Modifier = Modifier,
    showInquireButton: Boolean = true
) {
    val context = LocalContext.current

    Card(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFDF6EE))
    ) {
        Column {
            // ── Saree Image ──────────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(saree.imageUrl.ifBlank { "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?w=600" })
                        .crossfade(true)
                        .build(),
                    contentDescription = saree.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                )
                // Gradient overlay for text legibility
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color(0xCC1A0A00)),
                                startY = 100f
                            )
                        )
                )
                // Price badge
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp),
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0xFFA0522D)
                ) {
                    Text(
                        text = "₹${saree.price.toInt()}",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
                // Weaver name at bottom of image
                Text(
                    text = "by ${saree.weaverName}",
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(12.dp),
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 12.sp
                )
            }

            // ── Details ──────────────────────────────────────────────────────
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = saree.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = Color(0xFF3E1C00),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = saree.description,
                    fontSize = 13.sp,
                    color = Color(0xFF7A5C44),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Material & pattern chips
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    InfoChip(label = saree.material)
                    if (saree.patternType.isNotBlank()) InfoChip(label = saree.patternType)
                }

                // Color swatches row
                if (saree.colors.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Colors:", fontSize = 11.sp, color = Color(0xFF9E7C5C))
                        saree.colors.take(5).forEach { hex ->
                            ColorDot(hexColor = hex)
                        }
                    }
                }

                // WhatsApp Inquire Button
                if (showInquireButton && saree.weaverPhone.isNotBlank()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { openWhatsApp(context, saree.title, saree.weaverPhone) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366))
                    ) {
                        Text(
                            text = "💬  Inquire via WhatsApp",
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InfoChip(label: String) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = Color(0xFFEDD9C0)
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
            fontSize = 11.sp,
            color = Color(0xFF7A4F2D),
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ColorDot(hexColor: String) {
    val color = runCatching {
        Color(android.graphics.Color.parseColor(hexColor))
    }.getOrElse { Color(0xFFCCCCCC) }

    Box(
        modifier = Modifier
            .size(18.dp)
            .clip(RoundedCornerShape(50))
            .background(color)
    )
}

fun openWhatsApp(context: Context, sareeTitle: String, phone: String) {
    val message = "Namaskara! I saw your saree \"$sareeTitle\" on Namma-Vastra and I'm interested. Could you please share more details?"
    val url = "https://wa.me/$phone?text=${Uri.encode(message)}"
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(intent)
}