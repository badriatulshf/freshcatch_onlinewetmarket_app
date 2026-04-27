package com.example.freshcatch_ikanduit.screens.main

import android.content.Context
import android.content.Intent
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.freshcatch_ikanduit.R
import com.example.freshcatch_ikanduit.screens.Login.LoginScreen
import com.example.freshcatch_ikanduit.screens.category.SelectCategoryScreen
import com.example.freshcatch_ikanduit.data.DataSource
import com.example.freshcatch_ikanduit.data.OrderViewModel
import com.example.freshcatch_ikanduit.screens.delivery.CashOnDeliveryScreen
import com.example.freshcatch_ikanduit.screens.delivery.DeliveryAndSummaryScreen
import com.example.freshcatch_ikanduit.screens.start_order.StartOrderScreen
import com.example.freshcatch_ikanduit.screens.view.ViewProductScreen
import com.example.freshcatch_ikanduit.screens.orderhistory.OrderHistoryScreen
import com.example.freshcatch_ikanduit.screens.register.RegisterScreen
import com.example.freshcatch_ikanduit.ui.theme.Elfario

enum class FreshCatchScreen(@StringRes val title: Int) {
    Login(title = R.string.login),
    Start(title = R.string.app_name),
    Product(title = R.string.category),
    List(title = R.string.product),
    View(title = R.string.view_product),
    Delivery(title = R.string.delivery),
    Summary(title = R.string.summary),
    OrderHistory(title = R.string.order_history),  // Added OrderHistory screen
    Register(title=R.string.register),
    COD(title=R.string.cashondelivery)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FreshCatchAppBar(
    currentScreen: FreshCatchScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(70.dp) // Total height of the TopAppBar
    ) {
        // Background color (container color) moved below the Row
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .offset(y=6.dp)
                .height(55.dp) // Adjust this to move the background color lower
                .background(Color(0xFFCBD9FF)) // Pastel blue background color
        )

        // Title content (Row with Image and Text)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp) // Ensure adequate padding
                .align(Alignment.Center) // Vertically center within the Box
        ) {
            // Wrapping the Image in a Box to avoid clipping
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(60.dp) // Increased size of the logo
                    .padding(end = 8.dp) // Space between logo and title
            ) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = null, // Decorative image
                    modifier = Modifier.fillMaxSize() // Ensure the image takes up all available space within the Box
                )
            }

            // Title Text
            Text(
                text = stringResource(currentScreen.title),
                style = TextStyle(
                    fontFamily = Elfario,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = Color(0xFF363D6D) // Font color
                ),
                modifier = Modifier.align(Alignment.CenterVertically) // Vertically center the text
            )
        }

        // Navigation Icon
        if (canNavigateBack) {
            IconButton(
                onClick = navigateUp,
                modifier = Modifier
                    .size(24.dp)
                    .align(Alignment.CenterStart) // Align to the start of the container
                    .padding(start = 16.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.back_button),
                    modifier = Modifier.size(24.dp) // Back button icon size
                )
            }
        }
    }
}


@Composable
fun FreshCatchApp(
    viewModel: OrderViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = FreshCatchScreen.values().find {
        it.name == backStackEntry?.destination?.route
    } ?: FreshCatchScreen.Login

    Scaffold(
        topBar = {
            FreshCatchAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->

        val uiState by viewModel.uiState.collectAsState()

        NavHost(
            navController = navController,
            startDestination = FreshCatchScreen.Login.name,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Login Screen
            composable(route = FreshCatchScreen.Login.name) {
                LoginScreen(
                    navController = navController,
                    onLoginSuccess = {
                        navController.navigate(FreshCatchScreen.Start.name)
                    }
                )
            }

            // Start Screen
            composable(route = FreshCatchScreen.Start.name) {
                val categoryNames = DataSource.productsByCategory.keys.toList()

                StartOrderScreen(
                    categoryOptions = categoryNames,
                    onCategorySelected = { category ->
                        viewModel.setCategory(category)
                        navController.navigate(FreshCatchScreen.Product.name)
                    },
                    navController = navController,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(dimensionResource(R.dimen.padding_medium))
                )
            }

            // Product List Screen
            composable(route = FreshCatchScreen.Product.name) {
                val selectedCategory = uiState.categoryName
                val products = DataSource.productsByCategory[selectedCategory] ?: emptyList()

                SelectCategoryScreen(
                    options = products,
                    orderViewModel = viewModel,
                    onNextButtonClicked = { navController.navigate(FreshCatchScreen.View.name) },
                    onCancelButtonClicked = {
                        cancelOrderAndNavigateToStart(viewModel, navController)
                    },
                    modifier = Modifier.fillMaxHeight()
                )
            }

            // View Product Screen
            composable(route = FreshCatchScreen.View.name) {
                ViewProductScreen(
                    orderViewModel = viewModel,
                    onNextButtonClicked = { productId, subtotal, weight ->
                        navController.navigate(
                            "DeliveryAndSummaryScreen/$productId/$subtotal/$weight"
                        )
                    },
                    onCancelButtonClicked = {
                        cancelOrderAndNavigateToStart(viewModel, navController)
                    },
                    modifier = Modifier.fillMaxHeight()
                )
            }

            // Delivery and Summary Screen
            composable(
                route = "DeliveryAndSummaryScreen/{productId}/{subtotal}/{weight}",
                arguments = listOf(
                    navArgument("productId") { type = NavType.StringType },
                    navArgument("subtotal") { type = NavType.FloatType }, // Use Float for Double values
                    navArgument("weight") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val productId = backStackEntry.arguments?.getString("productId") ?: ""
                val subtotal = backStackEntry.arguments?.getFloat("subtotal")?.toDouble() ?: 0.0
                val weight = backStackEntry.arguments?.getInt("weight") ?: 0

                DeliveryAndSummaryScreen(
                    navController = navController,
                    onOrderConfirmed = { /* Handle order confirmation */ },
                    productId = productId,
                    subtotal = subtotal,
                    weight = weight
                )
            }

            // Add the OrderHistory screen route here
            composable(route = FreshCatchScreen.OrderHistory.name) {
                OrderHistoryScreen(
                    orderViewModel = viewModel,
                    modifier = Modifier.fillMaxSize()
                )
            }

            composable(FreshCatchScreen.Register.name) {
                RegisterScreen(navController = navController)
            }

            composable(FreshCatchScreen.COD.name){
                CashOnDeliveryScreen(navController=navController)
            }

        }
    }
}

private fun cancelOrderAndNavigateToStart(
    viewModel: OrderViewModel,
    navController: NavHostController
) {
    viewModel.resetOrder() // Clear the ViewModel state
    navController.popBackStack(FreshCatchScreen.Start.name, inclusive = false)
}

private fun shareOrder(context: Context, subject: String, summary: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, summary)
    }
    context.startActivity(
        Intent.createChooser(intent, context.getString(R.string.new_order))
    )
}
