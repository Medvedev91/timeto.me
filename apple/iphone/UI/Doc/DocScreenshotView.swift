import SwiftUI

struct DocScreenshotView: View {
    
    private let name: String
    private let width: CGFloat
    
    init(
        _ name: String,
        width: CGFloat = 240.0,
    ) {
        self.name = name
        self.width = width
    }
    
    var body: some View {
        Image(name)
            .resizable()
            .aspectRatio(contentMode: .fit)
            .cornerRadius(16)
            .frame(width: width)
            .shadow(color: .primary, radius: onePx)
            .padding(.vertical, 4) // Paddings for shadow radius
            .listRowSeparator(.hidden)
            .listRowInsets(EdgeInsets(top: 4, leading: 16, bottom: 4, trailing: 16))
    }
}
