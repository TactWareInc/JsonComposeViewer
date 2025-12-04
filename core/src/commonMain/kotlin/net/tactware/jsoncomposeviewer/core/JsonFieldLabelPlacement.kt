package net.tactware.jsoncomposeviewer.core

/**
 * Controls where the label (JSON key) is rendered relative to its value.
 */
enum class JsonFieldLabelPlacement {
    /** Label is rendered before the value on the same line. */
    START,

    /** Label is rendered on the line above the value. */
    ABOVE,

    /** Label is rendered on the line below the value. */
    BELOW
}
