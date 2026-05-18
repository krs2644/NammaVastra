package com.namhavastra.app.repository

import android.net.Uri
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.storage.FirebaseStorage
import com.namhavastra.app.model.Saree
import com.namhavastra.app.model.TrendItem
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.util.UUID


class FirestoreRepository {

    private val db = FirebaseFirestore.getInstance()
    private val storage = FirebaseStorage.getInstance()

    // ─── SAREE (Loom Gallery) ────────────────────────────────────────────────

    /**
     * Real-time stream of all available sarees, newest first.
     */
    fun getSareesFlow(): Flow<List<Saree>> = callbackFlow {
        val listener = db.collection("sarees")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val sarees = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(Saree::class.java)?.copy(id = doc.id)
                } ?: emptyList()
                trySend(sarees)
            }
        awaitClose { listener.remove() }
    }

    /**
     * Upload a saree image to Firebase Storage, then save metadata to Firestore.
     * Returns the document ID on success.
     */
    suspend fun uploadSaree(saree: Saree, imageUri: Uri): Result<String> {
        return try {
            // 1. Upload image
            val fileName = "sarees/${UUID.randomUUID()}.jpg"
            val ref = storage.reference.child(fileName)
            ref.putFile(imageUri).await()
            val downloadUrl = ref.downloadUrl.await().toString()

            // 2. Save metadata
            val sareeWithUrl = saree.copy(imageUrl = downloadUrl)
            val docRef = db.collection("sarees").add(sareeWithUrl).await()
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Delete a saree document (and optionally its storage file).
     */
    suspend fun deleteSaree(sareeId: String): Result<Unit> {
        return try {
            db.collection("sarees").document(sareeId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ─── TRENDS ──────────────────────────────────────────────────────────────

    /**
     * Real-time stream of trend items, used for the Trend Board screen.
     */
    fun getTrendsFlow(): Flow<List<TrendItem>> = callbackFlow {
        val listener = db.collection("trends")
            .orderBy("month", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val trends = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(TrendItem::class.java)?.copy(id = doc.id)
                } ?: emptyList()
                trySend(trends)
            }
        awaitClose { listener.remove() }
    }

    /**
     * Seed the Firestore 'trends' collection with sample data.
     * Call this once from an admin screen or on first launch.
     */
    suspend fun seedTrends() {
        val sampleTrends = listOf(
            TrendItem(
                title = "Pastel Mornings",
                description = "Soft lavenders, blush pinks, and misty greens are dominating urban boutiques this season.",
                imageUrl = "https://images.unsplash.com/photo-1617038220319-276d3cfab638?w=600",
                category = "Pastel",
                month = "May 2026",
                colorPalette = listOf(
                    com.namhavastra.app.model.ColorSwatch("Blush Pink", "#F4C2C2"),
                    com.namhavastra.app.model.ColorSwatch("Misty Lavender", "#D8C7E8"),
                    com.namhavastra.app.model.ColorSwatch("Sage Green", "#B2C9B0")
                ),
                tags = listOf("pastel", "soft", "urban", "boutique")
            ),
            TrendItem(
                title = "Earth & Clay",
                description = "Terracotta, burnt sienna, and warm sand tones are the go-to palette for conscious fashion.",
                imageUrl = "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?w=600",
                category = "Earth Tones",
                month = "May 2026",
                colorPalette = listOf(
                    com.namhavastra.app.model.ColorSwatch("Terracotta", "#C06F3B"),
                    com.namhavastra.app.model.ColorSwatch("Burnt Sienna", "#8B3A2F"),
                    com.namhavastra.app.model.ColorSwatch("Warm Sand", "#D6BA8A")
                ),
                tags = listOf("earthy", "sustainable", "terracotta", "warm")
            ),
            TrendItem(
                title = "Midnight Monotone",
                description = "Deep charcoals, cool greys, and midnight navy for the modern minimalist.",
                imageUrl = "https://images.unsplash.com/photo-1558769132-cb1aea458c5e?w=600",
                category = "Monotone",
                month = "April 2026",
                colorPalette = listOf(
                    com.namhavastra.app.model.ColorSwatch("Charcoal", "#4A4A4A"),
                    com.namhavastra.app.model.ColorSwatch("Cool Grey", "#9E9E9E"),
                    com.namhavastra.app.model.ColorSwatch("Midnight Navy", "#1A237E")
                ),
                tags = listOf("grey", "minimalist", "monotone", "corporate")
            )
        )
        sampleTrends.forEach { trend ->
            db.collection("trends").add(trend).await()
        }
    }
}
