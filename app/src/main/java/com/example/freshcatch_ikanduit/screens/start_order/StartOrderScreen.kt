package com.example.freshcatch_ikanduit.screens.start_order

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.freshcatch_ikanduit.R
import com.example.freshcatch_ikanduit.screens.main.FreshCatchScreen
import com.example.freshcatch_ikanduit.ui.theme.Magilon

@Composable
fun StartOrderScreen(
    categoryOptions: List<String>,
    onCategorySelected: (String) -> Unit,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "App Logo",
                modifier = Modifier
                    .offset(y = 0.dp)
                    .size(200.dp)
            )

            // Category selection buttons
            categoryOptions.forEach { category ->
                SelectCategoryButton(
                    label = category,
                    onClick = {
                        onCategorySelected(category)
                        navController.navigate("Product")
                    }
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Button to navigate to Order History Screen
            Button(
                onClick = {
                    navController.navigate(FreshCatchScreen.OrderHistory.name)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF001F54)
                ),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
            ) {
                Text(
                    text = "View Order History",
                    style = TextStyle(
                        fontFamily = Magilon, // Use Magilon font
                        fontWeight = FontWeight.Normal,
                        fontSize = 30.sp // Adjust font size as needed
                    )
                )
            }

        }
    }
}

@Composable
fun SelectCategoryButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val drawableId = when (label) {
        "Meat" -> R.drawable.meat
        "Seafood" -> R.drawable.seafood
        "Vegetables" -> R.drawable.vegetables
        else -> R.drawable.logo
    }

    Column(
        modifier = Modifier
            .offset(y = -40.dp)
            .width(350.dp)
            .height(200.dp)
            .wrapContentHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Image(
            painter = painterResource(id = drawableId),
            contentDescription = "$label image",
            modifier = Modifier
                .fillMaxWidth()
                .size (230.dp)
                .offset(y = 20.dp)
                .clickable { onClick() }
        )

    }
}

@Preview(showBackground = true)
@Composable
fun StartOrderScreenPreview() {
    val categoryOptions = listOf("Meat", "Seafood", "Vegetables")
    StartOrderScreen(
        categoryOptions = categoryOptions,
        onCategorySelected = { category ->
            // Handle category selection
        },
        navController = NavHostController(LocalContext.current) // Replace with a valid NavHostController
    )
}
