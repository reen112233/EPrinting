package com.example.eprinting.ui.screens.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.eprinting.data.PrintOrder
import com.example.eprinting.data.OrderStatus
import com.example.eprinting.data.SampleData
import com.example.eprinting.ui.theme.EPrintingTheme

@Composable
fun OrdersScreen(navController: NavController) {
    // NOTE: Assuming you've updated SampleData.kt to include the 'isPaid' field
    val orders = SampleData.Request

    if (orders.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No print orders yet.")
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(orders) { order ->
                OrderCard(order = order)
            }
        }
    }
}

@Composable
fun OrderCard(order: PrintOrder) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(order.fileName, style = MaterialTheme.typography.titleMedium)
            Text(order.date, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Group status and payment badges
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatusBadge(status = order.status)
                    PaidStatusBadge(isPaid = order.isPaid) // New Badge
                }
                Text(String.format("₱%", order.price), style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
fun StatusBadge(status: OrderStatus) {
    val (text, color) = when (status) {
        OrderStatus.PENDING -> "Pending" to Color(0xFFFFA000) // Amber
        OrderStatus.PRINTING -> "Printing" to Color(0xFF1976D2) // Blue
        OrderStatus.READY_FOR_PICKUP -> "Ready for Pick-up" to Color(0xFF388E3C) // Green
        OrderStatus.COMPLETED -> "Completed" to Color.Gray
        OrderStatus.CANCELLED -> "Cancelled" to Color(0xFFD32F2F)
    }
    Text(
        text,
        color = color,
        style = MaterialTheme.typography.labelLarge
    )
}

// New Composable for Paid Status
@Composable
fun PaidStatusBadge(isPaid: Boolean) {
    val (text, color) = if (isPaid) {
        "Paid" to Color(0xFF4CAF50) // Brighter Green
    } else {
        "Unpaid" to Color(0xFFF44336) // Red
    }
    Text(
        text,
        color = color,
        style = MaterialTheme.typography.labelLarge
    )
}

@Preview(showBackground = true)
@Composable
fun OrdersScreenPreview() {
    EPrintingTheme {
        OrdersScreen(rememberNavController())
    }
}