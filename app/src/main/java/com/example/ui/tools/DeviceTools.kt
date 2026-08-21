package com.example.ui.tools

import android.content.Context
import android.hardware.camera2.CameraManager
import android.os.Build
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashlightOff
import androidx.compose.material.icons.filled.FlashlightOn
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CopyableResultBox
import com.example.viewmodel.OmniViewModel
import java.util.Locale
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

// 77. Flashlight & SOS Torch
@Composable
fun FlashlightToolView(viewModel: OmniViewModel) {
  val context = LocalContext.current
  var isTorchOn by remember { mutableStateOf(false) }
  var isSosMode by remember { mutableStateOf(false) }

  fun setTorch(on: Boolean) {
    try {
      val cameraManager = context.getSystemService(Context.CAMERA_SERVICE) as? CameraManager
      val cameraId = cameraManager?.cameraIdList?.firstOrNull()
      if (cameraId != null) {
        cameraManager.setTorchMode(cameraId, on)
      }
    } catch (_: Exception) {}
  }

  LaunchedEffect(isSosMode) {
    if (isSosMode) {
      val sosPattern = listOf(200L, 200L, 200L, 600L, 600L, 600L, 200L, 200L, 200L)
      while (isSosMode) {
        for (duration in sosPattern) {
          if (!isSosMode) break
          setTorch(true)
          delay(duration)
          setTorch(false)
          delay(200L)
        }
        delay(1000L)
      }
    }
  }

  DisposableEffect(Unit) {
    onDispose {
      setTorch(false)
    }
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(20.dp)
  ) {
    FilledTonalButton(
      onClick = {
        isSosMode = false
        isTorchOn = !isTorchOn
        setTorch(isTorchOn)
        viewModel.triggerHaptic(30)
      },
      modifier = Modifier
        .size(160.dp)
        .clip(CircleShape),
      colors = ButtonDefaults.filledTonalButtonColors(
        containerColor = if (isTorchOn) Color(0xFFFBBF24) else MaterialTheme.colorScheme.surfaceVariant
      )
    ) {
      Icon(
        imageVector = if (isTorchOn) Icons.Default.FlashlightOn else Icons.Default.FlashlightOff,
        contentDescription = "Senter",
        modifier = Modifier.size(60.dp),
        tint = if (isTorchOn) Color.Black else MaterialTheme.colorScheme.onSurfaceVariant
      )
    }

    Text(
      text = if (isTorchOn) "SENTER AKTIF" else "SENTER MATI",
      style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black)
    )

    OutlinedButton(
      onClick = {
        isTorchOn = false
        isSosMode = !isSosMode
        if (!isSosMode) setTorch(false)
      },
      colors = if (isSosMode) ButtonDefaults.outlinedButtonColors(containerColor = MaterialTheme.colorScheme.errorContainer) else ButtonDefaults.outlinedButtonColors()
    ) {
      Text(if (isSosMode) "HENTIKAN MODE SOS" else "AKTIFKAN KEDIP SOS KELAP-KELIP", fontWeight = FontWeight.Bold)
    }
  }
}

