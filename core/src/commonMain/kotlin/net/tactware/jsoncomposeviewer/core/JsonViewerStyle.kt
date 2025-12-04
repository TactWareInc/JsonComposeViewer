package net.tactware.jsoncomposeviewer.core

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


/**
 * Configuration for styling the JSON Viewer component.
 *
 * @property indentation Horizontal indentation for nested levels
 * @property spacing Vertical spacing between elements
 * @property borderColor Color of borders around collapsible sections
 * @property borderWidth Width of borders
 * @property cornerRadius Corner radius for collapsible sections
 * @property expandIconColor Color for expand/collapse icons
 * @property showElementCount Whether to show the element/field count in object/array headers
 * @property labelPlacement Controls how the field label (key) is positioned relative to its value
 */
data class JsonViewerStyle(
    val indentation: Dp = 16.dp,
    val spacing: Dp = 4.dp,
    val borderColor: Color = Color(0xFFE1E4E8),
    val borderWidth: Dp = 1.dp,
    val cornerRadius: Dp = 4.dp,
    val showElementCount: Boolean = false,
    val labelPlacement: JsonFieldLabelPlacement = JsonFieldLabelPlacement.START
)
