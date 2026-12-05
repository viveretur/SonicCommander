package org.soniccommander.ui.theme

import android.content.Context
import android.graphics.Color
import org.json.JSONObject

object ThemeLoader {

    fun load(
        context: Context,
        path: String = "themes/default.json"
    ): Theme {
        val json = context.assets.open(path)
            .bufferedReader()
            .use { it.readText() }

        return parse(json)
    }

    fun parse(json: String): Theme {
        val root = JSONObject(json)
        val colours = root.getJSONObject("colours")
        val version = root.getInt("version")

        require(version == 1) {
            "Unsupported theme version: $version"
        }

        fun colour(name: String): Int =
            Color.parseColor(colours.getString(name))

        return Theme(
            name = root.getString("name"),
            version = version,
            colours = ThemeColours(
                background = colour("background"),

                widgetBackground = colour("widgetBackground"),
                widgetBorder = colour("widgetBorder"),
                widgetFocusedBorder = colour("widgetFocusedBorder"),
                widgetHeader = colour("widgetHeader"),
                widgetFocusedHeader = colour("widgetFocusedHeader"),

                itemBackground = colour("itemBackground"),
                itemFocused = colour("itemFocused"),
                itemSelected = colour("itemSelected"),
                itemActive = colour("itemActive"),

                textPrimary = colour("textPrimary"),
                textSecondary = colour("textSecondary"),
                textDisabled = colour("textDisabled"),

                iconPrimary = colour("iconPrimary"),
                iconDisabled = colour("iconDisabled"),
                iconActive = colour("iconActive"),

                progressBackground = colour("progressBackground"),
                progressForeground = colour("progressForeground"),
                progressFocused = colour("progressFocused"),

                connectionConnected = colour("connectionConnected"),
                connectionConnecting = colour("connectionConnecting"),
                connectionDisconnected = colour("connectionDisconnected"),
                connectionError = colour("connectionError")
            )
        )
    }
}
