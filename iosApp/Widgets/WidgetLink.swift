import Foundation

/// Links the app reads in WidgetLink.kt. A widget hands them straight to its own app, so the
/// scheme isn't registered and other apps can't use it.
enum WidgetLink {
    static func collection(_ id: Int64) -> URL {
        URL(string: "hisnulmuslim://collection/\(id)")!
    }

    static func dhikr(_ item: DailyDhikrSnapshot.Item) -> URL {
        URL(string: "hisnulmuslim://collection/\(item.collectionId)/dhikr/\(item.id)")!
    }
}
