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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CopyableResultBox
import com.example.viewmodel.OmniViewModel
import java.security.SecureRandom
import java.util.UUID
import kotlin.random.Random

// 103. Dice Roller (D6, D20, etc.)
@Composable
fun DiceRollerToolView(viewModel: OmniViewModel) {
  var diceSides by remember { mutableIntStateOf(6) }
  var diceCount by remember { mutableIntStateOf(2) }
  var rolledValues by remember { mutableStateOf(listOf(4, 5)) }

  fun roll() {
    viewModel.triggerHaptic(40)
    rolledValues = List(diceCount) { Random.nextInt(1, diceSides + 1) }
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
      listOf(4, 6, 8, 10, 12, 20, 100).forEach { sides ->
        OutlinedButton(
          onClick = {
            diceSides = sides
            roll()
          },
          modifier = Modifier.weight(1f),
          colors = if (diceSides == sides) ButtonDefaults.outlinedButtonColors(containerColor = MaterialTheme.colorScheme.primaryContainer) else ButtonDefaults.outlinedButtonColors()
        ) {
          Text("D$sides", style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
      }
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.Center,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text("Jumlah Dadu:", fontWeight = FontWeight.Bold)
      IconButton(onClick = { if (diceCount > 1) diceCount-- }) { Icon(Icons.Default.Remove, contentDescription = null) }
      Text("$diceCount Dadu", fontWeight = FontWeight.Black)
      IconButton(onClick = { if (diceCount < 6) diceCount++ }) { Icon(Icons.Default.Add, contentDescription = null) }
    }

    // Dice View
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.Center
    ) {
      rolledValues.forEach { v ->
        Card(
          modifier = Modifier
            .padding(6.dp)
            .size(64.dp),
          shape = RoundedCornerShape(14.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
          Box(modifier = Modifier.fillMaxWidth().height(64.dp), contentAlignment = Alignment.Center) {
            Text("$v", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black))
          }
        }
      }
    }

    Text("Total Jumlah: ${rolledValues.sum()}", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold))

    FilledTonalButton(
      onClick = { roll() },
      modifier = Modifier
        .fillMaxWidth()
        .height(52.dp),
      shape = RoundedCornerShape(14.dp)
    ) {
      Icon(Icons.Default.Casino, contentDescription = null)
      Spacer(modifier = Modifier.width(6.dp))
      Text("Kocok Dadu Sekarang!", fontWeight = FontWeight.Bold)
    }
  }
}

// 104. Coin Flipper
@Composable
fun CoinFlipperToolView(viewModel: OmniViewModel) {
  var result by remember { mutableStateOf("GAMBAR") }
  var headsCount by remember { mutableIntStateOf(0) }
  var tailsCount by remember { mutableIntStateOf(0) }

  fun flip() {
    viewModel.triggerHaptic(30)
    val isHeads = Random.nextBoolean()
    if (isHeads) {
      result = "ANGKA"
      headsCount++
    } else {
      result = "GAMBAR"
      tailsCount++
    }
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Box(
      modifier = Modifier
        .size(150.dp)
        .clip(CircleShape)
        .background(Color(0xFFF59E0B))
        .border(6.dp, Color(0xFFD97706), CircleShape)
        .clickable { flip() },
      contentAlignment = Alignment.Center
    ) {
      Text(
        text = if (result == "ANGKA") "🪙\nANGKA" else "👑\nGAMBAR",
        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
        fontWeight = FontWeight.Black,
        color = Color.White,
        fontSize = 20.sp
      )
    }

    Text("Hasil Lemparan: $result", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold))

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      CopyableResultBox(label = "Statistik Angka", resultText = "$headsCount Kali", modifier = Modifier.weight(1f))
      CopyableResultBox(label = "Statistik Gambar", resultText = "$tailsCount Kali", modifier = Modifier.weight(1f))
    }

    FilledTonalButton(
      onClick = { flip() },
      modifier = Modifier
        .fillMaxWidth()
        .height(50.dp)
    ) {
      Text("Lempar Koin", fontWeight = FontWeight.Bold)
    }
  }
}

