package com.example.myapplication.feautere_auth.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.feautere_auth.logic.AuthUiState
import com.example.myapplication.ui.components.AppPrimaryButton
import com.example.myapplication.ui.components.AppTextField

@Composable
fun LoginScreen(
    uiState: AuthUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onGoToRegister: () -> Unit


){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)

    ) {
        Text(
            text = "logi sisse",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "sisseta oma konto andmed",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        AppTextField(
            value = uiState.loginEmail,
            onValueChange = onEmailChange,
            placeholder = "Email"
        )
        AppTextField(
            value = uiState.loginPassword,
            onValueChange =  onPasswordChange,
            placeholder = "Parol",
            isPassword =  true
        )
        uiState.errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
            AppPrimaryButton(
                text = if(uiState.isLoading) "Login sisee ..." else "logi sisse...",
                enabled = !uiState.isLoading,
                onClick = onLoginClick
            )
            TextButton(onClick = onGoToRegister) {
                Text("Pole kontot? registreeru")
            }
        }
    }
}