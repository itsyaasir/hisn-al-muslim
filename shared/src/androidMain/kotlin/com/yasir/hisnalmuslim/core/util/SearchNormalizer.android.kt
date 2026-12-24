package com.yasir.hisnalmuslim.core.util

import java.text.Normalizer

internal actual fun decomposeCanonical(text: String): String =
    Normalizer.normalize(text, Normalizer.Form.NFD)
