package com.example.ui.tools

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CopyableResultBox
import com.example.viewmodel.OmniViewModel
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

// 51. Precision Stopwatch
@Composable
fun StopwatchToolView() {
  var isRunning by remember { mutableStateOf(false) }
  var elapsedMillis by remember { mutableLongStateOf(0L) }
  val laps = remember { mutableStateListOf<Long>() }

  LaunchedEffect(isRunning) {
    val start = System.currentTimeMillis() - elapsedMillis
    while (isRunning) {
      elapsedMillis = System.currentTimeMillis() - start
      delay(16)
    }
  }

  val minutes = (elapsedMillis / 1000) / 60
  val seconds = (elapsedMillis / 1000) % 60
  val millis = (elapsedMillis % 1000) / 10

  val formattedTime = String.format("%02d:%02d.%02d", minutes, seconds, millis)

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 32.dp),
        contentAlignment = Alignment.Center
      ) {
        Text(
          text = formattedTime,
          style = MaterialTheme.typography.displayMedium.copy(
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Black,
            fontSize = 42.sp
          ),
          color = MaterialTheme.colorScheme.primary
        )
      }
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      FilledTonalButton(
        onClick = { isRunning = !isRunning },
        modifier = Modifier
          .weight(1f)
          .height(52.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.filledTonalButtonColors(
          containerColor = if (isRunning) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primaryContainer
        )
      ) {
        Icon(
          imageVector = if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
          contentDescription = null
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(if (isRunning) "Jeda" else "Mulai", fontWeight = FontWeight.Bold)
      }

      OutlinedButton(
        onClick = {
          if (isRunning) {
            laps.add(0, elapsedMillis)
          } else {
            elapsedMillis = 0L
            laps.clear()
          }
        },
        modifier = Modifier
          .weight(1f)
          .height(52.dp),
        shape = RoundedCornerShape(14.dp)
      ) {
        Text(if (isRunning) "Catat Lap" else "Reset", fontWeight = FontWeight.Bold)
      }
    }

    if (laps.isNotEmpty()) {
      Text("Catatan Lap (${laps.size}):", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), modifier = Modifier.align(Alignment.Start))
      LazyColumn(
        modifier = Modifier
          .fillMaxWidth()
          .height(180.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        items(laps) { lapTime ->
          val m = (lapTime / 1000) / 60
          val s = (lapTime / 1000) % 60
          val ms = (lapTime % 1000) / 10
          Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp)
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text("Lap Waktu", style = MaterialTheme.typography.bodyMedium)
              Text(
                String.format("%02d:%02d.%02d", m, s, ms),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
              )
            }
          }
        }
      }
    }
  }
}

// 52. Pomodoro Timer
@Composable
fun PomodoroTimerToolView() {
  var mode by remember { mutableIntStateOf(0) } // 0 = 25m Focus, 1 = 5m Break, 2 = 15m Long Break
  val durations = listOf(25 * 60, 5 * 60, 15 * 60)
  var timeLeft by remember { mutableIntStateOf(durations[0]) }
  var isRunning by remember { mutableStateOf(false) }

  LaunchedEffect(isRunning, timeLeft) {
    if (isRunning && timeLeft > 0) {
      delay(1000)
      timeLeft--
    } else if (timeLeft == 0) {
      isRunning = false
    }
  }

  val minutes = timeLeft / 60
  val seconds = timeLeft % 60
  val progress = (durations[mode] - timeLeft).toFloat() / durations[mode].toFloat()

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      listOf("Fokus 25m", "Istirahat 5m", "Istirahat Panjang 15m").forEachIndexed { idx, label ->
        OutlinedButton(
          onClick = {
            mode = idx
            timeLeft = durations[idx]
            isRunning = false
          },
          modifier = Modifier.weight(1f),
          colors = if (mode == idx) ButtonDefaults.outlinedButtonColors(containerColor = MaterialTheme.colorScheme.primaryContainer) else ButtonDefaults.outlinedButtonColors()
        ) {
          Text(label, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
      }
    }

    Box(
      modifier = Modifier.size(200.dp),
      contentAlignment = Alignment.Center
    ) {
      CircularProgressIndicator(
        progress = { progress },
        modifier = Modifier.size(190.dp),
        strokeWidth = 10.dp,
        color = MaterialTheme.colorScheme.primary,
        trackColor = MaterialTheme.colorScheme.surfaceVariant
      )
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = String.format("%02d:%02d", minutes, seconds),
          style = MaterialTheme.typography.displayMedium.copy(
            fontWeight = FontWeight.Black,
            fontFamily = FontFamily.Monospace
          )
        )
        Text(if (mode == 0) "Sesi Belajar / Kerja" else "Waktu Relaksasi", style = MaterialTheme.typography.bodySmall)
      }
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
      FilledTonalButton(
        onClick = { isRunning = !isRunning },
        modifier = Modifier
          .weight(1f)
          .height(50.dp)
      ) {
        Icon(if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = null)
        Spacer(modifier = Modifier.width(6.dp))
        Text(if (isRunning) "Jeda" else "Mulai Sesi")
      }
      OutlinedButton(
        onClick = {
          timeLeft = durations[mode]
          isRunning = false
        },
        modifier = Modifier
          .weight(1f)
          .height(50.dp)
      ) {
        Icon(Icons.Default.RestartAlt, contentDescription = null)
        Spacer(modifier = Modifier.width(6.dp))
        Text("Reset")
      }
    }
  }
}