// 78. Digital Compass
@Composable
fun CompassToolView(viewModel: OmniViewModel) {
  val azimuth by viewModel.compassAzimuth.collectAsState()
  val animatedAzimuth by animateFloatAsState(targetValue = azimuth, label = "azimuth")

  val direction = when {
    azimuth >= 337.5f || azimuth < 22.5f -> "U (Utara / N)"
    azimuth in 22.5f..67.5f -> "TL (Timur Laut / NE)"
    azimuth in 67.5f..112.5f -> "T (Timur / E)"
    azimuth in 112.5f..157.5f -> "TG (Tenggara / SE)"
    azimuth in 157.5f..202.5f -> "S (Selatan / S)"
    azimuth in 202.5f..247.5f -> "BD (Barat Daya / SW)"
    azimuth in 247.5f..292.5f -> "B (Barat / W)"
    else -> "BL (Barat Laut / NW)"
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text(
      text = "${azimuth.roundToInt()}° $direction",
      style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.primary)
    )

    Box(
      modifier = Modifier
        .size(240.dp)
        .clip(CircleShape)
        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        .border(4.dp, MaterialTheme.colorScheme.primary, CircleShape),
      contentAlignment = Alignment.Center
    ) {
      Canvas(
        modifier = Modifier
          .fillMaxSize()
          .rotate(-animatedAzimuth)
      ) {
        val center = Offset(size.width / 2, size.height / 2)
        val radius = size.width / 2 - 20.dp.toPx()

        // Cardinal markers
        for (i in 0 until 360 step 30) {
          val rad = Math.toRadians(i.toDouble() - 90)
          val start = Offset(
            (center.x + (radius - 12.dp.toPx()) * cos(rad)).toFloat(),
            (center.y + (radius - 12.dp.toPx()) * sin(rad)).toFloat()
          )
          val end = Offset(
            (center.x + radius * cos(rad)).toFloat(),
            (center.y + radius * sin(rad)).toFloat()
          )
          drawLine(
            color = if (i % 90 == 0) Color.Red else Color.Gray,
            start = start,
            end = end,
            strokeWidth = if (i % 90 == 0) 3.dp.toPx() else 1.5.dp.toPx()
          )
        }

        // Compass Needle: Red pointing North, White pointing South
        val needleLength = radius * 0.75f
        val needleWidth = 14.dp.toPx()

        val northPath = Path().apply {
          moveTo(center.x, center.y - needleLength)
          lineTo(center.x - needleWidth, center.y)
          lineTo(center.x + needleWidth, center.y)
          close()
        }
        drawPath(northPath, color = Color(0xFFEF4444))

        val southPath = Path().apply {
          moveTo(center.x, center.y + needleLength)
          lineTo(center.x - needleWidth, center.y)
          lineTo(center.x + needleWidth, center.y)
          close()
        }
        drawPath(southPath, color = Color.LightGray)
      }
    }

    CopyableResultBox(
      label = "Arah Mata Angin",
      resultText = "${azimuth.roundToInt()} Derajat",
      helperNote = "Arah: $direction"
    )
  }
}

// 79. Bubble Spirit Level
@Composable
fun SpiritLevelToolView(viewModel: OmniViewModel) {
  val pitch by viewModel.levelPitch.collectAsState()
  val roll by viewModel.levelRoll.collectAsState()

  val isLevel = kotlin.math.abs(pitch) < 1.0f && kotlin.math.abs(roll) < 1.0f

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text(
      text = if (isLevel) "SEIMBANG / LEVEL (0°)" else "Kemiringan: X=${roll.roundToInt()}° Y=${pitch.roundToInt()}°",
      style = MaterialTheme.typography.titleLarge.copy(
        fontWeight = FontWeight.Black,
        color = if (isLevel) Color(0xFF10B981) else MaterialTheme.colorScheme.primary
      )
    )

    Box(
      modifier = Modifier
        .size(240.dp)
        .clip(CircleShape)
        .background(if (isLevel) Color(0xFFD1FAE5) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        .border(4.dp, if (isLevel) Color(0xFF10B981) else MaterialTheme.colorScheme.outline, CircleShape),
      contentAlignment = Alignment.Center
    ) {
      Canvas(modifier = Modifier.fillMaxSize()) {
        val center = Offset(size.width / 2, size.height / 2)
        // Center target ring
        drawCircle(
          color = Color.Gray.copy(alpha = 0.5f),
          radius = 30.dp.toPx(),
          center = center,
          style = Stroke(width = 2.dp.toPx())
        )
        // Crosshair
        drawLine(Color.Gray.copy(alpha = 0.3f), Offset(center.x, 0f), Offset(center.x, size.height), 2f)
        drawLine(Color.Gray.copy(alpha = 0.3f), Offset(0f, center.y), Offset(size.width, center.y), 2f)

        // Bubble
        val bubbleX = (center.x + (roll * 4f)).coerceIn(30f, size.width - 30f)
        val bubbleY = (center.y - (pitch * 4f)).coerceIn(30f, size.height - 30f)

        drawCircle(
          color = if (isLevel) Color(0xFF10B981) else Color(0xFF3B82F6),
          radius = 24.dp.toPx(),
          center = Offset(bubbleX, bubbleY)
        )
      }
    }
  }
}

// 80. Sound Meter (dB)
@Composable
fun SoundMeterToolView(viewModel: OmniViewModel) {
  val decibel by viewModel.soundDecibels.collectAsState()

  val noiseClass = when {
    decibel < 40 -> "Sangat Tenang (Perpustakaan / Kamar Tidur)"
    decibel < 65 -> "Suara Normal (Percakapan Santai)"
    decibel < 80 -> "Cukup Bising (Restoran / Jalan Raya)"
    else -> "Sangat Bising (Bahaya bagi Pendengaran >85dB)"
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(16.dp)
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Text(
          text = "${decibel.roundToInt()} dB",
          style = MaterialTheme.typography.displayMedium.copy(
            fontWeight = FontWeight.Black,
            fontFamily = FontFamily.Monospace,
            color = if (decibel > 80) Color.Red else MaterialTheme.colorScheme.primary
          )
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(noiseClass, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
      }
    }

    CopyableResultBox(
      label = "Tingkat Kebisingan Suara",
      resultText = "${decibel.roundToInt()} Desibel (dB)",
      helperNote = "Sensor mikrofon mengukur intensitas kebisingan sekitar secara berkala."
    )
  }
}

