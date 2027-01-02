package me.timeto.shared.db

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToOneOrNull
import dbsq.KVSQ
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonArray
import me.timeto.shared.*
import me.timeto.shared.SystemInfo
import me.timeto.shared.backups.Backupable__Holder
import me.timeto.shared.backups.Backupable__Item
import me.timeto.shared.getString
import me.timeto.shared.time
import me.timeto.shared.toBoolean10
import me.timeto.shared.toJsonArray

data class KvDb(
    val key: String,
    val value: String,
) : Backupable__Item {

    companion object : Backupable__Holder {

        fun anyChangeFlow(): Flow<*> =
            db.kVQueries.anyChange().asFlow()

        suspend fun selectAll(): List<KvDb> = dbIo {
            db.kVQueries.selectAll().asList { toDb() }
        }

        fun selectAllFlow(): Flow<List<KvDb>> =
            db.kVQueries.selectAll().asListFlow { toDb() }

        suspend fun selectTokenOrNullSafe(): String? = try {
            KEY.TOKEN.selectStringOrNull()
        } catch (e: Throwable) {
            // todo fallback report
            zlog("KvDb.selectTokenOrNullSafe():$e")
            null
        }

        ///

        fun KvDb?.asDayStartOffsetSeconds(): Int =
            this?.value?.toInt() ?: 0

        fun KvDb?.isSendingReports(): Boolean {
            val time: Int =
                this?.value?.toInt() ?: return !SystemInfo.instance.isFdroid
            return time > 0
        }

        fun KvDb?.isZenModeEnabled(): Boolean =
            this?.value?.toBoolean10() ?: true

        fun KvDb?.onAir(): Boolean =
            this?.value?.toBoolean10() ?: false

        fun KvDb?.onAirName(): String =
            this?.value ?: ""

        fun KvDb?.onAirOnHome(): Boolean =
            this?.value?.toBoolean10() ?: true

        suspend fun upsertIsSendingReports(isSendingReports: Boolean) {
            val time: Int =
                if (isSendingReports) time() else (-time())
            KEY.IS_SENDING_REPORTS.upsertInt(time)
        }

        //
        // Backupable Holder

        override fun backupable__getAll(): List<Backupable__Item> =
            db.kVQueries.selectAll().asList { toDb() }

        override fun backupable__restore(json: JsonElement) {
            val j = json.jsonArray
            db.kVQueries.upsert(
                key = j.getString(0),
                value_ = j.getString(1),
            )
        }
    }

    enum class KEY {

        DAY_START_OFFSET_SECONDS,
        RATE_TIME,
        DONATIONS_TIME,
        DONATIONS_EMAIL,
        DONATIONS_ACTIVATED_MESSAGE,
        TOKEN,
        TOKEN_PASSWORD,
        WHATS_NEW_CHECK_UNIX_DAY,
        FEEDBACK_SUBJECT,
        IS_SENDING_REPORTS,
        ZEN_MODE_ENABLED,
        ZEN_MODE_CHECKLISTS_VISIBILITY,
        DOC_FORCE_READ_TIME,
        ON_AIR,
        ON_AIR_NAME,
        ON_AIR_ON_HOME,
        IOS_WIDGET_UPDATE_ID;

        // selectOrNull..

        suspend fun selectOrNull(): KvDb? = dbIo {
            db.kVQueries.selectByKey(name).executeAsOneOrNull()?.toDb()
        }

        fun selectOrNullFlow(): Flow<KvDb?> = db.kVQueries.selectByKey(name)
            .asFlow().mapToOneOrNull(Dispatchers.IO).map { it?.toDb() }
            .distinctUntilChanged()

        fun selectOrNullCached(): KvDb? =
            Cache.kvDb.firstOrNull { it.key == name }

        // selectStringOrNull..

        suspend fun selectStringOrNull(): String? =
            selectOrNull()?.value

        fun selectStringOrNullFlow(): Flow<String?> =
            selectOrNullFlow().map { it?.value }

        fun selectStringOrNullCached(): String? =
            selectOrNullCached()?.value

        // selectIntOrNull..

        fun selectIntOrNullFlow(): Flow<Int?> =
            selectOrNullFlow().map { it?.value?.toInt() }

        // upsert..

        suspend fun upsertString(value: String): Unit = dbIo {
            db.kVQueries.upsert(key = name, value_ = value)
        }

        suspend fun upsertBoolean(value: Boolean): Unit =
            upsertString(if (value) "1" else "0")

        suspend fun upsertInt(value: Int): Unit =
            upsertString(value.toString())

        // delete..

        suspend fun delete(): Unit = dbIo {
            db.kVQueries.deleteByKey(name)
        }
    }

    //
    // Backupable Item

    override fun backupable__getId(): String = key

    override fun backupable__backup(): JsonElement = listOf(
        key, value,
    ).toJsonArray()

    override fun backupable__update(json: JsonElement) {
        val j = json.jsonArray
        db.kVQueries.upsert(
            key = j.getString(0),
            value_ = j.getString(1),
        )
    }

    override fun backupable__delete() {
        db.kVQueries.deleteByKey(key)
    }
}

///

private fun KVSQ.toDb() = KvDb(
    key = key,
    value = value_,
)
