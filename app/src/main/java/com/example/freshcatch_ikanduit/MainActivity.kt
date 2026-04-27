package com.example.freshcatch_ikanduit

import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.Font
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.example.freshcatch_ikanduit.data.CategoryRepository
import com.example.freshcatch_ikanduit.data.OrderRepository
import com.example.freshcatch_ikanduit.data.OrderViewModel
import com.example.freshcatch_ikanduit.data.OrderViewModelFactory
import com.example.freshcatch_ikanduit.screens.main.FreshCatchApp
import com.example.freshcatch_ikanduit.screens.start_order.StartOrderScreen
import com.google.firebase.firestore.FirebaseFirestore
import com.mapbox.maps.plugin.Plugin
import kotlinx.coroutines.launch

val customFontFamily = FontFamily(
    Font(R.font.made, FontWeight.Normal)
)
class MainActivity : AppCompatActivity() {

    private lateinit var orderViewModel: OrderViewModel
    private lateinit var categoryRepository: CategoryRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Get Firebase Firestore instance
        val db = FirebaseFirestore.getInstance()

        // Instantiate OrderRepository and CategoryRepository
        val orderRepository = OrderRepository(db)
        categoryRepository = CategoryRepository(db)

        // Create ViewModel using the factory
        orderViewModel = ViewModelProvider(
            this,
            OrderViewModelFactory(orderRepository)
        ).get(OrderViewModel::class.java)

        // Set content view with Jetpack Compose (ensure it's compatible with AppCompat)
        setContent {
            FreshCatchApp(viewModel = orderViewModel)
        }
    }
}


