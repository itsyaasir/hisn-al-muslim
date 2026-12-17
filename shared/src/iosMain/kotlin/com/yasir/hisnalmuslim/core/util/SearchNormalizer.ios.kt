package com.yasir.hisnalmuslim.core.util

import platform.Foundation.NSString
import platform.Foundation.decomposedStringWithCanonicalMapping

@Suppress("CAST_NEVER_SUCCEEDS")
internal actual fun decomposeCanonical(text: String): String =
    (text as NSString).decomposedStringWithCanonicalMapping
