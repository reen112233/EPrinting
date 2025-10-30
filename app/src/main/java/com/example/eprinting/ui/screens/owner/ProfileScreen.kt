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
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.eprinting.ui.theme.EPrintingTheme
import kotlinx.coroutines.launch
import java.security.MessageDigest

// --- DRAWER COMPONENTS (Unchanged) ---

@Composable
fun DrawerContent(
    modifier: Modifier = Modifier,
    onDestinationClicked: (String) -> Unit,
    currentScreen: String
) {
    Column(
        modifier
            .fillMaxHeight()
            .padding(16.dp)
            .width(280.dp)
    ) {
        Text(
            "Owner Dashboard",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(vertical = 24.dp)
        )
        Divider()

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
            selected = currentScreen == "Profile",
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
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var currentDestination by remember { mutableStateOf("Profile") }
    var isEditing by remember { mutableStateOf(false) }  // Moved here for shared state

    val navigateTo: (String) -> Unit = { destination ->
        scope.launch { drawerState.close() }
        currentDestination = destination
        println("Navigating to $destination")
    }

    val handleLogout: () -> Unit = {
        scope.launch { drawerState.close() }
        println("--- USER LOGGED OUT FROM PROFILE SCREEN ---")
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent(
                currentRoute = currentDestination,
                onDestinationClicked = navigateTo,
                onLogoutClicked = handleLogout
            )
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(currentDestination) },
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
                        IconButton(onClick = { isEditing = true }) {  // Now wires to toggle edit mode
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = "Edit Profile",
                                tint = Color.Black
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            when (currentDestination) {
                "Profile" -> ProfileContent(
                    paddingValues = paddingValues,
                    isEditing = isEditing,
                    setIsEditing = { isEditing = it }
                )
                "Manage Orders" -> EmptyContent(destination = "Manage Orders Screen", paddingValues)
                "Transactions" -> EmptyContent(destination = "Transaction Screen", paddingValues)
                "Settings" -> EmptyContent(destination = "Settings Screen", paddingValues)
            }
        }
    }
}

