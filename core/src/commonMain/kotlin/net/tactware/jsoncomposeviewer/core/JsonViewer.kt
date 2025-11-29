package net.tactware.jsoncomposeviewer.core

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * CompositionLocal that tracks the current indentation level for the JSON viewer.
 *
 * This is intentionally internal; consumers should not modify it directly and should instead
 * start rendering via [JsonComposeViewer], which provides the root value.
 */
internal val LocalJsonIndentLevel = compositionLocalOf { 0 }

/**
 * A composable that displays a JSON structure in a hierarchical, collapsible format.
 *
 * This component uses Kotlin serialization's JsonElement to render JSON data with:
 * - Collapsible sections for nested objects and arrays
 * - Type-based color coding for different value types
 * - Clear visual hierarchy through indentation driven by a CompositionLocal
 * - Smooth expand/collapse animations
 *
 * Example usage:
 * ```kotlin
 * val json = Json.parseToJsonElement("""
 *     {
 *         "name": "John Doe",
 *         "age": 30,
 *         "address": {
 *             "street": "123 Main St",
 *             "city": "Springfield"
 *         },
 *         "hobbies": ["reading", "gaming", "hiking"]
 *     }
 * """)
 *
 * JsonComposeViewer(
 *     jsonElement = json,
 *     initiallyExpanded = true
 * )
 * ```
 *
 * @param jsonElement The JSON element to display (can be object, array, or primitive)
 * @param modifier Modifier to be applied to the root container
 * @param style Styling configuration for colors, spacing, and appearance
 * @param initiallyExpanded Whether nested objects and arrays should be expanded by default
 */
@Composable
fun JsonComposeViewer(
    jsonElement: JsonElement,
    modifier: Modifier = Modifier,
    style: JsonViewerStyle = JsonViewerStyle(),
    initiallyExpanded: Boolean = false
) {
    CompositionLocalProvider(LocalJsonIndentLevel provides 0) {
        Box(modifier = modifier) {
            JsonViewer(
                jsonElement = jsonElement,
                style = style,
                initiallyExpanded = initiallyExpanded
            )
        }
    }
}

/**
 * Internal recursive entry-point that dispatches to the appropriate JSON view based on type.
 *
 * Indentation is derived from [LocalJsonIndentLevel] rather than an explicit parameter.
 */
@Composable
internal fun JsonViewer(
    jsonElement: JsonElement,
    style: JsonViewerStyle,
    initiallyExpanded: Boolean,
    key: String? = null
) {
    when (jsonElement) {
        is JsonObject -> {
            JsonObjectView(
                key = key,
                jsonObject = jsonElement,
                style = style,
                initiallyExpanded = initiallyExpanded
            )
        }

        is JsonArray -> {
            JsonArrayView(
                key = key,
                jsonArray = jsonElement,
                style = style,
                initiallyExpanded = initiallyExpanded
            )
        }

        is JsonPrimitive -> {
            JsonPrimitiveView(
                key = key,
                jsonPrimitive = jsonElement,
                style = style
            )
        }
    }
}