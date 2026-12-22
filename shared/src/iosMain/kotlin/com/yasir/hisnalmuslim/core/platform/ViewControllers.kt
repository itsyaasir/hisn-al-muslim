package com.yasir.hisnalmuslim.core.platform

import platform.UIKit.UIApplication
import platform.UIKit.UIViewController
import platform.UIKit.UIWindow
import platform.UIKit.UIWindowScene

internal fun appWindows(): List<UIWindow> = UIApplication.sharedApplication.connectedScenes
    .filterIsInstance<UIWindowScene>()
    .flatMap { scene -> scene.windows.filterIsInstance<UIWindow>() }

/** The view controller on top right now, which is the one that can present another. */
internal fun topViewController(): UIViewController? {
    var top = appWindows().firstOrNull { it.isKeyWindow() }?.rootViewController
    while (top?.presentedViewController != null) top = top.presentedViewController
    return top
}
