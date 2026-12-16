package me.timeto.shared.vm.checklists.form

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import me.timeto.shared.db.ChecklistDb
import me.timeto.shared.launchExIo
import me.timeto.shared.DialogsManager
import me.timeto.shared.Symbol
import me.timeto.shared.UiException
import me.timeto.shared.vm.Vm

class ChecklistFormVm(
    checklistDb: ChecklistDb?,
) : Vm<ChecklistFormVm.State>() {

    data class State(
        val checklistDb: ChecklistDb?,
        val name: String,
        val symbol: Symbol,
        val onHome: Boolean,
        val isResetOnDayStarts: Boolean,
    ) {

        val title: String = if (checklistDb != null) "Edit Checklist" else "New Checklist"
        val doneText: String = if (checklistDb != null) "Save" else "Next"
        val isSaveEnabled: Boolean = name.isNotBlank()
        val deleteText = "Delete Checklist"

        val iconTitle = "Icon"
        val onHomeTitle = "Display on Home Screen"

        val namePlaceholder = "Name"
    }

    override val state = MutableStateFlow(
        State(
            checklistDb = checklistDb,
            name = checklistDb?.name ?: "",
            symbol = checklistDb?.symbolOrDefault() ?: ChecklistDb.defaultSymbol,
            onHome = checklistDb?.onHome ?: false,
            isResetOnDayStarts = checklistDb?.isResetOnDayStarts ?: true,
        )
    )

    fun setName(name: String) {
        state.update { it.copy(name = name) }
    }

    fun setSymbol(symbol: Symbol) {
        state.update { it.copy(symbol = symbol) }
    }

    fun setOnHome(onHome: Boolean) {
        state.update { it.copy(onHome = onHome) }
    }

    fun setIsResetOnDayStarts(isResetOnDayStarts: Boolean) {
        state.update { it.copy(isResetOnDayStarts = isResetOnDayStarts) }
    }

    fun save(
        dialogsManager: DialogsManager,
        onSuccess: (ChecklistDb) -> Unit,
    ): Unit = launchExIo {
        try {
            val oldChecklistDb: ChecklistDb? = state.value.checklistDb
            val name: String = state.value.name
            val symbol: Symbol = state.value.symbol
            val isResetOnDayStarts: Boolean = state.value.isResetOnDayStarts
            val onHome: Boolean = state.value.onHome
            val newChecklistDb: ChecklistDb = if (oldChecklistDb != null)
                oldChecklistDb.updateWithValidation(
                    name = name,
                    symbol = symbol,
                    isResetOnDayStarts = isResetOnDayStarts,
                    onHome = onHome,
                )
            else
                ChecklistDb.insertWithValidation(
                    name = name,
                    symbol = symbol,
                    isResetOnDayStarts = isResetOnDayStarts,
                    onHome = onHome,
                )
            onUi { onSuccess(newChecklistDb) }
        } catch (e: UiException) {
            dialogsManager.alert(e.uiMessage)
        }
    }

    fun delete(
        checklistDb: ChecklistDb,
        dialogsManager: DialogsManager,
        onDelete: () -> Unit,
    ) {
        dialogsManager.confirmation(
            message = "Are you sure you want to delete \"${checklistDb.name}\" checklist?",
            buttonText = "Delete",
            onConfirm = {
                launchExIo {
                    checklistDb.deleteWithDependencies()
                    onUi { onDelete() }
                }
            },
        )
    }
}
