package com.example.eprinting.data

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

// Define this in your data package or a common utility file
enum class OrderStatus {
    PENDING,
    PRINTING,
    READY_FOR_PICKUP,
    COMPLETED,
    CANCELLED
}

// --- Sample Data ---
object SampleData {
    val orders = listOf(
        PrintOrder("ORD1001", "Final_Thesis_Report.pdf", OrderStatus.READY_FOR_PICKUP, "Oct 22, 2025", 150.00,isPaid = false),
        PrintOrder("ORD1002", "Group_Project_Slides.pptx", OrderStatus.PRINTING, "Oct 21, 2025", 75.50,isPaid = false),
        PrintOrder("ORD1003", "Application_Form.docx", OrderStatus.COMPLETED, "Oct 20, 2025", 10.00,isPaid = true),
        PrintOrder("ORD1004", "Event_Poster.png", OrderStatus.PENDING, "Oct 22, 2025", 45.00, isPaid = true)
    )

    val users = listOf(
        User("uid1", "customer@gmail.com", "customer123", UserRole.CUSTOMER),
        User("uid2", "owner@gmail.com", "owner123", UserRole.OWNER)
    )
}
