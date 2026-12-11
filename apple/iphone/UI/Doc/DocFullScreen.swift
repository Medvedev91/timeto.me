import SwiftUI
import shared

struct DocFullScreen: View {
    
    private let forceRead: Bool
    private let docLanguage: DocLanguage
    
    init(forceRead: Bool) {
        self.forceRead = forceRead
        self.docLanguage = {
            let languageRaw: String = Locale.preferredLanguages[0]
            if languageRaw.starts(with: "ru-") { return .ru }
            return .en
        }()
    }
    
    var body: some View {
        VmView({
            DocVm()
        }) { vm, state in
            let state = vm.state.value as! DocVm.State
            DocFullScreenInner(
                vm: vm,
                state: state,
                forceRead: forceRead,
                docLanguage: docLanguage,
            )
        }
        .onAppear {
            OrientationManager.instance.startForcePortrait()
        }
        .onDisappear {
            OrientationManager.instance.stopForcePortrait()
        }
    }
}

private struct DocFullScreenInner: View {
    
    let vm: DocVm
    let state: DocVm.State
    
    let forceRead: Bool
    let docLanguage: DocLanguage
    
    ///
    
    @Environment(\.dismiss) private var dismiss
    
    var body: some View {
        
        ZStack {
            switch docLanguage {
            case .ru:
                DocEnView(
                    vm: vm,
                    state: state,
                )
            case .en:
                DocEnView(
                    vm: vm,
                    state: state,
                )
            }
        }
        .listStyle(.plain)
        .navigationTitle(
            {
                switch docLanguage {
                case .ru:
                    "Как пользоваться"
                case .en:
                    "How to Use the App"
                }
            }()
        )
        .toolbar {
            if !forceRead {
                ToolbarItem(placement: .cancellationAction) {
                    Button("Close") {
                        dismiss()
                    }
                }
            }
        }
    }
}

private enum DocLanguage {
    case ru
    case en
}