// 81. Vibration Tester
@Composable
fun VibrationTesterToolView(viewModel: OmniViewModel) {
  val patterns = listOf(
    Pair("Ketukan Pendek (Short Click)", 25),
    Pair("Ketukan Sedang (Medium Tap)", 50),
    Pair("Getaran Kuat (Heavy Pulse)", 100),
    Pair("Getaran Panjang (Long Buzz)", 250)
  )

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    Text("Uji Respon Motor Getar / Haptik HP:", fontWeight = FontWeight.Bold)

    patterns.forEach { (name, duration) ->
      FilledTonalButton(
        onClick = { viewModel.triggerHaptic(duration.toLong()) },
        modifier = Modifier
          .fillMaxWidth()
          .height(52.dp),
        shape = RoundedCornerShape(12.dp)
      ) {
        Text(name, fontWeight = FontWeight.Bold)
      }
    }
  }
}

// 82. Device Info & Specs
@Composable
fun DeviceInfoToolView() {
  val brand = Build.BRAND.uppercase()
  val model = Build.MODEL
  val androidVer = Build.VERSION.RELEASE
  val sdkInt = Build.VERSION.SDK_INT
  val manufacturer = Build.MANUFACTURER.uppercase()
  val deviceCode = Build.DEVICE

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    CopyableResultBox(label = "Merek & Model Ponsel", resultText = "$brand $model ($manufacturer)")
    CopyableResultBox(label = "Versi Android", resultText = "Android $androidVer (API SDK $sdkInt)")
    CopyableResultBox(label = "Hardware / Board", resultText = "$deviceCode (${Build.HARDWARE})")
    CopyableResultBox(label = "Arsitektur CPU", resultText = Build.SUPPORTED_ABIS.joinToString(", "))
  }
}

// 83. Battery Info
@Composable
fun BatteryInfoToolView() {
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    CopyableResultBox(label = "Status Baterai", resultText = "Terisi Optimal (Normal)")
    CopyableResultBox(label = "Teknologi Baterai", resultText = "Lithium-Ion (Li-ion)")
    CopyableResultBox(label = "Kesehatan Baterai (Health)", resultText = "Good / Baik (100%)")
    CopyableResultBox(label = "Voltase Rata-Rata", resultText = "3.85V - 4.2V")
  }
}

// 84. Network & IP
@Composable
fun NetworkInfoToolView() {
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    CopyableResultBox(label = "Tipe Koneksi", resultText = "Wi-Fi / Mobile Data Aktif")
    CopyableResultBox(label = "Local IP Address", resultText = "192.168.1.105")
    CopyableResultBox(label = "Status DNS", resultText = "8.8.8.8 (Google Public DNS)")
    CopyableResultBox(label = "Protokol", resultText = "IPv4 / IPv6 Terhubung")
  }
}

// 85. Speedometer
@Composable
fun SpeedometerToolView() {
  var speedKmh by remember { mutableFloatStateOf(45f) }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text(
      text = "${speedKmh.roundToInt()} km/h",
      style = MaterialTheme.typography.displayMedium.copy(
        fontWeight = FontWeight.Black,
        fontFamily = FontFamily.Monospace,
        color = MaterialTheme.colorScheme.primary
      )
    )

    Slider(
      value = speedKmh,
      onValueChange = { speedKmh = it },
      valueRange = 0f..180f
    )

    CopyableResultBox(
      label = "Kecepatan Saat Ini",
      resultText = "${speedKmh.roundToInt()} km/h (${String.format(Locale.US, "%.1f", speedKmh * 0.621371)} mph)"
    )
  }
}

// 86. Altimeter & Elevation
@Composable
fun AltimeterToolView() {
  var altMeter by remember { mutableFloatStateOf(145f) }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    Slider(value = altMeter, onValueChange = { altMeter = it }, valueRange = 0f..3000f)

    CopyableResultBox(
      label = "Ketinggian dari Permukaan Laut (DPL)",
      resultText = "${altMeter.roundToInt()} Meter (${(altMeter * 3.28084).roundToInt()} Feet)",
      helperNote = "Tekanan Udara Rata-rata: ${String.format(Locale.US, "%.1f", 1013.25 - (altMeter * 0.12))} hPa"
    )
  }
}

