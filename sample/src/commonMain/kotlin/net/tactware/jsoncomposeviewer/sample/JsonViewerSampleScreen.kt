package net.tactware.jsoncomposeviewer.sample

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import net.tactware.jsoncomposeviewer.core.JsonComposeViewer
import net.tactware.jsoncomposeviewer.core.JsonFieldLabelPlacement
import net.tactware.jsoncomposeviewer.core.JsonViewerStyle

@Composable
fun JsonViewerSampleScreen(
    modifier: Modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
) {
    val sampleJson: JsonElement = remember {
        Json.parseToJsonElement(
            """
           {"1.":0,"2.":{"2.1":"ZZ0001"},"3.":{"3.1":0,"3.3":{"3.3.1.1":[{"3.3.1.3":38.026733,"3.3.1.4":-107.67239,"3.3.1.6":{"3.3.1.6.1":2460.282},"3.3.1.8":{"3.3.1.8.1":0,"3.3.1.8.2":0,"3.3.1.8.4":{"3.3.1.8.4.1":1}},"3.3.1.9":{"3.3.1.9.1.1":[{"3.3.1.9.1.2":{"3.3.1.9.1.2.1":29},"3.3.1.9.1.3":{"3.3.1.9.1.3.1":20}}]}}]}},"5.":{"5.2":{"5.2.1":1},"5.3":{"5.3.1":2018376},"5.7":{"5.7.1":{"5.7.1.1":4,"5.7.1.2":0},"5.7.2":{"5.7.2.1":6},"5.7.8":{"5.7.8.1":2}}}}
            """.trimIndent()
        )
    }

    MaterialTheme {
        Surface(modifier = modifier) {
            Column(
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
            ) {
                JsonComposeViewer(
                    jsonElement = sampleJson,
                    style = JsonViewerStyle(labelPlacement = JsonFieldLabelPlacement.BELOW, indentation = 2.dp),
                    topLevelKey = "Example JSON",
                    initiallyExpanded = true,
                    arrayTitleContent = { key, isExpanded ->
                        Text(
                            text = key,
                            style = MaterialTheme.typography.titleMedium
                        )
                    },
                    objectTitleContent = { key, isExpanded ->
                        Text(
                            text = key,
                            style = MaterialTheme.typography.titleMedium
                        )
                    },
                    keyContent = { key, style ->
                        when (style.labelPlacement) {
                            JsonFieldLabelPlacement.START -> {
                                Text(
                                    text = key,
                                    style = MaterialTheme.typography.bodyMedium,
                                )
                            }
                            JsonFieldLabelPlacement.ABOVE -> {
                                Text(
                                    text = key,
                                    style = MaterialTheme.typography.labelSmall,
                                )
                            }
                            JsonFieldLabelPlacement.BELOW -> {
                                Text(
                                    text = key,
                                    style = MaterialTheme.typography.labelSmall,
                                )
                            }
                        }


                    },
                    valueContent = { value, style ->
                        Text(
                            text = value.content,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                )
            }
        }
    }
}


