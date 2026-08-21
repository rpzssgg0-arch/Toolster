package com.example.ui.tools

import android.util.Base64
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CopyableResultBox
import java.net.URLDecoder
import java.net.URLEncoder
import java.security.MessageDigest
import java.util.Locale

// 35. Word & Character Counter
@Composable
fun TextCounterView() {
  var text by remember { mutableStateOf("OmniToolbox adalah aplikasi serbaguna dengan 100+ alat bantu harian.") }

  val charsWithSpaces = text.length
  val charsNoSpaces = text.count { !it.isWhitespace() }
  val words = if (text.isBlank()) 0 else text.trim().split("\\s+".toRegex()).size
  val lines = if (text.isEmpty()) 0 else text.lines().size
  val paragraphs = if (text.isBlank()) 0 else text.split("\n\n+").filter { it.isNotBlank() }.size
  val readingTimeSec = (words / 200.0 * 60).toInt()

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = text,
      onValueChange = { text = it },
      label = { Text("Ketik atau Tempel Teks Disini") },
      modifier = Modifier
        .fillMaxWidth()
        .height(140.dp),
      shape = RoundedCornerShape(12.dp)
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      CopyableResultBox(label = "Jumlah Kata", resultText = "$words", modifier = Modifier.weight(1f))
      CopyableResultBox(label = "Karakter (Total)", resultText = "$charsWithSpaces", modifier = Modifier.weight(1f))
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      CopyableResultBox(label = "Tanpa Spasi", resultText = "$charsNoSpaces", modifier = Modifier.weight(1f))
      CopyableResultBox(label = "Jumlah Baris", resultText = "$lines", modifier = Modifier.weight(1f))
    }

    CopyableResultBox(
      label = "Estimasi Waktu Baca",
      resultText = if (readingTimeSec < 60) "$readingTimeSec Detik" else "${readingTimeSec / 60} Menit ${readingTimeSec % 60} Detik",
      helperNote = "Paragraf: $paragraphs | Kecepatan rata-rata 200 kata/menit"
    )
  }
}

// 36. Case Converter
@Composable
fun CaseConverterView() {
  var text by remember { mutableStateOf("Halo Dunia! Mari Belajar Pemrograman Kotlin.") }

  val upper = text.uppercase()
  val lower = text.lowercase()
  val title = text.split(" ").joinToString(" ") { it.replaceFirstChar { c -> c.titlecase() } }
  val snake = text.trim().lowercase().replace("[^a-zA-Z0-9]+".toRegex(), "_").trim('_')
  val camel = text.split("[^a-zA-Z0-9]+".toRegex())
    .filter { it.isNotBlank() }
    .mapIndexed { idx, s -> if (idx == 0) s.lowercase() else s.replaceFirstChar { it.titlecase() } }
    .joinToString("")
  val kebab = text.trim().lowercase().replace("[^a-zA-Z0-9]+".toRegex(), "-").trim('-')

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    OutlinedTextField(
      value = text,
      onValueChange = { text = it },
      label = { Text("Teks Sumber") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "UPPERCASE (HURUF BESAR)", resultText = upper)
    CopyableResultBox(label = "lowercase (huruf kecil)", resultText = lower)
    CopyableResultBox(label = "Title Case (Huruf Kapital Tiap Kata)", resultText = title)
    CopyableResultBox(label = "camelCase", resultText = camel)
    CopyableResultBox(label = "snake_case", resultText = snake)
    CopyableResultBox(label = "kebab-case", resultText = kebab)
  }
}

// 37. Text Reverser & Mirror
@Composable
fun TextReverserToolView() {
  var input by remember { mutableStateOf("OmniToolbox 2026") }

  val charReversed = input.reversed()
  val wordsReversed = input.split(" ").reversed().joinToString(" ")

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = input,
      onValueChange = { input = it },
      label = { Text("Masukkan Teks") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "Huruf Terbalik (Reverse Letters)", resultText = charReversed)
    CopyableResultBox(label = "Kata Terbalik (Reverse Words)", resultText = wordsReversed)
  }
}