// 105. Random Number Generator
@Composable
fun RandomNumberGenToolView() {
  var minStr by remember { mutableStateOf("1") }
  var maxStr by remember { mutableStateOf("100") }
  var countStr by remember { mutableStateOf("5") }
  var allowDuplicates by remember { mutableStateOf(false) }
  var generatedList by remember { mutableStateOf(listOf<Int>()) }

  fun generate() {
    val min = minStr.toIntOrNull() ?: 1
    val max = maxStr.toIntOrNull() ?: 100
    val count = (countStr.toIntOrNull() ?: 1).coerceIn(1, 100)

    if (min < max) {
      if (allowDuplicates) {
        generatedList = List(count) { Random.nextInt(min, max + 1) }
      } else {
        val pool = (min..max).toList().shuffled()
        generatedList = pool.take(count)
      }
    }
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = minStr,
        onValueChange = { minStr = it },
        label = { Text("Nilai Min") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = maxStr,
        onValueChange = { maxStr = it },
        label = { Text("Nilai Max") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = countStr,
        onValueChange = { countStr = it },
        label = { Text("Jumlah") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    Row(verticalAlignment = Alignment.CenterVertically) {
      Checkbox(checked = allowDuplicates, onCheckedChange = { allowDuplicates = it })
      Text("Bolehkan Angka Kembar (Duplikat)")
    }

    Button(
      onClick = { generate() },
      modifier = Modifier
        .fillMaxWidth()
        .height(50.dp),
      shape = RoundedCornerShape(12.dp)
    ) {
      Text("Hasilkan Angka Acak")
    }

    if (generatedList.isNotEmpty()) {
      CopyableResultBox(
        label = "Hasil Angka Acak",
        resultText = generatedList.joinToString(", ")
      )
    }
  }
}

// 106. Secure Password Generator
@Composable
fun PasswordGenToolView() {
  var length by remember { mutableIntStateOf(16) }
  var includeUpper by remember { mutableStateOf(true) }
  var includeLower by remember { mutableStateOf(true) }
  var includeNumbers by remember { mutableStateOf(true) }
  var includeSymbols by remember { mutableStateOf(true) }
  var password by remember { mutableStateOf("") }

  fun generatePassword() {
    var chars = ""
    if (includeUpper) chars += "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    if (includeLower) chars += "abcdefghijklmnopqrstuvwxyz"
    if (includeNumbers) chars += "0123456789"
    if (includeSymbols) chars += "!@#$%^&*()_+-=[]{}|;:,.<>?"

    if (chars.isNotEmpty()) {
      val rng = SecureRandom()
      password = (1..length).map { chars[rng.nextInt(chars.length)] }.joinToString("")
    }
  }

  LaunchedEffect(Unit) {
    generatePassword()
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    CopyableResultBox(
      label = "Kata Sandi yang Dihasilkan",
      resultText = password,
      helperNote = "Kekuatan: ${if (length >= 16) "Sangat Kuat (Kriptografis)" else if (length >= 12) "Kuat" else "Sedang"}"
    )

    Column {
      Text("Panjang Password: $length Karakter", fontWeight = FontWeight.Bold)
      Slider(value = length.toFloat(), onValueChange = { length = it.toInt() }, valueRange = 8f..32f, steps = 23)
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = includeUpper, onCheckedChange = { includeUpper = it })
        Text("A-Z")
      }
      Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = includeLower, onCheckedChange = { includeLower = it })
        Text("a-z")
      }
    }
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = includeNumbers, onCheckedChange = { includeNumbers = it })
        Text("0-9")
      }
      Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = includeSymbols, onCheckedChange = { includeSymbols = it })
        Text("!@#$")
      }
    }

    FilledTonalButton(
      onClick = { generatePassword() },
      modifier = Modifier
        .fillMaxWidth()
        .height(50.dp)
    ) {
      Icon(Icons.Default.Refresh, contentDescription = null)
      Spacer(modifier = Modifier.width(6.dp))
      Text("Buat Password Baru")
    }
  }
}

