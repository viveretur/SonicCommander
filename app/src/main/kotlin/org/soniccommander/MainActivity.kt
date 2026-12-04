package org.soniccommander

import android.app.Activity
import android.os.Bundle
import android.view.View

import org.soniccommander.ui.theme.Theme
import org.soniccommander.ui.theme.ThemeLoader

class MainActivity : Activity() {

    private lateinit var theme: Theme

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        theme = ThemeLoader.load(this)

        val root = View(this)
        root.setBackgroundColor(theme.colours.background)

        setContentView(root)
    }
}
