package com.example.eprinting.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.eprinting.ui.theme.EPrintingTheme

// Enum to represent the two user types
private enum class UserType {
    CUSTOMER,
    SHOP_OWNER
}

@Composable
fun SignUpScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    // State for user type selection, default to Customer
    var userType by remember { mutableStateOf(UserType.CUSTOMER) }
    // State for shop name
    var shopName by remember { mutableStateOf("") }

    // Boolean to check if the current user type is Shop Owner
    val isShopOwner = userType == UserType.SHOP_OWNER

    Column(
        // Increased horizontal padding for a slightly cleaner look
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. TITLE: Slightly adjusted top padding
        Text(
            "Create Account",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 80.dp) // Slightly reduced from 96.dp for balance
        )

        // Increased space after the main title
        Spacer(modifier = Modifier.height(48.dp))

        // 2. FORM ELEMENTS
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start,
            // Main vertical gap for text fields, slightly reduced to 12.dp for a tighter form
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // --- USER TYPE SELECTION GROUP ---
            Text(
                "I am a:",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 0.dp) // Adjusted padding
            )

            // Radio Button Row - Vertical padding is handled inside the Composable
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp), // Clear visual separation before email field
                horizontalArrangement = Arrangement.Start // Aligned to start for better reading flow
            ) {
                UserTypeRadioButton(
                    label = "Customer",
                    selected = userType == UserType.CUSTOMER,
                    onSelect = { userType = UserType.CUSTOMER }
                )
                // Added a small horizontal space between radio buttons
                Spacer(modifier = Modifier.width(16.dp))
                UserTypeRadioButton(
                    label = "Shop Owner",
                    selected = userType == UserType.SHOP_OWNER,
                    onSelect = { userType = UserType.SHOP_OWNER }
                )
            }
            // --- END USER TYPE SELECTION GROUP ---


            // Input Fields
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                )
            )

            // Shop Name Field (Conditionally displayed)
            if (isShopOwner) {
                OutlinedTextField(
                    value = shopName,
                    onValueChange = { shopName = it },
                    label = { Text("Shop Name") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                )
            )

            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = { Text("Confirm Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                )
            )

            // Increased space before the primary action button for visual weight
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    // TODO: Handle actual sign-up logic here (validation, API call, etc.)
                    navController.popBackStack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Sign Up")
            }

            // Login link button - uses its own internal padding
            TextButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Already have an account? Login")
            }
        }

        // 3. FILLER: Push the bottom content away from the bottom edge
        Spacer(modifier = Modifier.weight(1f))
        // Added bottom padding to ensure the last element isn't touching the edge
        Spacer(modifier = Modifier.height(24.dp))
    }
}

// Helper Composable for the radio buttons - simplified the internal padding
@Composable
private fun UserTypeRadioButton(
    label: String,
    selected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        // Using a clickable modifier with a fixed size and Material's ripple effect
        modifier = Modifier.padding(horizontal = 0.dp)
    ) {
        RadioButton(
            selected = selected,
            onClick = onSelect
        )
        // Slightly reduced space between RadioButton and Text for tighter grouping
        Spacer(modifier = Modifier.width(2.dp))
        Text(label, style = MaterialTheme.typography.bodyLarge)
    }
}

@Preview(showBackground = true)
@Composable
fun SignUpScreenPreview() {
    EPrintingTheme {
        SignUpScreen(rememberNavController())
    }
}