package net.tactware.jsoncomposeviewer.core

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.serialization.json.JsonPrimitive

/**
 * Displays a JSON primitive value (string, number, boolean, or null).
 *
 * @param key The key associated with this value, or null if it's an array element
 * @param jsonPrimitive The JSON primitive to display
 * @param style Styling configuration
 */
@Composable
internal fun JsonPrimitiveView(
    key: String?,
    jsonPrimitive: JsonPrimitive,
    style: JsonViewerStyle,
    keyContent: @Composable (key: String, style: JsonViewerStyle) -> Unit,
    valueContent: @Composable (value: JsonPrimitive, style: JsonViewerStyle) -> Unit
) {
    val level = LocalJsonIndentLevel.current

    val baseModifier = Modifier
        .padding(start = (style.indentation * level))
        .padding(vertical = style.spacing)

    when (style.labelPlacement) {
        JsonFieldLabelPlacement.START -> {
            Row(modifier = baseModifier) {
                if (key != null) {
                    keyContent(key, style)
                }
                valueContent(jsonPrimitive, style)
            }
        }

        JsonFieldLabelPlacement.ABOVE -> {
            Column(modifier = baseModifier) {
                if (key != null) {
                    keyContent(key, style)
                }
                valueContent(jsonPrimitive, style)
            }
        }

        JsonFieldLabelPlacement.BELOW -> {
            Column(modifier = baseModifier) {
                valueContent(jsonPrimitive, style)

                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 2.dp, bottom = 2.dp),
                    color = style.borderColor.copy(alpha = 0.5f),
                    thickness = 1.dp
                )

                if (key != null) {
                    keyContent(key, style)
                }
            }
        }
    }
}