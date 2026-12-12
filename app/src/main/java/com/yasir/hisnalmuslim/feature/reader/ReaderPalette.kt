package com.yasir.hisnalmuslim.feature.reader

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import com.yasir.hisnalmuslim.core.designsystem.theme.LocalBlackTheme

/**
 * Colours for the manuscript-style reader, taken from the app theme so the reader follows the
 * user's theme, seed colour, dynamic colour, dark and pure-black modes like every other screen.
 */
@Immutable
data class ReaderPalette(
    val paper: Color,
    val ink: Color,
    val muted: Color,
    /** Accent for dividers, ornaments and progress (the theme's primary). */
    val gold: Color,
    val goldSoft: Color,
    val ornament: Color,
    val track: Color,
    val counterContainer: Color,
    val onCounter: Color,
    val counterDoneContainer: Color,
    val onCounterDone: Color,
)

@Composable
fun readerPalette(): ReaderPalette {
    val colors = MaterialTheme.colorScheme
    val paper = if (LocalBlackTheme.current) colors.surface else colors.surfaceContainerLow
    return ReaderPalette(
        paper = paper,
        ink = colors.onSurface,
        muted = colors.onSurfaceVariant,
        gold = colors.primary,
        goldSoft = colors.outlineVariant,
        // A whisper of the ink colour over the page, so the ornament stays in the background.
        ornament = lerp(paper, colors.onSurface, 0.06f),
        track = colors.secondaryContainer,
        counterContainer = colors.primaryContainer,
        onCounter = colors.onPrimaryContainer,
        counterDoneContainer = colors.tertiaryContainer,
        onCounterDone = colors.onTertiaryContainer,
    )
}
