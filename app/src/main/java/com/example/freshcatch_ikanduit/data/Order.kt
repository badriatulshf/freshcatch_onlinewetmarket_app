package com.example.freshcatch_ikanduit.data

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName

data class Order(
    @DocumentId val orderId: String = "", // Firestore document ID
    val productId: String,               // Reference to the Product ID
    val selectedWeight: Int,
    val subtotal: Double,
    val customerName: String,
    val customerAddress: String,
    val customerPhone: String
){
    // No-argument constructor is automatically provided by default values in data class
    constructor() : this("", "", 0, 0.0, "", "","",) // Default constructor
}







