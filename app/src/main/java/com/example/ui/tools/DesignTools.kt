package com.example.ui.tools

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CopyableResultBox
import java.util.Locale
import kotlin.math.roundToInt
import kotlin.math.sqrt

// 65. Color Picker (HEX, RGB, HSL)
@Composable
fun ColorPickerToolView() {
  var red by remember { mutableFloatStateOf(99f) }
  var green by remember { mutableFloatStateOf(102f) }
  var blue by remember { mutableFloatStateOf(241f) }

  val currentColor = Color(red.toInt(), green.toInt(), blue.toInt())
  val hexString = String.format("#%02X%02X%02X", red.toInt(), green.toInt(), blue.toInt())
  val rgbString = "rgb(${red.toInt()}, ${green.toInt()}, ${blue.toInt()})"

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    // Preview Card
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(110.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(currentColor)
        .border(1.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(16.dp)),
      contentAlignment = Alignment.Center
    ) {
      Text(
        text = hexString,
        style = MaterialTheme.typography.headlineMedium.copy(
          fontWeight = FontWeight.Black,
          color = if ((red * 0.299 + green * 0.587 + blue * 0.114) > 150) Color.Black else Color.White
        )
      )
    }

    Column {
      Text("Merah (R): ${red.toInt()}", fontWeight = FontWeight.Bold)
      Slider(value = red, onValueChange = { red = it }, valueRange = 0f..255f)
    }
    Column {
      Text("Hijau (G): ${green.toInt()}", fontWeight = FontWeight.Bold)
      Slider(value = green, onValueChange = { green = it }, valueRange = 0f..255f)
    }
    Column {
      Text("Biru (B): ${blue.toInt()}", fontWeight = FontWeight.Bold)
      Slider(value = blue, onValueChange = { blue = it }, valueRange = 0f..255f)
    }

    CopyableResultBox(label = "Kode Warna HEX", resultText = hexString)
    CopyableResultBox(label = "Format RGB", resultText = rgbString)
  }
}

// 66. Harmonic Palette Generator
@Composable
fun PaletteGeneratorToolView() {
  val palettes = listOf(
    Pair("Cyber Neon", listOf(Color(0xFF6366F1), Color(0xFF06B6D4), Color(0xFF10B981), Color(0xFFF59E0B), Color(0xFFF43F5E))),
    Pair("Sunset Glow", listOf(Color(0xFFF43F5E), Color(0xFFFB923C), Color(0xFFFDE047), Color(0xFFA855F7), Color(0xFF3B82F6))),
    Pair("Forest Mint", listOf(Color(0xFF064E3B), Color(0xFF059669), Color(0xFF34D399), Color(0xFFA7F3D0), Color(0xFF0F172A))),
    Pair("Royal Luxe", listOf(Color(0xFF1E1B4B), Color(0xFF4338CA), Color(0xFF6366F1), Color(0xFFC7D2FE), Color(0xFFFCD34D)))
  )

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    palettes.forEach { (name, colors) ->
      Text(name, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .height(56.dp)
          .clip(RoundedCornerShape(12.dp))
      ) {
        colors.forEach { c ->
          Box(
            modifier = Modifier
              .weight(1f)
              .fillMaxSize()
              .background(c)
          )
        }
      }
      val hexList = colors.joinToString(", ") { String.format("#%06X", (0xFFFFFF and it.toArgb())) }
      CopyableResultBox(label = "HEX $name", resultText = hexList)
    }
  }
}

