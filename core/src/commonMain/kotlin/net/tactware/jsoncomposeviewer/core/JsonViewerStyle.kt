package net.tactware.jsoncomposeviewer.core

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Configuration for styling the JSON Viewer component.
 *
 * @property keyColor Color for JSON object keys
 * @property stringColor Color for string values
 * @property numberColor Color for number values
 * @property booleanColor Color for boolean values
 * @property nullColor Color for null values
 * @property backgroundColor Background color for collapsible sections
 * @property indentation Horizontal indentation for nested levels
 * @property spacing Vertical spacing between elements
 * @property borderColor Color of borders around collapsible sections
 * @property borderWidth Width of borders
 * @property cornerRadius Corner radius for collapsible sections
 * @property fontSize Font size for text
 * @property expandIconColor Color for expand/collapse icons
 * @property showElementCount Whether to show the element/field count in object/array headers
 */
data class JsonViewerStyle(
    val keyColor: Color = Color(0xFF0066CC),
    val stringColor: Color = Color(0xFF22863A),
    val numberColor: Color = Color(0xFF6F42C1),
    val booleanColor: Color = Color(0xFFD73A49),
    val nullColor: Color = Color(0xFF6A737D),
    val backgroundColor: Color = Color(0xFFF6F8FA),
    val indentation: Dp = 16.dp,
    val spacing: Dp = 4.dp,
    val borderColor: Color = Color(0xFFE1E4E8),
    val borderWidth: Dp = 1.dp,
    val cornerRadius: Dp = 4.dp,
    val fontSize: TextUnit = 14.sp,
    val expandIconColor: Color = Color(0xFF586069),
    val showElementCount: Boolean = false
)