// 107. Decision Maker Wheel
@Composable
fun DecisionWheelToolView(viewModel: OmniViewModel) {
  var optionsText by remember { mutableStateOf("Nasi Padang\nMie Ayam\nBakso Sapi\nSoto Betawi\nBurger") }
  var chosen by remember { mutableStateOf("") }

  fun decide() {
    viewModel.triggerHaptic(40)
    val list = optionsText.lines().map { it.trim() }.filter { it.isNotBlank() }
    if (list.isNotEmpty()) {
      chosen = list.random()
    }
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = optionsText,
      onValueChange = { optionsText = it },
      label = { Text("Daftar Pilihan (1 Opsi Per Baris)") },
      modifier = Modifier
        .fillMaxWidth()
        .height(130.dp),
      shape = RoundedCornerShape(12.dp)
    )

    FilledTonalButton(
      onClick = { decide() },
      modifier = Modifier
        .fillMaxWidth()
        .height(52.dp),
      shape = RoundedCornerShape(14.dp)
    ) {
      Text("🎲 Pilihkan Keputusan Untukku!", fontWeight = FontWeight.Bold)
    }

    if (chosen.isNotEmpty()) {
      CopyableResultBox(
        label = "Pilihan Terbaik Terpilih",
        resultText = "🎉 $chosen",
        helperNote = "Keputusan acak tidak memihak."
      )
    }
  }
}

// 108. Rock Paper Scissors
@Composable
fun RockPaperScissorsToolView(viewModel: OmniViewModel) {
  val choices = listOf("Batu ✊", "Kertas ✋", "Gunting ✌️")
  var playerChoice by remember { mutableStateOf("") }
  var aiChoice by remember { mutableStateOf("") }
  var outcome by remember { mutableStateOf("Silakan Pilih Jurus Anda!") }
  var scorePlayer by remember { mutableIntStateOf(0) }
  var scoreAi by remember { mutableIntStateOf(0) }

  fun play(player: String) {
    viewModel.triggerHaptic(25)
    playerChoice = player
    val ai = choices.random()
    aiChoice = ai

    if (player == ai) {
      outcome = "SERI! 🤝"
    } else if (
      (player.contains("Batu") && ai.contains("Gunting")) ||
      (player.contains("Kertas") && ai.contains("Batu")) ||
      (player.contains("Gunting") && ai.contains("Kertas"))
    ) {
      outcome = "KAMU MENANG! 🎉"
      scorePlayer++
    } else {
      outcome = "AI MENANG! 🤖"
      scoreAi++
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
      text = "Skor: Kamu $scorePlayer - $scoreAi Bot",
      style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
    )

    Text(outcome, style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.primary))

    if (playerChoice.isNotEmpty()) {
      Text("Kamu: $playerChoice vs Bot: $aiChoice", style = MaterialTheme.typography.bodyMedium)
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      choices.forEach { c ->
        FilledTonalButton(
          onClick = { play(c) },
          modifier = Modifier
            .weight(1f)
            .height(56.dp)
        ) {
          Text(c, style = MaterialTheme.typography.labelSmall)
        }
      }
    }
  }
}

// 109. UUID v4 Generator
@Composable
fun UuidGeneratorToolView() {
  var count by remember { mutableIntStateOf(3) }
  var generatedUuids by remember { mutableStateOf(listOf<String>()) }

  fun generate() {
    generatedUuids = List(count) { UUID.randomUUID().toString() }
  }

  LaunchedEffect(Unit) { generate() }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      listOf(1, 3, 5, 10).forEach { c ->
        OutlinedButton(
          onClick = {
            count = c
            generate()
          },
          modifier = Modifier.weight(1f)
        ) {
          Text("$c UUID")
        }
      }
    }

    CopyableResultBox(
      label = "Generated UUID v4",
      resultText = generatedUuids.joinToString("\n")
    )
  }
}

