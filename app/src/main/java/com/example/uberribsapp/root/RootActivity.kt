package com.example.uberribsapp.root

import android.view.ViewGroup
import com.uber.rib.core.RibActivity
import com.uber.rib.core.ViewRouter
import motif.Creatable
import motif.Expose
import motif.NoDependencies
import motif.ScopeFactory

class RootActivity : RibActivity() {

    // RootScope is created to make other RIBs build.
    override fun createRouter(parentViewGroup: ViewGroup): ViewRouter<*, *> {
        return ScopeFactory.create(Parent::class.java)
            .rootScope(this, findViewById(android.R.id.content))
            .router()
    }

    @motif.Scope
    interface Parent : Creatable<NoDependencies> {
        fun rootScope(@Expose activity: RibActivity, parentViewGroup: ViewGroup): RootScope
    }

}