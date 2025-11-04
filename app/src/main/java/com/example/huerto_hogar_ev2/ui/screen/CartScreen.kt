package com.example.huerto_hogar_ev2.ui.screen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalGroceryStore
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.huerto_hogar_ev2.R
import com.example.huerto_hogar_ev2.data.model.CartItem
import com.example.huerto_hogar_ev2.data.room.CartDao
import com.example.huerto_hogar_ev2.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    cartDao: CartDao,
    onNavigateToHome: () -> Unit = {},
    onNavigateToProducts: () -> Unit = {},
    cartViewModel: CartViewModel = viewModel { CartViewModel(cartDao) }
) {
    val cartItems by cartViewModel.cartItems.collectAsState()
    val totalPrice by remember { derivedStateOf { cartViewModel.getTotalPrice() } }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.cart)) }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") },
                    selected = false,
                    onClick = onNavigateToHome
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.LocalGroceryStore, contentDescription = "Productos") },
                    label = { Text("Productos") },
                    selected = false,
                    onClick = onNavigateToProducts
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.ShoppingCart, contentDescription = "Carrito") },
                    label = { Text("Carrito") },
                    selected = true,
                    onClick = { /* Already on cart */ }
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (cartItems.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(stringResource(R.string.cart_empty))
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    items(cartItems, key = { it.id }) { cartItem ->
                        CartItemRow(
                            cartItem = cartItem,
                            onRemove = { cartViewModel.removeFromCart(cartItem) },
                            onQuantityChange = { newQuantity ->
                                cartViewModel.updateQuantity(cartItem, newQuantity)
                            }
                        )
                    }
                }

                HorizontalDivider()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${stringResource(R.string.total)}: $${"%.2f".format(totalPrice)}",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Button(onClick = {
                        cartViewModel.clearCart()
                        Toast.makeText(context, R.string.purchase_made, Toast.LENGTH_SHORT).show()
                    }) {
                        Text(stringResource(R.string.checkout))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartItemRow(
    cartItem: CartItem,
    onRemove: () -> Unit,
    onQuantityChange: (Int) -> Unit
) {
    var quantity by remember { mutableIntStateOf(cartItem.quantity) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        onClick = { /* TODO: Navigate to product detail */ }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = cartItem.productName,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "$${cartItem.productPrice}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(onClick = { if (quantity > 1) quantity-- }) {
                    Text("-")
                }

                Text(
                    text = quantity.toString(),
                    modifier = Modifier.width(32.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )

                IconButton(onClick = { quantity++ }) {
                    Text("+")
                }

                IconButton(onClick = onRemove) {
                    Icon(Icons.Default.Delete, contentDescription = "Remove")
                }
            }
        }
    }

    LaunchedEffect(quantity) {
        if (quantity != cartItem.quantity) {
            onQuantityChange(quantity)
        }
    }
}
