package com.example.freshcatch_ikanduit.data

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.freshcatch_ikanduit.data.DataSource.getProductById
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


class OrderViewModel(private val repository: OrderRepository) : ViewModel() {

    // Store the listener registration
    private var ordersListenerRegistration: ListenerRegistration? = null
    // StateFlow to observe order list updates in real-time
    private val _allOrders = MutableStateFlow<List<Order>>(emptyList())
    val allOrders: StateFlow<List<Order>> = _allOrders

    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState

    private val firestore = FirebaseFirestore.getInstance()

    // Add Firestore real-time listener to fetch orders
    fun startListeningToOrders() {
        ordersListenerRegistration = firestore.collection("orders")
            .addSnapshotListener { snapshots, e ->
                if (e != null) {
                    Log.w("OrderViewModel", "Error listening to Firestore", e)
                    return@addSnapshotListener
                }

                // Filter out nonexistent (deleted) documents and map Firestore documents to Order objects
                val orders = snapshots?.documents
                    ?.filter { it.exists() } // Ensure the document exists
                    ?.mapNotNull { it.toObject(Order::class.java) } ?: emptyList()

                // Update the UI state with the new list of orders
                _allOrders.value = orders
            }
    }

    // Stop listening to orders
    fun stopListeningToOrders() {
        ordersListenerRegistration?.remove() // Stops the listener
        ordersListenerRegistration = null
    }


    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories

    fun setCategories(categories: List<String>) {
        _categories.value = categories
    }

    fun setCategory(category: String) {
        _uiState.update { currentState -> currentState.copy(categoryName = category) }
    }

    fun setProduct(product: Product) {
        Log.d("OrderViewModel", "Setting product: ${product.name}")
        _uiState.update { currentState -> currentState.copy(selectedProduct = product) }
    }

    fun setWeight(weight: Int) {
        _uiState.update { currentState ->
            currentState.copy(weightInGrams = weight) // Update weightInGrams and trigger re-calculation of subtotal
        }
    }

    fun setWeightAndSubtotal(weight: Int, totalPrice: Double) {
        _uiState.update { currentState ->
            currentState.copy(weightInGrams = weight, totalPrice = totalPrice)
        }
    }

    fun updateDeliveryDetails(name: String, address: String, phone: String) {
        _uiState.update { currentState ->
            currentState.copy(name = name, address = address, phone = phone)
        }
    }

    fun resetOrder() {
        _uiState.value = OrderUiState()
    }

    fun saveOrder(order: Order) {
        viewModelScope.launch {
            try {
                repository.saveOrder(order)
                _uiState.value = _uiState.value.copy(order = order)
            } catch (e: Exception) {
                Log.e("OrderViewModel", "Error saving order", e)
            }
        }
    }

    fun loadProduct(productId: String) {
        viewModelScope.launch {
            try {
                val product = getProductById(productId)
                _uiState.value = _uiState.value.copy(selectedProduct = product)
            } catch (e: Exception) {
                Log.e("OrderViewModel", "Error loading product: ${e.localizedMessage}")
            }
        }
    }

    fun addToCart(weight: Int, subtotal: Double) {
        viewModelScope.launch {
            val state = _uiState.value

            val selectedProduct = state.selectedProduct
            if (selectedProduct == null) {
                Log.e("OrderViewModel", "No product selected")
                return@launch
            }

            if (state.name.isBlank() || state.address.isBlank() || state.phone.isBlank()) {
                Log.e("OrderViewModel", "Delivery details are incomplete")
                return@launch
            }

            val newOrder = Order(
                productId = selectedProduct.id,
                selectedWeight = weight,
                subtotal = subtotal,
                customerName = state.name,
                customerAddress = state.address,
                customerPhone = state.phone
            )

            try {
                val orderId = repository.addOrder(newOrder)
                Log.d("OrderViewModel", "Order added with ID: $orderId")
            } catch (e: Exception) {
                Log.e("OrderViewModel", "Error adding order: ${e.localizedMessage}")
            }
        }
    }
}