// 53. Target Countdown
@Composable
fun CountdownToolView() {
  var minutesInput by remember { mutableStateOf("10") }
  var totalSeconds by remember { mutableIntStateOf(600) }
  var isRunning by remember { mutableStateOf(false) }

  LaunchedEffect(isRunning, totalSeconds) {
    if (isRunning && totalSeconds > 0) {
      delay(1000)
      totalSeconds--
    } else if (totalSeconds == 0) {
      isRunning = false
    }
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = minutesInput,
      onValueChange = {
        minutesInput = it
        totalSeconds = (it.toIntOrNull() ?: 0) * 60
        isRunning = false
      },
      label = { Text("Atur Menit Countdown") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(16.dp)
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(24.dp),
        contentAlignment = Alignment.Center
      ) {
        val m = totalSeconds / 60
        val s = totalSeconds % 60
        Text(
          text = String.format("%02d:%02d", m, s),
          style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Black, fontFamily = FontFamily.Monospace),
          color = if (totalSeconds <= 10 && isRunning) Color.Red else MaterialTheme.colorScheme.primary
        )
      }
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilledTonalButton(
        onClick = { isRunning = !isRunning },
        modifier = Modifier
          .weight(1f)
          .height(50.dp)
      ) {
        Text(if (isRunning) "Jeda" else "Mulai Hitung Mundur")
      }
      OutlinedButton(
        onClick = {
          totalSeconds = (minutesInput.toIntOrNull() ?: 0) * 60
          isRunning = false
        },
        modifier = Modifier
          .weight(1f)
          .height(50.dp)
      ) {
        Text("Reset")
      }
    }
  }
}

// 54. World Clock & Timezones
@Composable
fun WorldClockToolView() {
  val zones = listOf(
    Pair("Jakarta (WIB)", "Asia/Jakarta"),
    Pair("Makassar / Bali (WITA)", "Asia/Makassar"),
    Pair("Jayapura (WIT)", "Asia/Jayapura"),
    Pair("Tokyo (JST)", "Asia/Tokyo"),
    Pair("London (GMT/BST)", "Europe/London"),
    Pair("New York (EST/EDT)", "America/New_York"),
    Pair("Dubai (GST)", "Asia/Dubai"),
    Pair("Sydney (AEST)", "Australia/Sydney")
  )

  val now = Date()

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    zones.forEach { (city, tzId) ->
      val sdf = SimpleDateFormat("HH:mm:ss - EEE, dd MMM", Locale("id", "ID")).apply {
        timeZone = TimeZone.getTimeZone(tzId)
      }
      CopyableResultBox(
        label = city,
        resultText = sdf.format(now),
        helperNote = "Zona Waktu: $tzId"
      )
    }
  }
}

