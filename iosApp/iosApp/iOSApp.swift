import Shared
import SwiftUI
import WidgetKit

@main
struct iOSApp: App {
    init() {
        IosModuleKt.doInitKoin(reloadWidgets: { WidgetCenter.shared.reloadAllTimelines() })
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
                .onOpenURL { WidgetLinkKt.openWidgetLink(url: $0.absoluteString) }
        }
    }
}
