package com.example.eprinting.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.eprinting.ui.theme.EPrintingTheme
import com.example.eprinting.navigation.Screen

// Note: @OptIn is required for ExperimentalMaterial3Api for CenterAlignedTopAppBar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {
    // 1. Use Scaffold for standard screen structure (TopBar, Content, etc.)
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Your Profile") },
                // Optional: Add a back button if this screen isn't the main root of a tab
                // navigationIcon = { /* IconButton(onClick = { navController.popBackStack() }) */ }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                // IMPORTANT: Apply the padding from the Scaffold to avoid overlapping with the TopBar
                .padding(paddingValues)
                .padding(horizontal = 24.dp), // Add your desired horizontal padding
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(32.dp))

            // 2. Add a prominent Profile Icon
            Icon(
                imageVector = Icons.Filled.AccountCircle,
                contentDescription = "Profile Picture",
                modifier = Modifier.size(96.dp),
                tint = MaterialTheme.colorScheme.primary // Use theme color for styling
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Profile Items
            ProfileItem(label = "Name", value = "Jasper Keith Teorica")
            ProfileItem(label = "Email", value = "Teorica@gmail.com")
            ProfileItem(label = "GCash Linked", value = "0912-***-***7")

            // Add an actionable item, like Edit Profile
            TextButton(
                onClick = { /* TODO: Navigate to Edit Profile Screen */ },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Edit Profile")
            }

            Spacer(modifier = Modifier.weight(1f)) // Pushes the button to the bottom

            // Logout Button
            Button(
                onClick = {
                    // Navigate to Auth screen and clear the back stack
                    navController.navigate(Screen.Auth.route) {
                        popUpTo(Screen.CustomerMain.route) { inclusive = true }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error) // Use error color for a clear warning
            ) {
                Text("Logout", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold))
            }
            Spacer(modifier = Modifier.height(24.dp)) // Padding at the bottom
        }
    }
}

// 3. Refined ProfileItem composable
@Composable
fun ProfileItem(label: String, value: String) {
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp)
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            value,
            // Make the value bold to stand out from the label
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold)
        )
        // Use HorizontalDivider (Material 3 standard)
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    EPrintingTheme {
        ProfileScreen(rememberNavController())
    }
}