// 55. Music Metronome
@Composable
fun MetronomeToolView(viewModel: OmniViewModel) {
  var bpm by remember { mutableIntStateOf(120) }
  var isPlaying by remember { mutableStateOf(false) }
  var beat by remember { mutableIntStateOf(1) }

  LaunchedEffect(isPlaying, bpm) {
    while (isPlaying) {
      val delayMs = (60000L / bpm).coerceAtLeast(100L)
      beat = (beat % 4) + 1
      viewModel.triggerHaptic(if (beat == 1) 40 else 15)
      delay(delayMs)
    }
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text(
      text = "$bpm BPM",
      style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Black)
    )

    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
      (1..4).forEach { b ->
        Box(
          modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(if (isPlaying && beat == b) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant),
          contentAlignment = Alignment.Center
        ) {
          Text("$b", fontWeight = FontWeight.Bold, color = if (isPlaying && beat == b) Color.White else MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }
    }

    Slider(
      value = bpm.toFloat(),
      onValueChange = { bpm = it.toInt() },
      valueRange = 40f..240f,
      steps = 199
    )

    FilledTonalButton(
      onClick = { isPlaying = !isPlaying },
      modifier = Modifier
        .fillMaxWidth()
        .height(52.dp)
    ) {
      Icon(if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = null)
      Spacer(modifier = Modifier.width(6.dp))
      Text(if (isPlaying) "Hentikan Metronom" else "Mulai Metronom", fontWeight = FontWeight.Bold)
    }
  }
}

// 56. Tap Tempo BPM Finder
@Composable
fun TapTempoToolView(viewModel: OmniViewModel) {
  val tapTimes = remember { mutableStateListOf<Long>() }
  var calculatedBpm by remember { mutableIntStateOf(0) }

  fun registerTap() {
    val now = System.currentTimeMillis()
    viewModel.triggerHaptic(20)
    tapTimes.add(now)
    if (tapTimes.size > 8) tapTimes.removeAt(0)

    if (tapTimes.size >= 2) {
      val intervals = tapTimes.zipWithNext { a, b -> b - a }
      val avgInterval = intervals.average()
      if (avgInterval in 200.0..3000.0) {
        calculatedBpm = (60000.0 / avgInterval).toInt()
      }
    }
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text(
      text = if (calculatedBpm > 0) "$calculatedBpm BPM" else "Ketuk Layar",
      style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Black)
    )

    FilledTonalButton(
      onClick = { registerTap() },
      modifier = Modifier
        .size(160.dp)
        .clip(CircleShape),
      shape = CircleShape
    ) {
      Text("TAP DISINI\nSESUAI LAGU", textAlign = androidx.compose.ui.text.style.TextAlign.Center, fontWeight = FontWeight.Bold)
    }

    OutlinedButton(onClick = {
      tapTimes.clear()
      calculatedBpm = 0
    }) {
      Text("Reset Hitungan")
    }
  }
}

