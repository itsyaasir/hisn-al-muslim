package com.yasir.hisnalmuslim.core.util

import kotlinx.coroutines.CoroutineDispatcher

/** `Dispatchers.IO` exists on both of our targets but isn't declared in common code. */
internal expect val IoDispatcher: CoroutineDispatcher