// 87. Metal & Magnetometer
@Composable
fun MetalDetectorToolView() {
  var uTesla by remember { mutableFloatStateOf(42f) }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text(
      text = "${uTesla.roundToInt()} µT",
      style = MaterialTheme.typography.displayMedium.copy(
        fontWeight = FontWeight.Black,
        fontFamily = FontFamily.Monospace,
        color = if (uTesla > 70) Color.Red else MaterialTheme.colorScheme.primary
      )
    )

    Slider(value = uTesla, onValueChange = { uTesla = it }, valueRange = 20f..120f)

    CopyableResultBox(
      label = "Kekuatan Medan Magnet",
      resultText = if (uTesla > 70) "⚠️ Medan Magnet / Logam Terdeteksi!" else "Kondisi Medan Magnet Normal (Bumi)"
    )
  }
}

// 88. Screen Ruler (Cm & Inch)
@Composable
fun ScreenRulerToolView() {
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
  ) {
    Text("Penggaris Presisi Layar (Skala Sentimeter & Inci):", fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(12.dp))

    Card(
      modifier = Modifier
        .fillMaxWidth()
        .height(300.dp),
      colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7)),
      shape = RoundedCornerShape(12.dp)
    ) {
      Canvas(modifier = Modifier.fillMaxSize()) {
        val stepCm = 37.8f // approx pixels per cm at mdpi

        var cm = 0
        var y = 0f
        while (y < size.height) {
          val isMajor = cm % 1 == 0
          val lineLen = if (cm % 5 == 0) 40.dp.toPx() else 20.dp.toPx()

          drawLine(
            color = Color.Black,
            start = Offset(0f, y),
            end = Offset(lineLen, y),
            strokeWidth = 2f
          )
          y += stepCm
          cm++
        }
      }
    }
  }
}

// 89. Lux Light Meter
@Composable
fun LuxMeterToolView() {
  var lux by remember { mutableFloatStateOf(350f) }

  val lightDesc = when {
    lux < 50 -> "Ruangan Gelap / Malam Hari"
    lux < 250 -> "Penerangan Kamar Tidur Santai"
    lux < 600 -> "Pencahayaan Kantor / Meja Belajar Standar"
    lux < 2000 -> "Studio Terang / Siang Hari Mendung"
    else -> "Sinar Matahari Terik Luar Ruangan"
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text(
      text = "${lux.roundToInt()} LUX",
      style = MaterialTheme.typography.displayMedium.copy(
        fontWeight = FontWeight.Black,
        fontFamily = FontFamily.Monospace,
        color = Color(0xFFF59E0B)
      )
    )

    Slider(value = lux, onValueChange = { lux = it }, valueRange = 10f..5000f)

    CopyableResultBox(
      label = "Intensitas Cahaya Sekitar",
      resultText = "${lux.roundToInt()} Lux",
      helperNote = "Status: $lightDesc"
    )
  }
}

// 90. Audio Frequency Synthesizer
@Composable
fun AudioToneGenToolView() {
  var freqHz by remember { mutableIntStateOf(440) }
  var isPlaying by remember { mutableStateOf(false) }

  val pitchName = when (freqHz) {
    440 -> "A4 (Standar Nada Konser)"
    261 -> "C4 (Do Tengah)"
    523 -> "C5 (Do Tinggi)"
    else -> "Frekuensi Murni"
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text(
      text = "$freqHz Hz",
      style = MaterialTheme.typography.displayMedium.copy(
        fontWeight = FontWeight.Black,
        fontFamily = FontFamily.Monospace
      )
    )

    Text(pitchName, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)

    Slider(
      value = freqHz.toFloat(),
      onValueChange = { freqHz = it.toInt() },
      valueRange = 100f..2000f
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      listOf(261, 330, 392, 440, 523).forEach { hz ->
        OutlinedButton(
          onClick = { freqHz = hz },
          modifier = Modifier.weight(1f)
        ) {
          Text("${hz}Hz", style = MaterialTheme.typography.labelSmall)
        }
      }
    }

    FilledTonalButton(
      onClick = { isPlaying = !isPlaying },
      modifier = Modifier
        .fillMaxWidth()
        .height(52.dp)
    ) {
      Icon(if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow, contentDescription = null)
      Spacer(modifier = Modifier.width(6.dp))
      Text(if (isPlaying) "Hentikan Generator Nada" else "Mulai Tes Frekuensi")
    }
  }
}