// 57. Work Hours & Salary Calculator
@Composable
fun WorkHoursCalcToolView() {
  var hoursPerDay by remember { mutableStateOf("8") }
  var daysPerMonth by remember { mutableStateOf("22") }
  var hourlyRate by remember { mutableStateOf("50000") }

  val h = hoursPerDay.toDoubleOrNull() ?: 0.0
  val d = daysPerMonth.toDoubleOrNull() ?: 0.0
  val rate = hourlyRate.toDoubleOrNull() ?: 0.0

  val totalHours = h * d
  val totalSalary = totalHours * rate

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = hoursPerDay,
        onValueChange = { hoursPerDay = it },
        label = { Text("Jam/Hari") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = daysPerMonth,
        onValueChange = { daysPerMonth = it },
        label = { Text("Hari Kerja/Bln") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    OutlinedTextField(
      value = hourlyRate,
      onValueChange = { hourlyRate = it },
      label = { Text("Tarif Honor Per Jam (Rp)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(
      label = "Estimasi Gaji / Honor Bulanan",
      resultText = formatRupiah(totalSalary),
      helperNote = "Total Jam Kerja: ${formatNumber(totalHours)} Jam/Bulan"
    )
  }
}

// 58. HIIT / Tabata Interval Timer
@Composable
fun IntervalHiitToolView(viewModel: OmniViewModel) {
  var workSec by remember { mutableIntStateOf(20) }
  var restSec by remember { mutableIntStateOf(10) }
  var totalSets by remember { mutableIntStateOf(8) }

  var currentSet by remember { mutableIntStateOf(1) }
  var isWorkPhase by remember { mutableStateOf(true) }
  var phaseTimeLeft by remember { mutableIntStateOf(workSec) }
  var isRunning by remember { mutableStateOf(false) }

  LaunchedEffect(isRunning, phaseTimeLeft) {
    if (isRunning && phaseTimeLeft > 0) {
      delay(1000)
      phaseTimeLeft--
    } else if (isRunning && phaseTimeLeft == 0) {
      viewModel.triggerHaptic(60)
      if (isWorkPhase) {
        isWorkPhase = false
        phaseTimeLeft = restSec
      } else {
        if (currentSet < totalSets) {
          currentSet++
          isWorkPhase = true
          phaseTimeLeft = workSec
        } else {
          isRunning = false
        }
      }
    }
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Card(
      modifier = Modifier.fillMaxWidth(),
      colors = CardDefaults.cardColors(
        containerColor = if (isWorkPhase) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer
      ),
      shape = RoundedCornerShape(16.dp)
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Text("SET $currentSet DARI $totalSets", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = if (isWorkPhase) "WORK (LATIHAN)" else "REST (ISTIRAHAT)",
          style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold)
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
          text = "$phaseTimeLeft s",
          style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Black, fontFamily = FontFamily.Monospace)
        )
      }
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilledTonalButton(
        onClick = { isRunning = !isRunning },
        modifier = Modifier
          .weight(1f)
          .height(50.dp)
      ) {
        Text(if (isRunning) "Jeda" else "Mulai Workout")
      }
      OutlinedButton(
        onClick = {
          currentSet = 1
          isWorkPhase = true
          phaseTimeLeft = workSec
          isRunning = false
        },
        modifier = Modifier
          .weight(1f)
          .height(50.dp)
      ) {
        Text("Reset")
      }
    }
  }
}

// 59. Quick Scratchpad Notes
@Composable
fun ScratchpadNotesToolView(viewModel: OmniViewModel) {
  val notes by viewModel.notes.collectAsState()
  var newTitle by remember { mutableStateOf("") }
  var newContent by remember { mutableStateOf("") }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = newTitle,
      onValueChange = { newTitle = it },
      label = { Text("Judul Catatan") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    OutlinedTextField(
      value = newContent,
      onValueChange = { newContent = it },
      label = { Text("Isi Catatan Cepat...") },
      modifier = Modifier
        .fillMaxWidth()
        .height(110.dp),
      shape = RoundedCornerShape(12.dp)
    )

    Button(
      onClick = {
        if (newTitle.isNotBlank() || newContent.isNotBlank()) {
          viewModel.saveNote(title = newTitle.ifBlank { "Catatan Baru" }, content = newContent)
          newTitle = ""
          newContent = ""
        }
      },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    ) {
      Text("Simpan ke Catatan")
    }

    if (notes.isNotEmpty()) {
      Text("Catatan Tersimpan:", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
      notes.forEach { note ->
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(12.dp)
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(note.title, fontWeight = FontWeight.Bold)
              Text(note.content, style = MaterialTheme.typography.bodySmall)
            }
            IconButton(onClick = { viewModel.deleteNote(note.id) }) {
              Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = Color.Red.copy(alpha = 0.7f))
            }
          }
        }
      }
    }
  }
}

// 60. Task Checklist
@Composable
fun TaskChecklistToolView(viewModel: OmniViewModel) {
  val items by viewModel.checklist.collectAsState()
  var newItemText by remember { mutableStateOf("") }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = newItemText,
        onValueChange = { newItemText = it },
        label = { Text("Tambah item tugas...") },
        modifier = Modifier.weight(1f),
        shape = RoundedCornerShape(12.dp)
      )
      Button(
        onClick = {
          if (newItemText.isNotBlank()) {
            viewModel.addChecklistItem(newItemText)
            newItemText = ""
          }
        },
        modifier = Modifier.height(56.dp),
        shape = RoundedCornerShape(12.dp)
      ) {
        Icon(Icons.Default.Add, contentDescription = "Tambah")
      }
    }

    items.forEach { item ->
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp)
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Checkbox(
            checked = item.isDone,
            onCheckedChange = { viewModel.toggleChecklistItem(item) }
          )
          Text(
            text = item.text,
            modifier = Modifier.weight(1f),
            style = if (item.isDone) MaterialTheme.typography.bodyMedium.copy(textDecoration = TextDecoration.LineThrough) else MaterialTheme.typography.bodyMedium
          )
          IconButton(onClick = { viewModel.deleteChecklistItem(item.id) }) {
            Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = Color.Gray)
          }
        }
      }
    }

    if (items.any { it.isDone }) {
      OutlinedButton(
        onClick = { viewModel.clearCompletedChecklist() },
        modifier = Modifier.fillMaxWidth()
      ) {
        Text("Bersihkan Item Selesai")
      }
    }
  }
}

