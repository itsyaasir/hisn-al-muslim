package com.yasir.hisnalmuslim.widget

import com.yasir.hisnalmuslim.notifications.PendingOpenTarget
import org.koin.mp.KoinPlatform

internal data class WidgetLink(val collectionId: Long, val dhikrId: Long?)

private val widgetLinkPattern = Regex("""hisnulmuslim://collection/(\d+)(?:/dhikr/(\d+))?""")

/** Reads the links that iosApp/Widgets/WidgetLink.swift builds. */
internal fun parseWidgetLink(url: String): WidgetLink? {
    val (collectionId, dhikrId) = widgetLinkPattern.matchEntire(url)?.destructured ?: return null
    return WidgetLink(collectionId.toLongOrNull() ?: return null, dhikrId.toLongOrNull())
}

/** Called from Swift when a tapped widget opens the app. */
fun openWidgetLink(url: String) {
    val link = parseWidgetLink(url) ?: return
    KoinPlatform.getKoin().get<PendingOpenTarget>().openCollection(link.collectionId, link.dhikrId)
}
