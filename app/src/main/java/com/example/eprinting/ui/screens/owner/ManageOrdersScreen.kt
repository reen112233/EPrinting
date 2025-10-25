package com.example.eprinting.ui.screens.owner

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp // Used for Logout
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.eprinting.ui.theme.EPrintingTheme
import kotlinx.coroutines.launch
import androidx.compose.material.icons.filled.ListAlt // Icon for Transactions
import androidx.compose.material3.DrawerValue // New import for DrawerValue

// --- MOCK DATA STRUCTURES FOR SELF-CONTAINED EXAMPLE (Unchanged) ---

enum class Status { PENDING, PRINTING, READY, COMPLETED, CANCELLED }

data class Order(
    val id: String,
    val fileName: String,
    val copies: Int,
    val isColor: Boolean,
    val status: Status,
    val amount: Float, // Added amount
    val isPaid: Boolean // Added payment status
)

object SampleData {
    val orders = listOf(
        Order("C1001", "Report_Q3.pdf", 5, true, Status.PENDING, 12.50f, false),
        Order("C1002", "Flyer_Event.docx", 200, false, Status.PRINTING, 85.00f, true),
        Order("C1003", "Thesis_Final.pdf", 2, true, Status.READY, 45.99f, true),
        Order("C1004", "Poster_Promo.png", 1, false, Status.COMPLETED, 5.00f, true),
        Order("C1005", "Contract_Draft.txt", 10, false, Status.CANCELLED, 2.50f, false),
        Order("C1006", "Proposal.pptx", 3, true, Status.PENDING, 22.00f, true),
        Order("C1007", "Invoice_Form.xlsx", 50, false, Status.PENDING, 33.75f, false),
    )
}

// Mock for StatusBadge (assuming its original implementation - Unchanged)
@Composable
fun StatusBadge(status: Status) {
    val color = when (status) {
        Status.PENDING -> MaterialTheme.colorScheme.error
        Status.PRINTING -> MaterialTheme.colorScheme.primary
        Status.READY -> MaterialTheme.colorScheme.secondary
        Status.COMPLETED -> MaterialTheme.colorScheme.tertiary
        Status.CANCELLED -> MaterialTheme.colorScheme.outline
    }
    Text(
        text = status.name,
        color = color,
        style = MaterialTheme.typography.labelSmall,
        modifier = Modifier.padding(2.dp).widthIn(min = 60.dp)
    )
}

// --- REFINED DRAWER CONTENT ---

@Composable
fun DrawerContent(
    currentRoute: String,
    onDestinationClicked: (String) -> Unit,
    onLogoutClicked: () -> Unit
) {
    // Use ModalDrawerSheet for Material 3 styling, padding is generally handled by the sheet's width
    ModalDrawerSheet(
        modifier = Modifier.width(280.dp) // Define the standard drawer width
    ) {
        // 1. Drawer Header (Branding Area) - Using built-in padding
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp) // Increased padding for a cleaner header area
                .padding(bottom = 8.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Icon(
                Icons.Filled.Menu,
                contentDescription = "App Logo",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.height(12.dp)) // Increased spacing
            Text(
                "E-Print Owner",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                "Manage your print shop",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.outline
            )
        }

        Divider(modifier = Modifier.padding(horizontal = 16.dp)) // Divider below the header

        // 2. Main Menu Items
        NavigationDrawerItem(
            label = { Text("Manage Orders") },
            icon = { Icon(Icons.Filled.Menu, contentDescription = "Manage Orders") },
            selected = currentRoute == "Manage Orders",
            onClick = { onDestinationClicked("Manage Orders") },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )

        // Transactions Item
        NavigationDrawerItem(
            label = { Text("Transactions") },
            icon = { Icon(Icons.Filled.ListAlt, contentDescription = "Transactions") },
            selected = currentRoute == "Transactions",
            onClick = { onDestinationClicked("Transactions") },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )

        // Spacer to push the remaining items down
        Spacer(modifier = Modifier.height(16.dp))

        // 3. Administrative/Account Items (Grouped with a Subheader)
        Text(
            "Account",
            style = MaterialTheme.typography.labelMedium, // Slightly larger subheader
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(start = 28.dp, bottom = 4.dp)
        )

        // Profile Item
        NavigationDrawerItem(
            label = { Text("Profile") },
            icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
            selected = currentRoute == "Profile",
            onClick = { onDestinationClicked("Profile") },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )

        // 4. Logout Button (Pushed to the very bottom)
        Spacer(modifier = Modifier.weight(1f)) // Pushes content up

        Divider(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))

        NavigationDrawerItem(
            label = { Text("Logout") },
            icon = { Icon(Icons.Filled.ExitToApp, contentDescription = "Logout") },
            selected = false,
            onClick = onLogoutClicked,
            colors = NavigationDrawerItemDefaults.colors(
                unselectedTextColor = MaterialTheme.colorScheme.error,
                unselectedIconColor = MaterialTheme.colorScheme.error
            ),
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )
        Spacer(modifier = Modifier.height(16.dp)) // Final padding for the bottom
    }
}