// 61. Daily Hydration Tracker
@Composable
fun HydrationTrackerToolView(viewModel: OmniViewModel) {
  var waterMl by remember { mutableIntStateOf(1000) }
  val targetMl = 2000

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text("Target Minum: $targetMl mL", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))

    Box(modifier = Modifier.size(180.dp), contentAlignment = Alignment.Center) {
      CircularProgressIndicator(
        progress = { (waterMl.toFloat() / targetMl).coerceIn(0f, 1f) },
        modifier = Modifier.size(170.dp),
        strokeWidth = 12.dp,
        color = Color(0xFF0EA5E9)
      )
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          "$waterMl mL",
          style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black, color = Color(0xFF0EA5E9))
        )
        Text("${(waterMl * 100 / targetMl)}% Tercapai", style = MaterialTheme.typography.bodySmall)
      }
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilledTonalButton(
        onClick = {
          waterMl += 250
          viewModel.triggerHaptic(20)
        },
        modifier = Modifier.weight(1f)
      ) {
        Text("+250 mL (1 Gelas)")
      }
      FilledTonalButton(
        onClick = {
          waterMl += 600
          viewModel.triggerHaptic(20)
        },
        modifier = Modifier.weight(1f)
      ) {
        Text("+600 mL (1 Botol)")
      }
    }

    OutlinedButton(onClick = { waterMl = 0 }) {
      Text("Reset Air Minum")
    }
  }
}

// 62. Habit Streak Tracker
@Composable
fun HabitStreakToolView(viewModel: OmniViewModel) {
  var streakCount by remember { mutableIntStateOf(5) }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text("🔥 Streak Kebiasaan", style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Black))
    Text("$streakCount Hari Berturut-turut", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))

    FilledTonalButton(
      onClick = {
        streakCount++
        viewModel.triggerHaptic(30)
      },
      modifier = Modifier
        .fillMaxWidth()
        .height(54.dp),
      shape = RoundedCornerShape(14.dp)
    ) {
      Text("✓ Selesaikan Hari Ini (+1 Streak)", fontWeight = FontWeight.Bold)
    }

    OutlinedButton(onClick = { streakCount = 0 }) {
      Text("Reset Streak")
    }
  }
}

// 63. Military Clock Converter
@Composable
fun MilitaryClockToolView() {
  var hour24 by remember { mutableStateOf("18:30") }
  val parts = hour24.split(":")
  val h = parts.getOrNull(0)?.toIntOrNull() ?: 0
  val m = parts.getOrNull(1)?.toIntOrNull() ?: 0

  val ampm = if (h >= 12) "PM" else "AM"
  val h12 = if (h % 12 == 0) 12 else h % 12
  val militaryCode = String.format("%02d%02d Hours", h, m)

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = hour24,
      onValueChange = { hour24 = it },
      label = { Text("Jam 24H (HH:MM)") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "Format Standar 12-Jam (AM/PM)", resultText = String.format("%02d:%02d %s", h12, m, ampm))
    CopyableResultBox(label = "Format Militer", resultText = militaryCode)
  }
}

// 64. Working Days Calculator
@Composable
fun WorkingDaysToolView() {
  var daysCount by remember { mutableStateOf("30") }
  val total = daysCount.toIntOrNull() ?: 30
  val weekends = (total / 7) * 2
  val workDays = total - weekends

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = daysCount,
      onValueChange = { daysCount = it },
      label = { Text("Jumlah Total Hari Kalender") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "Hari Kerja Efektif (Senin - Jumat)", resultText = "$workDays Hari Kerja")
    CopyableResultBox(label = "Hari Libur / Akhir Pekan", resultText = "$weekends Hari Weekend")
  }
}
