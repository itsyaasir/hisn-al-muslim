package com.yasir.hisnalmuslim.feature.reader

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.ClipEntry

/** What the reader needs from the platform to copy, share and report back. */
internal interface ReaderPlatform {
    /** True while the screen is being recreated (rotation, theme change), not left for good. */
    fun isChangingConfigurations(): Boolean

    fun plainTextClip(label: String, text: String): ClipEntry

    fun shareText(text: String, chooserTitle: String)

    /** Saves [image] somewhere shareable and opens the share sheet with it and [caption]. */
    suspend fun shareImage(image: ImageBitmap, dhikrId: Long, caption: String, chooserTitle: String)

    /** A short notice that needs no action, e.g. why an image fell back to text. */
    fun showNotice(message: String)
}

@Composable
internal expect fun rememberReaderPlatform(): ReaderPlatform
