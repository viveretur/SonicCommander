package org.soniccommander

import android.app.Activity
import android.os.Bundle
import android.view.KeyEvent

import org.soniccommander.settings.Settings
import org.soniccommander.settings.SettingsLoader
import org.soniccommander.ui.input.InputAction
import org.soniccommander.ui.layout.Layout
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.theme.Theme
import org.soniccommander.ui.theme.ThemeLoader

class MainActivity : Activity() {

    private lateinit var metrics: UiMetrics
    private lateinit var settings: Settings
    private lateinit var theme: Theme
    private lateinit var layout: Layout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        settings = SettingsLoader.load(this)
        theme = ThemeLoader.load(this, "themes/${settings.theme}.json")
        metrics = UiMetrics(this, settings)

        val root = Layout(this, theme, metrics)

        layout = Layout(this, theme, metrics)
        setContentView(layout)
    }

    override fun onKeyDown(
        keyCode: Int,
        event: KeyEvent
    ): Boolean {
        val action = when (keyCode) {
            KeyEvent.KEYCODE_DPAD_UP     -> InputAction.UP
            KeyEvent.KEYCODE_DPAD_DOWN   -> InputAction.DOWN
            KeyEvent.KEYCODE_DPAD_LEFT   -> InputAction.LEFT
            KeyEvent.KEYCODE_DPAD_RIGHT  -> InputAction.RIGHT
            KeyEvent.KEYCODE_DPAD_CENTER,
            KeyEvent.KEYCODE_ENTER      -> InputAction.OK
            else -> null
        }

        if (action != null && layout.handleInput(action))
            return true

        return super.onKeyDown(keyCode, event)
    }

    @Suppress("DEPRECATION", "OVERRIDE_DEPRECATION")
    override fun onBackPressed() {
        if (!layout.handleInput(InputAction.BACK))
            finish()
    }
}
