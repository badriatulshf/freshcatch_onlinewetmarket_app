package com.example.freshcatch_ikanduit.screens.delivery

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.freshcatch_ikanduit.R
import com.example.freshcatch_ikanduit.screens.main.FreshCatchScreen
import com.example.freshcatch_ikanduit.ui.theme.Magilon
import com.example.freshcatch_ikanduit.ui.theme.Montserrat

@Composable
fun CashOnDeliveryScreen(navController: NavController) {
    Box(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "App Logo",
                modifier = Modifier.size(200.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Your order is now on delivery",
                style = TextStyle(
                    fontFamily = Montserrat, // Changed to Montserrat
                    fontWeight = FontWeight.Normal,
                    fontSize = 24.sp
                )
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Here's a reminder that for now we only offer Cash On Delivery for payment.",
                style = TextStyle(
                    fontFamily = Montserrat, // Changed to Montserrat
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp
                )
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Thank you for shopping with us.",
                style = TextStyle(
                    fontFamily = Montserrat, // Changed to Montserrat
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp
                )
            )
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { navController.navigate(FreshCatchScreen.Start.name) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF001F54) // Dark blue color for the button
                ),
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    text = "Back To Menu",
                    style = TextStyle(
                        fontFamily = Magilon, // Button keeps the original font
                        fontWeight = FontWeight.Normal,
                        fontSize = 30.sp
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CashOnDeliveryScreenPreview() {
    CashOnDeliveryScreen(navController = rememberNavController())
}
