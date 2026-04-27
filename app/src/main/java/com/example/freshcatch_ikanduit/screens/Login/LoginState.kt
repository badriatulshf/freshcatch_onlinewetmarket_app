package com.example.freshcatch_ikanduit.screens.Login

sealed class LoginState {
    object Idle : LoginState()           // Represents the initial state, nothing has happened yet.
    object Loading : LoginState()        // Represents the loading state while login is in progress.
    object Success : LoginState()        // Represents a successful login.
    data class Error(val message: String) : LoginState()  // Represents an error during login, with an error message.
}
