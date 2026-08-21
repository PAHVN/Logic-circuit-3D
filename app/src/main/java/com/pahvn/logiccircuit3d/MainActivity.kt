package com.pahvn.logiccircuit3d

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.FrameLayout

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = FrameLayout(this)
        root.setBackgroundColor(Color.BLACK)

        val testButton = Button(this)

        testButton.text = "TEST"
        testButton.setTextColor(Color.BLACK)
        testButton.setBackgroundColor(Color.WHITE)

        testButton.textSize = 20f

        val params = FrameLayout.LayoutParams(
            300,
            150
        )

        params.gravity = Gravity.CENTER

        root.addView(testButton, params)

        setContentView(root)
    }
}
