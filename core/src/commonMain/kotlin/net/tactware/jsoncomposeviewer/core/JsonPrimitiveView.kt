package net.tactware.jsoncomposeviewer.core

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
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
    style: JsonViewerStyle
) {
    val level = LocalJsonIndentLevel.current
    Row(
        modifier = Modifier
            .padding(start = (style.indentation * level))
            .padding(vertical = style.spacing)
    ) {
        Text(
            text = buildAnnotatedString {
                // Display key if present
                if (key != null) {
                    withStyle(SpanStyle(color = style.keyColor)) {
                        append(key)
                    }
                    append(": ")
                }

                // Display value with appropriate color
                val valueColor = when {
                    jsonPrimitive.isString -> style.stringColor
                    jsonPrimitive.content == "null" -> style.nullColor
                    jsonPrimitive.content == "true" || jsonPrimitive.content == "false" -> style.booleanColor
                    else -> style.numberColor
                }

                withStyle(SpanStyle(color = valueColor)) {
                    if (jsonPrimitive.isString) {
                        append("\"${jsonPrimitive.content}\"")
                    } else {
                        append(jsonPrimitive.content)
                    }
                }
            },
            fontSize = style.fontSize
        )
    }
}