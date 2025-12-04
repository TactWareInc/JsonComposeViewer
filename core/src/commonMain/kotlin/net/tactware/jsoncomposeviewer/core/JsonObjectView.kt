package net.tactware.jsoncomposeviewer.core

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.composeunstyled.Disclosure
import com.composeunstyled.DisclosureHeading
import com.composeunstyled.DisclosurePanel
import com.composeunstyled.rememberDisclosureState
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * Displays a JSON object with collapsible sections for nested content.
 *
 * @param key The key associated with this object, or null if it's the root
 * @param jsonObject The JSON object to display
 * @param style Styling configuration
 * @param initiallyExpanded Whether the object should be expanded initially
 */
@Composable
internal fun JsonObjectView(
    key: String?,
    jsonObject: JsonObject,
    style: JsonViewerStyle,
    initiallyExpanded: Boolean,
    arrayTitleContent : @Composable (key : String, isExpanded: Boolean) -> Unit,
    objectTitleContent : @Composable (key : String, isExpanded: Boolean) -> Unit,
    keyContent: @Composable (key: String, style: JsonViewerStyle) -> Unit,
    valueContent: @Composable (value: JsonPrimitive, style: JsonViewerStyle) -> Unit
) {
    val state = rememberDisclosureState(initiallyExpanded = initiallyExpanded)
    val level = LocalJsonIndentLevel.current

    Column(
        modifier = Modifier
            .padding(start = (style.indentation * level))
            .padding(vertical = style.spacing)
            .fillMaxWidth()
    ) {
        Disclosure(state = state) {
            DisclosureHeading(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(style.cornerRadius))
                    .border(
                        width = style.borderWidth,
                        color = style.borderColor,
                        shape = RoundedCornerShape(style.cornerRadius)
                    )
                    .padding(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    objectTitleContent(key ?: "Object", state.expanded)
                }
            }

            DisclosurePanel(
                enter = expandVertically(
                    spring(
                        stiffness = Spring.StiffnessMediumLow,
                        visibilityThreshold = IntSize.VisibilityThreshold
                    )
                ),
                exit = shrinkVertically()
            ) {
                CompositionLocalProvider(LocalJsonIndentLevel provides level + 1) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = style.spacing)
                    ) {
                        jsonObject.entries.forEach { (entryKey, entryValue) ->
                            JsonViewer(
                                key = entryKey,
                                jsonElement = entryValue,
                                style = style,
                                initiallyExpanded = initiallyExpanded,
                                arrayTitleContent = arrayTitleContent,
                                objectTitleContent = objectTitleContent,
                                keyContent = keyContent,
                                valueContent = valueContent
                            )
                        }
                    }
                }
            }
        }
    }
}