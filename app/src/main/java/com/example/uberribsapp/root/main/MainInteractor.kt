package com.example.uberribsapp.root.main

import com.example.uberribsapp.util.ComposePresenter
import com.uber.rib.core.BasicInteractor
import com.uber.rib.core.Bundle

// Business Logic
class MainInteractor(
    presenter: ComposePresenter,
    private val childContent: MainRouter.ChildContent,
) : BasicInteractor<ComposePresenter, MainRouter>(presenter) {

    // Only executed when the Interactor is active.
    override fun didBecomeActive(savedInstanceState: Bundle?) {
        super.didBecomeActive(savedInstanceState)

        router.view.setContent {
            MainView(childContent = childContent)
            router.attachProducts() // "Product" layer will be attached.
        }
    }
}