// 38. Morse Code Codec
@Composable
fun MorseCodeToolView() {
  var textInput by remember { mutableStateOf("SOS") }
  val morseMap = mapOf(
    'A' to ".-", 'B' to "-...", 'C' to "-.-.", 'D' to "-..", 'E' to ".", 'F' to "..-.",
    'G' to "--.", 'H' to "....", 'I' to "..", 'J' to ".---", 'K' to "-.-", 'L' to ".-..",
    'M' to "--", 'N' to "-.", 'O' to "---", 'P' to ".--.", 'Q' to "--.-", 'R' to ".-.",
    'S' to "...", 'T' to "-", 'U' to "..-", 'V' to "...-", 'W' to ".--", 'X' to "-..-",
    'Y' to "-.--", 'Z' to "--..", '0' to "-----", '1' to ".----", '2' to "..---",
    '3' to "...--", '4' to "....-", '5' to ".....", '6' to "-....", '7' to "--...",
    '8' to "---..", '9' to "----.", ' ' to "/"
  )

  val encodedMorse = textInput.uppercase().map { morseMap[it] ?: "?" }.joinToString(" ")

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = textInput,
      onValueChange = { textInput = it },
      label = { Text("Ketik Teks Alfabet") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(
      label = "Hasil Kode Morse",
      resultText = encodedMorse,
      helperNote = ". = Titik (Pendek) | - = Garis (Panjang) | / = Spasi Antarkata"
    )
  }
}

// 39. Caesar Cipher & ROT13
@Composable
fun CaesarCipherToolView() {
  var message by remember { mutableStateOf("Hello Secret Agent!") }
  var shift by remember { mutableIntStateOf(3) }

  fun encryptCaesar(text: String, s: Int): String {
    return text.map { ch ->
      when {
        ch.isUpperCase() -> ('A'.code + (ch.code - 'A'.code + s) % 26).toChar()
        ch.isLowerCase() -> ('a'.code + (ch.code - 'a'.code + s) % 26).toChar()
        else -> ch
      }
    }.joinToString("")
  }

  val encrypted = encryptCaesar(message, shift)
  val rot13 = encryptCaesar(message, 13)

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = message,
      onValueChange = { message = it },
      label = { Text("Pesan Teks Asli") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    Column {
      Text("Pergeseran Sandi Caesar (Shift): $shift", fontWeight = FontWeight.Bold)
      Slider(
        value = shift.toFloat(),
        onValueChange = { shift = it.toInt() },
        valueRange = 1f..25f,
        steps = 23
      )
    }

    CopyableResultBox(label = "Hasil Enkripsi Caesar (Shift $shift)", resultText = encrypted)
    CopyableResultBox(label = "Hasil Standar ROT13 (Shift 13)", resultText = rot13)
  }
}

// 40. Base64 Codec
@Composable
fun Base64ToolView() {
  var input by remember { mutableStateOf("OmniToolbox 2026!") }

  val encoded = try {
    Base64.encodeToString(input.toByteArray(Charsets.UTF_8), Base64.NO_WRAP)
  } catch (_: Exception) { "Error" }

  val decoded = try {
    String(Base64.decode(input, Base64.DEFAULT), Charsets.UTF_8)
  } catch (_: Exception) { "(Bukan format Base64 valid)" }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = input,
      onValueChange = { input = it },
      label = { Text("Teks / String Base64") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "Hasil Base64 Encode", resultText = encoded)
    CopyableResultBox(label = "Hasil Base64 Decode", resultText = decoded)
  }
}

// 41. URL Codec & Slug
@Composable
fun UrlCodecToolView() {
  var urlInput by remember { mutableStateOf("https://example.com/search?q=kalkulator cerdas & gratis!") }

  val encoded = try { URLEncoder.encode(urlInput, "UTF-8") } catch (_: Exception) { "" }
  val decoded = try { URLDecoder.decode(urlInput, "UTF-8") } catch (_: Exception) { "" }
  val slug = urlInput.lowercase()
    .replace("[^a-z0-9\\s-]".toRegex(), "")
    .replace("\\s+".toRegex(), "-")
    .trim('-')

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = urlInput,
      onValueChange = { urlInput = it },
      label = { Text("Masukkan URL / Judul Artikel") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "URL-Safe Slug (SEO Friendly)", resultText = slug)
    CopyableResultBox(label = "URL Encoded (%20)", resultText = encoded)
    CopyableResultBox(label = "URL Decoded", resultText = decoded)
  }
}

