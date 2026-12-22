package com.yasir.hisnalmuslim.feature.reader

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asSkiaBitmap
import androidx.compose.ui.platform.ClipEntry
import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.useContents
import kotlinx.cinterop.usePinned
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import org.jetbrains.skia.EncodedImageFormat
import org.jetbrains.skia.Image
import platform.CoreGraphics.CGRectMake
import platform.Foundation.NSData
import platform.Foundation.NSFileManager
import platform.Foundation.NSTemporaryDirectory
import platform.Foundation.NSURL
import platform.Foundation.create
import platform.Foundation.writeToURL
import platform.UIKit.UIActivityViewController
import platform.UIKit.UIAlertAction
import platform.UIKit.UIAlertActionStyleDefault
import platform.UIKit.UIAlertController
import platform.UIKit.UIAlertControllerStyleAlert
import platform.UIKit.UIApplication
import platform.UIKit.UIViewController
import platform.UIKit.UIWindow
import platform.UIKit.UIWindowScene
import platform.UIKit.popoverPresentationController
import kotlin.coroutines.resume

@Composable
internal actual fun rememberReaderPlatform(): ReaderPlatform = remember { IosReaderPlatform }

private object IosReaderPlatform : ReaderPlatform {
    // iOS keeps the same view controller through rotation and appearance changes.
    override fun isChangingConfigurations(): Boolean = false

    @OptIn(ExperimentalComposeUiApi::class)
    override fun plainTextClip(label: String, text: String): ClipEntry = ClipEntry.withPlainText(text)

    override fun shareText(text: String, chooserTitle: String) {
        presentShareSheet(listOf(text))
    }

    override suspend fun shareImage(image: ImageBitmap, dhikrId: Long, caption: String, chooserTitle: String) {
        val png = Image.makeFromBitmap(image.asSkiaBitmap()).encodeToData(EncodedImageFormat.PNG)
            ?: error("Could not encode the share image")
        // The image goes alone: with the caption as a second item, "Save to Files" also writes a
        // text file. A file rather than a UIImage gives the sheet a thumbnail and a file name.
        val file = withContext(Dispatchers.IO) { writeShareImage(png.bytes, dhikrId) }
        presentShareSheet(listOf(file))
    }

    override suspend fun showNotice(message: String) = suspendCancellableCoroutine { continuation ->
        val presenter = topViewController()
        if (presenter == null) {
            continuation.resume(Unit)
            return@suspendCancellableCoroutine
        }
        val alert = UIAlertController.alertControllerWithTitle(
            title = null,
            message = message,
            preferredStyle = UIAlertControllerStyleAlert,
        )
        alert.addAction(
            UIAlertAction.actionWithTitle("OK", UIAlertActionStyleDefault) { continuation.resume(Unit) },
        )
        presenter.presentViewController(alert, animated = true, completion = null)
    }
}

/** Writes the image to the temporary folder and returns its file URL. */
@OptIn(ExperimentalForeignApi::class)
private fun writeShareImage(png: ByteArray, dhikrId: Long): NSURL {
    val files = NSFileManager.defaultManager
    val directory = NSURL.fileURLWithPath(NSTemporaryDirectory()).URLByAppendingPathComponent("shared")!!
    // One file at a time is enough; clear out older cards.
    files.removeItemAtURL(directory, error = null)
    files.createDirectoryAtURL(directory, withIntermediateDirectories = true, attributes = null, error = null)
    val file = directory.URLByAppendingPathComponent("dhikr-$dhikrId.png")!!
    check(png.toNSData().writeToURL(file, atomically = true)) { "Could not write the share image" }
    return file
}

@OptIn(ExperimentalForeignApi::class)
private fun presentShareSheet(items: List<Any>) {
    val presenter = topViewController() ?: return
    val sheet = UIActivityViewController(activityItems = items, applicationActivities = null)
    // iPad shows the sheet as a popover, which needs an anchor or it crashes.
    sheet.popoverPresentationController?.apply {
        sourceView = presenter.view
        presenter.view.bounds.useContents {
            sourceRect = CGRectMake(size.width / 2, size.height / 2, 0.0, 0.0)
        }
    }
    presenter.presentViewController(sheet, animated = true, completion = null)
}

private fun topViewController(): UIViewController? {
    val window = UIApplication.sharedApplication.connectedScenes
        .filterIsInstance<UIWindowScene>()
        .flatMap { scene -> scene.windows.filterIsInstance<UIWindow>() }
        .firstOrNull { it.isKeyWindow() }
    var top = window?.rootViewController
    while (top?.presentedViewController != null) top = top.presentedViewController
    return top
}

@OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
private fun ByteArray.toNSData(): NSData = usePinned { pinned ->
    NSData.create(bytes = pinned.addressOf(0), length = size.toULong())
}
