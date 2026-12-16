package me.timeto.shared.vm.shortcuts

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import me.timeto.shared.db.ShortcutDb
import me.timeto.shared.launchExIo
import me.timeto.shared.DialogsManager
import me.timeto.shared.Symbol
import me.timeto.shared.UiException
import me.timeto.shared.vm.Vm

class ShortcutFormVm(
    shortcutDb: ShortcutDb?,
) : Vm<ShortcutFormVm.State>() {

    data class State(
        val shortcutDb: ShortcutDb?,
        val name: String,
        val symbol: Symbol,
        val uri: String,
        val onHome: Boolean,
    ) {

        val title: String =
            if (shortcutDb != null) "Edit Shortcut" else "New Shortcut"

        val doneText: String =
            if (shortcutDb != null) "Save" else "Create"

        val isSaveEnabled: Boolean =
            (name.isNotBlank() && uri.isNotBlank())

        val deleteText = "Delete Shortcut"

        val iconTitle = "Icon"
        val onHomeTitle = "Display on Home Screen"

        val nameHeader = "SHORTCUT NAME"
        val namePlaceholder = "Name"

        val uriHeader = "SHORTCUT LINK"
        val uriPlaceholder = "Link"
    }

    override val state = MutableStateFlow(
        State(
            shortcutDb = shortcutDb,
            name = shortcutDb?.name ?: "",
            symbol = shortcutDb?.symbolOrDefault() ?: ShortcutDb.defaultSymbol,
            uri = shortcutDb?.uri ?: "",
            onHome = shortcutDb?.onHome ?: false,
        )
    )

    fun setName(name: String) {
        state.update { it.copy(name = name) }
    }

    fun setSymbol(symbol: Symbol) {
        state.update { it.copy(symbol = symbol) }
    }

    fun setUri(uri: String) {
        state.update { it.copy(uri = uri) }
    }

    fun setOnHome(onHome: Boolean) {
        state.update { it.copy(onHome = onHome) }
    }

    fun prepUriForAndroidPackage(androidPackage: String): String {
        return "${ShortcutDb.ANDROID_PACKAGE_PREFIX}$androidPackage"
    }

    fun save(
        dialogsManager: DialogsManager,
        onSuccess: (ShortcutDb) -> Unit,
    ): Unit = launchExIo {
        try {
            val name: String = state.value.name
            val symbol: Symbol = state.value.symbol
            val uri: String = state.value.uri
            val onHome: Boolean = state.value.onHome
            val oldShortcutDb: ShortcutDb? = state.value.shortcutDb
            val newShortcutDb: ShortcutDb = if (oldShortcutDb != null)
                oldShortcutDb.updateWithValidation(
                    name = name,
                    symbol = symbol,
                    uri = uri,
                    onHome = onHome,
                )
            else
                ShortcutDb.insertWithValidation(
                    name = name,
                    symbol = symbol,
                    uri = uri,
                    onHome = onHome,
                )
            onUi { onSuccess(newShortcutDb) }
        } catch (e: UiException) {
            dialogsManager.alert(e.uiMessage)
        }
    }

    fun delete(
        shortcutDb: ShortcutDb,
        dialogsManager: DialogsManager,
        onDelete: () -> Unit,
    ) {
        dialogsManager.confirmation(
            message = "Are you sure you want to delete \"${shortcutDb.name}\" shortcut?",
            buttonText = "Delete",
            onConfirm = {
                launchExIo {
                    shortcutDb.delete()
                    onUi { onDelete() }
                }
            },
        )
    }
}
