package me.timeto.shared.db

import app.cash.sqldelight.coroutines.asFlow
import dbsq.ChecklistSQ
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonArray
import me.timeto.shared.*
import me.timeto.shared.backups.Backupable__Holder
import me.timeto.shared.backups.Backupable__Item
import me.timeto.shared.getInt
import me.timeto.shared.getString
import me.timeto.shared.toJsonArray
import me.timeto.shared.UiException
import kotlin.coroutines.cancellation.CancellationException

data class ChecklistDb(
    val id: Int,
    val name: String,
    val symbol_raw: String,
    val reset_day: Int,
    val on_home: Int,
) : Backupable__Item {

    companion object : Backupable__Holder {

        val defaultSymbol: Symbol =
            Symbol.Icon.IconEnum.checkmark_circle.toIcon()

        fun anyChangeFlow(): Flow<*> =
            db.checklistQueries.anyChange().asFlow()

        suspend fun selectAsc(): List<ChecklistDb> = dbIo {
            db.checklistQueries.selectAsc().asList { toDb() }
        }

        fun selectAscFlow(): Flow<List<ChecklistDb>> =
            db.checklistQueries.selectAsc().asListFlow { toDb() }

        @Throws(UiException::class, CancellationException::class)
        suspend fun insertWithValidation(
            name: String,
            symbol: Symbol,
            isResetOnDayStarts: Boolean,
            onHome: Boolean,
        ): ChecklistDb = dbIo {
            val todayDso: Int = DayStartOffsetUtils.getToday()
            db.transactionWithResult {
                val allChecklistsDb: List<ChecklistDb> =
                    db.checklistQueries.selectAsc().asList { toDb() }

                val nextId: Int =
                    allChecklistsDb.maxOfOrNull { it.id }?.plus(1) ?: 1
                val nameValidated: String =
                    validateNameRaw(name, exIds = emptySet())
                val sqModel = ChecklistSQ(
                    id = nextId,
                    name = nameValidated,
                    symbol_raw = symbol.raw,
                    reset_day = if (isResetOnDayStarts) todayDso else 0,
                    on_home = onHome.toInt10(),
                )
                db.checklistQueries.insert(sqModel)
                sqModel.toDb()
            }
        }

        //
        // Backupable Holder

        override fun backupable__getAll(): List<Backupable__Item> =
            db.checklistQueries.selectAsc().asList { toDb() }

        override fun backupable__restore(json: JsonElement) {
            val j = json.jsonArray
            db.checklistQueries.insert(
                ChecklistSQ(
                    id = j.getInt(0),
                    name = j.getString(1),
                    reset_day = j.getInt(2),
                    on_home = j.getInt(3),
                    symbol_raw = j.getString(4),
                )
            )
        }
    }

    fun symbolOrDefault(): Symbol =
        Symbol.fromRawOrNull(symbol_raw) ?: defaultSymbol

    val isResetOnDayStarts: Boolean =
        reset_day > 0

    val onHome: Boolean =
        on_home.toBoolean10()

    suspend fun resetIfNeeded(todayWithDayStartOffset: Int) {
        if (!isResetOnDayStarts)
            return
        if (reset_day >= todayWithDayStartOffset)
            return
        ChecklistItemDb.toggleByList(list = this, checkOrUncheck = false)
        db.checklistQueries.updateResetDayById(
            reset_day = todayWithDayStartOffset,
            id = id,
        )
    }

    fun getItemsCached(): List<ChecklistItemDb> =
        Cache.checklistItemsDb.filter { it.list_id == id }

    @Throws(UiException::class, CancellationException::class)
    suspend fun updateWithValidation(
        name: String,
        symbol: Symbol,
        isResetOnDayStarts: Boolean,
        onHome: Boolean,
    ): ChecklistDb = dbIo {
        val todayDso: Int = DayStartOffsetUtils.getToday()
        db.transactionWithResult {
            val nameValidated: String =
                validateNameRaw(name, setOf(id))
            val resetDay: Int =
                if (isResetOnDayStarts) todayDso else 0
            db.checklistQueries.updateById(
                id = id,
                name = nameValidated,
                symbol_raw = symbol.raw,
                reset_day = resetDay,
                on_home = onHome.toInt10(),
            )
            db.checklistQueries.selectAsc()
                .asList { toDb() }
                .first { it.id == id }
        }
    }

    suspend fun deleteWithDependencies(): Unit = dbIo {
        ChecklistItemDb.selectSorted().filter { it.list_id == id }.forEach { it.delete() }
        db.checklistQueries.deleteById(id)
    }

    //
    // Backupable Item

    override fun backupable__getId(): String =
        id.toString()

    override fun backupable__backup(): JsonElement = listOf(
        id, name, reset_day, on_home, symbol_raw,
    ).toJsonArray()

    override fun backupable__update(json: JsonElement) {
        val j = json.jsonArray
        db.checklistQueries.updateById(
            id = j.getInt(0),
            name = j.getString(1),
            reset_day = j.getInt(2),
            on_home = j.getInt(3),
            symbol_raw = j.getString(4),
        )
    }

    override fun backupable__delete() {
        db.checklistQueries.deleteById(id)
    }
}

///

@Throws(UiException::class)
private fun validateNameRaw(
    name: String,
    exIds: Set<Int>,
): String {

    val validatedName = name.trim()
    if (validatedName.isEmpty())
        throw UiException("Empty name")

    db.checklistQueries.selectAsc()
        .asList { toDb() }
        .filter { it.id !in exIds }
        .forEach { checklistDb ->
            if (checklistDb.name.equals(validatedName, ignoreCase = true))
                throw UiException("$validatedName already exists")
        }

    return validatedName
}

///

private fun ChecklistSQ.toDb() = ChecklistDb(
    id = id,
    name = name,
    symbol_raw = symbol_raw,
    reset_day = reset_day,
    on_home = on_home,
)
