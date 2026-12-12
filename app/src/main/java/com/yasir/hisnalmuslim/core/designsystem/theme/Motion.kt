package com.yasir.hisnalmuslim.core.designsystem.theme

import android.animation.ValueAnimator
import android.os.Build
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf

@Immutable
data class MotionPreferences(
    val animationsEnabled: Boolean = true,
) {
    fun <T> expressiveSpatial(): FiniteAnimationSpec<T> {
        return if (animationsEnabled) {
            spring(
                dampingRatio = 0.82f,
                stiffness = 380f,
            )
        } else {
            snap()
        }
    }

    /**
     * Sliding between tabs. Measured from Claude Duet: a critically damped spring that covers
     * about 40% of the way in the first 80ms and settles in about a third of a second, with no
     * overshoot (which would show the next page's edge at the first and last tab).
     */
    fun <T> tabSlide(): FiniteAnimationSpec<T> {
        return if (animationsEnabled) {
            spring(
                dampingRatio = 1f,
                stiffness = 300f,
            )
        } else {
            snap()
        }
    }

    /**
     * The header turning into a search field. Measured from Claude Duet: done in about 0.17s,
     * no overshoot.
     */
    fun <T> searchMorph(): FiniteAnimationSpec<T> {
        return if (animationsEnabled) {
            spring(
                dampingRatio = 1f,
                stiffness = 800f,
            )
        } else {
            snap()
        }
    }

    fun <T> expressiveFastEffect(): FiniteAnimationSpec<T> {
        return if (animationsEnabled) {
            spring(
                dampingRatio = 1f,
                stiffness = 700f,
            )
        } else {
            snap()
        }
    }
}

val LocalMotionPreferences = staticCompositionLocalOf { MotionPreferences() }

@Composable
fun rememberMotionPreferences(): MotionPreferences {
    val enabled = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        ValueAnimator.areAnimatorsEnabled()
    } else {
        true
    }
    return remember(enabled) { MotionPreferences(animationsEnabled = enabled) }
}
