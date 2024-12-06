package com.example.uberribsapp.root.main.products

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import com.example.uberribsapp.util.BasicComposeRouter
import com.example.uberribsapp.util.ComposePresenter

// Manages the product page and business logic.
class ProductsRouter(
    presenter: ComposePresenter, // Product Page
    interactor: ProductsInteractor, // Business logic
    slot: MutableState<(@Composable () -> Unit)>, // Page transitions
) : BasicComposeRouter<ProductsInteractor>(presenter, interactor, slot){

    // Provides child and full screen contents
    class ChildContent {
        internal var fullScreenSlot: MutableState<(@Composable () -> Unit)> = mutableStateOf({})
    }
}