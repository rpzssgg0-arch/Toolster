package com.example.ui.tools

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CopyableResultBox
import kotlin.math.pow

data class ConversionUnit(
  val name: String,
  val symbol: String,
  val factorToBase: Double // Multiply by this to get base unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UniversalUnitConverter(
  title: String,
  units: List<ConversionUnit>,
  defaultInputValue: String = "1",
  customConvert: ((Double, ConversionUnit, ConversionUnit) -> Double)? = null
) {
  var inputValue by remember { mutableStateOf(defaultInputValue) }
  var selectedIndex by remember { mutableIntStateOf(0) }
  var isExpanded by remember { mutableStateOf(false) }

  val inputNumber = inputValue.toDoubleOrNull() ?: 0.0
  val currentUnit = units.getOrElse(selectedIndex) { units.first() }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    Text(
      text = title,
      style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
      color = MaterialTheme.colorScheme.onSurface
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = inputValue,
        onValueChange = { inputValue = it },
        label = { Text("Nilai Input") },
        modifier = Modifier.weight(1.2f),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp)
      )

      ExposedDropdownMenuBox(
        expanded = isExpanded,
        onExpandedChange = { isExpanded = it },
        modifier = Modifier.weight(1.3f)
      ) {
        OutlinedTextField(
          value = "${currentUnit.name} (${currentUnit.symbol})",
          onValueChange = {},
          readOnly = true,
          label = { Text("Dari Satuan") },
          trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
          modifier = Modifier.menuAnchor(),
          shape = RoundedCornerShape(12.dp)
        )

        ExposedDropdownMenu(
          expanded = isExpanded,
          onDismissRequest = { isExpanded = false }
        ) {
          units.forEachIndexed { idx, unit ->
            DropdownMenuItem(
              text = { Text("${unit.name} (${unit.symbol})") },
              onClick = {
                selectedIndex = idx
                isExpanded = false
              }
            )
          }
        }
      }
    }

    Text(
      text = "HASIL KONVERSI KE SEMUA SATUAN:",
      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.8.sp),
      color = MaterialTheme.colorScheme.primary
    )

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
      units.forEach { targetUnit ->
        val convertedVal = if (customConvert != null) {
          customConvert(inputNumber, currentUnit, targetUnit)
        } else {
          // Standard factor conversion
          val baseVal = inputNumber * currentUnit.factorToBase
          baseVal / targetUnit.factorToBase
        }

        CopyableResultBox(
          label = "${targetUnit.name} (${targetUnit.symbol})",
          resultText = "${formatNumber(convertedVal)} ${targetUnit.symbol}"
        )
      }
    }
  }
}

// 17. Length & Distance
@Composable
fun LengthConverterView() {
  val units = listOf(
    ConversionUnit("Meter", "m", 1.0),
    ConversionUnit("Kilometer", "km", 1000.0),
    ConversionUnit("Sentimeter", "cm", 0.01),
    ConversionUnit("Milimeter", "mm", 0.001),
    ConversionUnit("Inci (Inch)", "in", 0.0254),
    ConversionUnit("Kaki (Feet)", "ft", 0.3048),
    ConversionUnit("Yard", "yd", 0.9144),
    ConversionUnit("Mil (Mile)", "mi", 1609.344),
    ConversionUnit("Mil Laut (Nautical Mile)", "nmi", 1852.0)
  )
  UniversalUnitConverter(title = "Konversi Panjang & Jarak", units = units, defaultInputValue = "100")
}

// 18. Weight & Mass
@Composable
fun WeightConverterView() {
  val units = listOf(
    ConversionUnit("Kilogram", "kg", 1.0),
    ConversionUnit("Gram", "g", 0.001),
    ConversionUnit("Miligram", "mg", 0.000001),
    ConversionUnit("Ton Metrik", "ton", 1000.0),
    ConversionUnit("Pon (Pound / Lbs)", "lb", 0.45359237),
    ConversionUnit("Ons (Ounce)", "oz", 0.0283495),
    ConversionUnit("Stone", "st", 6.35029),
    ConversionUnit("Kuintal", "kw", 100.0)
  )
  UniversalUnitConverter(title = "Konversi Berat & Massa", units = units, defaultInputValue = "70")
}

