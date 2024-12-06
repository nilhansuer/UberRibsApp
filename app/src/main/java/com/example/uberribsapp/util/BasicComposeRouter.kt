package com.example.uberribsapp.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import com.uber.rib.core.BasicInteractor
import com.uber.rib.core.BasicRouter

open class BasicComposeRouter<I : BasicInteractor<*, *>>(
    val presenter: ComposePresenter,
    interactor: I,
    val slot: MutableState<(@Composable () -> Unit)>,
) : BasicRouter<I>(interactor) {
    override fun willAttach() {
        slot.value = presenter.composable
        super.willAttach()
    }

    override fun willDetach() {
        slot.value = {}
        super.willDetach()
    }

}