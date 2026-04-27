package com.example.freshcatch_ikanduit.screens.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.example.freshcatch_ikanduit.data.OrderViewModel
import com.example.freshcatch_ikanduit.data.Product
import com.example.freshcatch_ikanduit.R
import com.example.freshcatch_ikanduit.ui.theme.Magilon
import com.example.freshcatch_ikanduit.ui.theme.Montserrat


@Composable
fun ViewProductScreen(
    orderViewModel: OrderViewModel,
    onNextButtonClicked: (String, Double, Int) -> Unit,
    onCancelButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState = orderViewModel.uiState.collectAsState().value

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        uiState.selectedProduct?.let { product ->
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Display product image
                Image(
                    painter = painterResource(id = product.imageResId),
                    contentDescription = product.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .padding(8.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = product.name,
                    style = TextStyle(
                        fontFamily = Montserrat,
                        fontWeight = FontWeight.Normal,
                        fontSize = 20.sp
                    )
                )
                Text(
                    text = "Price: RM${"%.2f".format(product.pricePer100g)} per 100g",
                    style = TextStyle(
                        fontFamily = Montserrat,
                        fontWeight = FontWeight.Normal,
                        fontSize = 20.sp
                    )
                )

                // Product weight options
                uiState.weightOptions.forEach { weight ->
                    Row(
                        modifier = Modifier.fillMaxWidth().selectable(
                            selected = (weight == uiState.weightInGrams),
                            onClick = { orderViewModel.setWeight(weight) }
                        ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (weight == uiState.weightInGrams),
                            onClick = { orderViewModel.setWeight(weight) }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("$weight g", style = TextStyle(fontFamily = Montserrat))

                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Subtotal: RM${"%.2f".format(uiState.weightInGrams * (product.pricePer100g / 100))}",
                    style = TextStyle(
                        fontFamily = Montserrat,
                        fontWeight = FontWeight.Normal,
                        fontSize = 20.sp
                    )
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(6.dp),
                onClick = onCancelButtonClicked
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

            Button(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF001F54) // Dark blue color for the button
                ),
                shape = RoundedCornerShape(6.dp),
                onClick = {
                    val weight = uiState.weightInGrams
                    val subtotal = (uiState.selectedProduct?.pricePer100g ?: 0.0) * weight / 100
                    uiState.selectedProduct?.let { product ->
                        onNextButtonClicked(product.id, subtotal, weight)
                    }
                }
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
