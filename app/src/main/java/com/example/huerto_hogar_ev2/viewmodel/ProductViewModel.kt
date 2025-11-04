package com.example.huerto_hogar_ev2.viewmodel

import androidx.lifecycle.ViewModel
import com.example.huerto_hogar_ev2.R
import com.example.huerto_hogar_ev2.data.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ProductViewModel : ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    private val _filteredProducts = MutableStateFlow<List<Product>>(emptyList())
    val filteredProducts: StateFlow<List<Product>> = _filteredProducts

    init {
        loadProducts()
    }

    private fun loadProducts() {
        val productList = listOf(
            Product(1, "Espinaca Fresca", 700.0, R.drawable.espinaca_fresca, "Espinaca orgánica fresca", 10),
            Product(2, "Leche Entera", 1100.0, R.drawable.leche_entera, "Leche entera de vaca", 15),
            Product(3, "Manzana Fuji", 1200.0, R.drawable.manzana_fuji, "Manzanas Fuji frescas", 20),
            Product(4, "Miel Orgánica", 5000.0, R.drawable.miel_organica, "Miel orgánica pura", 8),
            Product(5, "Naranja Valencia", 1000.0, R.drawable.naranja_valencia, "Naranjas Valencia jugosas", 25),
            Product(6, "Pimiento Tricolor", 1500.0, R.drawable.pimiento_tricolor, "Pimientos tricolor frescos", 12),
            Product(7, "Plátano Cavendish", 800.0, R.drawable.platano_cavendish, "Plátanos Cavendish maduros", 30),
            Product(8, "Quinoa Orgánica", 6000.0, R.drawable.quinoa_organica, "Quinoa orgánica premium", 10),
            Product(9, "Zanahoria Orgánica", 900.0, R.drawable.zanahoria_organica, "Zanahorias orgánicas", 18)
        )
        _products.value = productList
        _filteredProducts.value = productList
    }

    fun searchProducts(query: String) {
        _filteredProducts.value = if (query.isEmpty()) {
            _products.value
        } else {
            _products.value.filter { it.name.contains(query, ignoreCase = true) }
        }
    }
}