// 19. Temperature
@Composable
fun TemperatureConverterView() {
  val units = listOf(
    ConversionUnit("Celsius", "°C", 1.0),
    ConversionUnit("Fahrenheit", "°F", 1.0),
    ConversionUnit("Kelvin", "K", 1.0),
    ConversionUnit("Reamur", "°R", 1.0),
    ConversionUnit("Rankine", "°Ra", 1.0)
  )

  UniversalUnitConverter(
    title = "Konversi Suhu",
    units = units,
    defaultInputValue = "36.5",
    customConvert = { value, from, to ->
      // Convert to Celsius first
      val c = when (from.symbol) {
        "°C" -> value
        "°F" -> (value - 32.0) * 5.0 / 9.0
        "K" -> value - 273.15
        "°R" -> value * 5.0 / 4.0
        "°Ra" -> (value - 491.67) * 5.0 / 9.0
        else -> value
      }
      // Convert Celsius to target
      when (to.symbol) {
        "°C" -> c
        "°F" -> (c * 9.0 / 5.0) + 32.0
        "K" -> c + 273.15
        "°R" -> c * 4.0 / 5.0
        "°Ra" -> (c + 273.15) * 9.0 / 5.0
        else -> c
      }
    }
  )
}

// 20. Speed
@Composable
fun SpeedConverterView() {
  val units = listOf(
    ConversionUnit("Kilometer / Jam", "km/h", 1.0 / 3.6),
    ConversionUnit("Meter / Detik", "m/s", 1.0),
    ConversionUnit("Mil / Jam (MPH)", "mph", 0.44704),
    ConversionUnit("Knot (Laut)", "kn", 0.514444),
    ConversionUnit("Kaki / Detik", "ft/s", 0.3048),
    ConversionUnit("Mach (Kecepatan Suara)", "Ma", 340.29)
  )
  UniversalUnitConverter(title = "Konversi Kecepatan & Laju", units = units, defaultInputValue = "60")
}

// 21. Volume & Liquid
@Composable
fun VolumeConverterView() {
  val units = listOf(
    ConversionUnit("Liter", "L", 1.0),
    ConversionUnit("Mililiter", "mL", 0.001),
    ConversionUnit("Meter Kubik", "m³", 1000.0),
    ConversionUnit("Galon US", "gal (US)", 3.78541),
    ConversionUnit("Galon UK (Imperial)", "gal (UK)", 4.54609),
    ConversionUnit("Fluid Ounce US", "fl oz", 0.0295735),
    ConversionUnit("Cangkir (Cup US)", "cup", 0.236588),
    ConversionUnit("Sendok Makan (tbsp)", "sdm", 0.0147868),
    ConversionUnit("Sendok Teh (tsp)", "sdt", 0.00492892)
  )
  UniversalUnitConverter(title = "Konversi Volume & Takaran Cairan", units = units, defaultInputValue = "1.5")
}

// 22. Area
@Composable
fun AreaConverterView() {
  val units = listOf(
    ConversionUnit("Meter Persegi", "m²", 1.0),
    ConversionUnit("Kilometer Persegi", "km²", 1000000.0),
    ConversionUnit("Hektar", "ha", 10000.0),
    ConversionUnit("Are", "a", 100.0),
    ConversionUnit("Acre", "ac", 4046.86),
    ConversionUnit("Kaki Persegi (sq ft)", "ft²", 0.092903),
    ConversionUnit("Inci Persegi (sq in)", "in²", 0.00064516),
    ConversionUnit("Tumbak / Bata / Ru (Jawa)", "ru", 14.0)
  )
  UniversalUnitConverter(title = "Konversi Luas Area & Tanah", units = units, defaultInputValue = "500")
}

// 23. Pressure
@Composable
fun PressureConverterView() {
  val units = listOf(
    ConversionUnit("Pascal", "Pa", 1.0),
    ConversionUnit("Kilopascal", "kPa", 1000.0),
    ConversionUnit("Bar", "bar", 100000.0),
    ConversionUnit("PSI (Pound/sq in)", "psi", 6894.76),
    ConversionUnit("Atmosfer Standar", "atm", 101325.0),
    ConversionUnit("Milimeter Raksa (mmHg / Torr)", "mmHg", 133.322)
  )
  UniversalUnitConverter(title = "Konversi Tekanan Udara & Ban", units = units, defaultInputValue = "32")
}

