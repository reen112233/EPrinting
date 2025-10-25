package com.example.eprinting.ui.screens.owner

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocalPrintshop
import androidx.compose.material.icons.filled.Menu // Import for the drawer icon
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.eprinting.ui.theme.EPrintingTheme
import kotlinx.coroutines.launch

// --- NEW DRAWER COMPONENTS (Copied for self-contained example) ---

@Composable
fun DrawerContent(
    modifier: Modifier = Modifier,
    onDestinationClicked: (String) -> Unit,
    currentScreen: String // Add parameter to highlight the current item
) {
    Column(
        modifier
            .fillMaxHeight()
            .padding(16.dp)
            .width(280.dp)
    ) {
        // Drawer Header
        Text(
            "Owner Dashboard",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(vertical = 24.dp)
        )
        Divider()

        // Menu Items
        NavigationDrawerItem(
            label = { Text("Manage Orders") },
            icon = { Icon(Icons.Filled.LocalPrintshop, contentDescription = "Orders") },
            selected = currentScreen == "Manage Orders",
            onClick = { onDestinationClicked("Manage Orders") },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )
        NavigationDrawerItem(
            label = { Text("Profile") },
            icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
            selected = currentScreen == "Profile", // Highlighted for this screen
            onClick = { onDestinationClicked("Profile") },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )
        NavigationDrawerItem(
            label = { Text("Settings") },
            icon = { Icon(Icons.Filled.Settings, contentDescription = "Settings") },
            selected = currentScreen == "Settings",
            onClick = { onDestinationClicked("Settings") },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OwnerProfileScreen() {
    // State for the drawer
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // 1. Navigation State
    // NOTE: In a real app, this state would live in the AppNavHost.kt
    var currentDestination by remember { mutableStateOf("Profile") } // Start on Profile

    // 2. Navigation Handler (navigateTo)
    val navigateTo: (String) -> Unit = { destination ->
        scope.launch { drawerState.close() }
        currentDestination = destination // <--- IMPORTANT: Update the state
        println("Navigating to $destination")
        // In a real app, this would be navController.navigate(destination)
    }

    // 3. Logout Handler (handleLogout)
    val handleLogout: () -> Unit = {
        scope.launch { drawerState.close() }
        println("--- USER LOGGED OUT FROM PROFILE SCREEN ---")
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent(
                currentRoute = currentDestination, // Pass the current route
                onDestinationClicked = navigateTo, // Pass the navigation handler
                onLogoutClicked = handleLogout // Pass the logout handler
            )
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(currentDestination) }, // Show current screen title
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                drawerState.apply {
                                    if (isClosed) open() else close()
                                }
                            }
                        }) {
                            Icon(Icons.Filled.Menu, contentDescription = "Menu")
                        }
                    },
                    actions = {
                        IconButton(onClick = { /* TODO: Implement Edit Profile */ }) {
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = "Edit Profile"

                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            // Use a simple switch based on the destination for demonstration
            when (currentDestination) {
                "Profile" -> ProfileContent(paddingValues) // New Profile content wrapper
                "Manage Orders" -> EmptyContent(destination = "Manage Orders Screen", paddingValues)
                "Transactions" -> EmptyContent(destination = "Transaction Screen", paddingValues)
                "Settings" -> EmptyContent(destination = "Settings Screen", paddingValues)
            }
        }
    }
}

// Extract the original Profile Column content into a separate composable
@Composable
fun ProfileContent(paddingValues: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues) // Apply padding from Scaffold
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        DynamicShopLogo(
            logoPainter = rememberVectorPainter(Icons.Filled.LocalPrintshop),
            onLogoClick = {
                println("Logo clicked! Implement image selection.")
            }
        )

        Spacer(modifier = Modifier.height(32.dp))

        OwnerProfileItem(
            label = "Shop Name",
            value = "Inchang Prints",
            isImportant = true
        )
        OwnerProfileItem(
            label = "Owner Email",
            value = "inchang@email.com",
            isImportant = true
        )
        OwnerProfileItem(
            label = "GCash Payout",
            value = "0999-***-8888"
        )

        Spacer(modifier = Modifier.height(16.dp))
        Divider()
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Business Information",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OwnerProfileItem(
            label = "Location",
            value = "Rueda St, Calbayog City"
        )
        OwnerProfileItem(
            label = "Operating Hours",
            value = "Mon-Fri: 9am - 6pm"
        )

        Spacer(modifier = Modifier.weight(1f))

    }
}

@Composable
fun DynamicShopLogo(
    logoPainter: Painter,
    onLogoClick: () -> Unit
) {
    Box(contentAlignment = Alignment.Center) {
        Image(
            painter = logoPainter,
            contentDescription = "Shop Logo",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .border(
                    width = 2.dp,
                    color = MaterialTheme.colorScheme.primary,
                    shape = CircleShape
                )
                .clickable(onClick = onLogoClick)
                .padding(8.dp)
        )
    }
}

@Composable
fun OwnerProfileItem(label: String, value: String, isImportant: Boolean = false) {
    Column(
        modifier = Modifier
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
            style = if (isImportant) MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
            else MaterialTheme.typography.bodyLarge
        )
        Divider(modifier = Modifier.padding(top = 8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun OwnerProfileScreenPreview() {
    EPrintingTheme {
        OwnerProfileScreen()
    }
}