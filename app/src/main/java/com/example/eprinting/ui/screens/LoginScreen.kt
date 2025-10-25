package com.example.eprinting.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.eprinting.R
import com.example.eprinting.data.SampleData
import com.example.eprinting.data.UserRole
import com.example.eprinting.ui.theme.EPrintingTheme
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    onLoginSuccess: (UserRole) -> Unit,
    onNavigateToSignUp: () -> Unit
) {
    var email by remember { mutableStateOf("customer@gmail.com") }
    var password by remember { mutableStateOf("customer123") }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 32.dp) // Keep horizontal padding
                .padding(top = 96.dp), // 👈 Add specific top padding to move content up
            verticalArrangement = Arrangement.Top, // 👈 Change to Arrangement.Top
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Placeholder for the logo
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "E-Printing Logo",
                modifier = Modifier.size(150.dp) // Adjust size as needed
            )
            Spacer(modifier = Modifier.height(12.dp))

            Text("E-Printing", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.primary)
            Text("Welcome Back!", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    val user = SampleData.users.find { it.email == email && it.password_hash == password }
                    if (user != null) {
                        onLoginSuccess(user.role)
                    } else {
                        scope.launch {
                            snackbarHostState.showSnackbar("Invalid email or password.")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("Login")
            }
            Spacer(modifier = Modifier.height(16.dp))
            ClickableText(
                text = AnnotatedString("Don't have an account? Sign Up"),
                onClick = { onNavigateToSignUp() },
                style = TextStyle(color = MaterialTheme.colorScheme.primary, textDecoration = TextDecoration.Underline)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    EPrintingTheme {
        LoginScreen(onLoginSuccess = {}, onNavigateToSignUp = {})
    }
}