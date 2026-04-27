package com.example.freshcatch_ikanduit.data
import com.example.freshcatch_ikanduit.R
import kotlinx.parcelize.Parcelize
import android.os.Parcelable
/**
 * Object to provide product and category data for the application.
 */
object DataSource {
    val productsByCategory = mapOf(
        "Meat" to listOf(
            Product("1", "Chicken", 10.0, R.drawable.chicken_image),
            Product("2", "Beef", 12.0, R.drawable.beef_image),
            Product("3", "Tenderloin", 15.0, R.drawable.tenderloin_image),
            Product("4", "Lamb", 12.0, R.drawable.lamb_image),
            Product("5", "Wagyu", 12.0, R.drawable.wagyu_image)
        ),
        "Seafood" to listOf(
            Product("6", "Crab", 8.0, R.drawable.crab_image),
            Product("7", "Octopus", 9.0, R.drawable.octopus_image),
            Product("8", "Shrimp", 7.0, R.drawable.shrimp_image),
            Product("9", "Ikan Selar Kuning", 5.0, R.drawable.selarkuning_image),
            Product("10", "Ikan Kembung", 5.0, R.drawable.kembung_image),
            Product("11", "Ikan Talapia", 6.0, R.drawable.talapia_image),
            Product("12", "Ikan Siakap", 7.0, R.drawable.siakap_image)
        ),
        "Vegetables" to listOf(
            Product("13", "Cabbage", 7.5, R.drawable.cabbage_image),
            Product("14", "Carrot", 6.9, R.drawable.carrot_image),
            Product("15", "Kangkung", 3.0, R.drawable.kangkung_image),
            Product("16", "Terung Dayak", 12.0, R.drawable.terungdayak_image),
            Product("17", "Tomato", 12.0, R.drawable.tomato_image)
        )
    )

    fun getProductById(productId: String): Product? {
        for (products in DataSource.productsByCategory.values) {
            products.find { it.id == productId }?.let { return it }
        }
        return null
    }

}

/**
 * Data class representing a product.
 */
@Parcelize
data class Product(
    val id: String,
    val name: String,
    val pricePer100g: Double,
    val imageResId: Int
) : Parcelable