// 42. Lorem Ipsum Generator
@Composable
fun LoremIpsumToolView() {
  var paragraphCount by remember { mutableIntStateOf(2) }

  val loremBank = listOf(
    "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat.",
    "Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.",
    "Curabitur pretium tincidunt lacus. Nulla gravida orci a odio. Nullam varius, turpis et commodo pharetra, est eros bibendum elit, nec luctus magna felis sollicitudin mauris.",
    "Integer in mauris eu nibh euismod gravida. Duis ac tellus et risus vulputate vehicula. Donec lobortis risus a elit. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis."
  )

  val generated = (0 until paragraphCount).joinToString("\n\n") { loremBank[it % loremBank.size] }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      listOf(1, 2, 3, 5).forEach { count ->
        OutlinedButton(
          onClick = { paragraphCount = count }
        ) {
          Text("$count Paragraf")
        }
      }
    }

    CopyableResultBox(
      label = "Teks Dummy Lorem Ipsum ($paragraphCount Paragraf)",
      resultText = generated
    )
  }
}

// 43. Fancy Unicode Styler
@Composable
fun FancyUnicodeToolView() {
  var input by remember { mutableStateOf("Omni Tool") }

  fun toBoldSans(s: String): String {
    return s.map { c ->
      if (c in 'A'..'Z') String(Character.toChars(0x1D5D4 + (c - 'A')))
      else if (c in 'a'..'z') String(Character.toChars(0x1D5EE + (c - 'a')))
      else c.toString()
    }.joinToString("")
  }

  fun toItalic(s: String): String {
    return s.map { c ->
      if (c in 'A'..'Z') String(Character.toChars(0x1D434 + (c - 'A')))
      else if (c in 'a'..'z') String(Character.toChars(0x1D44E + (c - 'a')))
      else c.toString()
    }.joinToString("")
  }

  fun toCircled(s: String): String {
    return s.map { c ->
      if (c in 'A'..'Z') String(Character.toChars(0x24B6 + (c - 'A')))
      else if (c in 'a'..'z') String(Character.toChars(0x24D0 + (c - 'a')))
      else c.toString()
    }.joinToString("")
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    OutlinedTextField(
      value = input,
      onValueChange = { input = it },
      label = { Text("Tulis Nama / Bio") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "Bold Sans Modern", resultText = toBoldSans(input))
    CopyableResultBox(label = "Italic Aesthetic", resultText = toItalic(input))
    CopyableResultBox(label = "Circled Bubble Letters", resultText = toCircled(input))
  }
}

// 44. Text Cleaner & Whitespace Stripper
@Composable
fun TextCleanerToolView() {
  var rawText by remember { mutableStateOf("   Halo    Dunia  !   \n\n\n   Ini teks    dengan   spasi    berlebih.   \n\n") }

  val cleaned = rawText.lines()
    .map { it.trim().replace("\\s+".toRegex(), " ") }
    .filter { it.isNotBlank() }
    .joinToString("\n")

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = rawText,
      onValueChange = { rawText = it },
      label = { Text("Teks Berantakan") },
      modifier = Modifier
        .fillMaxWidth()
        .height(130.dp),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(
      label = "Teks Bersih (Rapih)",
      resultText = cleaned,
      helperNote = "Menghapus spasi ganda, trailing spaces, dan baris kosong berlebih."
    )
  }
}

// 45. Text Sorter
@Composable
fun TextSorterToolView() {
  var listInput by remember { mutableStateOf("Pisang\nApel\nDurian\nCeri\nMangga") }
  val lines = listInput.lines().filter { it.isNotBlank() }

  val sortedAZ = lines.sorted().joinToString("\n")
  val sortedZA = lines.sortedDescending().joinToString("\n")
  val sortedLen = lines.sortedBy { it.length }.joinToString("\n")

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = listInput,
      onValueChange = { listInput = it },
      label = { Text("Daftar Baris Teks") },
      modifier = Modifier
        .fillMaxWidth()
        .height(130.dp),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "Urutan Alfabet A → Z", resultText = sortedAZ)
    CopyableResultBox(label = "Urutan Terbalik Z → A", resultText = sortedZA)
    CopyableResultBox(label = "Urutan Berdasarkan Panjang Karakter", resultText = sortedLen)
  }
}

// 46. Line Deduplicator
@Composable
fun LineDeduplicatorToolView() {
  var textInput by remember { mutableStateOf("Apel\nJeruk\nApel\nMangga\nJeruk\nSemangka") }

  val rawLines = textInput.lines().filter { it.isNotBlank() }
  val uniqueLines = rawLines.distinct()
  val duplicatesRemoved = rawLines.size - uniqueLines.size

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = textInput,
      onValueChange = { textInput = it },
      label = { Text("Masukkan Daftar Item Per Baris") },
      modifier = Modifier
        .fillMaxWidth()
        .height(130.dp),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(
      label = "Hasil Bersih Tanpa Duplikat",
      resultText = uniqueLines.joinToString("\n"),
      helperNote = "Ditemukan & Dihapus: $duplicatesRemoved baris duplikat (Total unik: ${uniqueLines.size})"
    )
  }
}

