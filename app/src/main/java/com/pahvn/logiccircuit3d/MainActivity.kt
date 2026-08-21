package com.pahvn.logiccircuit3d

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.FrameLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var root: FrameLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        showMainScreen()
    }

    private fun showMainScreen() {
        root = FrameLayout(this)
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

        testButton.setOnClickListener {
            showTestMode()
        }

        setContentView(root)
    }

    private fun showTestMode() {
        root.removeAllViews()

        val title = TextView(this)

        title.text = "TEST MODE"
        title.setTextColor(Color.WHITE)
        title.textSize = 28f
        title.gravity = Gravity.CENTER

        val titleParams = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            150
        )

        titleParams.gravity = Gravity.CENTER

        root.addView(title, titleParams)

        val backButton = Button(this)

        backButton.text = "BACK"
        backButton.setTextColor(Color.BLACK)
        backButton.setBackgroundColor(Color.WHITE)
        backButton.textSize = 18f

        val backParams = FrameLayout.LayoutParams(
            300,
            130
        )

        backParams.gravity = Gravity.CENTER
        backParams.topMargin = 220

        root.addView(backButton, backParams)

        backButton.setOnClickListener {
            showMainScreen()
        }
    }
}
