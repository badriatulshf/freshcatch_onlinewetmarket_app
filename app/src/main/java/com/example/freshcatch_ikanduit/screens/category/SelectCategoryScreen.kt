package com.example.freshcatch_ikanduit.screens.category

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.freshcatch_ikanduit.data.Product
import com.example.freshcatch_ikanduit.data.OrderViewModel
import com.example.freshcatch_ikanduit.ui.theme.Magilon
import com.example.freshcatch_ikanduit.ui.theme.Cheer
import com.example.freshcatch_ikanduit.ui.theme.FontSpring
import com.example.freshcatch_ikanduit.ui.theme.Montserrat

@Composable
fun SelectCategoryScreen(
    options: List<Product>,
    orderViewModel: OrderViewModel,
    onNextButtonClicked: () -> Unit,
    onCancelButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedProduct by remember { mutableStateOf<Product?>(null) }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Adding vertical scroll to the column containing the product cards
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState()) // Enable scrolling here
                .weight(1f), // Ensure it doesn't push the buttons off-screen
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            options.forEach { product ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedProduct = product }
                        .padding(8.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .shadow(4.dp, RoundedCornerShape(12.dp)) // Apply shadow for elevation
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp), // Padding inside the card
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = product.imageResId),
                            contentDescription = product.name,
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = product.name,
                            fontFamily = Montserrat,
                            fontSize = 15.sp,
                            fontWeight= FontWeight.Black,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Row for the buttons at the bottom
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            // Cancel Button
            OutlinedButton(
                onClick = onCancelButtonClicked,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    text = "Cancel",
                    style = TextStyle(
                        fontFamily = Magilon,
                        fontWeight = FontWeight.Normal,
                        fontSize = 30.sp
                    )
                )
            }

            // Next Button
            Button(
                onClick = {
                    selectedProduct?.let {
                        orderViewModel.setProduct(it)
                        onNextButtonClicked()
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF001F54) // Dark blue color for the button
                ),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
            ) {
                Text(
                    text = "Next",
                    style = TextStyle(
                        fontFamily = Magilon,
                        fontWeight = FontWeight.Normal,
                        fontSize = 30.sp
                    )
                )
            }
        }
    }
}
