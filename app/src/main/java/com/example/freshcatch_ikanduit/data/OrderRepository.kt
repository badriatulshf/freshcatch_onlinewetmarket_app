package com.example.freshcatch_ikanduit.data

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await

class OrderRepository(private val db: FirebaseFirestore) {

    suspend fun saveOrder(order: Order) {
        try {
            db.collection("orders")
                .document(order.orderId)
                .set(order)
                .await()
        } catch (e: Exception) {
            Log.e("OrderRepository", "Error saving order: ${e.localizedMessage}")
            throw e
        }
    }

    suspend fun getOrderById(orderId: String): Order? {
        return try {
            val document = db.collection("orders").document(orderId).get().await()
            document.toObject(Order::class.java)
        } catch (e: Exception) {
            Log.e("OrderRepository", "Error fetching order: ${e.localizedMessage}")
            null
        }
    }

    fun getAllOrders(): Flow<List<Order>> = flow {
        try {
            val snapshot = db.collection("orders").get().await()
            emit(snapshot.documents.mapNotNull { it.toObject(Order::class.java) })
        } catch (e: Exception) {
            Log.e("OrderRepository", "Error fetching orders: ${e.localizedMessage}")
            emit(emptyList())
        }
    }

    suspend fun addOrder(order: Order): String? {
        return try {
            val ref = db.collection("orders").add(order).await()
            ref.id
        } catch (e: Exception) {
            Log.e("OrderRepository", "Error adding order: ${e.localizedMessage}")
            null
        }
    }

    // New method to get a product by its ID
    suspend fun getProductById(productId: String): Product? {
        return try {
            val document = db.collection("products").document(productId).get().await()
            document.toObject(Product::class.java)
        } catch (e: Exception) {
            Log.e("OrderRepository", "Error fetching product: ${e.localizedMessage}")
            null
        }
    }
}



