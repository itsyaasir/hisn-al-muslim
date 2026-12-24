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
import com.yasir.hisnalmuslim.core.platform.DailyDhikrWidgetRefresher
import com.yasir.hisnalmuslim.core.util.DailyDhikr
import com.yasir.hisnalmuslim.core.util.TimeProvider
import com.yasir.hisnalmuslim.data.local.seed.SeedImporter
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import com.yasir.hisnalmuslim.notifications.ReminderContract
import kotlinx.coroutines.flow.first
import org.koin.core.component.KoinComponent
import org.koin.core.component.get

/** The same dhikr as Home's daily reflection card, on the home screen. */
class DailyDhikrWidget : GlanceAppWidget(), KoinComponent {

    // Recompose for the exact size so the text can use the space it's given.
    override val sizeMode: SizeMode = SizeMode.Exact

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        get<SeedImporter>().importIfNeeded()
        val dhikr = DailyDhikr.pick(
            items = get<DhikrRepository>().observeAllDhikrOrdered().first(),
            nowMillis = get<TimeProvider>().now(),
            offset = get<SettingsRepository>().observeDailyReflectionOffset().first(),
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
class DailyDhikrWidgetUpdater(
    private val context: Context,
) : DailyDhikrWidgetRefresher {
    override suspend fun refresh() {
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
            text = dhikr.arabicText.keepingDirection(rtl = true),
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
                text = dhikr.translation.orEmpty().keepingDirection(rtl = false),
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

/**
 * A widget lays text out in the UI's direction, which puts the closing full stop of Arabic text
 * on the wrong side in English, and of English text in Arabic. Marking each line with its own
 * direction prevents that.
 */
internal fun String.keepingDirection(rtl: Boolean): String {
    val embedding = if (rtl) '\u202B' else '\u202A'
    return lineSequence().joinToString("\n") { "$embedding$it\u202C" }
}
