package com.example.freshcatch_ikanduit.data

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject


class CategoryRepository(private val db: FirebaseFirestore) {

    suspend fun getCategories(): List<String> {
        return try {
            val snapshot = db.collection("categories").get().await()
            snapshot.documents.mapNotNull { it.getString("name") }
        } catch (e: Exception) {
            Log.e("CategoryRepository", "Error fetching categories: ${e.localizedMessage}")
            emptyList()
        }
    }
}