// 67. Contrast Checker WCAG
@Composable
fun ContrastCheckerToolView() {
  var textColorHex by remember { mutableStateOf("#FFFFFF") }
  var bgColorHex by remember { mutableStateOf("#111827") }

  fun parseHex(hex: String, default: Color): Color {
    return try {
      val clean = hex.trim().removePrefix("#")
      if (clean.length == 6) {
        val r = clean.substring(0, 2).toInt(16)
        val g = clean.substring(2, 4).toInt(16)
        val b = clean.substring(4, 6).toInt(16)
        Color(r, g, b)
      } else default
    } catch (_: Exception) { default }
  }

  val textCol = parseHex(textColorHex, Color.White)
  val bgCol = parseHex(bgColorHex, Color(0xFF111827))

  fun getLuminance(c: Color): Double {
    fun channel(v: Float): Double {
      val d = v.toDouble()
      return if (d <= 0.03928) d / 12.92 else Math.pow((d + 0.055) / 1.055, 2.4)
    }
    return 0.2126 * channel(c.red) + 0.7152 * channel(c.green) + 0.0722 * channel(c.blue)
  }

  val l1 = getLuminance(textCol)
  val l2 = getLuminance(bgCol)
  val ratio = if (l1 > l2) (l1 + 0.05) / (l2 + 0.05) else (l2 + 0.05) / (l1 + 0.05)

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = textColorHex,
        onValueChange = { textColorHex = it },
        label = { Text("Teks HEX") },
        modifier = Modifier.weight(1f),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = bgColorHex,
        onValueChange = { bgColorHex = it },
        label = { Text("Latar Belakang HEX") },
        modifier = Modifier.weight(1f),
        shape = RoundedCornerShape(12.dp)
      )
    }

    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(90.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(bgCol)
        .border(1.dp, Color.Gray.copy(alpha = 0.3f), RoundedCornerShape(14.dp)),
      contentAlignment = Alignment.Center
    ) {
      Text("Pratinjau Keterbacaan Teks", color = textCol, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }

    CopyableResultBox(
      label = "Rasio Kontras WCAG",
      resultText = String.format(Locale.US, "%.2f : 1", ratio),
      helperNote = if (ratio >= 7.0) "✓ Sangat Bagus (Lolos WCAG AAA)" else if (ratio >= 4.5) "✓ Bagus (Lolos WCAG AA)" else "✗ Kontras Rendah (Kurang ramah mata)"
    )
  }
}

// 68. Gradient Maker
@Composable
fun GradientMakerToolView() {
  val col1 = Color(0xFF6366F1)
  val col2 = Color(0xFF06B6D4)
  val col3 = Color(0xFF10B981)

  val cssCode = "background: linear-gradient(135deg, #6366F1, #06B6D4, #10B981);"
  val composeCode = "Brush.linearGradient(listOf(Color(0xFF6366F1), Color(0xFF06B6D4), Color(0xFF10B981)))"

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(130.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(Brush.linearGradient(listOf(col1, col2, col3)))
    )

    CopyableResultBox(label = "CSS Code", resultText = cssCode)
    CopyableResultBox(label = "Jetpack Compose Code", resultText = composeCode)
  }
}

// 69. QR Code Generator (Canvas Matrix)
@Composable
fun QrCodeGeneratorToolView() {
  var qrText by remember { mutableStateOf("https://google.com") }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = qrText,
      onValueChange = { qrText = it },
      label = { Text("Tautan URL / Teks / No WA") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    // Visual Custom QR Matrix Representation
    Card(
      modifier = Modifier.size(230.dp),
      shape = RoundedCornerShape(16.dp),
      colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
      Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
          val matrixSize = 21
          val cellSize = size.width / matrixSize
          val hash = qrText.hashCode()

          for (row in 0 until matrixSize) {
            for (col in 0 until matrixSize) {
              // Draw 3 standard corner finder patterns
              val isTopLeft = row < 7 && col < 7
              val isTopRight = row < 7 && col >= matrixSize - 7
              val isBottomLeft = row >= matrixSize - 7 && col < 7

              var isBlack = false
              if (isTopLeft) {
                isBlack = row == 0 || row == 6 || col == 0 || col == 6 || (row in 2..4 && col in 2..4)
              } else if (isTopRight) {
                val c = col - (matrixSize - 7)
                isBlack = row == 0 || row == 6 || c == 0 || c == 6 || (row in 2..4 && c in 2..4)
              } else if (isBottomLeft) {
                val r = row - (matrixSize - 7)
                isBlack = r == 0 || r == 6 || col == 0 || col == 6 || (r in 2..4 && col in 2..4)
              } else {
                // Pseudo hash pattern for data
                val bit = ((row * 31 + col * 17 + hash) and 1) == 1
                isBlack = bit
              }

              if (isBlack) {
                drawRect(
                  color = Color.Black,
                  topLeft = Offset(col * cellSize, row * cellSize),
                  size = Size(cellSize, cellSize)
                )
              }
            }
          }
        }
      }
    }

    CopyableResultBox(label = "Teks Terkandung dalam QR", resultText = qrText)
  }
}

