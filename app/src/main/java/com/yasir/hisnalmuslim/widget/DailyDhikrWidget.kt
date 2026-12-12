package com.yasir.hisnalmuslim.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.LocalContext
import androidx.glance.LocalSize
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.updateAll
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.semantics.contentDescription
import androidx.glance.semantics.semantics
import androidx.glance.text.FontFamily
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextAlign
import androidx.glance.text.TextStyle
import com.yasir.hisnalmuslim.R
import com.yasir.hisnalmuslim.core.model.Dhikr
import com.yasir.hisnalmuslim.core.util.DailyDhikr
import com.yasir.hisnalmuslim.core.util.TimeProvider
import com.yasir.hisnalmuslim.data.local.seed.SeedImporter
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import com.yasir.hisnalmuslim.notifications.ReminderContract
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.first

/** The same dhikr as Home's daily reflection card, on the home screen. */
class DailyDhikrWidget : GlanceAppWidget() {

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface DailyDhikrEntryPoint {
        fun dhikrRepository(): DhikrRepository
        fun settingsRepository(): SettingsRepository
        fun seedImporter(): SeedImporter
        fun timeProvider(): TimeProvider
    }

    // Recompose for the exact size so the text can use the space it's given.
    override val sizeMode: SizeMode = SizeMode.Exact

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val entryPoint = EntryPointAccessors.fromApplication(context, DailyDhikrEntryPoint::class.java)
        entryPoint.seedImporter().importIfNeeded()
        val dhikr = DailyDhikr.pick(
            items = entryPoint.dhikrRepository().observeAllDhikrOrdered().first(),
            nowMillis = entryPoint.timeProvider().now(),
            offset = entryPoint.settingsRepository().observeDailyReflectionOffset().first(),
        )

        provideContent {
            GlanceTheme {
                DailyDhikrContent(dhikr)
            }
        }
    }
}

class DailyDhikrWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = DailyDhikrWidget()
}

/** Lets app code (e.g. Home's shuffle button) push a new daily dhikr to placed widgets. */
@Singleton
class DailyDhikrWidgetUpdater @Inject constructor(
    @param:ApplicationContext private val context: Context,
) {
    suspend fun refresh() {
        DailyDhikrWidget().updateAll(context)
    }
}

@Composable
private fun DailyDhikrContent(dhikr: Dhikr?) {
    val context = LocalContext.current
    val size = LocalSize.current
    val roomy = size.height >= 180.dp
    val showTranslation = size.height >= 130.dp

    val clickModifier = if (dhikr != null) {
        GlanceModifier
            .semantics { contentDescription = context.getString(R.string.widget_daily_open_description) }
            .clickable(
                actionStartActivity(
                    ReminderContract.createOpenTargetIntent(
                        context = context,
                        dhikrId = dhikr.id,
                        collectionId = dhikr.collectionId,
                    ),
                ),
            )
    } else {
        GlanceModifier
    }

    Column(
        modifier = clickModifier
            .fillMaxSize()
            .background(GlanceTheme.colors.widgetBackground)
            .cornerRadius(24.dp)
            .padding(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Text(
            text = context.getString(R.string.widget_daily_label),
            style = TextStyle(
                color = GlanceTheme.colors.primary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
            ),
            maxLines = 1,
        )
        if (dhikr == null) return@Column
        Column(
            modifier = GlanceModifier.defaultWeight().fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
        // Content keeps its own direction whatever the UI language is.
        Text(
            text = dhikr.arabicText,
            style = TextStyle(
                color = GlanceTheme.colors.onSurface,
                fontSize = if (roomy) 21.sp else 18.sp,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Right,
            ),
            maxLines = if (roomy) 3 else 2,
            modifier = GlanceModifier.fillMaxWidth(),
        )
        if (showTranslation) {
            Spacer(GlanceModifier.height(8.dp))
            Text(
                text = dhikr.translation.orEmpty(),
                style = TextStyle(
                    color = GlanceTheme.colors.onSurfaceVariant,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Left,
                ),
                maxLines = if (roomy) 3 else 2,
                modifier = GlanceModifier.fillMaxWidth(),
            )
        }
        }
    }
}
