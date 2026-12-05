package org.soniccommander

import android.app.Activity
import android.os.Bundle

import org.soniccommander.settings.Settings
import org.soniccommander.settings.SettingsLoader
import org.soniccommander.ui.layout.Layout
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

        val root = Layout(this, theme, metrics)

        setContentView(root)
    }
}
