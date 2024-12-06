package com.example.uberribsapp.root.main

import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.platform.ComposeView
import com.example.uberribsapp.root.main.products.ProductsScope
import com.example.uberribsapp.util.ComposePresenter

// Instantiates RIB classes
@motif.Scope
interface MainScope {
    fun router(): MainRouter

    fun productsScope(slot: MutableState<(@Composable () -> Unit)>): ProductsScope

    @motif.Objects
    abstract class Objects{
        abstract fun router(): MainRouter

        abstract fun interactor(): MainInteractor

        // Displays the UI.
        // Holds the composable content that should be displayed in the app's UI.
        fun presenter(
            childContent: MainRouter.ChildContent,
        ): ComposePresenter{
            return object: ComposePresenter() {
                override val composable: @Composable () -> Unit = {
                    MainView(childContent)
                }
            }
        }

        // Returns a ComposeView to display Compose UI within a ViewGroup container.
        fun view(parentViewGroup: ViewGroup): ComposeView {
            return ComposeView(parentViewGroup.context)
        }
    }
}