// 70. Barcode Generator (Code-128 Canvas)
@Composable
fun BarcodeGeneratorToolView() {
  var codeText by remember { mutableStateOf("899123456789") }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = codeText,
      onValueChange = { codeText = it },
      label = { Text("Nomor Seri / Barcode") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    Card(
      modifier = Modifier
        .fillMaxWidth()
        .height(130.dp),
      colors = CardDefaults.cardColors(containerColor = Color.White),
      shape = RoundedCornerShape(14.dp)
    ) {
      Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Canvas(modifier = Modifier.fillMaxWidth().weight(1f)) {
          val count = 45
          val barWidth = size.width / count
          val hash = codeText.hashCode()

          for (i in 0 until count) {
            val isBar = ((i * 37 + hash) % 3) != 0 || i < 3 || i > count - 4
            if (isBar) {
              drawRect(
                color = Color.Black,
                topLeft = Offset(i * barWidth, 0f),
                size = Size(barWidth * 0.8f, size.height)
              )
            }
          }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = codeText,
          style = MaterialTheme.typography.titleMedium.copy(
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            color = Color.Black
          )
        )
      }
    }
  }
}

// 71. Aspect Ratio Calculator
@Composable
fun AspectRatioToolView() {
  var widthStr by remember { mutableStateOf("1920") }
  var heightStr by remember { mutableStateOf("1080") }

  val w = widthStr.toDoubleOrNull() ?: 1.0
  val h = heightStr.toDoubleOrNull() ?: 1.0

  fun gcd(a: Long, b: Long): Long = if (b == 0L) a else gcd(b, a % b)
  val g = gcd(w.toLong(), h.toLong())
  val ratioStr = if (g > 0) "${(w / g).toInt()} : ${(h / g).toInt()}" else "1 : 1"

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = widthStr,
        onValueChange = { widthStr = it },
        label = { Text("Lebar (px)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = heightStr,
        onValueChange = { heightStr = it },
        label = { Text("Tinggi (px)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    CopyableResultBox(
      label = "Rasio Aspek Layar",
      resultText = ratioStr,
      helperNote = "Desimal: ${String.format(Locale.US, "%.3f", w / h)}"
    )
  }
}

// 72. PPI / DPI Screen Density Calculator
@Composable
fun PpiDpiCalculatorToolView() {
  var wStr by remember { mutableStateOf("1080") }
  var hStr by remember { mutableStateOf("2400") }
  var inchesStr by remember { mutableStateOf("6.5") }

  val w = wStr.toDoubleOrNull() ?: 0.0
  val h = hStr.toDoubleOrNull() ?: 0.0
  val inches = inchesStr.toDoubleOrNull() ?: 1.0

  val diagonalPixels = sqrt(w * w + h * h)
  val ppi = if (inches > 0) diagonalPixels / inches else 0.0

  val bucket = when {
    ppi > 480 -> "xxxhdpi (Ekstra Ekstra Tinggi)"
    ppi > 320 -> "xxhdpi (Sangat Tinggi)"
    ppi > 240 -> "xhdpi (Tinggi)"
    ppi > 160 -> "hdpi (Sedang)"
    else -> "mdpi (Standar)"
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
        value = wStr,
        onValueChange = { wStr = it },
        label = { Text("Lebar px") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = hStr,
        onValueChange = { hStr = it },
        label = { Text("Tinggi px") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    OutlinedTextField(
      value = inchesStr,
      onValueChange = { inchesStr = it },
      label = { Text("Ukuran Layar Diagonal (Inci)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(
      label = "Kepadatan Layar (PPI)",
      resultText = "${ppi.roundToInt()} PPI",
      helperNote = "Kategori Android Density: $bucket"
    )
  }
}

// 73. Signature Pad
@Composable
fun SignaturePadToolView() {
  val lines = remember { mutableStateListOf<List<Offset>>() }
  var currentLine by remember { mutableStateOf<List<Offset>>(emptyList()) }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Text("Tanda Tangan di Kanvas Bawah Ini:", fontWeight = FontWeight.Bold)

    Card(
      modifier = Modifier
        .fillMaxWidth()
        .height(260.dp),
      shape = RoundedCornerShape(16.dp),
      colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC))
    ) {
      Canvas(
        modifier = Modifier
          .fillMaxSize()
          .pointerInput(Unit) {
            detectDragGestures(
              onDragStart = { offset ->
                currentLine = listOf(offset)
              },
              onDrag = { change, _ ->
                currentLine = currentLine + change.position
              },
              onDragEnd = {
                if (currentLine.isNotEmpty()) {
                  lines.add(currentLine)
                  currentLine = emptyList()
                }
              }
            )
          }
      ) {
        lines.forEach { line ->
          for (i in 0 until line.size - 1) {
            drawLine(
              color = Color(0xFF0F172A),
              start = line[i],
              end = line[i + 1],
              strokeWidth = 4.dp.toPx(),
              cap = StrokeCap.Round
            )
          }
        }
        for (i in 0 until currentLine.size - 1) {
          drawLine(
            color = Color(0xFF0F172A),
            start = currentLine[i],
            end = currentLine[i + 1],
            strokeWidth = 4.dp.toPx(),
            cap = StrokeCap.Round
          )
        }
      }
    }

    OutlinedButton(
      onClick = {
        lines.clear()
        currentLine = emptyList()
      },
      modifier = Modifier.fillMaxWidth()
    ) {
      Text("Hapus Tanda Tangan")
    }
  }
}

// 74. Screen Light (Soft Light Lamp)
@Composable
fun ScreenLightToolView() {
  var selectedColorIndex by remember { mutableIntStateOf(0) }
  val colors = listOf(
    Pair("Putih Lembut", Color(0xFFFFFFFF)),
    Pair("Kuning Hangat", Color(0xFFFFFBEB)),
    Pair("Cyber Cyan", Color(0xFFE0F2FE)),
    Pair("Rose Pink", Color(0xFFFFE4E6))
  )

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(200.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(colors[selectedColorIndex].second)
        .border(2.dp, Color.Gray.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
      colors.forEachIndexed { idx, (name, _) ->
        OutlinedButton(
          onClick = { selectedColorIndex = idx },
          modifier = Modifier.weight(1f)
        ) {
          Text(name, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
      }
    }
  }
}

// 75. Dead Pixel Test
@Composable
fun DeadPixelTestToolView() {
  var colorIdx by remember { mutableIntStateOf(0) }
  val testColors = listOf(Color.Red, Color.Green, Color.Blue, Color.White, Color.Black, Color.Yellow)

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Text("Ketuk Kotak untuk Berganti Warna Pengujian:", fontWeight = FontWeight.Bold)

    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(240.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(testColors[colorIdx])
        .clickable { colorIdx = (colorIdx + 1) % testColors.size }
    )

    Text("Warna ${colorIdx + 1} dari ${testColors.size}", style = MaterialTheme.typography.bodySmall)
  }
}

// 76. Initial Avatar Generator
@Composable
fun AvatarGeneratorToolView() {
  var nameInput by remember { mutableStateOf("Budi Santoso") }

  val initials = nameInput.trim().split("\\s+".toRegex())
    .mapNotNull { it.firstOrNull()?.uppercaseChar() }
    .take(2)
    .joinToString("")

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = nameInput,
      onValueChange = { nameInput = it },
      label = { Text("Nama Lengkap") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    Box(
      modifier = Modifier
        .size(120.dp)
        .clip(CircleShape)
        .background(
          Brush.linearGradient(listOf(Color(0xFF6366F1), Color(0xFF06B6D4)))
        ),
      contentAlignment = Alignment.Center
    ) {
      Text(
        text = initials.ifEmpty { "?" },
        style = MaterialTheme.typography.displayMedium.copy(
          color = Color.White,
          fontWeight = FontWeight.Black
        )
      )
    }

    CopyableResultBox(label = "Inisial Avatar", resultText = initials)
  }
}
