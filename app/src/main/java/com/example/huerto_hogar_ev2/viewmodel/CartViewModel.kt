package com.example.huerto_hogar_ev2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.huerto_hogar_ev2.data.model.CartItem
import com.example.huerto_hogar_ev2.data.model.Product
import com.example.huerto_hogar_ev2.data.room.CartDao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CartViewModel(private val cartDao: CartDao) : ViewModel() {
    val cartItems: StateFlow<List<CartItem>> = MutableStateFlow(emptyList())

    init {
        viewModelScope.launch {
            cartDao.getAllCartItems().collect { items ->
                (cartItems as MutableStateFlow).value = items
            }
        }
    }

    fun addToCart(product: Product, quantity: Int = 1) {
        viewModelScope.launch {
            val existingItem = cartItems.value.find { it.productId == product.id }
            if (existingItem != null) {
                val updatedItem = existingItem.copy(quantity = existingItem.quantity + quantity)
                cartDao.insertCartItem(updatedItem)
            } else {
                val newItem = CartItem(
                    productId = product.id,
                    productName = product.name,
                    productPrice = product.price,
                    quantity = quantity
                )
                cartDao.insertCartItem(newItem)
            }
        }
    }

    fun removeFromCart(cartItem: CartItem) {
        viewModelScope.launch {
            cartDao.deleteCartItem(cartItem)
        }
    }

    fun updateQuantity(cartItem: CartItem, newQuantity: Int) {
        viewModelScope.launch {
            if (newQuantity > 0) {
                cartDao.insertCartItem(cartItem.copy(quantity = newQuantity))
            } else {
                cartDao.deleteCartItem(cartItem)
            }
        }
    }

    fun getTotalPrice(): Double {
        return cartItems.value.sumOf { it.productPrice * it.quantity }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartDao.clearCart()
        }
    }
}
