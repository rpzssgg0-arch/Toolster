package com.example.ui.tools

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CopyableResultBox
import java.text.DecimalFormat
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

fun formatRupiah(amount: Double): String {
  val format = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
  return format.format(amount).replace("Rp", "Rp ").replace(",00", "")
}

fun formatNumber(value: Double): String {
  val df = DecimalFormat("#,##0.######")
  return df.format(value)
}

// 1. Standard Calculator
@Composable
fun StandardCalculatorView() {
  var expression by remember { mutableStateOf("") }
  var result by remember { mutableStateOf("0") }
  var history by remember { mutableStateOf("") }

  fun evaluate() {
    try {
      if (expression.isBlank()) return
      val clean = expression.replace("×", "*").replace("÷", "/")
      // Simple parser for basic math operations
      val tokens = mutableListOf<String>()
      var currentNum = ""
      for (char in clean) {
        if (char in "+-*/") {
          if (currentNum.isNotEmpty()) {
            tokens.add(currentNum)
            currentNum = ""
          }
          tokens.add(char.toString())
        } else {
          currentNum += char
        }
      }
      if (currentNum.isNotEmpty()) tokens.add(currentNum)

      if (tokens.isEmpty()) return

      // Handle * and /
      var i = 0
      val pass1 = mutableListOf<String>()
      while (i < tokens.size) {
        if (tokens[i] == "*" || tokens[i] == "/") {
          val op = tokens[i]
          val prev = pass1.removeAt(pass1.size - 1).toDouble()
          val next = tokens[i + 1].toDouble()
          val res = if (op == "*") prev * next else prev / next
          pass1.add(res.toString())
          i += 2
        } else {
          pass1.add(tokens[i])
          i++
        }
      }

      // Handle + and -
      var finalVal = pass1[0].toDouble()
      i = 1
      while (i < pass1.size) {
        val op = pass1[i]
        val next = pass1[i + 1].toDouble()
        if (op == "+") finalVal += next else finalVal -= next
        i += 2
      }

      history = "$expression = "
      result = formatNumber(finalVal)
    } catch (_: Exception) {
      result = "Error"
    }
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(16.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp),
        horizontalAlignment = Alignment.End
      ) {
        Text(
          text = history.ifEmpty { " " },
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = if (expression.isEmpty()) result else expression,
          style = MaterialTheme.typography.headlineLarge.copy(
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold
          ),
          color = MaterialTheme.colorScheme.onSurface
        )
        if (expression.isNotEmpty()) {
          Text(
            text = "= $result",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
          )
        }
      }
    }

    // Keypad Grid
    val buttons = listOf(
      listOf("C", "(", ")", "÷"),
      listOf("7", "8", "9", "×"),
      listOf("4", "5", "6", "-"),
      listOf("1", "2", "3", "+"),
      listOf("0", ".", "DEL", "=")
    )

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
      buttons.forEach { row ->
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          row.forEach { btn ->
            val isOp = btn in listOf("÷", "×", "-", "+", "=")
            val isAction = btn in listOf("C", "DEL")

            FilledTonalButton(
              onClick = {
                when (btn) {
                  "C" -> {
                    expression = ""
                    result = "0"
                    history = ""
                  }
                  "DEL" -> {
                    if (expression.isNotEmpty()) {
                      expression = expression.dropLast(1)
                    }
                  }
                  "=" -> evaluate()
                  else -> {
                    expression += btn
                    // Live preview simple calculation
                    try {
                      if (btn !in "+-×÷") {
                        evaluate()
                      }
                    } catch (_: Exception) {}
                  }
                }
              },
              modifier = Modifier
                .weight(1f)
                .height(56.dp),
              shape = RoundedCornerShape(12.dp),
              colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = when {
                  btn == "=" -> MaterialTheme.colorScheme.primary
                  isOp -> MaterialTheme.colorScheme.primaryContainer
                  isAction -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f)
                  else -> MaterialTheme.colorScheme.surface
                },
                contentColor = when {
                  btn == "=" -> MaterialTheme.colorScheme.onPrimary
                  isOp -> MaterialTheme.colorScheme.onPrimaryContainer
                  isAction -> MaterialTheme.colorScheme.onErrorContainer
                  else -> MaterialTheme.colorScheme.onSurface
                }
              )
            ) {
              Text(
                text = btn,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
              )
            }
          }
        }
      }
    }
  }
}

