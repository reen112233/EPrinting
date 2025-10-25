package com.example.eprinting.ui.screens.owner

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Timelapse
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.eprinting.ui.theme.EPrintingTheme
import java.util.Locale

// 1. Data Class for Mockup Data
data class Transaction(
    val id: String,
    val date: String,
    val amount: Double,
    val description: String,
    val status: TransactionStatus
)

enum class TransactionStatus(val displayName: String, val color: Color) {
    COMPLETED("Completed", Color(0xFF4CAF50)), // Green
    PENDING("Pending", Color(0xFFFF9800)),   // Orange
    CANCELLED("Cancelled", Color(0xFFF44336)) // Red
}

// 2. Mockup Data
val mockTransactions = listOf(
    Transaction("Jay", "Oct 22, 2025", 15.00, "Full Color Poster Print (A3)", TransactionStatus.COMPLETED),
    Transaction("Kian", "Oct 22, 2025", 5.00, "B&W Document (50 pages)", TransactionStatus.COMPLETED),
    Transaction("Ana", "Oct 21, 2025", 22.00, "Sticker Sheet Order (Custom)", TransactionStatus.PENDING),
    Transaction("Jose", "Oct 20, 2025", 8.00, "Photo Prints (10x15cm, 20 units)", TransactionStatus.COMPLETED),
    Transaction("Dos", "Oct 19, 2025", 4.00, "Cancelled Order - Misprint", TransactionStatus.CANCELLED),
    Transaction("Sora", "Oct 19, 2025", 35.00, "Business Card Redesign + Print", TransactionStatus.COMPLETED),
)

// 3. Composable to display a single transaction item
@Composable
fun TransactionItem(transaction: Transaction) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Row 1: ID, Status, and Amount
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // ID and Icon
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (transaction.status == TransactionStatus.PENDING) Icons.Default.Timelapse else Icons.Default.Print,
                        contentDescription = "Transaction Type",
                        modifier = Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.size(8.dp))
                    Text(
                        text = transaction.id,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Amount
                Text(
                    text = String.format(Locale.US, "₱%.2f", transaction.amount),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Row 2: Description, Date, and Status Indicator
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column {
                    // Description
                    Text(
                        text = transaction.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    // Date
                    Text(
                        text = transaction.date,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Status
                Text(
                    text = transaction.status.displayName,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = transaction.status.color
                )
            }
        }
    }
}

// 4. Main Content Composable
@Composable
fun TransactionsContent(paddingValues: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues) // Apply the Scaffold padding here
    ) {
        Text(
            text = "Owner Transaction History",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp),
            fontWeight = FontWeight.SemiBold
        )
        LazyColumn(
            contentPadding = PaddingValues(bottom = 8.dp) // Add padding for the bottom of the list
        ) {
            items(mockTransactions) { transaction ->
                TransactionItem(transaction = transaction)
            }
        }
    }
}

@Composable
fun TransactionsScreen() {
    // When previewing without a Scaffold, use a simple default padding
    TransactionsContent(paddingValues = PaddingValues(0.dp))
}

@Preview(showBackground = true)
@Composable
fun TransactionsScreenPreview() {
    EPrintingTheme {
        TransactionsScreen()
    }
}
