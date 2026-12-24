package com.yasir.hisnalmuslim.baselineprofile

import androidx.benchmark.macro.MacrobenchmarkScope
import androidx.test.uiautomator.By
import androidx.test.uiautomator.BySelector
import androidx.test.uiautomator.Direction
import androidx.test.uiautomator.UiObject2
import androidx.test.uiautomator.Until

internal const val TARGET_PACKAGE = "com.yasir.hisnalmuslim"
private const val MORNING_COLLECTION = "Remembrance said in the morning"
private const val TIMEOUT_MILLIS = 5_000L

/** Startup, browsing the home list, reading a collection and searching: the app's hot paths. */
internal fun MacrobenchmarkScope.coreJourney() {
    pressHome()
    startActivityAndWait()
    dismissNotificationPrompt()

    find(By.text(MORNING_COLLECTION))
    val list = find(By.scrollable(true))
    list.setGestureMargin(device.displayWidth / 5)
    list.fling(Direction.DOWN)
    device.waitForIdle()
    list.fling(Direction.UP)
    device.waitForIdle()

    find(By.text(MORNING_COLLECTION)).click()
    find(By.textStartsWith("1 of "))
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

    find(By.desc("Open search")).click()
    find(By.clazz("android.widget.EditText")).text = "allah"
    find(By.text("Adhkar"))
    device.waitForIdle()
    device.pressBack()
    device.pressBack()
    device.waitForIdle()
}

/** Fails when a step is missing, so a renamed label can't quietly leave a screen out of the profile. */
private fun MacrobenchmarkScope.find(selector: BySelector): UiObject2 =
    checkNotNull(device.wait(Until.findObject(selector), TIMEOUT_MILLIS)) { "Not on screen: $selector" }

private fun MacrobenchmarkScope.dismissNotificationPrompt() {
    val dontAllow = device.wait(Until.findObject(By.textStartsWith("Don")), 1_500L)
    dontAllow?.click()
}
