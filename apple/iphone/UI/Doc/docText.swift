import SwiftUI

extension Text {
    
    func docTextRedSemiBold() -> Text {
        foregroundColor(.red).fontWeight(.bold)
    }
    
    func docTextGreenSemiBold() -> Text {
        foregroundColor(.green).fontWeight(.bold)
    }
    
    func docTextBlueSemiBold() -> Text {
        foregroundColor(.blue).fontWeight(.bold)
    }
    
    ///
    
    func docTextForceText() -> Text {
        foregroundColor(.green).font(.system(size: 20, weight: .semibold))
    }
}
