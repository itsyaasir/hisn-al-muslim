package com.yasir.hisnalmuslim.core.designsystem.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

/**
 * Lays out content text (translation, transliteration, references, English titles) left-to-right
 * when [text] is left-to-right script, independent of the UI locale. In an RTL (Arabic) UI this
 * keeps English content reading and aligned from the left, while the surrounding chrome mirrors.
 *
 * Left-to-right text is placed in a full-width box anchored to the left edge, so even a short,
 * wrap-content line sits on the left. Right-to-left text (e.g. an Arabic fallback) is emitted
 * as-is with the ambient direction. In an LTR UI both paths render exactly as a bare Text would.
 */
@Composable
fun ContentDirection(
    text: String?,
    content: @Composable () -> Unit,
) {
    if (text != null && text.isRightToLeftText()) {
        content()
    } else {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopStart,
            ) {
                content()
            }
        }
    }
}

/** True when the first strong directional character of the string is right-to-left. */
internal fun String.isRightToLeftText(): Boolean {
    for (char in this) {
        when (Character.getDirectionality(char)) {
            Character.DIRECTIONALITY_LEFT_TO_RIGHT -> return false
            Character.DIRECTIONALITY_RIGHT_TO_LEFT,
            Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC,
            -> return true
        }
    }
    return false
}
