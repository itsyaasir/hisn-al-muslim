package com.yasir.hisnalmuslim.widget

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.ColorFilter
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.LocalContext
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.semantics.contentDescription
import androidx.glance.semantics.semantics
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import com.yasir.hisnalmuslim.R
import com.yasir.hisnalmuslim.data.local.seed.SeedImporter
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.notifications.ReminderContract
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import java.util.Calendar

/** Home-screen shortcuts into the daily collections, highlighting the one for the time of day. */
class AdhkarWidget : GlanceAppWidget() {

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface WidgetEntryPoint {
        fun dhikrRepository(): DhikrRepository
        fun seedImporter(): SeedImporter
    }

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val entryPoint = EntryPointAccessors.fromApplication(context, WidgetEntryPoint::class.java)
        // The widget can be added before the app is ever opened.
        entryPoint.seedImporter().importIfNeeded()
        val repository = entryPoint.dhikrRepository()
        val entries = WidgetShortcut.entries.mapNotNull { shortcut ->
            repository.getCollectionById(shortcut.collectionId)?.let { collection ->
                WidgetEntry(
                    shortcut = shortcut,
                    collectionId = collection.id,
                    firstDhikrId = collection.firstDhikrId,
                )
            }
        }
        val suggested = WidgetShortcut.suggestedFor(Calendar.getInstance().get(Calendar.HOUR_OF_DAY))

        provideContent {
            GlanceTheme {
                WidgetContent(entries = entries, suggested = suggested)
            }
        }
    }
}

class AdhkarWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = AdhkarWidget()
}

internal enum class WidgetShortcut(
    val collectionId: Long,
    @param:StringRes val label: Int,
    @param:DrawableRes val icon: Int,
) {
    MORNING(collectionId = 1L, label = R.string.widget_morning, icon = R.drawable.ic_widget_morning),
    EVENING(collectionId = 2L, label = R.string.widget_evening, icon = R.drawable.ic_widget_evening),
    SLEEP(collectionId = 4L, label = R.string.widget_sleep, icon = R.drawable.ic_widget_sleep),
    ;

    companion object {
        /** Morning adhkar until noon, evening adhkar until 8 pm, then the bedtime ones. */
        fun suggestedFor(hourOfDay: Int): WidgetShortcut = when (hourOfDay) {
            in 3..11 -> MORNING
            in 12..19 -> EVENING
            else -> SLEEP
        }
    }
}

private data class WidgetEntry(
    val shortcut: WidgetShortcut,
    val collectionId: Long,
    val firstDhikrId: Long,
)

@Composable
private fun WidgetContent(
    entries: List<WidgetEntry>,
    suggested: WidgetShortcut,
) {
    val context = LocalContext.current
    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(GlanceTheme.colors.widgetBackground)
            .cornerRadius(24.dp)
            .padding(12.dp),
    ) {
        Text(
            text = context.getString(R.string.app_name),
            style = TextStyle(
                color = GlanceTheme.colors.onSurfaceVariant,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
            ),
            modifier = GlanceModifier.padding(start = 4.dp, bottom = 8.dp),
        )
        entries.forEachIndexed { index, entry ->
            if (index > 0) Spacer(GlanceModifier.height(6.dp))
            WidgetShortcutRow(
                entry = entry,
                isSuggested = entry.shortcut == suggested,
                modifier = GlanceModifier.defaultWeight(),
            )
        }
    }
}

@Composable
private fun WidgetShortcutRow(
    entry: WidgetEntry,
    isSuggested: Boolean,
    modifier: GlanceModifier,
) {
    val context = LocalContext.current
    val label = context.getString(entry.shortcut.label)
    val container = if (isSuggested) GlanceTheme.colors.primary else GlanceTheme.colors.secondaryContainer
    val content = if (isSuggested) GlanceTheme.colors.onPrimary else GlanceTheme.colors.onSecondaryContainer
    Row(
        modifier = modifier
            .fillMaxWidth()
            .cornerRadius(16.dp)
            .background(container)
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .semantics { contentDescription = context.getString(R.string.widget_open_description, label) }
            .clickable(
                actionStartActivity(
                    ReminderContract.createOpenTargetIntent(
                        context = context,
                        dhikrId = entry.firstDhikrId,
                        collectionId = entry.collectionId,
                    ),
                ),
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            provider = ImageProvider(entry.shortcut.icon),
            contentDescription = null,
            colorFilter = ColorFilter.tint(content),
            modifier = GlanceModifier.size(20.dp),
        )
        Spacer(GlanceModifier.width(10.dp))
        Text(
            text = label,
            style = TextStyle(
                color = content,
                fontSize = 15.sp,
                fontWeight = if (isSuggested) FontWeight.Bold else FontWeight.Medium,
            ),
            maxLines = 1,
        )
    }
}
