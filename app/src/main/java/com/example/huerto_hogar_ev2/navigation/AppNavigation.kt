package com.example.huerto_hogar_ev2.navigation

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.huerto_hogar_ev2.R
import com.example.huerto_hogar_ev2.data.room.CartDao
import com.example.huerto_hogar_ev2.ui.screen.*
import com.example.huerto_hogar_ev2.viewmodel.AuthViewModel
import com.example.huerto_hogar_ev2.viewmodel.CartViewModel
import com.example.huerto_hogar_ev2.viewmodel.ProductViewModel

@Composable
fun AppNavigation(cartDao: CartDao) {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val productViewModel: ProductViewModel = viewModel()
    val cartViewModel: CartViewModel = viewModel { CartViewModel(cartDao) }
    val context = LocalContext.current

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(onLoginSuccess = { navController.navigate("home") })
        }
        composable("home") {
            HomeScreen(
                onProductClick = { product ->
                    cartViewModel.addToCart(product)
                    Toast.makeText(context, R.string.product_added_to_cart, Toast.LENGTH_SHORT).show()
                },
                onNavigateToProducts = { navController.navigate("products") },
                onNavigateToCart = { navController.navigate("cart") }
            )
        }
        composable("products") {
            ProductListScreen(
                onProductClick = { product ->
                    // For simplicity, add to cart directly
                    cartViewModel.addToCart(product)
                    Toast.makeText(context, R.string.product_added_to_cart, Toast.LENGTH_SHORT).show()
                },
                onCartClick = { navController.navigate("cart") },
                onNavigateToHome = { navController.navigate("home") }
            )
        }
        composable("cart") {
            CartScreen(
                cartDao = cartDao,
                onNavigateToHome = { navController.navigate("home") },
                onNavigateToProducts = { navController.navigate("products") }
            )
        }
    }
}