// 110. Digital Tally Counter & Tasbih
@Composable
fun TallyCounterToolView(viewModel: OmniViewModel) {
  var count by remember { mutableIntStateOf(0) }
  var targetGoal by remember { mutableIntStateOf(33) }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text("Target Putaran: $targetGoal Kali", style = MaterialTheme.typography.bodyMedium)

    Box(
      modifier = Modifier
        .size(180.dp)
        .clip(CircleShape)
        .background(MaterialTheme.colorScheme.primaryContainer)
        .clickable {
          count++
          viewModel.triggerHaptic(20)
          if (count % targetGoal == 0) {
            viewModel.triggerHaptic(80)
          }
        },
      contentAlignment = Alignment.Center
    ) {
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = "$count",
          style = MaterialTheme.typography.displayLarge.copy(fontWeight = FontWeight.Black)
        )
        Text("KETUK UNTUK +1", style = MaterialTheme.typography.labelSmall)
      }
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      listOf(33, 99, 100, 1000).forEach { goal ->
        OutlinedButton(
          onClick = { targetGoal = goal },
          modifier = Modifier.weight(1f)
        ) {
          Text("$goal")
        }
      }
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedButton(
        onClick = { if (count > 0) count-- },
        modifier = Modifier.weight(1f)
      ) {
        Text("-1 Kurang")
      }
      OutlinedButton(
        onClick = { count = 0 },
        modifier = Modifier.weight(1f)
      ) {
        Text("Reset Hitungan")
      }
    }
  }
}

// 111. List Shuffler & Team Splitter
@Composable
fun ListShufflerToolView() {
  var itemsText by remember { mutableStateOf("Budi\nAndi\nSiti\nRina\nDewi\nFajar\nDoni\nPutri") }
  var shuffledList by remember { mutableStateOf(listOf<String>()) }
  var teamsCount by remember { mutableIntStateOf(2) }

  fun shuffle() {
    val items = itemsText.lines().map { it.trim() }.filter { it.isNotBlank() }
    shuffledList = items.shuffled()
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = itemsText,
      onValueChange = { itemsText = it },
      label = { Text("Daftar Nama / Item (1 per baris)") },
      modifier = Modifier
        .fillMaxWidth()
        .height(130.dp),
      shape = RoundedCornerShape(12.dp)
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      listOf(2, 3, 4).forEach { t ->
        OutlinedButton(
          onClick = {
            teamsCount = t
            shuffle()
          },
          modifier = Modifier.weight(1f)
        ) {
          Text("$t Kelompok")
        }
      }
    }

    FilledTonalButton(
      onClick = { shuffle() },
      modifier = Modifier
        .fillMaxWidth()
        .height(50.dp)
    ) {
      Text("Kocok & Bagi Tim Sekarang", fontWeight = FontWeight.Bold)
    }

    if (shuffledList.isNotEmpty()) {
      val teams = (0 until teamsCount).map { i ->
        val memberList = shuffledList.filterIndexed { index, _ -> index % teamsCount == i }
        "Tim ${i + 1}:\n" + memberList.joinToString(", ")
      }.joinToString("\n\n")

      CopyableResultBox(label = "Hasil Pembagian Tim Acak", resultText = teams)
    }
  }
}

// 112. Card Picker
@Composable
fun CardPickerToolView(viewModel: OmniViewModel) {
  val suits = listOf("♠ Sekop", "♥ Hati", "♦ Wajik", "♣ Keriting")
  val ranks = listOf("A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K")

  var drawnCard by remember { mutableStateOf("♠ As (A)") }

  fun draw() {
    viewModel.triggerHaptic(30)
    val s = suits.random()
    val r = ranks.random()
    drawnCard = "$s - $r"
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Card(
      modifier = Modifier
        .size(width = 160.dp, height = 230.dp),
      shape = RoundedCornerShape(16.dp),
      colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
      Box(modifier = Modifier.fillMaxWidth().height(230.dp), contentAlignment = Alignment.Center) {
        Text(
          text = drawnCard,
          style = MaterialTheme.typography.headlineSmall.copy(
            fontWeight = FontWeight.Black,
            color = if (drawnCard.contains("♥") || drawnCard.contains("♦")) Color.Red else Color.Black
          ),
          textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
      }
    }

    FilledTonalButton(
      onClick = { draw() },
      modifier = Modifier
        .fillMaxWidth()
        .height(52.dp)
    ) {
      Text("Ambil 1 Kartu Acak (Draw Card)", fontWeight = FontWeight.Bold)
    }
  }
}
