package com.example.uberribsapp.root.main

import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.ComposeView
import com.example.uberribsapp.root.main.products.ProductsRouter
import com.uber.rib.core.BasicViewRouter

// Attach & Detach RIBs
// Attach or Detach "product" layer
class MainRouter(
    view: ComposeView, // Constructor parameter
    interactor: MainInteractor, // Constructor parameter
    private val parentView: ViewGroup,
    private val scope: MainScope,
    private val childContent: ProductsRouter.ChildContent,
) : BasicViewRouter<ComposeView, MainInteractor>(view, interactor){

    private var productsRouter: ProductsRouter? = null


    override fun willAttach() {
        super.willAttach()
        parentView.addView(view) // ChildView will be attached to the parentView
    }

    override fun willDetach() {
        parentView.removeView(view)
        super.willDetach()
    }

    internal fun attachProducts(){
        if(productsRouter == null){
            // router() -> is called to create ProductRouter
            productsRouter=
                scope.productsScope(childContent.fullScreenSlot).router().also { attachChild(it) }
        }
    }

    internal fun detachProducts(){
        productsRouter?.let { detachChild(it) }
        productsRouter = null
    }

    // store and manage the fullScreenSlot variable.
    // fullScreenSlot --> holds a composable function that can be dynamically updated.
    class ChildContent {
        internal var fullScreenSlot: MutableState<(@Composable () -> Unit)> = mutableStateOf({})
    }
}