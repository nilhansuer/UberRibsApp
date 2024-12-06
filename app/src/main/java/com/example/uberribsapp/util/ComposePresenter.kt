package com.example.uberribsapp.util

import androidx.compose.runtime.Composable
import com.uber.rib.core.Presenter

// To create UI with JetPack Compose.
abstract class ComposePresenter : Presenter() {
    // Defines Compose structure that represents UI.
    abstract val composable: @Composable () -> Unit

}