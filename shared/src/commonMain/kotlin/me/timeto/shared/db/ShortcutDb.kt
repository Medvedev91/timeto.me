package me.timeto.shared.db

import app.cash.sqldelight.coroutines.asFlow
import dbsq.ShortcutSQ
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonArray
import me.timeto.shared.Symbol
import me.timeto.shared.backups.Backupable__Holder
import me.timeto.shared.backups.Backupable__Item
import me.timeto.shared.getInt
import me.timeto.shared.getString
import me.timeto.shared.toJsonArray
import me.timeto.shared.UiException
import me.timeto.shared.toBoolean10
import me.timeto.shared.toInt10
import kotlin.coroutines.cancellation.CancellationException

data class ShortcutDb(
    val id: Int,
    val name: String,
    val symbol_raw: String,
    val uri: String,
    val on_home: Int,
) : Backupable__Item {

    companion object : Backupable__Holder {

        const val ANDROID_PACKAGE_PREFIX = "app://"

        val defaultSymbol: Symbol =
            Symbol.Icon.IconEnum.pointer.toIcon()

        fun anyChangeFlow(): Flow<*> =
            db.shortcutQueries.anyChange().asFlow()

        suspend fun getCount(): Int = dbIo {
            db.shortcutQueries.selectCount().executeAsOne().toInt()
        }

        suspend fun selectAsc(): List<ShortcutDb> = dbIo {
            db.shortcutQueries.selectAsc().asList { toDb() }
        }

        fun selectAscFlow(): Flow<List<ShortcutDb>> =
            db.shortcutQueries.selectAsc().asListFlow { toDb() }

        @Throws(UiException::class, CancellationException::class)
        suspend fun insertWithValidation(
            name: String,
            symbol: Symbol,
            uri: String,
            onHome: Boolean,
        ): ShortcutDb = dbIo {
            db.transactionWithResult {
                val newId: Int =
                    db.shortcutQueries.selectAsc().asList { toDb() }.lastOrNull()?.id?.plus(1) ?: 0
                val sqModel = ShortcutSQ(
                    id = newId,
                    name = validateNameRaw(name, exIds = setOf()),
                    symbol_raw = symbol.raw,
                    uri = validateUriRaw(uri),
                    on_home = onHome.toInt10(),
                )
                db.shortcutQueries.insert(sqModel)
                sqModel.toDb()
            }
        }

        //
        // Backupable Holder

        override fun backupable__getAll(): List<Backupable__Item> =
            db.shortcutQueries.selectAsc().executeAsList().map { it.toDb() }

        override fun backupable__restore(json: JsonElement) {
            val j = json.jsonArray
            db.shortcutQueries.insert(
                ShortcutSQ(
                    id = j.getInt(0),
                    name = j.getString(1),
                    uri = j.getString(2),
                    on_home = j.getInt(3),
                    symbol_raw = j.getString(4),
                )
            )
        }
    }

    fun symbolOrDefault(): Symbol =
        Symbol.fromRawOrNull(symbol_raw) ?: defaultSymbol

    val onHome: Boolean =
        on_home.toBoolean10()

    @Throws(UiException::class, CancellationException::class)
    suspend fun updateWithValidation(
        name: String,
        symbol: Symbol,
        uri: String,
        onHome: Boolean,
    ): ShortcutDb = dbIo {
        db.transactionWithResult {
            val validatedName: String =
                validateNameRaw(name, setOf(id))
            val validatedUri: String =
                validateUriRaw(uri)
            db.shortcutQueries.updateById(
                id = id,
                name = validatedName,
                symbol_raw = symbol.raw,
                uri = validatedUri,
                on_home = onHome.toInt10(),
            )
            this@ShortcutDb.copy(
                name = validatedName,
                symbol_raw = symbol.raw,
                uri = validatedUri,
                on_home = onHome.toInt10(),
            )
        }
    }

    suspend fun delete(): Unit = dbIo {
        db.shortcutQueries.deleteById(id)
    }

    //
    // Backupable Item

    override fun backupable__getId(): String =
        id.toString()

    override fun backupable__backup(): JsonElement = listOf(
        id, name, uri, on_home, symbol_raw,
    ).toJsonArray()

    override fun backupable__update(json: JsonElement) {
        val j = json.jsonArray
        db.shortcutQueries.updateById(
            id = j.getInt(0),
            name = j.getString(1),
            uri = j.getString(2),
            on_home = j.getInt(3),
            symbol_raw = j.getString(4),
        )
    }

    override fun backupable__delete() {
        db.shortcutQueries.deleteById(id)
    }
}

///

@Throws(UiException::class)
private fun validateNameRaw(
    name: String,
    exIds: Set<Int>,
): String {

    val validatedName: String = name.trim()
    if (validatedName.isEmpty())
        throw UiException("Empty name")

    db.shortcutQueries.selectAsc()
        .asList { toDb() }
        .filter { it.id !in exIds }
        .forEach { shortcut ->
            if (shortcut.name.equals(validatedName, ignoreCase = true))
                throw UiException("$validatedName already exists")
        }

    return validatedName
}

@Throws(UiException::class)
private fun validateUriRaw(uri: String): String {
    val validatedUri: String = uri.trim()
    if (validatedUri.isEmpty())
        throw UiException("Empty shortcut link")
    return validatedUri
}

///

private fun ShortcutSQ.toDb() = ShortcutDb(
    id = id,
    name = name,
    symbol_raw = symbol_raw,
    uri = uri,
    on_home = on_home,
)
