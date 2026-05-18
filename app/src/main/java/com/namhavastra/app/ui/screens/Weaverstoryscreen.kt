package com.namhavastra.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun WeaverStoryScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDF6EE))
            .verticalScroll(rememberScrollState())
    ) {
        // ── Hero Header ───────────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF6A0DAD), Color(0xFF9C27B0))
                    )
                )
                .padding(horizontal = 20.dp, vertical = 24.dp)
        ) {
            Column {
                Text(
                    text = "📖  Weaver's Story",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "The living heritage of Karnataka handloom",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }

        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // ── Ilkal Section ─────────────────────────────────────────────────
            StorySection(
                title = "🏘️  The Ilkal Saree",
                imageUrl = "https://images.unsplash.com/photo-1617038220319-276d3cfab638?w=700",
                imageDescription = "Ilkal Saree",
                body = """
The Ilkal saree is one of Karnataka's most treasured handloom traditions, woven in the town of Ilkal in the Bagalkot district. With a history spanning over 3,000 years, this saree is instantly recognizable by its unique "Tope Teni" technique — a special joining method that connects the body of the saree to its contrasting pallu.

The Ilkal saree's body is typically woven in cotton or a silk-cotton blend, while the pallu is pure silk, creating a dramatic visual contrast. Traditional colors include rich reds, maroons, and dark blues — deeply symbolic in Karnataka's cultural life, especially at weddings.

The signature border features "Chikki Paras" (a series of small square motifs) and "Gomi" patterns, passed down through generations of weaver families.
                """.trimIndent()
            )

            // ── Molakalmuru Section ───────────────────────────────────────────
            StorySection(
                title = "🌟  The Molakalmuru Saree",
                imageUrl = "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?w=700",
                imageDescription = "Molakalmuru Saree",
                body = """
From the arid Chitradurga district comes one of India's finest silk weaving traditions — the Molakalmuru saree. These sarees are known for their breathtaking zari work and intricate temple border designs, each one a miniature painting woven into fabric.

Molakalmuru weavers use the traditional "Fly Shuttle" pit loom, a method requiring extraordinary skill and patience. A single high-quality saree can take 7 to 15 days to complete. The motifs — peacocks, elephants, lotus flowers, and geometric temple patterns — are deeply rooted in Dravidian art.

In 2005, the Molakalmuru saree received the prestigious Geographical Indication (GI) tag from the Government of India, recognizing its unique cultural and geographical identity.
                """.trimIndent()
            )

            // ── The Crisis ────────────────────────────────────────────────────
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "⚠️  The Crisis Facing Weavers",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFBF360C)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Despite their mastery, many Ilkal and Molakalmuru weavers earn as little as ₹200–₹400 per day — often less than minimum wage. The wholesale system captures 60–70% of the final retail value, leaving weavers with little reward for weeks of skilled work.\n\nYounger generations are abandoning the loom for daily-wage jobs, threatening the survival of these priceless traditions.",
                        fontSize = 13.sp,
                        color = Color(0xFF7A5C44),
                        lineHeight = 20.sp
                    )
                }
            }

            // ── Namma Vastra Mission ──────────────────────────────────────────
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🌱  Namma-Vastra's Mission",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B5E20)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Namma-Vastra (\"Our Fabric\" in Kannada) bridges the gap between the loom and the urban consumer. By giving weavers access to city fashion trends and a direct-to-buyer gallery, we aim to:\n\n• Increase weaver income by 40–60%\n• Preserve GI-tagged handloom traditions\n• Connect urban boutiques directly with master craftspeople\n• Keep traditional patterns alive by aligning them with modern tastes",
                        fontSize = 13.sp,
                        color = Color(0xFF4A7A47),
                        lineHeight = 20.sp
                    )
                }
            }

            // ── Fun Facts ─────────────────────────────────────────────────────
            Text(
                text = "Did You Know?",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF3E1C00)
            )
            listOf(
                Pair("🏛️", "The Ilkal saree is mentioned in inscriptions dating back to 400 BCE."),
                Pair("🎭", "Molakalmuru sarees are the preferred gift in Karnataka royal families."),
                Pair("🧵", "One saree uses over 10,000 meters of thread in its weave."),
                Pair("🌍", "GI-tagged Karnataka sarees are exported to USA, UK, and Japan.")
            ).forEach { (emoji, fact) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFF8F0), RoundedCornerShape(10.dp))
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(text = emoji, fontSize = 22.sp)
                    Text(
                        text = fact,
                        fontSize = 13.sp,
                        color = Color(0xFF7A5C44),
                        lineHeight = 19.sp,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun StorySection(
    title: String,
    imageUrl: String,
    imageDescription: String,
    body: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3E1C00)
        )
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(imageUrl)
                .crossfade(true)
                .build(),
            contentDescription = imageDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Text(
            text = body,
            fontSize = 13.sp,
            color = Color(0xFF5C3A1E),
            lineHeight = 21.sp
        )
        Divider(color = Color(0xFFEDD9C0), thickness = 1.dp)
    }
}