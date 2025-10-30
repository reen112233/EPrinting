package com.example.eprinting.data

import androidx.compose.ui.graphics.Color
import com.example.eprinting.ui.screens.owner.ManageOrdersScreen

// --- User Models ---
sealed class UserRole {
    data object CUSTOMER : UserRole()
    data object OWNER : UserRole()
    companion object {
        fun values(): Array<UserRole> {
            return arrayOf(CUSTOMER, OWNER)
        }

        fun valueOf(value: String): UserRole {
            return when (value) {
                "CUSTOMER" -> CUSTOMER
                "OWNER" -> OWNER
                else -> throw IllegalArgumentException("No object com.example.eprinting.data.UserRole.$value")
            }
        }
    }
}

data class User(
    val id: String,
    val email: String,
    val password_hash: String,
    val role: UserRole
)

// --- Order Models ---
data class PrintOrder(
    val id: String,
    val fileName: String,
    val status: OrderStatus,
    val date: String,
    val price: Double,
    val copies: Int = 1,
    val isColor: Boolean = false,
    val paperSize: String = "A4",
    val isPaid: Boolean
)

data class ManageRequest(
    val id: String,
    val fileName: String,
    val copies: Int,
    val isColor: Boolean,
    val status: OwnerStatus,
    val amount: Float, // Added amount
    val isPaid: Boolean // Added payment status
)

// Define this in your data package or a common utility file
enum class OrderStatus {
    PENDING,
    PRINTING,
    READY_FOR_PICKUP,
    COMPLETED,
    CANCELLED
}

enum class OwnerStatus { PENDING,
    PRINTING,
    READY_FOR_PICKUP,
    COMPLETED,
    CANCELLED }

// --- Sample Data ---
object SampleData {
    val Request = listOf(
        PrintOrder("ORD1001", "Final_Thesis_Report.pdf", OrderStatus.READY_FOR_PICKUP, "Oct 22, 2025", 150.00,isPaid = false),
        PrintOrder("ORD1002", "Group_Project_Slides.pptx", OrderStatus.PRINTING, "Oct 21, 2025", 75.00,isPaid = false),
        PrintOrder("ORD1003", "Application_Form.docx", OrderStatus.COMPLETED, "Oct 20, 2025", 10.00,isPaid = true),
        PrintOrder("ORD1004", "Event_Poster.png", OrderStatus.PENDING, "Oct 22, 2025", 45.00, isPaid = true)
    )
    val ManageOrders = listOf(
        ManageRequest("C1001", "Report_Q3.pdf", 5, true, OwnerStatus.PENDING, 12.00f, false),
        ManageRequest("C1002", "Flyer_Event.docx", 200, false, OwnerStatus.PRINTING, 85.00f, true),
        ManageRequest("C1003", "Thesis_Final.pdf", 2, true, OwnerStatus.READY_FOR_PICKUP, 45.00f, true),
        ManageRequest("C1004", "Poster_Promo.png", 1, false, OwnerStatus.COMPLETED, 5.00f, true),
        ManageRequest("C1005", "Contract_Draft.txt", 10, false, OwnerStatus.CANCELLED, 2.00f, false),
        ManageRequest("C1006", "Proposal.pptx", 3, true, OwnerStatus.PENDING, 22.00f, true),
        ManageRequest("C1007", "Invoice_Form.xlsx", 50, false, OwnerStatus.PENDING, 33.00f, false),
    )

    val users = listOf(
        User("uid1", "customer@gmail.com", "customer123", UserRole.CUSTOMER),
        User("uid2", "owner@gmail.com", "owner123", UserRole.OWNER)
    )
}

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
    PaperType("Letter, 70gsm", 2.00),
    PaperType("A3, Photo Glossy", 25.00)
)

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

