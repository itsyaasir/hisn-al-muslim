import SwiftUI
import WidgetKit

/// Shortcuts into the daily collections, highlighting the one for the time of day.
struct AdhkarWidget: Widget {
    var body: some WidgetConfiguration {
        StaticConfiguration(kind: "Adhkar", provider: AdhkarProvider()) { entry in
            AdhkarView(suggested: entry.suggested)
        }
        .configurationDisplayName("adhkar_title")
        .description("adhkar_description")
        .supportedFamilies([.systemSmall, .systemMedium])
    }
}

/// The raw value is the collection the shortcut opens.
enum AdhkarShortcut: Int64, CaseIterable {
    case morning = 1
    case evening = 2
    case sleep = 4

    /// The hour each suggestion starts, matching Android's `WidgetShortcut.suggestedFor`.
    static let schedule: [(hour: Int, shortcut: AdhkarShortcut)] = [(3, .morning), (12, .evening), (20, .sleep)]

    static func suggested(atHour hour: Int) -> AdhkarShortcut {
        // Before the first change of the day, last night's suggestion still stands.
        schedule.last { $0.hour <= hour }?.shortcut ?? .sleep
    }

    var label: LocalizedStringKey {
        switch self {
        case .morning: return "adhkar_morning"
        case .evening: return "adhkar_evening"
        case .sleep: return "adhkar_sleep"
        }
    }

    var icon: String {
        switch self {
        case .morning: return "sun.max.fill"
        case .evening: return "sunset.fill"
        case .sleep: return "moon.fill"
        }
    }
}

struct AdhkarEntry: TimelineEntry {
    let date: Date

    var suggested: AdhkarShortcut {
        .suggested(atHour: Calendar.current.component(.hour, from: date))
    }
}

struct AdhkarProvider: TimelineProvider {
    func placeholder(in context: Context) -> AdhkarEntry {
        AdhkarEntry(date: .now)
    }

    func getSnapshot(in context: Context, completion: @escaping (AdhkarEntry) -> Void) {
        completion(AdhkarEntry(date: .now))
    }

    /// Now and the next change of each kind, which covers a day; iOS then asks again.
    func getTimeline(in context: Context, completion: @escaping (Timeline<AdhkarEntry>) -> Void) {
        let now = Date.now
        let changes = AdhkarShortcut.schedule.compactMap {
            Calendar.current.nextDate(after: now, matching: DateComponents(hour: $0.hour), matchingPolicy: .nextTime)
        }
        completion(Timeline(entries: ([now] + changes.sorted()).map(AdhkarEntry.init), policy: .atEnd))
    }
}

private struct AdhkarView: View {
    @Environment(\.widgetFamily) private var family
    let suggested: AdhkarShortcut

    var body: some View {
        VStack(alignment: .leading, spacing: 10) {
            Text("app_name")
                .font(.footnote.weight(.medium))
                .foregroundColor(WidgetPalette.onSurfaceVariant)
            if family == .systemSmall {
                // iOS gives a small widget a single tap target, so it holds just the suggestion.
                AdhkarTile(shortcut: suggested, isSuggested: true)
            } else {
                HStack(spacing: 8) {
                    ForEach(AdhkarShortcut.allCases, id: \.self) { shortcut in
                        Link(destination: WidgetLink.collection(shortcut.rawValue)) {
                            AdhkarTile(shortcut: shortcut, isSuggested: shortcut == suggested)
                        }
                    }
                }
            }
        }
        .widgetBackground()
        .widgetURL(WidgetLink.collection(suggested.rawValue))
    }
}

private struct AdhkarTile: View {
    @Environment(\.widgetRenderingMode) private var renderingMode
    let shortcut: AdhkarShortcut
    let isSuggested: Bool

    var body: some View {
        VStack(alignment: .leading) {
            Image(systemName: shortcut.icon)
                .font(.title2)
                .accessibilityHidden(true)
            Spacer(minLength: 4)
            Text(shortcut.label)
                .font(.subheadline.weight(isSuggested ? .bold : .medium))
                .lineLimit(2)
                .minimumScaleFactor(0.8)
        }
        .foregroundColor(foreground)
        .padding(12)
        .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .leading)
        .background(background, in: RoundedRectangle(cornerRadius: 16, style: .continuous))
    }

    /// A tinted Home Screen keeps only each color's opacity, so a solid tile would hide its text.
    private var isTinted: Bool { renderingMode != .fullColor }

    private var foreground: Color {
        if isTinted { return .primary }
        return isSuggested ? WidgetPalette.onPrimary : WidgetPalette.onSecondaryContainer
    }

    private var background: Color {
        if isTinted { return .primary.opacity(isSuggested ? 0.3 : 0.1) }
        return isSuggested ? WidgetPalette.primary : WidgetPalette.secondaryContainer
    }
}