// 47. JSON Formatter & Beautifier
@Composable
fun JsonFormatterToolView() {
  var jsonInput by remember { mutableStateOf("{\"app\":\"OmniToolbox\",\"features\":112,\"offline\":true,\"author\":{\"name\":\"Dev\"}}") }

  fun formatJson(raw: String): String {
    var indent = 0
    val sb = StringBuilder()
    var inQuotes = false
    for (c in raw) {
      when (c) {
        '"' -> {
          inQuotes = !inQuotes
          sb.append(c)
        }
        '{', '[' -> {
          sb.append(c)
          if (!inQuotes) {
            sb.append("\n")
            indent += 2
            sb.append(" ".repeat(indent))
          }
        }
        '}', ']' -> {
          if (!inQuotes) {
            sb.append("\n")
            indent = (indent - 2).coerceAtLeast(0)
            sb.append(" ".repeat(indent))
          }
          sb.append(c)
        }
        ',' -> {
          sb.append(c)
          if (!inQuotes) {
            sb.append("\n")
            sb.append(" ".repeat(indent))
          }
        }
        ':' -> {
          sb.append(c)
          if (!inQuotes) sb.append(" ")
        }
        else -> {
          if (inQuotes || !c.isWhitespace()) sb.append(c)
        }
      }
    }
    return sb.toString()
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = jsonInput,
      onValueChange = { jsonInput = it },
      label = { Text("Tempel Kode JSON") },
      modifier = Modifier
        .fillMaxWidth()
        .height(110.dp),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(
      label = "JSON Beautified (Terstruktur)",
      resultText = formatJson(jsonInput)
    )
  }
}

// 48. Text Repeater
@Composable
fun TextRepeaterToolView() {
  var repeatText by remember { mutableStateOf("Semangat! 🔥 ") }
  var count by remember { mutableIntStateOf(10) }

  val repeated = (1..count).joinToString(" ") { repeatText }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = repeatText,
      onValueChange = { repeatText = it },
      label = { Text("Teks yang Ingin Diulang") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    Column {
      Text("Jumlah Pengulangan: $count kali", fontWeight = FontWeight.Bold)
      Slider(
        value = count.toFloat(),
        onValueChange = { count = it.toInt() },
        valueRange = 1f..100f,
        steps = 99
      )
    }

    CopyableResultBox(label = "Hasil Pengulangan Teks", resultText = repeated)
  }
}

// 49. Binary Text Codec
@Composable
fun BinaryTextCodecToolView() {
  var textInput by remember { mutableStateOf("AI") }

  val toBinary = textInput.map { c ->
    String.format("%8s", Integer.toBinaryString(c.code)).replace(' ', '0')
  }.joinToString(" ")

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = textInput,
      onValueChange = { textInput = it },
      label = { Text("Ketik Teks") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(
      label = "Kode Biner (ASCII 8-bit)",
      resultText = toBinary
    )
  }
}

// 50. Hash Generator
@Composable
fun HashGeneratorToolView() {
  var input by remember { mutableStateOf("PasswordRahasia123!") }

  fun hashString(type: String, input: String): String {
    val bytes = MessageDigest.getInstance(type).digest(input.toByteArray())
    return bytes.joinToString("") { "%02x".format(it) }
  }

  val md5 = try { hashString("MD5", input) } catch (_: Exception) { "" }
  val sha1 = try { hashString("SHA-1", input) } catch (_: Exception) { "" }
  val sha256 = try { hashString("SHA-256", input) } catch (_: Exception) { "" }
  val sha512 = try { hashString("SHA-512", input) } catch (_: Exception) { "" }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    OutlinedTextField(
      value = input,
      onValueChange = { input = it },
      label = { Text("Teks Input untuk Dihash") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "MD5 Hash", resultText = md5)
    CopyableResultBox(label = "SHA-256 Hash", resultText = sha256)
    CopyableResultBox(label = "SHA-1 Hash", resultText = sha1)
    CopyableResultBox(label = "SHA-512 Hash", resultText = sha512)
  }
}
