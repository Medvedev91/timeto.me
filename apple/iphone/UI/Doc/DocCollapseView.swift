import SwiftUI

struct DocCollapseView<Content: View>: View {
    
    private let text: String
    @ViewBuilder private let content: () -> Content
    
    @State private var isExpanded: Bool = false
    
    init(
        _ text: String,
        _ content: @escaping () -> Content,
    ) {
        self.text = text
        self.content = content
    }
    
    var body: some View {
        
        Button(text) {
            isExpanded.toggle()
        }
        .foregroundColor(.blue)
        
        if isExpanded {
            content()
        }
    }
}