// Updated ProfileContent with editing and password change
@Composable
fun ProfileContent(
    paddingValues: PaddingValues,
    isEditing: Boolean,
    setIsEditing: (Boolean) -> Unit
) {
    // State for profile data (in a real app, load from ViewModel or DB)
    var shopName by remember { mutableStateOf("Inchang Prints") }
    var ownerEmail by remember { mutableStateOf("inchang@email.com") }
    var gcashPayout by remember { mutableStateOf("0999-***-8888") }
    var location by remember { mutableStateOf("Rueda St, Calbayog City") }
    var operatingHours by remember { mutableStateOf("Mon-Fri: 9am - 6pm") }

    // Temporary state for editing (to allow canceling)
    var tempShopName by remember { mutableStateOf(shopName) }
    var tempOwnerEmail by remember { mutableStateOf(ownerEmail) }
    var tempGcashPayout by remember { mutableStateOf(gcashPayout) }
    var tempLocation by remember { mutableStateOf(location) }
    var tempOperatingHours by remember { mutableStateOf(operatingHours) }

    // Password change dialog state
    var showPasswordDialog by remember { mutableStateOf(false) }

    // Validation for saving
    val canSave = tempShopName.isNotBlank() && tempOwnerEmail.isNotBlank() && tempGcashPayout.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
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

        // Editable Profile Items
        EditableProfileItem(
            label = "Shop Name",
            value = if (isEditing) tempShopName else shopName,
            isEditing = isEditing,
            onValueChange = { tempShopName = it },
            isImportant = true
        )
        EditableProfileItem(
            label = "Owner Email",
            value = if (isEditing) tempOwnerEmail else ownerEmail,
            isEditing = isEditing,
            onValueChange = { tempOwnerEmail = it },
            isImportant = true
        )
        EditableProfileItem(
            label = "GCash Payout",
            value = if (isEditing) tempGcashPayout else gcashPayout,
            isEditing = isEditing,
            onValueChange = { tempGcashPayout = it }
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
        EditableProfileItem(
            label = "Location",
            value = if (isEditing) tempLocation else location,
            isEditing = isEditing,
            onValueChange = { tempLocation = it }
        )
        EditableProfileItem(
            label = "Operating Hours",
            value = if (isEditing) tempOperatingHours else operatingHours,
            isEditing = isEditing,
            onValueChange = { tempOperatingHours = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Change Password Button
        Button(
            onClick = { showPasswordDialog = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Change Password")
        }

        // Edit Mode Buttons
        if (isEditing) {
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        // Save changes
                        shopName = tempShopName
                        ownerEmail = tempOwnerEmail
                        gcashPayout = tempGcashPayout
                        location = tempLocation
                        operatingHours = tempOperatingHours
                        setIsEditing(false)  // Exit edit mode
                        println("Profile saved: $shopName, $ownerEmail, etc.") // Replace with actual save logic
                    },
                    enabled = canSave,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Save")
                }
                OutlinedButton(
                    onClick = {
                        // Cancel: Reset temp values
                        tempShopName = shopName
                        tempOwnerEmail = ownerEmail
                        tempGcashPayout = gcashPayout
                        tempLocation = location
                        tempOperatingHours = operatingHours
                        setIsEditing(false)  // Exit edit mode
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancel")
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
    }

    // Password Change Dialog
    if (showPasswordDialog) {
        ChangePasswordDialog(
            onDismiss = { showPasswordDialog = false },
            onConfirm = { currentPassword, newPassword ->
                // Simulate password change with hashing (replace with actual logic, e.g., update DB)
                val hashedNewPassword = hashPassword(newPassword)
                println("Password changed. New hashed password: $hashedNewPassword")
                showPasswordDialog = false
            }
        )
    }
}

// Updated to support editing
@Composable
fun EditableProfileItem(
    label: String,
    value: String,
    isEditing: Boolean,
    onValueChange: (String) -> Unit,
    isImportant: Boolean = false
) {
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
        if (isEditing) {
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                textStyle = if (isImportant) MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
                else MaterialTheme.typography.bodyLarge
            )
        } else {
            Text(
                value,
                style = if (isImportant) MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
                else MaterialTheme.typography.bodyLarge
            )
        }
        Divider(modifier = Modifier.padding(top = 8.dp))
    }
}

// Updated: Password Change Dialog with hashing and verification
@Composable
fun ChangePasswordDialog(
    onDismiss: () -> Unit,
    onConfirm: (currentPassword: String, newPassword: String) -> Unit
) {
    var currentPassword by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Simulated stored hashed password (replace with actual fetch from DB)
    val storedHashedPassword = "hashed_current_password"  // Example; in real app, load from secure storage

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Change Password") },
        text = {
            Column {
                OutlinedTextField(
                    value = currentPassword,
                    onValueChange = { currentPassword = it },
                    label = { Text("Current Password") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = newPassword,
                    onValueChange = { newPassword = it },
                    label = { Text("New Password") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text("Confirm New Password") },
                    modifier = Modifier.fillMaxWidth()
                )
                errorMessage?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }
            }
        },
        confirmButton = {
            Button(onClick = {
                val hashedCurrent = hashPassword(currentPassword)
                if (hashedCurrent != storedHashedPassword) {
                    errorMessage = "Current password is incorrect"
                } else if (newPassword != confirmPassword) {
                    errorMessage = "New passwords do not match"
                } else if (newPassword.isBlank()) {
                    errorMessage = "New password cannot be empty"
                } else {
                    onConfirm(currentPassword, newPassword)
                }
            }) {
                Text("Change")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

// New: Function to hash passwords using SHA-256
fun hashPassword(password: String): String {
    val digest = MessageDigest.getInstance("SHA-256")
    val hashBytes = digest.digest(password.toByteArray(Charsets.UTF_8))
    return hashBytes.joinToString("") { "%02x".format(it) }  // Convert to hex string
}

// Unchanged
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

@Preview(showBackground = true)
@Composable
fun OwnerProfileScreenPreview() {
    EPrintingTheme {
        OwnerProfileScreen()
    }
}
