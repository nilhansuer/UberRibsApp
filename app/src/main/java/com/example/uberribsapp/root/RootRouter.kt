package com.example.uberribsapp.root

import com.example.uberribsapp.root.main.MainRouter
import com.uber.rib.core.BasicViewRouter

// Attach & Detach RIBs
// Attach or Detach "main" layer
class RootRouter (
    view: RootView, // Constructor parameter
    interactor: RootInteractor, // Constructor parameter
    private val scope: RootScope, // Private val -> to use it in a function
) : BasicViewRouter<RootView, RootInteractor>(view, interactor){ // BasicViewRouter -> to attach or detach views

    private var mainRouter: MainRouter? = null

    override fun willAttach() {
        super.willAttach()
        attachMain()
    }

    override fun willDetach() {
        super.willDetach()
        detachMain()
    }

    private fun attachMain() {
        if (mainRouter == null) {
            // scope.mainScope(view) -> access the mainScope from the parent RootScope
            // router() -> is called to create MainRouter
            mainRouter = scope.mainScope(view).router().also { attachChild(it) }
        }
    }

    private fun detachMain() {
        mainRouter?.let { detachChild(it) }
    }

}