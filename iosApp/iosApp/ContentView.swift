import Shared
import SwiftUI

/// Placeholder until the Compose UI moves to shared code; proves the shared data layer runs.
struct ContentView: View {
    @State private var status = "Loading adhkar…"

    var body: some View {
        VStack(spacing: 8) {
            Text("Hisnul Muslim")
                .font(.title)
            Text(status)
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
        .task {
            do {
                let count = try await SeedSmokeCheck().seededDhikrCount()
                status = "\(count.intValue) adhkar loaded from the shared database"
            } catch {
                status = "Failed: \(error.localizedDescription)"
            }
        }
    }
}