// 24. Energy
@Composable
fun EnergyConverterView() {
  val units = listOf(
    ConversionUnit("Joule", "J", 1.0),
    ConversionUnit("Kilojoule", "kJ", 1000.0),
    ConversionUnit("Kalori Makanan", "kcal", 4184.0),
    ConversionUnit("Kalori Kecil", "cal", 4.184),
    ConversionUnit("Watt-hour", "Wh", 3600.0),
    ConversionUnit("Kilowatt-hour", "kWh", 3600000.0),
    ConversionUnit("BTU (British Thermal Unit)", "BTU", 1055.06)
  )
  UniversalUnitConverter(title = "Konversi Energi & Kalori", units = units, defaultInputValue = "2000")
}

// 25. Power
@Composable
fun PowerConverterView() {
  val units = listOf(
    ConversionUnit("Watt", "W", 1.0),
    ConversionUnit("Kilowatt", "kW", 1000.0),
    ConversionUnit("Horsepower Mekanik (HP)", "hp", 745.7),
    ConversionUnit("Paardekracht / PK AC", "PK", 735.5),
    ConversionUnit("Megawatt", "MW", 1000000.0),
    ConversionUnit("BTU / Jam", "BTU/h", 0.293071)
  )
  UniversalUnitConverter(title = "Konversi Daya Listrik & Mesin", units = units, defaultInputValue = "1.5")
}

// 26. Digital Data Storage
@Composable
fun DataStorageConverterView() {
  val units = listOf(
    ConversionUnit("Byte", "B", 1.0),
    ConversionUnit("Kilobyte (KB)", "KB", 1024.0),
    ConversionUnit("Megabyte (MB)", "MB", 1024.0 * 1024.0),
    ConversionUnit("Gigabyte (GB)", "GB", 1024.0 * 1024.0 * 1024.0),
    ConversionUnit("Terabyte (TB)", "TB", 1024.0.pow(4)),
    ConversionUnit("Petabyte (PB)", "PB", 1024.0.pow(5)),
    ConversionUnit("Bit", "bit", 0.125)
  )
  UniversalUnitConverter(title = "Konversi Ukuran Penyimpanan Data", units = units, defaultInputValue = "64")
}

// 27. Bandwidth & Transfer Speed
@Composable
fun BandwidthConverterView() {
  val units = listOf(
    ConversionUnit("Megabit / detik", "Mbps", 1.0),
    ConversionUnit("Megabyte / detik", "MB/s", 8.0),
    ConversionUnit("Kilobit / detik", "Kbps", 0.001),
    ConversionUnit("Kilobyte / detik", "KB/s", 0.008),
    ConversionUnit("Gigabit / detik", "Gbps", 1000.0),
    ConversionUnit("Gigabyte / detik", "GB/s", 8000.0)
  )
  UniversalUnitConverter(title = "Kecepatan Internet & Bandwidth", units = units, defaultInputValue = "50")
}

// 28. Time Units
@Composable
fun TimeUnitConverterView() {
  val units = listOf(
    ConversionUnit("Detik", "s", 1.0),
    ConversionUnit("Milidetik", "ms", 0.001),
    ConversionUnit("Menit", "min", 60.0),
    ConversionUnit("Jam", "jam", 3600.0),
    ConversionUnit("Hari", "hari", 86400.0),
    ConversionUnit("Minggu", "mgg", 604800.0),
    ConversionUnit("Bulan (30 hari)", "bln", 2592000.0),
    ConversionUnit("Tahun (365 hari)", "thn", 31536000.0)
  )
  UniversalUnitConverter(title = "Konversi Satuan Waktu", units = units, defaultInputValue = "120")
}

// 29. Angle
@Composable
fun AngleConverterView() {
  val units = listOf(
    ConversionUnit("Derajat", "°", 1.0),
    ConversionUnit("Radian", "rad", 180.0 / Math.PI),
    ConversionUnit("Gradian", "grad", 0.9),
    ConversionUnit("Putaran Penuh (Revolution)", "rev", 360.0),
    ConversionUnit("Menit Busur (Arcminute)", "arcmin", 1.0 / 60.0),
    ConversionUnit("Detik Busur (Arcsecond)", "arcsec", 1.0 / 3600.0)
  )
  UniversalUnitConverter(title = "Konversi Sudut Geometri", units = units, defaultInputValue = "90")
}

