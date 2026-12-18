package com.auriel.journey.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "entries", indices = [Index("day", "nanoOfDay")])
internal class EntryRow(
    @PrimaryKey val id: String,
    val day: Long,
    val nanoOfDay: Long,
    val body: ByteArray
)

internal data class DayCount(val day: Long, val total: Int)

@Dao
internal interface EntryDao {
    @Query("SELECT day, COUNT(*) AS total FROM entries GROUP BY day ORDER BY day DESC")
    fun history(): Flow<List<DayCount>>

    @Query("SELECT * FROM entries WHERE day = :day ORDER BY nanoOfDay DESC, rowid DESC")
    fun observe(day: Long): Flow<List<EntryRow>>

    @Upsert
    suspend fun save(row: EntryRow)

    @Query("DELETE FROM entries WHERE id = :id")
    suspend fun delete(id: String)
}

@Database(entities = [EntryRow::class], version = 1)
internal abstract class JournalDatabase : RoomDatabase() {
    abstract fun entries(): EntryDao
}
