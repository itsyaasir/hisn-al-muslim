package com.yasir.hisnalmuslim.feature.reader

import android.app.Activity
import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.FileProvider
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
internal actual fun rememberReaderPlatform(): ReaderPlatform {
    val context = LocalContext.current
    val activity = LocalActivity.current
    return remember(context, activity) { AndroidReaderPlatform(context, activity) }
}

private class AndroidReaderPlatform(
    private val context: Context,
    private val activity: Activity?,
) : ReaderPlatform {
    override fun isChangingConfigurations(): Boolean = activity?.isChangingConfigurations == true

    override fun plainTextClip(label: String, text: String): ClipEntry =
        ClipEntry(ClipData.newPlainText(label, text))

    override fun shareText(text: String, chooserTitle: String) {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(shareIntent, chooserTitle))
    }

    override suspend fun shareImage(image: ImageBitmap, dhikrId: Long, caption: String, chooserTitle: String) {
        val uri = withContext(Dispatchers.IO) { writeShareImage(image, dhikrId) }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_TEXT, caption)
            clipData = ClipData.newRawUri(null, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, chooserTitle))
    }

    override suspend fun showNotice(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }

    /** Writes [image] to the app cache and returns a shareable content URI. */
    private fun writeShareImage(image: ImageBitmap, dhikrId: Long): Uri {
        val directory = File(context.cacheDir, "shared").apply { mkdirs() }
        // One file at a time is enough; clear out older cards.
        directory.listFiles()?.forEach { it.delete() }
        val file = File(directory, "dhikr-$dhikrId.png")
        val androidBitmap = image.asAndroidBitmap()
        try {
            file.outputStream().use { androidBitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        } finally {
            androidBitmap.recycle()
        }
        return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    }
}
