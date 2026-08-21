package com.example.ui.tools

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CopyableResultBox
import com.example.viewmodel.OmniViewModel
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.math.log10
import kotlin.math.roundToInt

// 91. BMI Calculator
@Composable
fun BmiCalculatorToolView() {
  var weightKg by remember { mutableStateOf("68") }
  var heightCm by remember { mutableStateOf("172") }

  val w = weightKg.toDoubleOrNull() ?: 0.0
  val h = (heightCm.toDoubleOrNull() ?: 0.0) / 100.0

  val bmi = if (h > 0) w / (h * h) else 0.0

  val (status, color) = when {
    bmi < 18.5 -> Pair("Kurus (Underweight)", Color(0xFF3B82F6))
    bmi in 18.5..24.9 -> Pair("Ideal / Normal (Healthy)", Color(0xFF10B981))
    bmi in 25.0..29.9 -> Pair("Kelebihan Berat Badan (Overweight)", Color(0xFFF59E0B))
    else -> Pair("Obesitas (Obese)", Color(0xFFEF4444))
  }

  val idealMin = 18.5 * (h * h)
  val idealMax = 24.9 * (h * h)

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = weightKg,
        onValueChange = { weightKg = it },
        label = { Text("Berat Badan (kg)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = heightCm,
        onValueChange = { heightCm = it },
        label = { Text("Tinggi Badan (cm)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    CopyableResultBox(
      label = "Indeks Massa Tubuh (BMI)",
      resultText = "${String.format(Locale.US, "%.1f", bmi)} - $status",
      helperNote = "Rentang Berat Ideal untuk Tinggi ${heightCm}cm: ${formatNumber(idealMin)} kg - ${formatNumber(idealMax)} kg"
    )
  }
}

// 92. BMR & TDEE Calorie Calculator
@Composable
fun BmrTdeeCalculatorToolView() {
  var isMale by remember { mutableStateOf(true) }
  var ageStr by remember { mutableStateOf("25") }
  var weightStr by remember { mutableStateOf("70") }
  var heightStr by remember { mutableStateOf("175") }
  var activityIdx by remember { mutableIntStateOf(1) } // 0=Sedentary, 1=Light, 2=Moderate, 3=Heavy

  val age = ageStr.toDoubleOrNull() ?: 25.0
  val w = weightStr.toDoubleOrNull() ?: 70.0
  val h = heightStr.toDoubleOrNull() ?: 175.0

  // Mifflin-St Jeor Formula
  val bmr = if (isMale) {
    (10 * w) + (6.25 * h) - (5 * age) + 5
  } else {
    (10 * w) + (6.25 * h) - (5 * age) - 161
  }

  val multipliers = listOf(1.2, 1.375, 1.55, 1.725)
  val tdee = bmr * multipliers[activityIdx]

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilledTonalButton(
        onClick = { isMale = true },
        modifier = Modifier.weight(1f),
        colors = if (isMale) ButtonDefaults.filledTonalButtonColors(containerColor = MaterialTheme.colorScheme.primaryContainer) else ButtonDefaults.filledTonalButtonColors()
      ) {
        Text("Pria ♂")
      }
      FilledTonalButton(
        onClick = { isMale = false },
        modifier = Modifier.weight(1f),
        colors = if (!isMale) ButtonDefaults.filledTonalButtonColors(containerColor = MaterialTheme.colorScheme.primaryContainer) else ButtonDefaults.filledTonalButtonColors()
      ) {
        Text("Wanita ♀")
      }
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = ageStr,
        onValueChange = { ageStr = it },
        label = { Text("Usia") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = weightStr,
        onValueChange = { weightStr = it },
        label = { Text("Berat (kg)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = heightStr,
        onValueChange = { heightStr = it },
        label = { Text("Tinggi (cm)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    Text("Tingkat Aktivitas Harian:", fontWeight = FontWeight.Bold)
    val actNames = listOf("Jarang Olahraga", "1-3x/minggu", "3-5x/minggu", "Olahraga Berat")
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
      actNames.forEachIndexed { idx, label ->
        OutlinedButton(
          onClick = { activityIdx = idx },
          modifier = Modifier.weight(1f),
          colors = if (activityIdx == idx) ButtonDefaults.outlinedButtonColors(containerColor = MaterialTheme.colorScheme.primaryContainer) else ButtonDefaults.outlinedButtonColors()
        ) {
          Text(label, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
      }
    }

    CopyableResultBox(label = "BMR (Metabolisme Dasar Diam)", resultText = "${bmr.roundToInt()} kkal / hari")
    CopyableResultBox(
      label = "TDEE (Kebutuhan Kalori Harian)",
      resultText = "${tdee.roundToInt()} kkal / hari",
      helperNote = "Target Defisit Turun BB: ${(tdee - 500).roundToInt()} kkal | Surplus Tambah BB: ${(tdee + 400).roundToInt()} kkal"
    )
  }
}

// 93. Body Fat Navy Method
@Composable
fun BodyFatCalculatorToolView() {
  var waistCm by remember { mutableStateOf("84") }
  var neckCm by remember { mutableStateOf("38") }
  var heightCm by remember { mutableStateOf("175") }

  val waist = waistCm.toDoubleOrNull() ?: 84.0
  val neck = neckCm.toDoubleOrNull() ?: 38.0
  val h = heightCm.toDoubleOrNull() ?: 175.0

  val bodyFat = (495.0 / (1.0324 - 0.19077 * log10(waist - neck) + 0.15456 * log10(h))) - 450.0

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = waistCm,
        onValueChange = { waistCm = it },
        label = { Text("Lingkar Pinggang (cm)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = neckCm,
        onValueChange = { neckCm = it },
        label = { Text("Lingkar Leher (cm)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    CopyableResultBox(
      label = "Estimasi Persentase Lemak Tubuh",
      resultText = "${String.format(Locale.US, "%.1f", bodyFat.coerceIn(5.0, 50.0))}%",
      helperNote = "Dihitung menggunakan US Navy Body Fat Formula."
    )
  }
}

// 94. Ideal Weight Calculator
@Composable
fun IdealWeightToolView() {
  var heightCm by remember { mutableStateOf("170") }
  val h = heightCm.toDoubleOrNull() ?: 170.0
  val inchesOver5ft = ((h / 2.54) - 60.0).coerceAtLeast(0.0)

  val devineMale = 50.0 + (2.3 * inchesOver5ft)
  val devineFemale = 45.5 + (2.3 * inchesOver5ft)
  val robinsonMale = 52.0 + (1.9 * inchesOver5ft)

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = heightCm,
      onValueChange = { heightCm = it },
      label = { Text("Tinggi Badan (cm)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "Formula Devine (Pria)", resultText = "${formatNumber(devineMale)} kg")
    CopyableResultBox(label = "Formula Devine (Wanita)", resultText = "${formatNumber(devineFemale)} kg")
    CopyableResultBox(label = "Formula Robinson", resultText = "${formatNumber(robinsonMale)} kg")
  }
}

// 95. Heart Rate Training Zones
@Composable
fun HeartRateZonesToolView() {
  var ageStr by remember { mutableStateOf("25") }
  val age = ageStr.toDoubleOrNull() ?: 25.0
  val maxHr = 220.0 - age

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    OutlinedTextField(
      value = ageStr,
      onValueChange = { ageStr = it },
      label = { Text("Usia Anda (Tahun)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "Detak Jantung Maksimal (Max HR)", resultText = "${maxHr.roundToInt()} BPM")
    CopyableResultBox(label = "Zone 2 (Pembakaran Lemak 60-70%)", resultText = "${(maxHr * 0.6).roundToInt()} - ${(maxHr * 0.7).roundToInt()} BPM")
    CopyableResultBox(label = "Zone 3 (Aerobic Cardio 70-80%)", resultText = "${(maxHr * 0.7).roundToInt()} - ${(maxHr * 0.8).roundToInt()} BPM")
    CopyableResultBox(label = "Zone 4 (Anaerobic Threshold 80-90%)", resultText = "${(maxHr * 0.8).roundToInt()} - ${(maxHr * 0.9).roundToInt()} BPM")
  }
}

// 96. Water Intake Calculator
@Composable
fun WaterIntakeToolView() {
  var weightKg by remember { mutableStateOf("65") }
  var workoutMins by remember { mutableStateOf("30") }

  val w = weightKg.toDoubleOrNull() ?: 65.0
  val mins = workoutMins.toDoubleOrNull() ?: 30.0

  val baseMl = w * 35.0
  val workoutAddMl = (mins / 30.0) * 350.0
  val totalWaterLiters = (baseMl + workoutAddMl) / 1000.0

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = weightKg,
        onValueChange = { weightKg = it },
        label = { Text("Berat Badan (kg)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = workoutMins,
        onValueChange = { workoutMins = it },
        label = { Text("Olahraga (Menit)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    CopyableResultBox(
      label = "Kebutuhan Air Harian yang Dianjurkan",
      resultText = "${String.format(Locale.US, "%.2f", totalWaterLiters)} Liter",
      helperNote = "Setara dengan ${(totalWaterLiters * 1000 / 250).roundToInt()} gelas air berukuran 250mL"
    )
  }
}

// 97. Calorie Burn by Activity
@Composable
fun CalorieBurnToolView() {
  var weightKg by remember { mutableStateOf("65") }
  var durationMin by remember { mutableStateOf("45") }

  val w = weightKg.toDoubleOrNull() ?: 65.0
  val mins = durationMin.toDoubleOrNull() ?: 45.0

  // MET values: Running=9.8, Cycling=7.5, Swimming=8.0, Walking=3.5
  val runCal = (9.8 * 3.5 * w / 200.0) * mins
  val cycleCal = (7.5 * 3.5 * w / 200.0) * mins
  val swimCal = (8.0 * 3.5 * w / 200.0) * mins
  val walkCal = (3.5 * 3.5 * w / 200.0) * mins

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = weightKg,
        onValueChange = { weightKg = it },
        label = { Text("Berat (kg)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = durationMin,
        onValueChange = { durationMin = it },
        label = { Text("Durasi (Menit)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    CopyableResultBox(label = "Lari (Running 9 km/h)", resultText = "${runCal.roundToInt()} kkal")
    CopyableResultBox(label = "Berenang (Swimming)", resultText = "${swimCal.roundToInt()} kkal")
    CopyableResultBox(label = "Bersepeda (Cycling)", resultText = "${cycleCal.roundToInt()} kkal")
    CopyableResultBox(label = "Jalan Santai (Walking)", resultText = "${walkCal.roundToInt()} kkal")
  }
}

// 98. Macro Nutrient Split
@Composable
fun MacroSplitToolView() {
  var targetCals by remember { mutableStateOf("2000") }
  val cals = targetCals.toDoubleOrNull() ?: 2000.0

  // Balanced 40% Carb, 30% Protein, 30% Fat
  val carbGrams = (cals * 0.40) / 4.0
  val proteinGrams = (cals * 0.30) / 4.0
  val fatGrams = (cals * 0.30) / 9.0

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = targetCals,
      onValueChange = { targetCals = it },
      label = { Text("Target Kalori Harian (kkal)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      CopyableResultBox(label = "Karbohidrat (40%)", resultText = "${carbGrams.roundToInt()} g", modifier = Modifier.weight(1f))
      CopyableResultBox(label = "Protein (30%)", resultText = "${proteinGrams.roundToInt()} g", modifier = Modifier.weight(1f))
    }
    CopyableResultBox(label = "Lemak Sehat (30%)", resultText = "${fatGrams.roundToInt()} g")
  }
}

// 99. Sleep Cycles Calculator
@Composable
fun SleepCyclesToolView() {
  val now = Calendar.getInstance()
  val times = listOf(3, 4, 5, 6).map { cycles ->
    val cal = Calendar.getInstance().apply {
      add(Calendar.MINUTE, 15 + (cycles * 90))
    }
    Pair(cycles, SimpleDateFormat("HH:mm", Locale("id", "ID")).format(cal.time))
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    Text("Jika Anda Tidur Sekarang, Bangunlah Pada Jam:", fontWeight = FontWeight.Bold)

    times.forEach { (cycles, timeStr) ->
      CopyableResultBox(
        label = "$cycles Siklus Tidur (${(cycles * 1.5)} Jam Tidur)",
        resultText = "Pukul $timeStr",
        helperNote = if (cycles >= 5) "✓ Sangat Direkomendasikan untuk Kebugaran Maksimal" else null
      )
    }
  }
}

// 100. Pregnancy Due Date
@Composable
fun PregnancyDueToolView() {
  val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 280) }
  val dueStr = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale("id", "ID")).format(cal.time)

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    CopyableResultBox(
      label = "Estimasi Hari Perkiraan Lahir (HPL)",
      resultText = dueStr,
      helperNote = "Berdasarkan Hukum Naegele (280 hari dari Hari Pertama Haid Terakhir)"
    )
  }
}

// 101. Blood Donor Compatibility
@Composable
fun BloodDonorToolView() {
  var bloodTypeIdx by remember { mutableIntStateOf(0) }
  val bloodTypes = listOf("O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+")

  val selected = bloodTypes[bloodTypeIdx]
  val canDonateTo = when (selected) {
    "O-" -> "Semua Golongan Darah (Donor Universal)"
    "O+" -> "O+, A+, B+, AB+"
    "A-" -> "A-, A+, AB-, AB+"
    "A+" -> "A+, AB+"
    "B-" -> "B-, B+, AB-, AB+"
    "B+" -> "B+, AB+"
    "AB-" -> "AB-, AB+"
    else -> "AB+ Saja"
  }

  val canReceiveFrom = when (selected) {
    "O-" -> "O- Saja"
    "O+" -> "O-, O+"
    "A-" -> "O-, A-"
    "A+" -> "O-, O+, A-, A+"
    "B-" -> "O-, B-"
    "B+" -> "O-, O+, B-, B+"
    "AB-" -> "O-, A-, B-, AB-"
    else -> "Semua Golongan Darah (Resipien Universal)"
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Text("Pilih Golongan Darah Anda:", fontWeight = FontWeight.Bold)

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
      bloodTypes.take(4).forEachIndexed { idx, bt ->
        OutlinedButton(
          onClick = { bloodTypeIdx = idx },
          modifier = Modifier.weight(1f),
          colors = if (bloodTypeIdx == idx) ButtonDefaults.outlinedButtonColors(containerColor = MaterialTheme.colorScheme.primaryContainer) else ButtonDefaults.outlinedButtonColors()
        ) {
          Text(bt)
        }
      }
    }
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
      bloodTypes.drop(4).forEachIndexed { idx, bt ->
        val actualIdx = idx + 4
        OutlinedButton(
          onClick = { bloodTypeIdx = actualIdx },
          modifier = Modifier.weight(1f),
          colors = if (bloodTypeIdx == actualIdx) ButtonDefaults.outlinedButtonColors(containerColor = MaterialTheme.colorScheme.primaryContainer) else ButtonDefaults.outlinedButtonColors()
        ) {
          Text(bt)
        }
      }
    }

    CopyableResultBox(label = "Bisa Mendonorkan Darah Ke", resultText = canDonateTo)
    CopyableResultBox(label = "Bisa Menerima Darah Dari", resultText = canReceiveFrom)
  }
}

// 102. Breathing Bubble (Relaxation & Pranayama)
@Composable
fun BreathingBubbleToolView(viewModel: OmniViewModel) {
  var isBreathing by remember { mutableStateOf(false) }
  var phaseText by remember { mutableStateOf("Tarik Napas...") }
  var targetScale by remember { mutableFloatStateOf(1.0f) }

  val scale by animateFloatAsState(
    targetValue = targetScale,
    animationSpec = tween(durationMillis = 4000),
    label = "breathScale"
  )

  LaunchedEffect(isBreathing) {
    while (isBreathing) {
      phaseText = "Tarik Napas Perlahan (Inhale)..."
      targetScale = 1.6f
      viewModel.triggerHaptic(20)
      delay(4000)

      phaseText = "Tahan Napas (Hold)..."
      viewModel.triggerHaptic(10)
      delay(4000)

      phaseText = "Hembuskan Napas (Exhale)..."
      targetScale = 0.8f
      viewModel.triggerHaptic(20)
      delay(4000)

      phaseText = "Tenang & Rileks (Rest)..."
      viewModel.triggerHaptic(10)
      delay(4000)
    }
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(20.dp)
  ) {
    Text(phaseText, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))

    Box(
      modifier = Modifier
        .size(180.dp)
        .scale(if (isBreathing) scale else 1.0f)
        .clip(CircleShape)
        .background(
          Brush.radialGradient(listOf(Color(0xFF38BDF8), Color(0xFF6366F1)))
        ),
      contentAlignment = Alignment.Center
    ) {
      Text(
        text = if (isBreathing) "🧘" else "Mulai",
        fontSize = 36.sp
      )
    }

    FilledTonalButton(
      onClick = { isBreathing = !isBreathing },
      modifier = Modifier
        .fillMaxWidth()
        .height(52.dp),
      shape = RoundedCornerShape(14.dp)
    ) {
      Text(if (isBreathing) "Hentikan Latihan Pernapasan" else "Mulai Latihan Relaksasi Kotak (4-4-4-4)")
    }
  }
}
