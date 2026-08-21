package com.example.viewmodel

import android.app.Application
import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.ChecklistItemEntity
import com.example.data.local.OmniDatabase
import com.example.data.local.OmniRepository
import com.example.data.local.QuickNoteEntity
import com.example.data.local.TallyCounterEntity
import com.example.model.ToolCategory
import com.example.model.ToolDefinition
import com.example.model.ToolRegistry
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OmniViewModel(application: Application) : AndroidViewModel(application) {
  private val repository: OmniRepository
  private val vibrator: Vibrator?

  val searchQuery = MutableStateFlow("")
  val selectedCategory = MutableStateFlow(ToolCategory.ALL)
  val activeTool = MutableStateFlow<ToolDefinition?>(null)

  val favoriteIds: StateFlow<List<String>>
  val recentToolIds: StateFlow<List<String>>
  val notes: StateFlow<List<QuickNoteEntity>>
  val checklist: StateFlow<List<ChecklistItemEntity>>
  val tallyCounters: StateFlow<List<TallyCounterEntity>>

  // Device & Sensor flows for UI binding
  val compassAzimuth = MutableStateFlow(45f)
  val levelPitch = MutableStateFlow(0f)
  val levelRoll = MutableStateFlow(0f)
  val soundDecibels = MutableStateFlow(52f)

  init {
    val db = OmniDatabase.getDatabase(application)
    repository = OmniRepository(db.omniDao())

    favoriteIds = repository.favoriteIds.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5000),
      initialValue = emptyList()
    )

    recentToolIds = repository.recentIds.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5000),
      initialValue = emptyList()
    )

    notes = repository.notes.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5000),
      initialValue = emptyList()
    )

    checklist = repository.checklist.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5000),
      initialValue = emptyList()
    )

    tallyCounters = repository.tallyCounters.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5000),
      initialValue = emptyList()
    )

    vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
      val vibratorManager = application.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
      vibratorManager?.defaultVibrator
    } else {
      @Suppress("DEPRECATION")
      application.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
    }
  }

  // Reactive filtered list of tools
  val displayedTools: StateFlow<List<ToolDefinition>> = combine(
    searchQuery,
    selectedCategory,
    favoriteIds
  ) { query, category, favList ->
    val cleanQuery = query.trim().lowercase()
    val favSet = favList.toSet()

    ToolRegistry.allTools.filter { tool ->
      val matchesCategory = when (category) {
        ToolCategory.ALL -> true
        ToolCategory.FAVORITES -> favSet.contains(tool.id)
        else -> tool.category == category
      }

      val matchesQuery = if (cleanQuery.isEmpty()) {
        true
      } else {
        tool.name.lowercase().contains(cleanQuery) ||
          tool.description.lowercase().contains(cleanQuery) ||
          tool.tags.any { it.lowercase().contains(cleanQuery) } ||
          tool.category.displayName.lowercase().contains(cleanQuery)
      }

      matchesCategory && matchesQuery
    }
  }.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = ToolRegistry.allTools
  )

  fun onSearchQueryChanged(query: String) {
    searchQuery.value = query
  }

  fun onCategorySelected(category: ToolCategory) {
    selectedCategory.value = category
  }

  fun openTool(tool: ToolDefinition) {
    activeTool.value = tool
    viewModelScope.launch {
      repository.recordRecent(tool.id)
    }
  }

  fun closeTool() {
    activeTool.value = null
  }

  fun toggleFavorite(toolId: String) {
    val isFav = favoriteIds.value.contains(toolId)
    viewModelScope.launch {
      repository.toggleFavorite(toolId, isFav)
    }
  }

  fun triggerHaptic(durationMs: Long = 25) {
    try {
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        vibrator?.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))
      } else {
        @Suppress("DEPRECATION")
        vibrator?.vibrate(durationMs)
      }
    } catch (_: Exception) {
    }
  }

  // Database operations
  fun saveNote(id: Long = 0, title: String, content: String) {
    viewModelScope.launch {
      repository.saveNote(id, title, content)
    }
  }

  fun deleteNote(id: Long) {
    viewModelScope.launch {
      repository.deleteNote(id)
    }
  }

  fun addChecklistItem(text: String) {
    viewModelScope.launch {
      repository.addChecklistItem(text)
    }
  }

  fun toggleChecklistItem(item: ChecklistItemEntity) {
    viewModelScope.launch {
      repository.toggleChecklistItem(item)
    }
  }

  fun deleteChecklistItem(id: Long) {
    viewModelScope.launch {
      repository.deleteChecklistItem(id)
    }
  }

  fun clearCompletedChecklist() {
    viewModelScope.launch {
      repository.clearCompletedChecklist()
    }
  }

  fun addTally(name: String, colorHex: String = "#6366F1") {
    viewModelScope.launch {
      repository.addTally(name, colorHex)
    }
  }

  fun updateTallyCount(tally: TallyCounterEntity, delta: Int) {
    viewModelScope.launch {
      repository.updateTallyCount(tally, delta)
      triggerHaptic(20)
    }
  }

  fun resetTally(tally: TallyCounterEntity) {
    viewModelScope.launch {
      repository.resetTally(tally)
      triggerHaptic(40)
    }
  }

  fun deleteTally(id: Long) {
    viewModelScope.launch {
      repository.deleteTally(id)
    }
  }
}
