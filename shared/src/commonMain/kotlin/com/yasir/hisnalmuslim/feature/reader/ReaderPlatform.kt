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

    /** Opens the share sheet with [image], and with [caption] where the platform pairs the two well. */
    suspend fun shareImage(image: ImageBitmap, dhikrId: Long, caption: String, chooserTitle: String)

    /**
     * A short notice, e.g. why an image fell back to text. Where it has to be dismissed, this
     * returns once it is, so whatever comes next does not cover it.
     */
    suspend fun showNotice(message: String)
}

@Composable
internal expect fun rememberReaderPlatform(): ReaderPlatform
