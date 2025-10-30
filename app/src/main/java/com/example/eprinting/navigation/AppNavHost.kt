package com.example.eprinting.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.eprinting.data.UserRole
import com.example.eprinting.ui.screens.*
import com.example.eprinting.ui.screens.customer.HomeScreen
import com.example.eprinting.ui.screens.customer.OrdersScreen
import com.example.eprinting.ui.screens.ProfileScreen
import com.example.eprinting.ui.screens.customer.ChangePasswordScreen
import com.example.eprinting.ui.screens.customer.EditProfileScreen
import com.example.eprinting.ui.screens.owner.*

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Auth.route) {
        // --- Authentication Graph (Login, Signup) ---
        navigation(startDestination = AuthScreen.Login.route, route = Screen.Auth.route) {
            composable(AuthScreen.Login.route) {
                LoginScreen(
                    onLoginSuccess = { role ->
                        val destination = if (role == UserRole.CUSTOMER) {
                            Screen.CustomerMain.route
                        } else {
                            Screen.OwnerMain.route
                        }
                        navController.navigate(destination) {
                            // Clear the Auth graph from the back stack
                            popUpTo(Screen.Auth.route) { inclusive = true }
                        }
                    },
                    onNavigateToSignUp = {
                        navController.navigate(AuthScreen.SignUp.route)
                    }
                )
            }
            composable(AuthScreen.SignUp.route) {
                SignUpScreen(navController)
            }
        }

        // --- Customer Main App Graph (Bottom Nav) ---
        navigation(startDestination = CustomerScreen.Home.route, route = Screen.CustomerMain.route) {
            composable(CustomerScreen.Home.route) { HomeScreen(navController) }
            composable(CustomerScreen.Orders.route) { OrdersScreen(navController) }
            composable(CustomerScreen.Profile.route) { ProfileScreen(navController) }

            // 🛑 FIX: Add the composable entry for EditProfileScreen
            composable(CustomerScreen.EditProfile.route) {
                EditProfileScreen(navController = navController)
            }

            // 🆕 Add the composable entry for ChangePasswordScreen
            composable(CustomerScreen.ChangePassword.route) {
                // Placeholder: Ensure you create this screen file as well
                ChangePasswordScreen(navController = navController)
            }
        }

        // --- Owner Main App Graph (Top Bar Nav) ---
        navigation(startDestination = OwnerScreen.ManageOrders.route, route = Screen.OwnerMain.route) {
            composable(OwnerScreen.ManageOrders.route) {
                // FIX: Pass the required 'onLogout' lambda
                ManageOrdersScreen(
                    onLogout = {
                        // 1. Perform actual logout/session clear (e.g., calling a ViewModel function)
                        // This example focuses only on the navigation aspect.
                        println("Owner Logout initiated.")

                        // 2. Navigate back to the main Auth screen
                        navController.navigate(Screen.Auth.route) {
                            // Clear the entire OwnerMain graph from the back stack
                            popUpTo(Screen.OwnerMain.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(OwnerScreen.Transactions.route) { TransactionsScreen() }
            composable(OwnerScreen.Profile.route) { OwnerProfileScreen() }
        }
    }
}
