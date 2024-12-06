package com.example.uberribsapp.root

import android.view.ViewGroup
import com.example.uberribsapp.root.main.MainScope
import com.uber.rib.core.EmptyPresenter

// Instantiates RIB classes
// I used "Scope" ,which is more compatible with JetPack Compose, instead of "Builder".
@motif.Scope
interface RootScope {
    fun router(): RootRouter

    fun mainScope(parentViewGroup: ViewGroup): MainScope

    @motif.Objects
    abstract class Objects {
        abstract fun router(): RootRouter

        abstract fun interactor(): RootInteractor

        abstract fun presenter(): EmptyPresenter

        fun view(parentViewGroup: ViewGroup): RootView {
            return RootView(parentViewGroup.context)
        }
    }

}