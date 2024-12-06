package com.example.uberribsapp.root.main.products

import com.example.uberribsapp.data.entity.ProductEntity
import com.example.uberribsapp.data.repository.ProductRepository
import com.example.uberribsapp.util.ComposePresenter
import com.uber.rib.core.BasicInteractor
import com.uber.rib.core.Bundle
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// Manages communication between data layer & UI
class ProductsInteractor(
    presenter: ComposePresenter, // To create a UI component with JetPack Compose
    private val repository: ProductRepository,
) : BasicInteractor<ComposePresenter, ProductsRouter>(presenter){

    // Manages and updates product list
    private val _products = MutableStateFlow<List<ProductEntity>>(emptyList()) // Only inner class can change.
    val products: StateFlow<List<ProductEntity>> = _products // Outside classes can only read.

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    // This function is called only when Interactor is active.
    override fun didBecomeActive(savedInstanceState: Bundle?) {
        super.didBecomeActive(savedInstanceState)
        fetchProducts()
    }

    // To get the products asynchronously.
    private fun fetchProducts() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val products = repository.getProducts()
                _products.value = products // Updates product list
            } catch (e: Exception) {
                _errorMessage.value = "Error: ${e.message}"
            }
        }
    }
}