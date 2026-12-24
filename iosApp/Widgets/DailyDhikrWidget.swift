import SwiftUI
import WidgetKit

/// The same dhikr as Home's daily reflection card.
struct DailyDhikrWidget: Widget {
    var body: some WidgetConfiguration {
        StaticConfiguration(kind: "DailyDhikr", provider: DailyDhikrProvider()) { entry in
            DailyDhikrView(dhikr: entry.dhikr)
        }
        .configurationDisplayName("daily_title")
        .description("daily_description")
        .supportedFamilies([.systemMedium, .systemLarge])
    }
}

struct DailyDhikrEntry: TimelineEntry {
    let date: Date
    let dhikr: DailyDhikrSnapshot.Item?
}

struct DailyDhikrProvider: TimelineProvider {
    private static let daysAhead = 7

    func placeholder(in context: Context) -> DailyDhikrEntry {
        entry(at: .now, from: .load())
    }

    func getSnapshot(in context: Context, completion: @escaping (DailyDhikrEntry) -> Void) {
        completion(entry(at: .now, from: .load()))
    }

    /// One entry now and one at each of the next midnights; iOS then asks again. The app also
    /// reloads the timeline when it opens and when "Show another reflection" is tapped.
    func getTimeline(in context: Context, completion: @escaping (Timeline<DailyDhikrEntry>) -> Void) {
        let snapshot = DailyDhikrSnapshot.load()
        let calendar = Calendar.current
        let today = calendar.startOfDay(for: .now)
        let midnights = (1...Self.daysAhead).compactMap { calendar.date(byAdding: .day, value: $0, to: today) }
        let entries = ([.now] + midnights).map { entry(at: $0, from: snapshot) }
        completion(Timeline(entries: entries, policy: .atEnd))
    }

    private func entry(at date: Date, from snapshot: DailyDhikrSnapshot?) -> DailyDhikrEntry {
        DailyDhikrEntry(date: date, dhikr: snapshot?.dhikr(on: date))
    }
}

private struct DailyDhikrView: View {
    @Environment(\.widgetFamily) private var family
    let dhikr: DailyDhikrSnapshot.Item?

    private var roomy: Bool { family == .systemLarge }

    var body: some View {
        VStack(alignment: .leading, spacing: 0) {
            Text("daily_title")
                .font(.footnote.weight(.medium))
                .foregroundColor(WidgetPalette.primary)
                .widgetAccentable()
            Group {
                if let dhikr {
                    content(dhikr)
                } else {
                    Text("daily_empty")
                        .font(.subheadline)
                        .foregroundColor(WidgetPalette.onSurfaceVariant)
                }
            }
            .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .leading)
        }
        .widgetBackground()
        .widgetURL(dhikr.map(WidgetLink.dhikr))
    }

    /// Each text keeps its own direction whatever the phone's language is.
    private func content(_ dhikr: DailyDhikrSnapshot.Item) -> some View {
        VStack(spacing: roomy ? 16 : 6) {
            Text(dhikr.arabicText)
                .font(.custom("Amiri-Regular", size: roomy ? 28 : 20))
                .foregroundColor(WidgetPalette.onSurface)
                .lineLimit(roomy ? 5 : 2)
                .minimumScaleFactor(0.7)
                .frame(maxWidth: .infinity, alignment: .leading)
                .environment(\.layoutDirection, .rightToLeft)
            if let translation = dhikr.translation {
                Text(translation)
                    .font(roomy ? .body : .footnote)
                    .foregroundColor(WidgetPalette.onSurfaceVariant)
                    .lineLimit(roomy ? 6 : 2)
                    .frame(maxWidth: .infinity, alignment: .leading)
                    .environment(\.layoutDirection, .leftToRight)
            }
        }
    }
}
