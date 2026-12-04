package org.soniccommander.settings

import android.content.Context
import org.json.JSONObject

object SettingsLoader {

    fun load(
        context: Context,
        path: String = "settings.json"
    ): Settings {
        val json = context.assets.open(path)
            .bufferedReader()
            .use { it.readText() }

        return parse(json)
    }

    fun parse(json: String): Settings {
        val root = JSONObject(json)

        val settings = Settings(
            theme = root.getString("theme"),
            font = root.getString("font"),
            fontSize = root.getInt("fontSize")
        )

        require(settings.fontSize > 0) {
            "Font size must be positive"
        }

        return settings
    }
}
