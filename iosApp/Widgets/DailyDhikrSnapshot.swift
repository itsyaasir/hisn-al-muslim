import Foundation

/// Written by the app (DailyDhikrSnapshot.kt); keep the names in step with it.
struct DailyDhikrSnapshot: Decodable {
    struct Item: Decodable {
        let id: Int64
        let collectionId: Int64
        let arabicText: String
        let translation: String?
    }

    let offset: Int
    let adhkar: [Item]

    /// Nil until the app has been opened once after installing or updating to a version with widgets.
    static func load() -> DailyDhikrSnapshot? {
        guard
            let folder = FileManager.default.containerURL(
                forSecurityApplicationGroupIdentifier: "group.com.yasir.hisnalmuslim"
            ),
            let data = try? Data(contentsOf: folder.appendingPathComponent("daily_dhikr.json"))
        else { return nil }
        return try? JSONDecoder().decode(DailyDhikrSnapshot.self, from: data)
    }

    /// Same arithmetic as `DailyDhikr.pickFromCandidates` in Kotlin, so Home and the widget agree.
    func dhikr(on date: Date, timeZone: TimeZone = .current) -> Item? {
        guard !adhkar.isEmpty else { return nil }
        let localSeconds = date.timeIntervalSince1970 + Double(timeZone.secondsFromGMT(for: date))
        let index = (Int((localSeconds / 86_400).rounded(.down)) + offset) % adhkar.count
        return adhkar[index < 0 ? index + adhkar.count : index]
    }
}