// 2. Discount Calculator
@Composable
fun DiscountCalculatorView() {
  var priceInput by remember { mutableStateOf("250000") }
  var discountInput by remember { mutableStateOf("30") }
  var extraDiscountInput by remember { mutableStateOf("10") }
  var taxInput by remember { mutableStateOf("0") }

  val price = priceInput.toDoubleOrNull() ?: 0.0
  val disc1 = discountInput.toDoubleOrNull() ?: 0.0
  val disc2 = extraDiscountInput.toDoubleOrNull() ?: 0.0
  val tax = taxInput.toDoubleOrNull() ?: 0.0

  val afterDisc1 = price * (1.0 - disc1 / 100.0)
  val afterDisc2 = afterDisc1 * (1.0 - disc2 / 100.0)
  val finalPrice = afterDisc2 * (1.0 + tax / 100.0)
  val totalSavings = price - afterDisc2

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    OutlinedTextField(
      value = priceInput,
      onValueChange = { priceInput = it },
      label = { Text("Harga Asal (Rp)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = discountInput,
        onValueChange = { discountInput = it },
        label = { Text("Diskon (%)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = extraDiscountInput,
        onValueChange = { extraDiscountInput = it },
        label = { Text("Diskon Ekstra (%)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    OutlinedTextField(
      value = taxInput,
      onValueChange = { taxInput = it },
      label = { Text("Pajak / PPN (%) [Opsional]") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(
      label = "Harga Akhir Bayar",
      resultText = formatRupiah(finalPrice),
      helperNote = "Anda Hemat: ${formatRupiah(totalSavings)} (${formatNumber((totalSavings / if (price > 0) price else 1.0) * 100)}%)"
    )
  }
}

// 3. Split Bill & Tip
@Composable
fun SplitBillCalculatorView() {
  var billInput by remember { mutableStateOf("350000") }
  var tipPercent by remember { mutableDoubleStateOf(10.0) }
  var peopleCount by remember { mutableIntStateOf(4) }

  val bill = billInput.toDoubleOrNull() ?: 0.0
  val tipAmount = bill * (tipPercent / 100.0)
  val totalBill = bill + tipAmount
  val perPerson = if (peopleCount > 0) totalBill / peopleCount else 0.0

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    OutlinedTextField(
      value = billInput,
      onValueChange = { billInput = it },
      label = { Text("Total Tagihan / Nota (Rp)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    Column {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text("Tip / Pajak Pelayanan:", style = MaterialTheme.typography.bodyMedium)
        Text("${tipPercent.toInt()}% (${formatRupiah(tipAmount)})", fontWeight = FontWeight.Bold)
      }
      Slider(
        value = tipPercent.toFloat(),
        onValueChange = { tipPercent = it.toDouble() },
        valueRange = 0f..30f,
        steps = 5,
        colors = SliderDefaults.colors(thumbColor = MaterialTheme.colorScheme.primary)
      )
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text("Jumlah Orang Patungan:", style = MaterialTheme.typography.bodyMedium)
      Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(
          onClick = { if (peopleCount > 1) peopleCount-- }
        ) {
          Icon(Icons.Default.Remove, contentDescription = "Kurang")
        }
        Text(
          text = "$peopleCount Orang",
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
          modifier = Modifier.padding(horizontal = 8.dp)
        )
        IconButton(
          onClick = { peopleCount++ }
        ) {
          Icon(Icons.Default.Add, contentDescription = "Tambah")
        }
      }
    }

    CopyableResultBox(
      label = "Bayar Per Orang",
      resultText = formatRupiah(perPerson),
      helperNote = "Total Keseluruhan: ${formatRupiah(totalBill)} (Tip: ${formatRupiah(tipAmount)})"
    )
  }
}

// 4. Loan / EMI Calculator
@Composable
fun LoanEmiCalculatorView() {
  var principalInput by remember { mutableStateOf("100000000") }
  var annualRateInput by remember { mutableStateOf("8.5") }
  var tenureYearsInput by remember { mutableStateOf("5") }

  val principal = principalInput.toDoubleOrNull() ?: 0.0
  val rate = (annualRateInput.toDoubleOrNull() ?: 0.0) / 100.0 / 12.0
  val months = (tenureYearsInput.toDoubleOrNull() ?: 0.0) * 12.0

  val monthlyEmi = if (rate > 0 && months > 0) {
    (principal * rate * (1 + rate).pow(months)) / ((1 + rate).pow(months) - 1)
  } else if (months > 0) {
    principal / months
  } else 0.0

  val totalPayment = monthlyEmi * months
  val totalInterest = totalPayment - principal

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    OutlinedTextField(
      value = principalInput,
      onValueChange = { principalInput = it },
      label = { Text("Jumlah Pinjaman / Plafon (Rp)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = annualRateInput,
        onValueChange = { annualRateInput = it },
        label = { Text("Suku Bunga Tahunan (%)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = tenureYearsInput,
        onValueChange = { tenureYearsInput = it },
        label = { Text("Tenor (Tahun)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    CopyableResultBox(
      label = "Cicilan Bulanan (Angsuran)",
      resultText = "${formatRupiah(monthlyEmi)} / bulan",
      helperNote = "Total Bunga: ${formatRupiah(totalInterest)} | Total Bayar: ${formatRupiah(totalPayment)}"
    )
  }
}

// 5. Percentage & Change Calculator
@Composable
fun PercentageCalculatorView() {
  var valA by remember { mutableStateOf("50") }
  var valB by remember { mutableStateOf("200") }

  val numA = valA.toDoubleOrNull() ?: 0.0
  val numB = valB.toDoubleOrNull() ?: 0.0

  val percentOf = (numA / 100.0) * numB
  val percentageOfTotal = if (numB != 0.0) (numA / numB) * 100.0 else 0.0
  val percentChange = if (numA != 0.0) ((numB - numA) / numA) * 100.0 else 0.0

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = valA,
        onValueChange = { valA = it },
        label = { Text("Nilai A") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = valB,
        onValueChange = { valB = it },
        label = { Text("Nilai B") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    CopyableResultBox(
      label = "Berapa $valA% dari $valB?",
      resultText = formatNumber(percentOf)
    )

    CopyableResultBox(
      label = "$valA adalah berapa % dari $valB?",
      resultText = "${formatNumber(percentageOfTotal)}%"
    )

    CopyableResultBox(
      label = "Perubahan dari $valA ke $valB",
      resultText = "${if (percentChange >= 0) "+" else ""}${formatNumber(percentChange)}%",
      helperNote = if (percentChange >= 0) "Kenaikan sebesar ${formatNumber(numB - numA)}" else "Penurunan sebesar ${formatNumber(numA - numB)}"
    )
  }
}

// 6. Base Converter (Hex, Bin, Dec, Oct)
@Composable
fun BaseConverterView() {
  var decText by remember { mutableStateOf("255") }

  val decVal = decText.toLongOrNull() ?: 0L
  val binVal = if (decText.isNotEmpty()) java.lang.Long.toBinaryString(decVal) else "0"
  val hexVal = if (decText.isNotEmpty()) java.lang.Long.toHexString(decVal).uppercase() else "0"
  val octVal = if (decText.isNotEmpty()) java.lang.Long.toOctalString(decVal) else "0"

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = decText,
      onValueChange = { decText = it.filter { c -> c.isDigit() } },
      label = { Text("Desimal (Base 10)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(label = "Biner (Base 2)", resultText = binVal)
    CopyableResultBox(label = "Heksadesimal (Base 16)", resultText = "0x$hexVal")
    CopyableResultBox(label = "Oktal (Base 8)", resultText = octVal)
  }
}

// 7. GCD & LCM & Factorial
@Composable
fun GcdLcmView() {
  var num1Str by remember { mutableStateOf("24") }
  var num2Str by remember { mutableStateOf("36") }

  fun gcd(a: Long, b: Long): Long = if (b == 0L) a else gcd(b, a % b)
  fun lcm(a: Long, b: Long): Long = if (a == 0L || b == 0L) 0L else (a * b) / gcd(a, b)
  fun fact(n: Long): String {
    if (n < 0) return "Undefined"
    if (n > 20) return "Terlalu besar (>20!)"
    var res = 1L
    for (i in 2..n) res *= i
    return res.toString()
  }

  val a = num1Str.toLongOrNull() ?: 0L
  val b = num2Str.toLongOrNull() ?: 0L

  val gcdResult = gcd(a, b)
  val lcmResult = lcm(a, b)

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = num1Str,
        onValueChange = { num1Str = it.filter { c -> c.isDigit() } },
        label = { Text("Angka A") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = num2Str,
        onValueChange = { num2Str = it.filter { c -> c.isDigit() } },
        label = { Text("Angka B") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    CopyableResultBox(label = "FPB (Faktor Persekutuan Terbesar / GCD)", resultText = gcdResult.toString())
    CopyableResultBox(label = "KPK (Kelipatan Persekutuan Terkecil / LCM)", resultText = lcmResult.toString())
    CopyableResultBox(label = "Faktorial ($a!)", resultText = fact(a))
    CopyableResultBox(label = "Faktorial ($b!)", resultText = fact(b))
  }
}

// 8. Prime Number Checker
@Composable
fun PrimeCheckerCalcView() {
  var numStr by remember { mutableStateOf("97") }
  val n = numStr.toLongOrNull() ?: 0L

  fun isPrime(num: Long): Boolean {
    if (num <= 1) return false
    if (num <= 3) return true
    if (num % 2 == 0L || num % 3 == 0L) return false
    var i = 5L
    while (i * i <= num) {
      if (num % i == 0L || num % (i + 2) == 0L) return false
      i += 6
    }
    return true
  }

  fun primeFactors(num: Long): List<Long> {
    var temp = num
    val factors = mutableListOf<Long>()
    var d = 2L
    while (d * d <= temp) {
      while (temp % d == 0L) {
        factors.add(d)
        temp /= d
      }
      d++
    }
    if (temp > 1) factors.add(temp)
    return factors
  }

  val prime = isPrime(n)
  val factors = if (n > 1) primeFactors(n) else emptyList()

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = numStr,
      onValueChange = { numStr = it.filter { c -> c.isDigit() } },
      label = { Text("Masukkan Bilangan Bulat Positif") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(
      label = "Status Bilangan Prima",
      resultText = if (n <= 1) "$n BUKAN Bilangan Prima" else if (prime) "$n ADALAH Bilangan Prima! ✓" else "$n BUKAN Bilangan Prima (Komposit)",
      helperNote = if (factors.isNotEmpty()) "Faktorisasi Prima: ${factors.joinToString(" × ")}" else null
    )
  }
}

// 9. Statistics Calculator (Mean, Med, Mode, StdDev)
@Composable
fun StatisticsCalcView() {
  var dataInput by remember { mutableStateOf("12, 15, 12, 20, 25, 30, 18, 22") }

  val numbers = dataInput.split(",", " ", ";")
    .mapNotNull { it.trim().toDoubleOrNull() }
    .sorted()

  val count = numbers.size
  val sum = numbers.sum()
  val mean = if (count > 0) sum / count else 0.0
  val median = if (count > 0) {
    if (count % 2 == 1) numbers[count / 2] else (numbers[count / 2 - 1] + numbers[count / 2]) / 2.0
  } else 0.0

  val min = numbers.firstOrNull() ?: 0.0
  val max = numbers.lastOrNull() ?: 0.0
  val range = max - min

  val variance = if (count > 1) {
    numbers.map { (it - mean).pow(2) }.sum() / (count - 1)
  } else 0.0
  val stdDev = sqrt(variance)

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = dataInput,
      onValueChange = { dataInput = it },
      label = { Text("Daftar Angka (Pisahkan koma atau spasi)") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      CopyableResultBox(label = "Rata-rata (Mean)", resultText = formatNumber(mean), modifier = Modifier.weight(1f))
      CopyableResultBox(label = "Nilai Tengah (Median)", resultText = formatNumber(median), modifier = Modifier.weight(1f))
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      CopyableResultBox(label = "Standar Deviasi", resultText = formatNumber(stdDev), modifier = Modifier.weight(1f))
      CopyableResultBox(label = "Jumlah Data (N)", resultText = "$count", modifier = Modifier.weight(1f))
    }

    CopyableResultBox(
      label = "Ringkasan Min / Max / Range",
      resultText = "Min: $min | Max: $max | Range: $range",
      helperNote = "Total Jumlah (Sum): ${formatNumber(sum)}"
    )
  }
}

// 10. Age & Birthday Calculator
@Composable
fun AgeCalculatorView() {
  var birthYear by remember { mutableStateOf("2000") }
  var birthMonth by remember { mutableStateOf("8") }
  var birthDay by remember { mutableStateOf("17") }

  val y = birthYear.toIntOrNull() ?: 2000
  val m = birthMonth.toIntOrNull() ?: 1
  val d = birthDay.toIntOrNull() ?: 1

  val birthCal = Calendar.getInstance().apply {
    set(y, (m - 1).coerceIn(0, 11), d.coerceIn(1, 31), 0, 0, 0)
  }
  val nowCal = Calendar.getInstance()

  val diffMillis = nowCal.timeInMillis - birthCal.timeInMillis
  val totalDays = (diffMillis / (1000 * 60 * 60 * 24)).coerceAtLeast(0)
  val yearsLived = (totalDays / 365.25).toInt()
  val remainingDays = (totalDays % 365.25).toInt()
  val monthsLived = (remainingDays / 30.4).toInt()
  val daysLived = (remainingDays % 30.4).toInt()

  val dayOfWeekName = SimpleDateFormat("EEEE", Locale("id", "ID")).format(birthCal.time)

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Text("Masukkan Tanggal Lahir:", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = birthDay,
        onValueChange = { birthDay = it },
        label = { Text("Tgl (1-31)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = birthMonth,
        onValueChange = { birthMonth = it },
        label = { Text("Bulan (1-12)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = birthYear,
        onValueChange = { birthYear = it },
        label = { Text("Tahun") },
        modifier = Modifier.weight(1.2f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    CopyableResultBox(
      label = "Umur Anda Saat Ini",
      resultText = "$yearsLived Tahun $monthsLived Bulan $daysLived Hari",
      helperNote = "Hari Lahir: $dayOfWeekName | Total Hidup: $totalDays Hari (${totalDays * 24} Jam)"
    )
  }
}

// 11. Date Difference Calculator
@Composable
fun DateDiffCalculatorView() {
  var daysToAdd by remember { mutableStateOf("30") }
  val now = Calendar.getInstance()
  val target = Calendar.getInstance().apply {
    add(Calendar.DAY_OF_YEAR, daysToAdd.toIntOrNull() ?: 0)
  }
  val dateFormat = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale("id", "ID"))

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = daysToAdd,
      onValueChange = { daysToAdd = it },
      label = { Text("Tambah / Kurang Hari (contoh: 40 atau -15)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(
      label = "Tanggal Hari Ini",
      resultText = dateFormat.format(now.time)
    )

    CopyableResultBox(
      label = "Hasil Tanggal Target",
      resultText = dateFormat.format(target.time)
    )
  }
}

// 12. Compound Interest & Investment
@Composable
fun CompoundInterestCalculatorView() {
  var principalStr by remember { mutableStateOf("10000000") }
  var monthlyStr by remember { mutableStateOf("1000000") }
  var rateStr by remember { mutableStateOf("7.5") }
  var yearsStr by remember { mutableStateOf("10") }

  val p = principalStr.toDoubleOrNull() ?: 0.0
  val pmt = monthlyStr.toDoubleOrNull() ?: 0.0
  val r = (rateStr.toDoubleOrNull() ?: 0.0) / 100.0 / 12.0
  val months = (yearsStr.toDoubleOrNull() ?: 0.0) * 12.0

  var futureVal = p * (1 + r).pow(months)
  if (r > 0) {
    futureVal += pmt * ((1 + r).pow(months) - 1) / r
  } else {
    futureVal += pmt * months
  }

  val totalDeposited = p + (pmt * months)
  val totalInterest = futureVal - totalDeposited

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = principalStr,
      onValueChange = { principalStr = it },
      label = { Text("Modal Awal (Rp)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = monthlyStr,
        onValueChange = { monthlyStr = it },
        label = { Text("Setoran Rutin/Bulan (Rp)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = rateStr,
        onValueChange = { rateStr = it },
        label = { Text("Bunga / Return (%/thn)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    OutlinedTextField(
      value = yearsStr,
      onValueChange = { yearsStr = it },
      label = { Text("Jangka Waktu Investasi (Tahun)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    CopyableResultBox(
      label = "Proyeksi Nilai Masa Depan",
      resultText = formatRupiah(futureVal),
      helperNote = "Total Setoran: ${formatRupiah(totalDeposited)} | Total Profit: ${formatRupiah(totalInterest)}"
    )
  }
}

// 13. Profit Margin & Markup
@Composable
fun ProfitMarginCalculatorView() {
  var costStr by remember { mutableStateOf("50000") }
  var priceStr by remember { mutableStateOf("75000") }

  val cost = costStr.toDoubleOrNull() ?: 0.0
  val price = priceStr.toDoubleOrNull() ?: 0.0

  val profit = price - cost
  val margin = if (price > 0) (profit / price) * 100.0 else 0.0
  val markup = if (cost > 0) (profit / cost) * 100.0 else 0.0

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = costStr,
        onValueChange = { costStr = it },
        label = { Text("Modal / HPP (Rp)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = priceStr,
        onValueChange = { priceStr = it },
        label = { Text("Harga Jual (Rp)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    CopyableResultBox(
      label = "Keuntungan Bersih (Profit)",
      resultText = formatRupiah(profit)
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      CopyableResultBox(label = "Profit Margin", resultText = "${formatNumber(margin)}%", modifier = Modifier.weight(1f))
      CopyableResultBox(label = "Markup", resultText = "${formatNumber(markup)}%", modifier = Modifier.weight(1f))
    }
  }
}

// 14. Tax & VAT Calculator
@Composable
fun TaxVatCalculatorView() {
  var amountStr by remember { mutableStateOf("1000000") }
  var taxRateStr by remember { mutableStateOf("11") }
  var isTaxInclusive by remember { mutableStateOf(false) }

  val amt = amountStr.toDoubleOrNull() ?: 0.0
  val rate = (taxRateStr.toDoubleOrNull() ?: 0.0) / 100.0

  val (basePrice, taxAmount, totalPrice) = if (isTaxInclusive) {
    val base = amt / (1.0 + rate)
    Triple(base, amt - base, amt)
  } else {
    val tax = amt * rate
    Triple(amt, tax, amt + tax)
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    OutlinedTextField(
      value = amountStr,
      onValueChange = { amountStr = it },
      label = { Text("Nominal Uang (Rp)") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
      shape = RoundedCornerShape(12.dp)
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = taxRateStr,
        onValueChange = { taxRateStr = it },
        label = { Text("Tarif PPN / Pajak (%)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )

      FilledTonalButton(
        onClick = { isTaxInclusive = !isTaxInclusive },
        modifier = Modifier
          .weight(1f)
          .height(56.dp),
        shape = RoundedCornerShape(12.dp)
      ) {
        Text(if (isTaxInclusive) "Harga Sudah Pajak" else "Harga Belum Pajak", style = MaterialTheme.typography.labelSmall)
      }
    }

    CopyableResultBox(
      label = "Total Akhir (Termasuk Pajak)",
      resultText = formatRupiah(totalPrice),
      helperNote = "Harga Dasar: ${formatRupiah(basePrice)} | Pajak (${taxRateStr}%): ${formatRupiah(taxAmount)}"
    )
  }
}

// 15. 2x2 Matrix Calculator
@Composable
fun Matrix2x2CalculatorView() {
  var a by remember { mutableStateOf("4") }
  var b by remember { mutableStateOf("7") }
  var c by remember { mutableStateOf("2") }
  var d by remember { mutableStateOf("6") }

  val vA = a.toDoubleOrNull() ?: 0.0
  val vB = b.toDoubleOrNull() ?: 0.0
  val vC = c.toDoubleOrNull() ?: 0.0
  val vD = d.toDoubleOrNull() ?: 0.0

  val det = (vA * vD) - (vB * vC)
  val trace = vA + vD

  val inverseText = if (det != 0.0) {
    val invA = formatNumber(vD / det)
    val invB = formatNumber(-vB / det)
    val invC = formatNumber(-vC / det)
    val invD = formatNumber(vA / det)
    "[ $invA , $invB ]\n[ $invC , $invD ]"
  } else {
    "Matriks Singular (Tidak ada invers, Det = 0)"
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Text("Matriks [ A , B ; C , D ]:", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = a,
        onValueChange = { a = it },
        label = { Text("A") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = b,
        onValueChange = { b = it },
        label = { Text("B") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = c,
        onValueChange = { c = it },
        label = { Text("C") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      OutlinedTextField(
        value = d,
        onValueChange = { d = it },
        label = { Text("D") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
    }

    CopyableResultBox(label = "Determinan (det A)", resultText = formatNumber(det), helperNote = "Trace (A + D) = ${formatNumber(trace)}")
    CopyableResultBox(label = "Matriks Invers (A⁻¹)", resultText = inverseText)
  }
}

// 16. Geometry Shape Area & Perimeter
@Composable
fun GeometryCalculatorView() {
  var shapeIndex by remember { mutableIntStateOf(0) }
  val shapes = listOf("Lingkaran", "Segitiga", "Persegi Panjang", "Tabung (Volume)")

  var dim1 by remember { mutableStateOf("10") }
  var dim2 by remember { mutableStateOf("5") }

  val v1 = dim1.toDoubleOrNull() ?: 0.0
  val v2 = dim2.toDoubleOrNull() ?: 0.0

  val (res1, res2) = when (shapeIndex) {
    0 -> Pair("Luas = ${formatNumber(PI * v1 * v1)}", "Keliling = ${formatNumber(2 * PI * v1)}")
    1 -> Pair("Luas = ${formatNumber(0.5 * v1 * v2)}", "Hipotenusa (c) = ${formatNumber(sqrt(v1 * v1 + v2 * v2))}")
    2 -> Pair("Luas = ${formatNumber(v1 * v2)}", "Keliling = ${formatNumber(2 * (v1 + v2))}")
    else -> Pair("Volume Tabung = ${formatNumber(PI * v1 * v1 * v2)}", "Luas Permukaan = ${formatNumber(2 * PI * v1 * (v1 + v2))}")
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
      shapes.forEachIndexed { idx, name ->
        OutlinedButton(
          onClick = { shapeIndex = idx },
          modifier = Modifier.weight(1f),
          colors = if (shapeIndex == idx) ButtonDefaults.outlinedButtonColors(containerColor = MaterialTheme.colorScheme.primaryContainer) else ButtonDefaults.outlinedButtonColors()
        ) {
          Text(name, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
      }
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = dim1,
        onValueChange = { dim1 = it },
        label = { Text(if (shapeIndex == 0) "Jari-jari (r)" else if (shapeIndex == 1) "Alas (a)" else if (shapeIndex == 2) "Panjang (p)" else "Jari-jari (r)") },
        modifier = Modifier.weight(1f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )
      if (shapeIndex != 0) {
        OutlinedTextField(
          value = dim2,
          onValueChange = { dim2 = it },
          label = { Text(if (shapeIndex == 1) "Tinggi (t)" else if (shapeIndex == 2) "Lebar (l)" else "Tinggi (t)") },
          modifier = Modifier.weight(1f),
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          shape = RoundedCornerShape(12.dp)
        )
      }
    }

    CopyableResultBox(label = "Hasil Perhitungan Geometri", resultText = "$res1\n$res2")
  }
}
