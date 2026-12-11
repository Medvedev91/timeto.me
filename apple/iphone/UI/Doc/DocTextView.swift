import SwiftUI

struct DocTextView<Content: View>: View {
    
    @ViewBuilder private let content: () -> Content
    
    init(_ content: @escaping () -> Content) {
        self.content = content
    }
    
    var body: some View {
        content()
            .listRowSeparator(.hidden)
    }
}
