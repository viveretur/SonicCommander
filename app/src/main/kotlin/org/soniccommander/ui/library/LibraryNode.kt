package org.soniccommander.ui.library

class LibraryNode(
    val title: String,
    val isBranch: Boolean = false
) {
    var expanded: Boolean = false

    val children = mutableListOf<LibraryNode>()
}
