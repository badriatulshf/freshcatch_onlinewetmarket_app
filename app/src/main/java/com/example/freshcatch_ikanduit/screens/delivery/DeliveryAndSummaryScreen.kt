package com.example.freshcatch_ikanduit.screens.delivery

import android.app.Activity
import android.os.Bundle
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freshcatch_ikanduit.data.OrderViewModel
import com.example.freshcatch_ikanduit.data.OrderRepository
import com.google.firebase.analytics.FirebaseAnalytics
import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.example.freshcatch_ikanduit.screens.Login.LoginViewModel
import com.example.freshcatch_ikanduit.screens.main.FreshCatchScreen
import com.example.freshcatch_ikanduit.ui.theme.Montserrat
import com.google.firebase.firestore.FirebaseFirestore
import com.mapbox.android.core.permissions.PermissionsListener
import com.mapbox.android.core.permissions.PermissionsManager

@Composable
fun DeliveryAndSummaryScreen(
    navController: NavController,
    onOrderConfirmed: () -> Unit,
    productId: String,
    subtotal: Double,
    weight: Int,
    orderViewModel: OrderViewModel = remember {
        OrderViewModel(OrderRepository(FirebaseFirestore.getInstance()))
    }
) {
    var customerName by remember { mutableStateOf("") }
    var customerAddress by remember { mutableStateOf("") }
    var customerPhone by remember { mutableStateOf("") }

    // Firebase Analytics instance
    val firebaseAnalytics = FirebaseAnalytics.getInstance(LocalContext.current)

    // Load product and initialize weight and subtotal
    LaunchedEffect(productId) {
        orderViewModel.loadProduct(productId)
        orderViewModel.setWeightAndSubtotal(weight, subtotal)
    }

    // Start listening to orders when the screen is created
    LaunchedEffect(Unit) {
        orderViewModel.startListeningToOrders()
    }

    // Location permission manager setup
    lateinit var permissionsManager: PermissionsManager
    val permissionsListener = object : PermissionsListener {
        override fun onExplanationNeeded(permissionsToExplain: List<String>) {
            // Handle permission explanation if needed
        }

        override fun onPermissionResult(granted: Boolean) {
            if (!granted) {
                // Handle permission denial
            }
        }
    }

    val context = LocalContext.current
    val permissionsGranted = PermissionsManager.areLocationPermissionsGranted(context)

    if (!permissionsGranted) {
        permissionsManager = PermissionsManager(permissionsListener)
        permissionsManager.requestLocationPermissions(context as Activity)
    }

    val product = orderViewModel.uiState.collectAsState().value.selectedProduct

    if (product == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator() // Loading indicator
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Delivery Details Section
        Text("Delivery Details", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)

        OutlinedTextField(
            value = customerName,
            onValueChange = { customerName = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = customerAddress,
            onValueChange = { customerAddress = it },
            label = { Text("Delivery Address") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = customerPhone,
            onValueChange = { customerPhone = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )

        // Map Section
        MapboxMap(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .padding(top = 16.dp),
            mapViewportState = rememberMapViewportState {
                setCameraOptions {
                    zoom(12.0)
                    center(Point.fromLngLat(101.7709, 2.9180))
                }
            }
        )

        Divider()

        // Order Summary Section
        Text("Order Summary", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Product: ${product.name}", fontSize = 18.sp)
                Text("Weight: $weight g", fontSize = 16.sp)
                Text("Total Price: RM${"%.2f".format(subtotal)}", fontSize = 16.sp)
            }
        }

        // Confirm Order Button
        Button(
            onClick = {
                // Log the event in Firebase Analytics
                val params = Bundle().apply {
                    putString("order_action", "confirm_order")
                    putString("product_name", product.name)
                    putDouble("total_price", subtotal)
                    putInt("weight", weight)
                }
                firebaseAnalytics.logEvent("confirm_order_event", params)

                // Update order details
                orderViewModel.updateDeliveryDetails(customerName, customerAddress, customerPhone)
                orderViewModel.addToCart(weight, subtotal)

                // Call the provided onOrderConfirmed callback
                onOrderConfirmed()

                // Navigate to the CashOnDeliveryScreen
                navController.navigate(FreshCatchScreen.COD.name)
            },
            enabled = customerName.isNotBlank() && customerAddress.isNotBlank() && customerPhone.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF001F54) // Dark blue color for the button
            ),
            shape = RoundedCornerShape(6.dp)
        ) {
            Text(
                text = "Confirm Order",
                style = TextStyle(
                    fontFamily = Montserrat,
                    fontWeight = FontWeight.Black,
                    fontSize = 15.sp
                )
            )
        }
    }
}
