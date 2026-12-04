package org.soniccommander

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.widget.TextView
import android.util.TypedValue

import org.soniccommander.settings.Settings
import org.soniccommander.settings.SettingsLoader
import org.soniccommander.ui.theme.Theme
import org.soniccommander.ui.theme.ThemeLoader

class MainActivity : Activity() {

    private lateinit var settings: Settings
    private lateinit var theme: Theme

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        settings = SettingsLoader.load(this)
        theme = ThemeLoader.load(this, "themes/${settings.theme}.json")

        val root = TextView(this)

        root.setBackgroundColor(theme.colours.background)
        root.setTextColor(theme.colours.textPrimary)

        root.typeface = Typeface.create(settings.font, Typeface.NORMAL)
        root.setTextSize(TypedValue.COMPLEX_UNIT_SP, settings.fontSize.toFloat())

        root.text = "SonicCommander"

        setContentView(root)
    }
}
