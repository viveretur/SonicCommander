package org.soniccommander.ui.widget

import android.content.Context

import org.soniccommander.ui.item.LibraryItem
import org.soniccommander.ui.item.ScrollableLineItem
import org.soniccommander.ui.layout.UiMetrics
import org.soniccommander.ui.library.LibraryNode
import org.soniccommander.ui.theme.Theme

class LibraryWidget(
    context: Context,
    theme: Theme,
    metrics: UiMetrics
) : ScrollableWidget(context, theme, metrics) {

    override val itemCount: Int
        get() = visibleNodes.size
    
    private data class VisibleNode(
        val node: LibraryNode,
        val depth: Int
    )

    private val roots = createTestTree()

    private val visibleNodes = mutableListOf<VisibleNode>()

    init {
        rebuildVisibleNodes()
    }

    private fun rebuildVisibleNodes() {
        visibleNodes.clear()
        flatten(roots, 0)
    }

    private fun flatten(
        nodes: List<LibraryNode>,
        depth: Int
    ) {
        for (node in nodes) {
            visibleNodes.add(VisibleNode(node, depth))

            if (node.isBranch && node.expanded)
                flatten(node.children, depth + 1)
        }
    }

    override fun createRow(): ScrollableLineItem =
        LibraryItem(context, theme, metrics)

    override fun onMeasure(
        widthMeasureSpec: Int,
        heightMeasureSpec: Int
    ) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec)

        refreshRows()
    }

    override fun refreshRows() {
        rows.forEachIndexed { index, row ->
            val item = row as LibraryItem
            val entry = visibleNodes.getOrNull(firstVisibleIndex + index)

            if (entry != null)
                item.bind(entry.node, entry.depth)
            else
                item.bind(null)
        }
        updateItemFocus()
    }

    // Temporary data for UI testing.
    private fun createTestTree(): List<LibraryNode> {

        val album = LibraryNode(
            "To Hell with the Devil", true
        ).apply {
            expanded = true

            children.addAll(
                listOf(
                    LibraryNode("Abyss"),
                    LibraryNode("To Hell with the Devil"),
                    LibraryNode("Calling on You"),
                    LibraryNode("Free"),
                    LibraryNode("Honestly")
                )
            )
        }

        val stryper = LibraryNode("Stryper", true).apply {
            expanded = true

            children.addAll(
                listOf(
                    LibraryNode("Against the Law", true),
                    LibraryNode("In God We Trust", true),
                    album
                )
            )
        }

        val artists = LibraryNode("Artists", true).apply {
            expanded = true

            children.addAll(
                listOf(
                    stryper,
                    LibraryNode("The Prodigy", true),
                    LibraryNode("White Heart", true)
                )
            )
        }

        return listOf(
            LibraryNode("Random Play"),
            artists,
            LibraryNode("Albums", true),
            LibraryNode("Genres", true),
            LibraryNode("Playlists", true)
        )
    }
}
