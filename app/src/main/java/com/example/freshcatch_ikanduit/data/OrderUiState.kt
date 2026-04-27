package com.example.freshcatch_ikanduit.data

/**
 * Data class that represents the current UI state in terms of [quantity], [category],
 * [dateOptions], selected pickup [date] and [price]
 */
data class OrderUiState(
    /** Selected category name */
    val categoryName: String = "",
    /** Selected product */
    val selectedProduct: Product? = null,
    /** Weight in grams selected by the user */
    val weightInGrams: Int = 0,
    /** Calculated total price for the order */
    val totalPrice: Double = 0.0,
    /** Delivery details: name of the recipient */
    val name: String = "",
    /** Delivery details: address */
    val address: String = "",
    /** Delivery details: phone number */
    val phone: String = "",
    val weightOptions: List<Int> = listOf(100, 200, 300, 500), // Add predefined weight options
    val order: Order? = null // Add this field
) {
    // Directly use the name of the product (since it's now a String in Product model)
    val productName: String
        get() = selectedProduct?.name ?: "Unknown"

    val pricePer100g: Double
        get() = selectedProduct?.pricePer100g ?: 0.0

    val subtotal: Double
        get() = (pricePer100g * weightInGrams) / 100  // Calculate subtotal dynamically
}
