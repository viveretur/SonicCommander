package org.soniccommander.ui.theme

data class ThemeColours(
    val background: Int,

    val widgetBackground: Int,
    val widgetBorder: Int,
    val widgetFocusedBorder: Int,
    val widgetHeader: Int,
    val widgetFocusedHeader: Int,

    val itemBackground: Int,
    val itemFocused: Int,
    val itemSelected: Int,
    val itemActive: Int,

    val textPrimary: Int,
    val textSecondary: Int,
    val textDisabled: Int,

    val iconPrimary: Int,
    val iconDisabled: Int,
    val iconActive: Int,

    val progressBackground: Int,
    val progressForeground: Int,
    val progressFocused: Int,

    val connectionConnected: Int,
    val connectionConnecting: Int,
    val connectionDisconnected: Int,
    val connectionError: Int
)
