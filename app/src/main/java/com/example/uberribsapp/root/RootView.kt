package com.example.uberribsapp.root

import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.widget.FrameLayout
import android.widget.TextView

class RootView
@JvmOverloads
constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0,
) : FrameLayout(context, attrs, defStyle) {

    init {
        setBackgroundColor(Color.BLUE)
        addView(
            TextView(context).apply {
                text = "Root View"
                setTextColor(Color.WHITE)
            },
        )
    }
}