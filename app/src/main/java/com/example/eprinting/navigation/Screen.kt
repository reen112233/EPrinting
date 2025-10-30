package com.example.eprinting.navigation

sealed class Screen(val route: String) {
    object Auth : Screen("auth")
    object CustomerMain : Screen("customer_main")
    object OwnerMain : Screen("owner_main")
}

sealed class AuthScreen(val route: String) {
    object Login : AuthScreen("login")
    object SignUp : AuthScreen("signup")
}

sealed class CustomerScreen(val route: String) {
    object Home : CustomerScreen("customer_home")
    object Orders : CustomerScreen("customer_orders")
    object Profile : CustomerScreen("customer_profile")

    object EditProfile : CustomerScreen("customer_edit_profile")

    object ChangePassword : CustomerScreen("customer_change_password")
}

sealed class OwnerScreen(val route: String) {
    object ManageOrders : OwnerScreen("manage_orders")
    object Transactions : OwnerScreen("transactions")
    object Profile : OwnerScreen("owner_profile")
}
