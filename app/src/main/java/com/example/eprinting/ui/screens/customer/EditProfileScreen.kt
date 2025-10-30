package com.example.eprinting.ui.screens.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.eprinting.ui.theme.EPrintingTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(navController: NavController) {

    Scaffold(
        topBar = {
            // Top Bar with a Back Button
            CenterAlignedTopAppBar(
                title = { Text("Edit Profile") },
                navigationIcon = {
                    IconButton(onClick = {
                        // Navigate back to the previous screen (ProfileScreen)
                        navController.popBackStack()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                // Apply the padding from the Scaffold
                .padding(paddingValues)
                .padding(24.dp)
        ) {

            // --- Content for Editing Profile ---

            // Placeholder Text Fields (You would add state and logic here)
            OutlinedTextField(
                value = "Jasper Keith Teorica",
                onValueChange = { /* Update Name State */ },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            )

            OutlinedTextField(
                value = "Teorica@gmail.com",
                onValueChange = { /* Update Email State */ },
                label = { Text("Email Address") },
                // 💡 The fix: Use the fully qualified path OR add the imports above
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            )

            // Placeholder for GCash linking/editing (or other fields)

            Spacer(modifier = Modifier.weight(1f)) // Push button to bottom

            // Save Button
            Button(
                onClick = {
                    // TODO: Implement save logic here (API call, database update)
                    // After successful save, navigate back to the profile screen
                    navController.popBackStack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Save Changes")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EditProfileScreenPreview() {
    EPrintingTheme {
        EditProfileScreen(rememberNavController())
    }
}