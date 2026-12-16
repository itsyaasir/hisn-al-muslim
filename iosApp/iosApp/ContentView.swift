import Shared
import SwiftUI

/// Placeholder until the Compose UI moves to shared code; proves the Kotlin framework links.
struct ContentView: View {
    var body: some View {
        VStack(spacing: 8) {
            Text("Hisnul Muslim")
                .font(.title)
            Text("Shared module loaded (default theme: \(ThemeMode.system.name))")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}