// 30. Fuel Economy
@Composable
fun FuelEconomyConverterView() {
  val units = listOf(
    ConversionUnit("Kilometer per Liter", "km/L", 1.0),
    ConversionUnit("US Miles per Gallon", "MPG (US)", 1.0),
    ConversionUnit("UK Miles per Gallon", "MPG (UK)", 1.0),
    ConversionUnit("Liter per 100 km", "L/100km", 1.0)
  )
  UniversalUnitConverter(
    title = "Konsumsi BBM Kendaraan",
    units = units,
    defaultInputValue = "15",
    customConvert = { value, from, to ->
      if (value <= 0) 0.0
      else {
        // Convert to km/L first
        val kmL = when (from.symbol) {
          "km/L" -> value
          "MPG (US)" -> value * 0.425144
          "MPG (UK)" -> value * 0.354006
          "L/100km" -> 100.0 / value
          else -> value
        }
        // Convert km/L to target
        when (to.symbol) {
          "km/L" -> kmL
          "MPG (US)" -> kmL / 0.425144
          "MPG (UK)" -> kmL / 0.354006
          "L/100km" -> if (kmL > 0) 100.0 / kmL else 0.0
          else -> kmL
        }
      }
    }
  )
}

// 31. Torque
@Composable
fun TorqueConverterView() {
  val units = listOf(
    ConversionUnit("Newton-meter", "N·m", 1.0),
    ConversionUnit("Foot-pound", "ft·lb", 1.355818),
    ConversionUnit("Inch-pound", "in·lb", 0.112985),
    ConversionUnit("Kilogram-force meter", "kgf·m", 9.80665)
  )
  UniversalUnitConverter(title = "Konversi Torsi Mesin & Baut", units = units, defaultInputValue = "150")
}

// 32. Frequency
@Composable
fun FrequencyConverterView() {
  val units = listOf(
    ConversionUnit("Hertz", "Hz", 1.0),
    ConversionUnit("Kilohertz", "kHz", 1000.0),
    ConversionUnit("Megahertz", "MHz", 1000000.0),
    ConversionUnit("Gigahertz", "GHz", 1000000000.0),
    ConversionUnit("RPM (Rotasi per Menit)", "RPM", 1.0 / 60.0)
  )
  UniversalUnitConverter(title = "Konversi Frekuensi & RPM", units = units, defaultInputValue = "440")
}

// 33. Typography Units (px, dp, sp, rem, pt)
@Composable
fun TypographyConverterView() {
  val units = listOf(
    ConversionUnit("Pixel (16px base)", "px", 1.0),
    ConversionUnit("Android Density Pixel (dp)", "dp", 1.0),
    ConversionUnit("Android Scale Pixel (sp)", "sp", 1.0),
    ConversionUnit("CSS REM (1rem = 16px)", "rem", 16.0),
    ConversionUnit("CSS EM", "em", 16.0),
    ConversionUnit("Point (pt)", "pt", 1.333333),
    ConversionUnit("Inch", "in", 96.0)
  )
  UniversalUnitConverter(title = "Konversi Satuan UI / Tipografi", units = units, defaultInputValue = "24")
}

// 34. Cooking Recipe Measures
@Composable
fun CookingConverterView() {
  val units = listOf(
    ConversionUnit("Sendok Makan (sdm / tbsp)", "sdm", 15.0),
    ConversionUnit("Sendok Teh (sdt / tsp)", "sdt", 5.0),
    ConversionUnit("Cangkir (Cup)", "cup", 240.0),
    ConversionUnit("Mililiter (mL)", "mL", 1.0),
    ConversionUnit("Fluid Ounce (fl oz)", "fl oz", 29.57),
    ConversionUnit("Gram Air / Cairan", "g", 1.0)
  )
  UniversalUnitConverter(title = "Konversi Takaran Dapur & Masak", units = units, defaultInputValue = "2")
}
