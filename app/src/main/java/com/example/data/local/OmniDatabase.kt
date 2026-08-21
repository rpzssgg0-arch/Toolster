package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "favorites")
data class FavoriteToolEntity(
  @PrimaryKey val toolId: String,
  val addedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "recents")
data class RecentToolEntity(
  @PrimaryKey val toolId: String,
  val lastUsedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quick_notes")
data class QuickNoteEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val title: String,
  val content: String,
  val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "checklists")
data class ChecklistItemEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val text: String,
  val isDone: Boolean = false,
  val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "tally_counters")
data class TallyCounterEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val name: String,
  val count: Int = 0,
  val colorHex: String = "#6366F1"
)

@Dao
interface OmniDao {
  // Favorites
  @Query("SELECT toolId FROM favorites ORDER BY addedAt DESC")
  fun getFavoriteIds(): Flow<List<String>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun addFavorite(favorite: FavoriteToolEntity)

  @Query("DELETE FROM favorites WHERE toolId = :toolId")
  suspend fun removeFavorite(toolId: String)

  // Recents
  @Query("SELECT toolId FROM recents ORDER BY lastUsedAt DESC LIMIT 15")
  fun getRecentIds(): Flow<List<String>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun recordRecent(recent: RecentToolEntity)

  @Query("DELETE FROM recents")
  suspend fun clearRecents()

  // Quick Notes
  @Query("SELECT * FROM quick_notes ORDER BY updatedAt DESC")
  fun getAllNotes(): Flow<List<QuickNoteEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertNote(note: QuickNoteEntity): Long

  @Query("DELETE FROM quick_notes WHERE id = :id")
  suspend fun deleteNote(id: Long)

  // Checklists
  @Query("SELECT * FROM checklists ORDER BY isDone ASC, createdAt DESC")
  fun getChecklist(): Flow<List<ChecklistItemEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertChecklistItem(item: ChecklistItemEntity): Long

  @Update
  suspend fun updateChecklistItem(item: ChecklistItemEntity)

  @Query("DELETE FROM checklists WHERE id = :id")
  suspend fun deleteChecklistItem(id: Long)

  @Query("DELETE FROM checklists WHERE isDone = 1")
  suspend fun clearCompletedChecklist()

  // Tally Counters
  @Query("SELECT * FROM tally_counters ORDER BY id ASC")
  fun getAllTallyCounters(): Flow<List<TallyCounterEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertTally(tally: TallyCounterEntity): Long

  @Update
  suspend fun updateTally(tally: TallyCounterEntity)

  @Query("DELETE FROM tally_counters WHERE id = :id")
  suspend fun deleteTally(id: Long)
}

@Database(
  entities = [
    FavoriteToolEntity::class,
    RecentToolEntity::class,
    QuickNoteEntity::class,
    ChecklistItemEntity::class,
    TallyCounterEntity::class
  ],
  version = 1,
  exportSchema = false
)
abstract class OmniDatabase : RoomDatabase() {
  abstract fun omniDao(): OmniDao

  companion object {
    @Volatile
    private var INSTANCE: OmniDatabase? = null

    fun getDatabase(context: Context): OmniDatabase {
      return INSTANCE ?: synchronized(this) {
        val instance = Room.databaseBuilder(
          context.applicationContext,
          OmniDatabase::class.java,
          "omni_toolbox_db"
        ).fallbackToDestructiveMigration().build()
        INSTANCE = instance
        instance
      }
    }
  }
}

class OmniRepository(private val dao: OmniDao) {
  val favoriteIds: Flow<List<String>> = dao.getFavoriteIds()
  val recentIds: Flow<List<String>> = dao.getRecentIds()
  val notes: Flow<List<QuickNoteEntity>> = dao.getAllNotes()
  val checklist: Flow<List<ChecklistItemEntity>> = dao.getChecklist()
  val tallyCounters: Flow<List<TallyCounterEntity>> = dao.getAllTallyCounters()

  suspend fun toggleFavorite(toolId: String, isFav: Boolean) {
    if (isFav) {
      dao.removeFavorite(toolId)
    } else {
      dao.addFavorite(FavoriteToolEntity(toolId))
    }
  }

  suspend fun recordRecent(toolId: String) {
    dao.recordRecent(RecentToolEntity(toolId))
  }

  suspend fun clearRecents() {
    dao.clearRecents()
  }

  suspend fun saveNote(id: Long = 0, title: String, content: String) {
    dao.insertNote(QuickNoteEntity(id = id, title = title, content = content, updatedAt = System.currentTimeMillis()))
  }

  suspend fun deleteNote(id: Long) {
    dao.deleteNote(id)
  }

  suspend fun addChecklistItem(text: String) {
    if (text.isNotBlank()) {
      dao.insertChecklistItem(ChecklistItemEntity(text = text.trim()))
    }
  }

  suspend fun toggleChecklistItem(item: ChecklistItemEntity) {
    dao.updateChecklistItem(item.copy(isDone = !item.isDone))
  }

  suspend fun deleteChecklistItem(id: Long) {
    dao.deleteChecklistItem(id)
  }

  suspend fun clearCompletedChecklist() {
    dao.clearCompletedChecklist()
  }

  suspend fun addTally(name: String, colorHex: String) {
    dao.insertTally(TallyCounterEntity(name = name, count = 0, colorHex = colorHex))
  }

  suspend fun updateTallyCount(tally: TallyCounterEntity, delta: Int) {
    val newCount = (tally.count + delta).coerceAtLeast(0)
    dao.updateTally(tally.copy(count = newCount))
  }

  suspend fun resetTally(tally: TallyCounterEntity) {
    dao.updateTally(tally.copy(count = 0))
  }

  suspend fun deleteTally(id: Long) {
    dao.deleteTally(id)
  }
}
