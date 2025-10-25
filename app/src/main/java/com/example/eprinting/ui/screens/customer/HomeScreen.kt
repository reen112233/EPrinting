package com.example.eprinting.ui.screens.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.eprinting.ui.theme.EPrintingTheme
import kotlinx.coroutines.launch

// Mock data class for a printing shop
data class PrintingShop(val id: Int, val name: String, val location: String)

// Mock data for available shops
val mockShops = listOf(
    PrintingShop(1, "INCHANG", "Reuda Street"),
    PrintingShop(2, "INCHANG2", "Near NwSSU"),
    PrintingShop(3, "PRENTAHAN", "NwSSU front")
)

// Mock data for available paper types and their mock prices per page (in PHP)
data class PaperType(val name: String, val pricePerCopy: Double)

val mockPaperTypes = listOf(
    PaperType("A4, 80gsm", 3.00),
    PaperType("Letter, 70gsm", 2.50),
    PaperType("A3, Photo Glossy", 25.00)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    // ... all your state variables remain the same ...
    var selectedFile by remember { mutableStateOf<String?>(null) }
    var selectedShop by remember { mutableStateOf<PrintingShop?>(null) }
    var selectedPaperType by remember { mutableStateOf<PaperType?>(null) }
    var isShopDropdownExpanded by remember { mutableStateOf(false) }
    var isPaperDropdownExpanded by remember { mutableStateOf(false) }
    var quantity by remember { mutableStateOf(1) }
    var hasPaid by remember { mutableStateOf(false) }

    val totalPayment = remember(selectedPaperType, quantity) {
        if (selectedPaperType != null) {
            selectedPaperType!!.pricePerCopy * quantity
        } else {
            0.00
        }
    }

    val allFieldsSelected = selectedFile != null && selectedShop != null && selectedPaperType != null && quantity > 0

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // 1. Define the scroll state
    val scrollState = rememberScrollState()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        // 2. Apply the scroll modifier to the main Column
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(scrollState), // THIS IS THE ADDITION
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // ... rest of the content ...
            Text("Create a New Request", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(24.dp))

            // 1. Document Upload
            Button(
                onClick = {
                    // Reset payment status if a new file is uploaded
                    hasPaid = false
                    selectedFile = "my_document.pdf"
                }
            ) {
                Text(if (selectedFile == null) "Upload Document" else "Change Document")
            }

            if (selectedFile != null) {
                Text(
                    "Selected File: $selectedFile",
                    modifier = Modifier.padding(top = 16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Spacer(modifier = Modifier.height(24.dp))

            // 2. Shop Selection Dropdown (Omitting body for brevity, it remains the same)
            Text(
                "Select Pickup Shop",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(bottom = 8.dp)
            )

            ExposedDropdownMenuBox(
                expanded = isShopDropdownExpanded,
                onExpandedChange = { isShopDropdownExpanded = it },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = selectedShop?.name ?: "Tap to select a shop...",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Printing Shop") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isShopDropdownExpanded) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    colors = ExposedDropdownMenuDefaults.textFieldColors()
                )
                ExposedDropdownMenu(
                    expanded = isShopDropdownExpanded,
                    onDismissRequest = { isShopDropdownExpanded = false }
                ) {
                    mockShops.forEach { shop ->
                        DropdownMenuItem(
                            text = {
                                Column {
                                    Text(shop.name, style = MaterialTheme.typography.bodyLarge)
                                    Text(
                                        shop.location,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            },
                            onClick = {
                                selectedShop = shop
                                isShopDropdownExpanded = false
                                hasPaid = false // Reset payment status
                            },
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            // 3. Paper Type Selection Dropdown (Omitting body for brevity, it remains the same)
            if (selectedShop != null) {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    "Select Paper Type",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(bottom = 8.dp)
                )

                ExposedDropdownMenuBox(
                    expanded = isPaperDropdownExpanded,
                    onExpandedChange = { isPaperDropdownExpanded = it },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = selectedPaperType?.name ?: "Tap to select paper...",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Paper Type") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isPaperDropdownExpanded) },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),
                        colors = ExposedDropdownMenuDefaults.textFieldColors()
                    )
                    ExposedDropdownMenu(
                        expanded = isPaperDropdownExpanded,
                        onDismissRequest = { isPaperDropdownExpanded = false }
                    ) {
                        mockPaperTypes.forEach { paperType ->
                            DropdownMenuItem(
                                text = { Text("${paperType.name} (₱${"%.2f".format(paperType.pricePerCopy)} per copy)") },
                                onClick = {
                                    selectedPaperType = paperType
                                    isPaperDropdownExpanded = false
                                    hasPaid = false // Reset payment status
                                },
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            // 4. Quantity Selector (Updated to reset payment status on change)
            if (selectedPaperType != null) {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    "Copies",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.align(Alignment.Start)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = {
                            if (quantity > 1) {
                                quantity--
                                hasPaid = false // Reset payment status
                            }
                        },
                        enabled = quantity > 1,
                        contentPadding = PaddingValues(8.dp),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = "Decrease Quantity")
                    }

                    Text(
                        "$quantity",
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier.width(60.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )

                    Button(
                        onClick = {
                            quantity++
                            hasPaid = false // Reset payment status
                        },
                        contentPadding = PaddingValues(8.dp),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Increase Quantity")
                    }
                }
            }

            // 5. Display selection details and Total Payment (Remains the same)
            Column(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .align(Alignment.Start)
                    .fillMaxWidth()
            ) {
                if (selectedShop != null) {
                    Text(
                        "Selected Shop: ${selectedShop!!.name} (${selectedShop!!.location})",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                if (selectedPaperType != null) {
                    Text(
                        "Selected Paper: ${selectedPaperType!!.name}",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Text(
                        "Copies: $quantity",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    // Total Payment Display
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    Text(
                        "Total Payment: ₱${"%.2f".format(totalPayment)}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // 6. Payment/Request Button Logic (UPDATED)
            OrderButton(
                totalPayment = totalPayment,
                hasPaid = hasPaid,
                allFieldsSelected = allFieldsSelected,
                onPaymentSuccess = {
                    hasPaid = true
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = "Payment Successful! Please proceed to 'Send Request'.",
                            duration = SnackbarDuration.Short
                        )
                    }
                },
                onSendRequest = {
                    // Actual order submission logic here
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = "Order Request SENT to ${selectedShop?.name}! Order ID: #12345.",
                            duration = SnackbarDuration.Long
                        )
                    }
                    // Navigate away or clear form after successful request
                }
            )
        }
    }
}

// Separate Composable for the main button to manage its two states
@Composable
fun OrderButton(
    totalPayment: Double,
    hasPaid: Boolean,
    allFieldsSelected: Boolean,
    onPaymentSuccess: () -> Unit,
    onSendRequest: () -> Unit
) {
    if (!hasPaid) {
        // --- STEP 1: PROCEED TO PAYMENT ---
        Button(
            onClick = onPaymentSuccess, // Simulate payment success
            modifier = Modifier.fillMaxWidth(),
            enabled = allFieldsSelected
        ) {
            Text("Pay ₱${"%.2f".format(totalPayment)}")
        }
    } else {
        // --- STEP 2: SEND REQUEST AFTER PAYMENT ---
        Button(
            onClick = onSendRequest,
            modifier = Modifier.fillMaxWidth(),
            // The button should only be enabled if payment is successful
            enabled = hasPaid,
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) {
            Text("Send Order Request")
            Spacer(Modifier.width(8.dp))
            Icon(Icons.Default.Add, contentDescription = "Send Request")
        }
        Text(
            "Payment complete. Ready to send request.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    EPrintingTheme {
        HomeScreen(rememberNavController())
    }
}