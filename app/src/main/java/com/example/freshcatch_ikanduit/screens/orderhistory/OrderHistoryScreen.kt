package com.example.freshcatch_ikanduit.screens.orderhistory

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.freshcatch_ikanduit.data.DataSource
import com.example.freshcatch_ikanduit.data.Order
import com.example.freshcatch_ikanduit.data.OrderViewModel

@Composable
fun OrderHistoryScreen(orderViewModel: OrderViewModel = viewModel(), modifier: Modifier = Modifier) {
    val orders = orderViewModel.allOrders.collectAsState().value

    // Start listening to Firestore when the screen is shown
    LaunchedEffect(Unit) {
        orderViewModel.startListeningToOrders()
    }

    Surface(modifier = modifier.fillMaxSize().padding(16.dp), color = MaterialTheme.colorScheme.background) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Order History",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            if (orders.isEmpty()) {
                Text(
                    text = "No orders found.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(orders) { order ->
                        OrderItem(order = order)
                    }
                }
            }
        }
    }
}

@Composable
fun OrderItem(order: Order) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            //Text(text = "Product: ${order.productId}", fontSize = 18.sp, color = MaterialTheme.colorScheme.primary)
            val productName = DataSource.getProductById(order.productId)?.name ?: "Unknown Product"
            Text(
                text = "Product: $productName",
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.primary
            )

            Text(text = "Weight: ${order.selectedWeight} g", fontSize = 16.sp)
            Text(text = "Subtotal: RM${"%.2f".format(order.subtotal)}", fontSize = 16.sp)

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Name: ${order.customerName}",
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(text = "Address: ${order.customerAddress}", fontSize = 16.sp)
            Text(text = "Phone: ${order.customerPhone}", fontSize = 16.sp)

        }
    }
}