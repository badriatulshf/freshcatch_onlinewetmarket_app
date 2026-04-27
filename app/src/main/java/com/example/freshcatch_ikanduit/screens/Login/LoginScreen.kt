package com.example.freshcatch_ikanduit.screens.Login

import android.widget.Toast
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.freshcatch_ikanduit.screens.main.FreshCatchScreen
import com.example.freshcatch_ikanduit.R
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextButton
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.freshcatch_ikanduit.ui.theme.Magilon
import com.google.firebase.installations.FirebaseInstallations

@Composable
fun LoginScreen(
    navController: NavHostController,
    onLoginSuccess: () -> Unit,
    loginViewModel: LoginViewModel = viewModel()
) {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }

    // Observe login state
    val loginState by loginViewModel.loginState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium))
            .verticalScroll(rememberScrollState())
    ) {
        // Logo image above the login form
        Image(
            painter = painterResource(id = R.drawable.logo), // Ensure 'logo.png' is in 'res/drawable'
            contentDescription = "Logo",
            modifier = Modifier
                .offset(y = 30.dp)
                .fillMaxWidth()
                .padding(bottom = 32.dp) // Adjust the space below the logo
        )

        Text(
            text = stringResource(R.string.login),
            style = TextStyle(
                fontFamily = Magilon, // Use Magilon font
                fontWeight = FontWeight.Normal,
                fontSize = 30.sp // Adjust the font size as per your needs
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Email Input Field
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(text = stringResource(R.string.email)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Password Input Field
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(text = stringResource(R.string.password)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                    Icon(
                        imageVector = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = null
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Login Button
        Button(
            onClick = {
                loginViewModel.loginUser(email, password)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF001F54) // Custom button color
            ),
            shape = RoundedCornerShape(6.dp), // Rounded corners with a 6.dp radius
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp) // Horizontal padding
        ) {
            Text(
                text = stringResource(R.string.login),
                style = TextStyle(
                    fontFamily = Magilon, // Use Magilon font
                    fontWeight = FontWeight.Normal,
                    fontSize = 30.sp // Adjust the font size as per your needs
                )
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Registration Button
        TextButton(
            onClick = {
                navController.navigate(FreshCatchScreen.Register.name)
            }
        ) {
            Text(text = stringResource(R.string.register))
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Handle different states
        when (val state = loginState) {
            is LoginState.Loading -> {
                // Show loading indicator while logging in
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            }
            is LoginState.Error -> {
                // Show error message
                Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
            }
            is LoginState.Success -> {
                // Navigate to the next screen on successful login
                onLoginSuccess()
                navController.navigate(route = FreshCatchScreen.Start.name) {
                    popUpTo("loginScreen") { inclusive = true }
                }
            }
            else -> {}
        }
    }
}

