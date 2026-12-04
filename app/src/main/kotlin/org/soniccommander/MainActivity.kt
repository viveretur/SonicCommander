package org.soniccommander

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.util.TypedValue

import org.soniccommander.settings.Settings
import org.soniccommander.settings.SettingsLoader
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme
import org.soniccommander.ui.theme.ThemeLoader

class MainActivity : Activity() {

    private lateinit var metrics: UiMetrics
    private lateinit var settings: Settings
    private lateinit var theme: Theme

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        settings = SettingsLoader.load(this)
        theme = ThemeLoader.load(this, "themes/${settings.theme}.json")
        metrics = UiMetrics(this, settings)

        val root = TextView(this)

        root.setBackgroundColor(theme.colours.background)
        root.setTextColor(theme.colours.textPrimary)

        root.typeface = metrics.typeface
        root.setTextSize(TypedValue.COMPLEX_UNIT_PX, metrics.fontSize)

        root.text = "SonicCommander — ${settings.fontSize}sp / ${metrics.fontSize}px"

        setContentView(root)
    }
}
