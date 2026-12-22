import SwiftUI
import WidgetKit

/// The app's default green theme. The widget can't run the theme generator, so these are its
/// results for the default seed color.
enum WidgetPalette {
    static let background = adaptive(light: 0xE7FFF6, dark: 0x0F1C19)
    static let primary = adaptive(light: 0x216A5D, dark: 0x9DD1C4)
    static let onPrimary = adaptive(light: 0xE3FFF7, dark: 0x12483F)
    static let secondaryContainer = adaptive(light: 0xCDE8E0, dark: 0x28403B)
    static let onSecondaryContainer = adaptive(light: 0x3E5751, dark: 0xAAC5BD)
    static let onSurface = adaptive(light: 0x083930, dark: 0xD6EAE3)
    static let onSurfaceVariant = adaptive(light: 0x3B675D, dark: 0x9CAFA9)

    private static func adaptive(light: UInt32, dark: UInt32) -> Color {
        Color(UIColor { $0.userInterfaceStyle == .dark ? UIColor(rgb: dark) : UIColor(rgb: light) })
    }
}

private extension UIColor {
    convenience init(rgb: UInt32) {
        self.init(
            red: CGFloat(rgb >> 16 & 0xFF) / 255,
            green: CGFloat(rgb >> 8 & 0xFF) / 255,
            blue: CGFloat(rgb & 0xFF) / 255,
            alpha: 1
        )
    }
}

extension View {
    /// iOS 17 adds the margins and draws the background itself, so it can drop it for tinted
    /// Home Screens and StandBy. iOS 16 leaves both to the widget.
    @ViewBuilder
    func widgetBackground() -> some View {
        if #available(iOS 17, *) {
            containerBackground(WidgetPalette.background, for: .widget)
        } else {
            padding(16)
                .frame(maxWidth: .infinity, maxHeight: .infinity)
                .background(WidgetPalette.background)
        }
    }
}