// --- NEW WRAPPER COMPOSABLE FOR DRAWER LOGIC ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAppDrawer(
    drawerState: DrawerState,
    currentDestination: String,
    navigateTo: (String) -> Unit,
    handleLogout: () -> Unit,
    content: @Composable () -> Unit // The main screen content goes here
) {
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent(
                currentRoute = currentDestination,
                onDestinationClicked = navigateTo,
                onLogoutClicked = handleLogout
            )
        },
        content = content
    )
}

// --- UPDATED MANAGE ORDERS SCREEN (Integration) ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageOrdersScreen(
    onLogout: () -> Unit
) {
    val orders = remember {
        mutableStateListOf<Order>().apply {
            addAll(SampleData.orders.sortedBy { it.status.ordinal })
        }
    }

    val updateOrderStatus: (String, Status) -> Unit = { id, newStatus ->
        val index = orders.indexOfFirst { it.id == id }
        if (index != -1) {
            orders[index] = orders[index].copy(status = newStatus)
            orders.sortBy { it.status.ordinal }
        }
    }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var currentDestination by remember { mutableStateOf("Manage Orders") }

    val navigateTo: (String) -> Unit = { destination ->
        scope.launch { drawerState.close() }
        currentDestination = destination
    }

    val handleLogout: () -> Unit = {
        scope.launch { drawerState.close() }
        // NEW: Call the function passed from the parent navigation graph
        onLogout()
        // The old println("--- USER LOGGED OUT ---") is now replaced by the onLogout action
    }

    // Use the new CustomAppDrawer wrapper
    CustomAppDrawer(
        drawerState = drawerState,
        currentDestination = currentDestination,
        navigateTo = navigateTo,
        handleLogout = handleLogout
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(currentDestination) },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                // Toggle the drawer state
                                if (drawerState.isClosed) drawerState.open() else drawerState.close()
                            }
                        }) {
                            Icon(Icons.Filled.Menu, contentDescription = "Menu")
                        }
                    }
                )
            }
        ) { paddingValues ->
            // Use a simple switch based on the destination for demonstration
            when (currentDestination) {
                "Manage Orders" -> OrderManagementContent(orders, updateOrderStatus, paddingValues)
                "Transactions" -> TransactionsContent(paddingValues)
                "Profile" -> ProfileContent(paddingValues) // Using EmptyContent as placeholder
            }
        }
    }
}

// --- PLACEHOLDER CONTENT FUNCTIONS (Slightly simplified for clarity) ---

@Composable
private fun OrderManagementContent(
    orders: List<Order>,
    updateOrderStatus: (String, Status) -> Unit,
    paddingValues: PaddingValues
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .padding(paddingValues)
    ) {
        Text(
            "Incoming Orders",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 8.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(orders, key = { it.id }) { order ->
                OrderCard(order = order, onUpdateStatus = updateOrderStatus)
            }
        }
    }
}

@Composable
fun EmptyContent(destination: String, paddingValues: PaddingValues) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Welcome to the $destination Screen!",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// ... (OrderCard remains the same as it was already functional) ...
@Composable
fun OrderCard(order: Order, onUpdateStatus: (String, Status) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (order.isPaid) {
                MaterialTheme.colorScheme.surface
            } else {
                MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f)
            }
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(order.fileName, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Copies: ${order.copies} | Color: ${if (order.isColor) "Yes" else "No"}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = if (order.isPaid) "Paid" else "UNPAID",
                    color = if (order.isPaid) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatusBadge(status = order.status)
                    Text(
                        "Amount: ₱${String.format("%.2f", order.amount)}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Box {
                    Button(
                        onClick = { expanded = true },
                        enabled = order.status != Status.COMPLETED && order.status != Status.CANCELLED,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text("Change Status")
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        Status.entries.forEach { status ->
                            if (status != order.status) {
                                DropdownMenuItem(
                                    text = { Text(status.name) },
                                    onClick = {
                                        onUpdateStatus(order.id, status)
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text("Order ID: ${order.id}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}


// --- PREVIEWS ---

@Preview(showBackground = true)
@Composable
fun ManageOrdersScreenPreview() {
    EPrintingTheme {
        ManageOrdersScreen(onLogout = {})
    }
}

@Preview(showBackground = true)
@Composable
fun DrawerContentPreview() {
    EPrintingTheme {
        // Wrap DrawerContent in ModalDrawerSheet to simulate the correct environment
        ModalDrawerSheet {
            DrawerContent(
                currentRoute = "Transactions", // Simulate the Transactions item being selected
                onDestinationClicked = { /* no-op for preview */ },
                onLogoutClicked = { /* no-op for preview */ }
            )
        }
    }
}