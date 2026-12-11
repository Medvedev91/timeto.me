import SwiftUI

struct DocHeaderView: View {
    
    private let text: String
    
    init(_ text: String) {
        self.text = text
    }
    
    var body: some View {
        Text(text)
            .font(.system(size: 30, weight: .bold))
            .listRowSeparator(.hidden)
            .padding(.top, 32)
    }
}
