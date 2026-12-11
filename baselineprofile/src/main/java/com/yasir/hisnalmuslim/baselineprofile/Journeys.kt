package com.yasir.hisnalmuslim.baselineprofile

import androidx.benchmark.macro.MacrobenchmarkScope
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Direction
import androidx.test.uiautomator.Until

internal const val TARGET_PACKAGE = "com.yasir.hisnalmuslim"
private const val TIMEOUT_MILLIS = 5_000L

/** Startup, browsing the home list, reading a collection and searching: the app's hot paths. */
internal fun MacrobenchmarkScope.coreJourney() {
    pressHome()
    startActivityAndWait()
    dismissNotificationPrompt()

    device.wait(Until.hasObject(By.text("Words of remembrance for morning")), TIMEOUT_MILLIS)
    device.findObject(By.scrollable(true))?.let { list ->
        list.setGestureMargin(device.displayWidth / 5)
        list.fling(Direction.DOWN)
        device.waitForIdle()
        list.fling(Direction.UP)
        device.waitForIdle()
    }

    device.findObject(By.text("Words of remembrance for morning"))?.click()
    device.wait(Until.hasObject(By.textContains(" of ")), TIMEOUT_MILLIS)
    repeat(3) {
        device.swipe(
            device.displayWidth * 4 / 5,
            device.displayHeight / 2,
            device.displayWidth / 5,
            device.displayHeight / 2,
            20,
        )
        device.waitForIdle()
    }
    device.pressBack()
    device.waitForIdle()

    device.findObject(By.desc("Search"))?.click()
    device.waitForIdle()
    device.findObject(By.clazz("android.widget.EditText"))?.text = "allah"
    device.waitForIdle()
    device.pressBack()
    device.pressBack()
    device.waitForIdle()
}

private fun MacrobenchmarkScope.dismissNotificationPrompt() {
    val dontAllow = device.wait(Until.findObject(By.textStartsWith("Don")), 1_500L)
    dontAllow?.click()
}
