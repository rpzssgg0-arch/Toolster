package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.CategoryConverterColor
import com.example.ui.theme.CategoryDesignColor
import com.example.ui.theme.CategoryDeviceColor
import com.example.ui.theme.CategoryHealthColor
import com.example.ui.theme.CategoryMathColor
import com.example.ui.theme.CategoryRandomColor
import com.example.ui.theme.CategoryTextColor
import com.example.ui.theme.CategoryTimeColor
import com.example.ui.theme.EditorialPrimary

enum class ToolCategory(
  val displayName: String,
  val shortName: String,
  val iconName: String,
  val accentColor: Color
) {
  ALL("Semua Fitur", "Semua", "apps", EditorialPrimary),
  FAVORITES("Alat Favorit", "Favorit", "star", Color(0xFFF59E0B)),
  MATH("Kalkulator & Keuangan", "Kalkulator", "calculate", CategoryMathColor),
  CONVERTER("Konversi Satuan", "Konversi", "swap_horiz", CategoryConverterColor),
  TEXT("Teks & Tipografi", "Teks", "format_shapes", CategoryTextColor),
  TIME("Waktu & Produktivitas", "Waktu", "schedule", CategoryTimeColor),
  DESIGN("Visual & Desain", "Desain", "palette", CategoryDesignColor),
  DEVICE("Sensor & Utility HP", "Sensor", "smartphone", CategoryDeviceColor),
  HEALTH("Kesehatan & Tubuh", "Kesehatan", "favorite", CategoryHealthColor),
  RANDOM("Pengacak & Pilihan", "Pengacak", "casino", CategoryRandomColor)
}

data class ToolDefinition(
  val id: String,
  val name: String,
  val category: ToolCategory,
  val description: String,
  val tags: List<String>,
  val badge: String? = null,
  val iconSymbol: String
)

object ToolRegistry {
  val allTools: List<ToolDefinition> = listOf(
    // -------------------------------------------------------------
    // 1. MATEMATIKA & KEUANGAN (16 Tools)
    // -------------------------------------------------------------
    ToolDefinition(
      id = "math_std_calc",
      name = "Kalkulator Standar & Ilmiah",
      category = ToolCategory.MATH,
      description = "Operasi aritmatika, persen, trigonometri, dan riwayat hitung.",
      tags = listOf("tambah", "kurang", "kali", "bagi", "sin", "cos", "tan", "akar", "pangkat"),
      badge = "Populer",
      iconSymbol = "calculate"
    ),
    ToolDefinition(
      id = "math_discount",
      name = "Kalkulator Diskon & Promo",
      category = ToolCategory.MATH,
      description = "Hitung harga akhir, potongan harga, dan diskon bertingkat (misal: 50%+20%).",
      tags = listOf("diskon", "sale", "belanja", "promo", "potongan", "harga"),
      badge = "Belanja",
      iconSymbol = "percent"
    ),
    ToolDefinition(
      id = "math_split_bill",
      name = "Bagi Tagihan & Tip (Split Bill)",
      category = ToolCategory.MATH,
      description = "Bagi total nota makanan/minuman rata antar teman + hitung tip.",
      tags = listOf("patungan", "makan", "nongkrong", "tip", "restoran", "tagihan"),
      badge = "Sosial",
      iconSymbol = "receipt"
    ),
    ToolDefinition(
      id = "math_loan_emi",
      name = "Kalkulator Pinjaman & Angsuran",
      category = ToolCategory.MATH,
      description = "Simulasi cicilan bulanan KPR, motor/mobil, dan total bunga pinjaman.",
      tags = listOf("kredit", "kpr", "cicilan", "pinjaman", "bunga", "angsuran", "emi"),
      badge = "Keuangan",
      iconSymbol = "account_balance"
    ),
    ToolDefinition(
      id = "math_percent_change",
      name = "Persentase & Perubahan Nilai",
      category = ToolCategory.MATH,
      description = "Hitung X% dari Y, kenaikan/penurunan persentase antar dua angka.",
      tags = listOf("persen", "kenaikan", "penurunan", "rasio", "margin"),
      iconSymbol = "trending_up"
    ),
    ToolDefinition(
      id = "math_base_converter",
      name = "Konverter Basis Angka (Hex/Bin/Dec/Oct)",
      category = ToolCategory.MATH,
      description = "Ubah instan angka Desimal, Biner, Heksadesimal, dan Oktal.",
      tags = listOf("biner", "hex", "desimal", "oktal", "programmer", "bit"),
      badge = "Dev",
      iconSymbol = "data_object"
    ),
    ToolDefinition(
      id = "math_gcd_lcm",
      name = "FPB, KPK & Faktorial",
      category = ToolCategory.MATH,
      description = "Hitung Faktor Persekutuan Terbesar, Kelipatan Terkecil, & N!.",
      tags = listOf("fpb", "kpk", "faktorial", "matematika", "gcd", "lcm"),
      iconSymbol = "functions"
    ),
    ToolDefinition(
      id = "math_prime_checker",
      name = "Cek Bilangan Prima & Faktor",
      category = ToolCategory.MATH,
      description = "Deteksi apakah suatu angka adalah bilangan prima dan faktorisasi primanya.",
      tags = listOf("prima", "prime", "faktor", "angka"),
      iconSymbol = "verified"
    ),
    ToolDefinition(
      id = "math_statistics",
      name = "Statistik (Mean, Median, Modus, StdDev)",
      category = ToolCategory.MATH,
      description = "Analisis data angka: Rata-rata, Nilai Tengah, Modus, Varian, & Deviasi.",
      tags = listOf("mean", "median", "modus", "standar deviasi", "statistik", "data"),
      iconSymbol = "analytics"
    ),
    ToolDefinition(
      id = "math_age_calculator",
      name = "Penghitung Umur & Weton Lahir",
      category = ToolCategory.MATH,
      description = "Hitung umur presisi (tahun, bulan, hari, jam) dan hari lahir.",
      tags = listOf("umur", "usia", "ulang tahun", "hari lahir", "zodiak"),
      badge = "Populer",
      iconSymbol = "cake"
    ),
    ToolDefinition(
      id = "math_date_diff",
      name = "Selisih Hari & Kalender Durasi",
      category = ToolCategory.MATH,
      description = "Hitung jumlah hari kerja, minggu, atau tambah/kurang hari dari tanggal.",
      tags = listOf("selisih tanggal", "jarak hari", "durasi", "kalender"),
      iconSymbol = "date_range"
    ),
    ToolDefinition(
      id = "math_compound_interest",
      name = "Bunga Majemuk & Investasi",
      category = ToolCategory.MATH,
      description = "Simulasi proyeksi tabungan, deposito, reksadana, dan investasi masa depan.",
      tags = listOf("investasi", "bunga majemuk", "deposito", "cagr", "saham", "reksadana"),
      badge = "Cuan",
      iconSymbol = "savings"
    ),
    ToolDefinition(
      id = "math_profit_margin",
      name = "Margin Keuntungan & Markup",
      category = ToolCategory.MATH,
      description = "Hitung harga jual ideal dari modal (HPP), persentase margin, dan profit.",
      tags = listOf("margin", "markup", "profit", "laba", "hpp", "jualan", "bisnis"),
      badge = "Bisnis",
      iconSymbol = "storefront"
    ),
    ToolDefinition(
      id = "math_tax_vat",
      name = "Pajak & PPN (Tax Calculator)",
      category = ToolCategory.MATH,
      description = "Hitung Pajak Pertambahan Nilai (PPN 11%/12%), PPh, dan harga sebelum/sesudah pajak.",
      tags = listOf("pajak", "ppn", "pph", "tax", "faktur"),
      iconSymbol = "request_quote"
    ),
    ToolDefinition(
      id = "math_matrix",
      name = "Determinan & Invers Matriks 2x2",
      category = ToolCategory.MATH,
      description = "Operasi aljabar matriks 2x2: determinan, adjoin, dan invers instan.",
      tags = listOf("matriks", "determinan", "invers", "aljabar"),
      iconSymbol = "grid_view"
    ),
    ToolDefinition(
      id = "math_geometry_calc",
      name = "Geometri: Luas & Keliling Bentuk",
      category = ToolCategory.MATH,
      description = "Rumus instan luas & volume: Lingkaran, Segitiga, Tabung, Kerucut, Balok.",
      tags = listOf("luas", "keliling", "volume", "lingkaran", "segitiga", "tabung", "geometri"),
      iconSymbol = "square_foot"
    ),

    // -------------------------------------------------------------
    // 2. KONVERSI SATUAN (18 Tools)
    // -------------------------------------------------------------
    ToolDefinition(
      id = "conv_length",
      name = "Konversi Panjang & Jarak",
      category = ToolCategory.CONVERTER,
      description = "Meter, Kilometer, Sentimeter, Milimeter, Inci, Kaki, Yard, Mil.",
      tags = listOf("panjang", "meter", "km", "inci", "feet", "yard", "jarak"),
      badge = "Populer",
      iconSymbol = "straighten"
    ),
    ToolDefinition(
      id = "conv_weight",
      name = "Konversi Berat & Massa",
      category = ToolCategory.CONVERTER,
      description = "Kilogram, Gram, Miligram, Pon (lb), Ons (oz), Ton, Kuintal.",
      tags = listOf("berat", "kg", "gram", "lbs", "ons", "ton", "massa"),
      badge = "Populer",
      iconSymbol = "scale"
    ),
    ToolDefinition(
      id = "conv_temperature",
      name = "Konversi Suhu",
      category = ToolCategory.CONVERTER,
      description = "Celsius, Fahrenheit, Kelvin, Reamur, Rankine.",
      tags = listOf("suhu", "celsius", "fahrenheit", "kelvin", "reamur", "panas"),
      badge = "Dasar",
      iconSymbol = "thermostat"
    ),
    ToolDefinition(
      id = "conv_speed",
      name = "Konversi Kecepatan",
      category = ToolCategory.CONVERTER,
      description = "km/jam, m/detik, mph (mil/jam), Knot laut, Mach, ft/s.",
      tags = listOf("kecepatan", "kmh", "mph", "knot", "speed", "laju"),
      iconSymbol = "speed"
    ),
    ToolDefinition(
      id = "conv_volume",
      name = "Konversi Volume & Cairan",
      category = ToolCategory.CONVERTER,
      description = "Liter, Mililiter, Galon (US/UK), Cangkir, Sendok, Fluid Ounce, m³.",
      tags = listOf("volume", "liter", "ml", "galon", "cup", "cairan", "kubik"),
      iconSymbol = "water_drop"
    ),
    ToolDefinition(
      id = "conv_area",
      name = "Konversi Luas Area & Tanah",
      category = ToolCategory.CONVERTER,
      description = "m², Kilometer², Hektar, Acre, Kaki Persegi (sq ft), Ru/Tumbak.",
      tags = listOf("luas", "hektar", "acre", "meter persegi", "tanah"),
      iconSymbol = "crop_free"
    ),
    ToolDefinition(
      id = "conv_pressure",
      name = "Konversi Tekanan Udara / Ban",
      category = ToolCategory.CONVERTER,
      description = "Pascal, Bar, PSI (Ban), Atmosfer (atm), mmHg, Torr.",
      tags = listOf("tekanan", "psi", "bar", "pascal", "ban", "atm"),
      iconSymbol = "compress"
    ),
    ToolDefinition(
      id = "conv_energy",
      name = "Konversi Energi & Kalori",
      category = ToolCategory.CONVERTER,
      description = "Joule, Kilojoule, Kalori makanan (kcal), Watt-hour (Wh), BTU.",
      tags = listOf("energi", "joule", "kalori", "kcal", "wh", "kwh"),
      iconSymbol = "bolt"
    ),
    ToolDefinition(
      id = "conv_power",
      name = "Konversi Daya Listrik & Mesin",
      category = ToolCategory.CONVERTER,
      description = "Watt, Kilowatt (kW), Horsepower (HP / PK AC), BTU/jam.",
      tags = listOf("daya", "watt", "kw", "hp", "pk", "mesin"),
      iconSymbol = "electric_bolt"
    ),
    ToolDefinition(
      id = "conv_data_size",
      name = "Konversi Ukuran Data Digital",
      category = ToolCategory.CONVERTER,
      description = "Byte, Kilobyte (KB), Megabyte (MB), Gigabyte (GB), Terabyte (TB), PB.",
      tags = listOf("data", "mb", "gb", "tb", "byte", "file", "kuota"),
      badge = "IT",
      iconSymbol = "storage"
    ),
    ToolDefinition(
      id = "conv_bandwidth",
      name = "Kecepatan Internet & Bandwidth",
      category = ToolCategory.CONVERTER,
      description = "Mbps ke MB/s, Kbps, Gbps, dan estimasi waktu download file.",
      tags = listOf("download", "mbps", "mbs", "internet", "kecepatan transfer"),
      iconSymbol = "wifi"
    ),
    ToolDefinition(
      id = "conv_time_units",
      name = "Konversi Satuan Waktu",
      category = ToolCategory.CONVERTER,
      description = "Detik, Milidetik, Menit, Jam, Hari, Minggu, Bulan, Tahun, Abad.",
      tags = listOf("waktu", "detik", "menit", "jam", "hari", "tahun"),
      iconSymbol = "timer"
    ),
    ToolDefinition(
      id = "conv_angle",
      name = "Konversi Sudut & Kemiringan",
      category = ToolCategory.CONVERTER,
      description = "Derajat (°), Radian (rad), Gradian (grad), Persen Slope.",
      tags = listOf("sudut", "derajat", "radian", "trigonometri"),
      iconSymbol = "rotate_right"
    ),
    ToolDefinition(
      id = "conv_fuel_economy",
      name = "Konsumsi Bahan Bakar Kendaraan",
      category = ToolCategory.CONVERTER,
      description = "km/Liter, Liter/100km, dan US MPG (Miles per Gallon).",
      tags = listOf("bensin", "bbm", "km/l", "mpg", "irit", "konsumsi"),
      iconSymbol = "local_gas_station"
    ),
    ToolDefinition(
      id = "conv_torque",
      name = "Konversi Torsi Otomotif",
      category = ToolCategory.CONVERTER,
      description = "Newton-meter (N·m), Foot-pound (ft·lb), Inch-pound, kgf·m.",
      tags = listOf("torsi", "nm", "ftlb", "mesin", "baut"),
      iconSymbol = "build"
    ),
    ToolDefinition(
      id = "conv_frequency",
      name = "Konversi Frekuensi & Putaran",
      category = ToolCategory.CONVERTER,
      description = "Hertz (Hz), kHz, MHz, GHz, dan RPM (Rotasi per Menit).",
      tags = listOf("hertz", "hz", "mhz", "rpm", "frekuensi"),
      iconSymbol = "graphic_eq"
    ),
    ToolDefinition(
      id = "conv_typography",
      name = "Konverter Tipografi UI (px / dp / sp / rem)",
      category = ToolCategory.CONVERTER,
      description = "Konversi instan Pixel (px), Point (pt), REM, EM, Android dp & sp.",
      tags = listOf("pixel", "dp", "sp", "rem", "font", "css", "desain"),
      badge = "UI/UX",
      iconSymbol = "text_fields"
    ),
    ToolDefinition(
      id = "conv_cooking",
      name = "Konversi Takaran Resep Masak",
      category = ToolCategory.CONVERTER,
      description = "Sendok makan (sdm), Sendok teh (sdt), Cangkir (cup), ml, gram.",
      tags = listOf("masak", "resep", "sdm", "sdt", "cup", "baking", "dapur"),
      badge = "Dapur",
      iconSymbol = "soup_kitchen"
    ),

    // -------------------------------------------------------------
    // 3. TEKS & TIPOGRAFI (16 Tools)
    // -------------------------------------------------------------
    ToolDefinition(
      id = "text_counter",
      name = "Penghitung Kata & Karakter",
      category = ToolCategory.TEXT,
      description = "Hitung kata, karakter (dengan/tanpa spasi), paragraf, dan estimasi waktu baca.",
      tags = listOf("kata", "karakter", "paragraf", "jumlah kata", "skripsi", "artikel"),
      badge = "Populer",
      iconSymbol = "pin"
    ),
    ToolDefinition(
      id = "text_case_converter",
      name = "Pengubah Kapital Teks (Case)",
      category = ToolCategory.TEXT,
      description = "UPPERCASE, lowercase, Title Case, camelCase, snake_case, kebab-case.",
      tags = listOf("kapital", "huruf besar", "camelcase", "snake_case", "title"),
      badge = "Penting",
      iconSymbol = "text_format"
    ),
    ToolDefinition(
      id = "text_reverser",
      name = "Pembalik Teks & Efek Cermin",
      category = ToolCategory.TEXT,
      description = "Balik urutan huruf, balik kata, dan teks terbalik vertikal (upside-down).",
      tags = listOf("balik teks", "reverse", "mirror", "terbalik"),
      iconSymbol = "swap_calls"
    ),
    ToolDefinition(
      id = "text_morse",
      name = "Kode Morse Encoder / Decoder",
      category = ToolCategory.TEXT,
      description = "Terjemahkan teks ke Morse & sebaliknya dengan preview suara/flash.",
      tags = listOf("morse", "sandi", "pramuka", "titik garis", "sos"),
      iconSymbol = "more_horiz"
    ),
    ToolDefinition(
      id = "text_caesar_cipher",
      name = "Sandi Caesar & ROT13 Enkripsi",
      category = ToolCategory.TEXT,
      description = "Enkripsi dan dekripsi pesan rahasia dengan pergeseran huruf kustom.",
      tags = listOf("cipher", "sandi caesar", "rot13", "kripto", "rahasia"),
      iconSymbol = "lock"
    ),
    ToolDefinition(
      id = "text_base64",
      name = "Base64 Encoder / Decoder",
      category = ToolCategory.TEXT,
      description = "Encode teks ke format Base64 dan decode string Base64 kembali.",
      tags = listOf("base64", "encode", "decode", "developer", "keamanan"),
      badge = "Dev",
      iconSymbol = "code"
    ),
    ToolDefinition(
      id = "text_url_codec",
      name = "URL Encoder / Decoder & Slug",
      category = ToolCategory.TEXT,
      description = "Ubah teks menjadi URL-safe encoding (%20) dan URL slug SEO.",
      tags = listOf("url", "encode", "uri", "slug", "link"),
      iconSymbol = "link"
    ),
    ToolDefinition(
      id = "text_lorem_ipsum",
      name = "Generator Teks Lorem Ipsum",
      category = ToolCategory.TEXT,
      description = "Buat teks placeholder dummy per kata, kalimat, atau paragraf.",
      tags = listOf("lorem", "ipsum", "dummy", "placeholder", "teks contoh"),
      iconSymbol = "article"
    ),
    ToolDefinition(
      id = "text_fancy_unicode",
      name = "Font Keren & Fancy Unicode Styler",
      category = ToolCategory.TEXT,
      description = "Ubah teks biasa jadi tulisan aesthetic, bold, gothic, italic, dan berlingkar.",
      tags = listOf("font keren", "bio ig", "aesthetic", "unicode", "bold text"),
      badge = "Kreatif",
      iconSymbol = "auto_awesome"
    ),
    ToolDefinition(
      id = "text_cleaner",
      name = "Pembersih Spasi & Baris Kosong",
      category = ToolCategory.TEXT,
      description = "Hapus spasi ganda, trailing spaces, baris kosong berlebih, dan tab.",
      tags = listOf("hapus spasi", "cleaner", "trim", "format teks"),
      iconSymbol = "cleaning_services"
    ),
    ToolDefinition(
      id = "text_sorter",
      name = "Penyortir Baris Teks (A-Z, Z-A)",
      category = ToolCategory.TEXT,
      description = "Urutkan daftar baris menurut alfabetis, panjang karakter, atau acak.",
      tags = listOf("sort", "urutkan", "alfabet", "daftar", "a-z"),
      iconSymbol = "sort_by_alpha"
    ),
    ToolDefinition(
      id = "text_deduplicate",
      name = "Penghapus Baris Duplikat",
      category = ToolCategory.TEXT,
      description = "Cari dan bersihkan item atau baris teks yang kembar/duplikat.",
      tags = listOf("duplikat", "unique", "hapus ganda", "list filter"),
      iconSymbol = "filter_alt"
    ),
    ToolDefinition(
      id = "text_json_formatter",
      name = "JSON Formatter & Validator",
      category = ToolCategory.TEXT,
      description = "Rapikan (beautify/minify) struktur JSON dan cek validitas syntax.",
      tags = listOf("json", "beautify", "minify", "format json", "api"),
      badge = "Dev",
      iconSymbol = "integration_instructions"
    ),
    ToolDefinition(
      id = "text_repeater",
      name = "Pengulang Teks (Text Repeater)",
      category = ToolCategory.TEXT,
      description = "Duplikasi kalimat atau emotikon sebanyak N kali dengan pemisah kustom.",
      tags = listOf("repeat", "spam", "ulang", "duplikasi"),
      iconSymbol = "repeat"
    ),
    ToolDefinition(
      id = "text_binary_codec",
      name = "Teks ke Biner & Biner ke Teks",
      category = ToolCategory.TEXT,
      description = "Ubah setiap karakter tulisan menjadi kode biner 8-bit (0 dan 1).",
      tags = listOf("biner", "01", "binary text", "ascii"),
      iconSymbol = "terminal"
    ),
    ToolDefinition(
      id = "text_hash_generator",
      name = "Hash Generator (MD5 / SHA-256)",
      category = ToolCategory.TEXT,
      description = "Generate checksum hash MD5, SHA-1, SHA-256, dan SHA-512 dari teks.",
      tags = listOf("hash", "md5", "sha256", "sha1", "checksum", "kripto"),
      badge = "Keamanan",
      iconSymbol = "fingerprint"
    ),

    // -------------------------------------------------------------
    // 4. WAKTU & PRODUKTIVITAS (14 Tools)
    // -------------------------------------------------------------
    ToolDefinition(
      id = "time_stopwatch",
      name = "Stopwatch Presisi & Catat Lap",
      category = ToolCategory.TIME,
      description = "Pengukur waktu milidetik dengan tombol lap split dan riwayat catatan.",
      tags = listOf("stopwatch", "lap", "waktu", "olahraga", "lari"),
      badge = "Populer",
      iconSymbol = "timer"
    ),
    ToolDefinition(
      id = "time_pomodoro",
      name = "Pomodoro Timer Fokus & Istirahat",
      category = ToolCategory.TIME,
      description = "Metode 25 menit fokus belajar/kerja + 5 menit istirahat dengan alarm suara.",
      tags = listOf("pomodoro", "fokus", "belajar", "kerja", "produktivitas"),
      badge = "Fokus",
      iconSymbol = "alarm"
    ),
    ToolDefinition(
      id = "time_countdown",
      name = "Hitung Mundur Target (Countdown)",
      category = ToolCategory.TIME,
      description = "Timer hitung mundur untuk acara penting, ujian, liburan, atau deadline.",
      tags = listOf("countdown", "hitung mundur", "deadline", "event"),
      iconSymbol = "hourglass_empty"
    ),
    ToolDefinition(
      id = "time_world_clock",
      name = "Jam Dunia & Konversi Zona Waktu",
      category = ToolCategory.TIME,
      description = "Pantau waktu Jakarta (WIB), WITA, WIT, London (GMT), Tokyo, New York (EST).",
      tags = listOf("jam dunia", "wib", "wita", "wit", "gmt", "utc", "timezone"),
      iconSymbol = "public"
    ),
    ToolDefinition(
      id = "time_metronome",
      name = "Metronom Musik (BPM & Ketukan)",
      category = ToolCategory.TIME,
      description = "Atur tempo 30-260 BPM dengan ketukan audio/vibrasi visual untuk latihan musik.",
      tags = listOf("metronom", "bpm", "tempo", "gitar", "piano", "musik"),
      badge = "Musik",
      iconSymbol = "music_note"
    ),
    ToolDefinition(
      id = "time_tap_bpm",
      name = "Tap Tempo (Hitung BPM Ketukan)",
      category = ToolCategory.TIME,
      description = "Ketahui kecepatan BPM lagu dengan mengetuk layar sesuai irama musik.",
      tags = listOf("tap tempo", "ketuk bpm", "irama", "lagu"),
      iconSymbol = "touch_app"
    ),
    ToolDefinition(
      id = "time_work_calculator",
      name = "Kalkulator Jam Kerja & Gaji Lembur",
      category = ToolCategory.TIME,
      description = "Hitung total durasi kerja harian dikurangi istirahat dan perkiraan honor.",
      tags = listOf("jam kerja", "lembur", "gaji", "timesheet", "absen"),
      iconSymbol = "badge"
    ),
    ToolDefinition(
      id = "time_interval_hiit",
      name = "Timer Interval Tabata & HIIT",
      category = ToolCategory.TIME,
      description = "Pengatur waktu putaran olahraga (Work / Rest / Sets) untuk fitness.",
      tags = listOf("tabata", "hiit", "interval", "workout", "gym", "olahraga"),
      badge = "Fit",
      iconSymbol = "fitness_center"
    ),
    ToolDefinition(
      id = "time_scratchpad",
      name = "Catatan Cepat (Quick Scratchpad)",
      category = ToolCategory.TIME,
      description = "Buku catatan kilat dengan fitur auto-save lokal dan salin instan.",
      tags = listOf("catatan", "notes", "memo", "coretan", "simpan"),
      badge = "Praktis",
      iconSymbol = "edit_note"
    ),
    ToolDefinition(
      id = "time_task_checklist",
      name = "Checklist Tugas Sederhana",
      category = ToolCategory.TIME,
      description = "Daftar to-do harian yang dapat dicentang dan dibersihkan sekali klik.",
      tags = listOf("checklist", "todo", "tugas", "daftar belanja"),
      iconSymbol = "checklist"
    ),
    ToolDefinition(
      id = "time_hydration",
      name = "Pelacak Minum Air Harian",
      category = ToolCategory.TIME,
      description = "Pantau target 2000ml air minum per hari dengan tombol tambah cepat per gelas.",
      tags = listOf("minum air", "hidrasi", "sehat", "gelas", "target"),
      iconSymbol = "local_drink"
    ),
    ToolDefinition(
      id = "time_habit_tracker",
      name = "Penghitung Streak Kebiasaan",
      category = ToolCategory.TIME,
      description = "Pantau konsistensi kebiasaan positif dan rekor hari berturut-turut.",
      tags = listOf("streak", "kebiasaan", "habit", "disiplin"),
      iconSymbol = "local_fire_department"
    ),
    ToolDefinition(
      id = "time_military_clock",
      name = "Konversi Jam 24H & Militer",
      category = ToolCategory.TIME,
      description = "Konversi waktu format 24 jam ke 12 jam AM/PM dan nama fonetik militer.",
      tags = listOf("jam militer", "24 jam", "am pm", "waktu"),
      iconSymbol = "schedule"
    ),
    ToolDefinition(
      id = "time_working_days",
      name = "Penghitung Hari Kerja & Libur",
      category = ToolCategory.TIME,
      description = "Hitung jumlah hari efektif kerja (tanpa Sabtu & Minggu) dalam rentang tanggal.",
      tags = listOf("hari kerja", "weekend", "libur", "efektif"),
      iconSymbol = "event_available"
    ),

    // -------------------------------------------------------------
    // 5. VISUAL, WARNA & DESAIN (12 Tools)
    // -------------------------------------------------------------
    ToolDefinition(
      id = "design_color_picker",
      name = "Pemilih Warna HEX, RGB, HSL",
      category = ToolCategory.DESIGN,
      description = "Eksplorasi warna dengan slider RGB, HSV, kode HEX, dan salin instan.",
      tags = listOf("color picker", "hex", "rgb", "hsl", "warna", "desain"),
      badge = "Populer",
      iconSymbol = "colorize"
    ),
    ToolDefinition(
      id = "design_palette_generator",
      name = "Generator Skema Palet Warna",
      category = ToolCategory.DESIGN,
      description = "Hasilkan kombinasi warna Harmonis: Komplementer, Analog, Triadik, Monokrom.",
      tags = listOf("palet warna", "komplementer", "triadik", "harmoni", "palette"),
      badge = "Kreatif",
      iconSymbol = "palette"
    ),
    ToolDefinition(
      id = "design_contrast_checker",
      name = "Pemeriksa Kontras Warna (WCAG)",
      category = ToolCategory.DESIGN,
      description = "Uji rasio kontras teks & background agar ramah mata dan lolos standar aksesibilitas.",
      tags = listOf("kontras", "wcag", "aksesibilitas", "rasio warna", "ui"),
      iconSymbol = "contrast"
    ),
    ToolDefinition(
      id = "design_gradient_maker",
      name = "Pembuat Gradien CSS & Android",
      category = ToolCategory.DESIGN,
      description = "Buat gradien 2-3 warna dengan sudut kustom dan salin kode CSS / Jetpack Compose.",
      tags = listOf("gradien", "linear gradient", "css", "desain latar"),
      iconSymbol = "gradient"
    ),
    ToolDefinition(
      id = "design_qr_generator",
      name = "Pembuat Kode QR (Teks, URL, WiFi)",
      category = ToolCategory.DESIGN,
      description = "Hasilkan barcode QR code dari tautan, teks, nomor WhatsApp, atau konfigurasi WiFi.",
      tags = listOf("qr code", "kode qr", "barcode", "buat qr", "link"),
      badge = "Wajib",
      iconSymbol = "qr_code_2"
    ),
    ToolDefinition(
      id = "design_barcode_generator",
      name = "Pembuat Barcode 1D (Code128)",
      category = ToolCategory.DESIGN,
      description = "Generate tampilan garis barcode Code-128 dan nomor seri barang.",
      tags = listOf("barcode", "code 128", "garis", "sku", "toko"),
      iconSymbol = "view_column"
    ),
    ToolDefinition(
      id = "design_aspect_ratio",
      name = "Kalkulator Rasio Aspek (16:9, 4:3)",
      category = ToolCategory.DESIGN,
      description = "Hitung dimensi lebar/tinggi gambar & video (16:9, 9:16 Reels, 4:3, 1:1, 21:9).",
      tags = listOf("aspect ratio", "16:9", "resolusi", "lebar", "tinggi", "video"),
      iconSymbol = "aspect_ratio"
    ),
    ToolDefinition(
      id = "design_ppi_dpi",
      name = "Kalkulator Kepadatan Layar (PPI/DPI)",
      category = ToolCategory.DESIGN,
      description = "Hitung kerapatan pixel per inch berdasarkan resolusi dan ukuran diagonal layar.",
      tags = listOf("ppi", "dpi", "layar", "pixel density", "monitor"),
      iconSymbol = "screenshot"
    ),
    ToolDefinition(
      id = "design_signature_pad",
      name = "Kanvas Tanda Tangan Digital",
      category = ToolCategory.DESIGN,
      description = "Tanda tangan jari halus di layar dengan opsi hapus dan unduh/salin.",
      tags = listOf("tanda tangan", "signature", "paraf", "gambar", "coret"),
      badge = "Berguna",
      iconSymbol = "draw"
    ),
    ToolDefinition(
      id = "design_screen_light",
      name = "Lampu Layar Penuh (Soft Light)",
      category = ToolCategory.DESIGN,
      description = "Jadikan layar sumber cahaya lembut dengan pilihan warna putih, hangat, atau RGB.",
      tags = listOf("lampu layar", "soft light", "selfie light", "penerang"),
      iconSymbol = "light_mode"
    ),
    ToolDefinition(
      id = "design_dead_pixel_test",
      name = "Uji Layar Dead Pixel",
      category = ToolCategory.DESIGN,
      description = "Periksa cacat layar AMOLED/IPS dengan siklus warna murni (Merah, Hijau, Biru, Hitam, Putih).",
      tags = listOf("dead pixel", "tes layar", "layar rusak", "lcd", "amoled"),
      iconSymbol = "tv"
    ),
    ToolDefinition(
      id = "design_avatar_generator",
      name = "Pembuat Avatar Inisial & Pola",
      category = ToolCategory.DESIGN,
      description = "Hasilkan foto profil inisial aesthetic dengan gradien warna modern.",
      tags = listOf("avatar", "foto profil", "inisial", "pfp"),
      iconSymbol = "account_circle"
    ),

    // -------------------------------------------------------------
    // 6. SENSOR & UTILITY HP (14 Tools)
    // -------------------------------------------------------------
    ToolDefinition(
      id = "dev_flashlight",
      name = "Senter & Strobo SOS",
      category = ToolCategory.DEVICE,
      description = "Nyalakan lampu kilat flash HP dengan mode senter konstan atau kedip strobo cepat.",
      tags = listOf("senter", "flashlight", "strobo", "sos", "lampu flash"),
      badge = "Wajib",
      iconSymbol = "flashlight_on"
    ),
    ToolDefinition(
      id = "dev_decibel_meter",
      name = "Pengukur Kebisingan Suara (dB)",
      category = ToolCategory.DEVICE,
      description = "Pantau intensitas suara lingkungan sekitar secara realtime dalam satuan Desibel.",
      tags = listOf("desibel", "db meter", "kebisingan", "suara", "mikrofon"),
      badge = "Sensor",
      iconSymbol = "volume_up"
    ),
    ToolDefinition(
      id = "dev_bubble_level",
      name = "Waterpas & Pengukur Kemiringan",
      category = ToolCategory.DEVICE,
      description = "Gunakan sensor akselerometer HP untuk mengecek kerataan meja, foto, atau lantai.",
      tags = listOf("waterpas", "bubble level", "kemiringan", "rata", "sensor gerak"),
      badge = "Presisi",
      iconSymbol = "architecture"
    ),
    ToolDefinition(
      id = "dev_compass",
      name = "Kompas Digital & Penunjuk Derajat",
      category = ToolCategory.DEVICE,
      description = "Petunjuk arah mata angin (Utara, Selatan, Timur, Barat) dan derajat azimuth.",
      tags = listOf("kompas", "arah", "kiblat", "utara", "azimuth"),
      badge = "Arah",
      iconSymbol = "explore"
    ),
    ToolDefinition(
      id = "dev_device_info",
      name = "Informasi Spesifikasi Perangkat",
      category = ToolCategory.DEVICE,
      description = "Cek detail versi Android, prosesor, arsitektur CPU, RAM, layar, dan model HP.",
      tags = listOf("info hp", "spesifikasi", "android version", "hardware", "cpu"),
      badge = "Info",
      iconSymbol = "info"
    ),
    ToolDefinition(
      id = "dev_vibration_tester",
      name = "Penguji Getar & Haptic Feedback",
      category = ToolCategory.DEVICE,
      description = "Tes motor vibrasi ponsel dengan pola getar ketukan halus, detak, dan ritme konstan.",
      tags = listOf("getar", "vibrasi", "haptic", "tes motor"),
      iconSymbol = "vibration"
    ),
    ToolDefinition(
      id = "dev_sound_generator",
      name = "Generator Frekuensi Suara (Hz)",
      category = ToolCategory.DEVICE,
      description = "Hasilkan gelombang audio sinus murni dari 20 Hz hingga 20.000 Hz untuk tes speaker.",
      tags = listOf("frekuensi", "generator nada", "speaker test", "audio hz", "sinus"),
      badge = "Audio",
      iconSymbol = "graphic_eq"
    ),
    ToolDefinition(
      id = "dev_white_noise",
      name = "Suara Relaksasi & White Noise",
      category = ToolCategory.DEVICE,
      description = "Bunyi White Noise, Pink Noise, dan desiran rileks untuk tidur & fokus belajar.",
      tags = listOf("white noise", "pink noise", "tidur", "fokus", "rileks"),
      badge = "Tenang",
      iconSymbol = "waves"
    ),
    ToolDefinition(
      id = "dev_tally_counter",
      name = "Penghitung Tasbih & Tally Counter",
      category = ToolCategory.DEVICE,
      description = "Penghitung klik multi-kategori dengan getar lembut dan tombol reset cepat.",
      tags = listOf("tasbih", "tally counter", "penghitung", "zikir", "klik"),
      badge = "Populer",
      iconSymbol = "touch_app"
    ),
    ToolDefinition(
      id = "dev_typing_speed",
      name = "Uji Kecepatan Mengetik (WPM)",
      category = ToolCategory.DEVICE,
      description = "Ketahui Words Per Minute (WPM) dan akurasi mengetik jarimu di keyboard ponsel.",
      tags = listOf("wpm", "kecepatan ketik", "typing test", "akurasi"),
      iconSymbol = "keyboard"
    ),
    ToolDefinition(
      id = "dev_reaction_time",
      name = "Tes Refleks & Waktu Reaksi",
      category = ToolCategory.DEVICE,
      description = "Uji seberapa cepat matamu merespons perubahan warna layar dalam milidetik.",
      tags = listOf("refleks", "reaksi", "milidetik", "game reflex"),
      iconSymbol = "flash_on"
    ),
    ToolDefinition(
      id = "dev_step_estimator",
      name = "Estimator Langkah & Kalori Jalan",
      category = ToolCategory.DEVICE,
      description = "Hitung perkiraan jarak kilometer dan kalori terbakar dari jumlah langkah.",
      tags = listOf("langkah", "pedometer", "jalan kaki", "kalori"),
      iconSymbol = "directions_walk"
    ),
    ToolDefinition(
      id = "dev_battery_guide",
      name = "Status Baterai & Estimasi Daya",
      category = ToolCategory.DEVICE,
      description = "Pantau persentase baterai, voltase, status pengisian, dan tips keawetan baterai.",
      tags = listOf("baterai", "battery", "cas", "daya tahan"),
      iconSymbol = "battery_charging_full"
    ),
    ToolDefinition(
      id = "dev_sos_beacon",
      name = "Pemancar Darurat S.O.S",
      category = ToolCategory.DEVICE,
      description = "Pancarkan sinyal darurat internasional Morse SOS (... --- ...) melalui layar dan senter.",
      tags = listOf("sos", "darurat", "sinyal", "morse darurat"),
      iconSymbol = "warning"
    ),

    // -------------------------------------------------------------
    // 7. KESEHATAN & TUBUH (12 Tools)
    // -------------------------------------------------------------
    ToolDefinition(
      id = "health_bmi",
      name = "Kalkulator BMI & Berat Ideal",
      category = ToolCategory.HEALTH,
      description = "Hitung Body Mass Index, kategori (Kurus/Normal/Gemuk/Obesitas), & rentang berat sehat.",
      tags = listOf("bmi", "berat badan ideal", "timbangan", "kurus", "gemuk", "diet"),
      badge = "Populer",
      iconSymbol = "monitor_weight"
    ),
    ToolDefinition(
      id = "health_bmr_tdee",
      name = "Kebutuhan Kalori Harian (BMR & TDEE)",
      category = ToolCategory.HEALTH,
      description = "Hitung kalori pemeliharaan, kalori defisit (turun berat), dan surplus (naik massa).",
      tags = listOf("bmr", "tdee", "kalori harian", "defisit kalori", "diet", "gym"),
      badge = "Diet",
      iconSymbol = "local_fire_department"
    ),
    ToolDefinition(
      id = "health_body_fat",
      name = "Estimasi Persentase Lemak Tubuh",
      category = ToolCategory.HEALTH,
      description = "Perkiraan kadar lemak (metode US Navy) menggunakan lingkar leher, pinggang, & tinggi.",
      tags = listOf("lemak tubuh", "body fat", "lingkar perut", "fitness"),
      iconSymbol = "fitness_center"
    ),
    ToolDefinition(
      id = "health_water_intake",
      name = "Kalkulator Kebutuhan Air Minum",
      category = ToolCategory.HEALTH,
      description = "Ketahui takaran liter air minum ideal sesuai bobot badan dan intensitas olahraga.",
      tags = listOf("air minum", "kebutuhan air", "hidrasi", "liter"),
      iconSymbol = "water_drop"
    ),
    ToolDefinition(
      id = "health_sleep_cycle",
      name = "Kalkulator Siklus Tidur Nyenyak",
      category = ToolCategory.HEALTH,
      description = "Cari jam tidur atau bangun terbaik berdasarkan siklus gelombang 90 menit agar segar.",
      tags = listOf("tidur", "siklus tidur", "bangun pagi", "insomnia", "rem"),
      badge = "Tidur",
      iconSymbol = "bedtime"
    ),
    ToolDefinition(
      id = "health_breathing",
      name = "Latihan Pernapasan Relaksasi (4-7-8)",
      category = ToolCategory.HEALTH,
      description = "Panduan visual tarik napas, tahan, dan hembuskan untuk redakan stres dan panik.",
      tags = listOf("pernapasan", "relaksasi", "meditasi", "4-7-8", "antistres", "calm"),
      badge = "Rileks",
      iconSymbol = "self_improvement"
    ),
    ToolDefinition(
      id = "health_due_date",
      name = "Prediksi Hari Perkiraan Lahir (HPL)",
      category = ToolCategory.HEALTH,
      description = "Estimasi tanggal kelahiran bayi dan usia kehamilan dari Hari Pertama Haid Terakhir (HPHT).",
      tags = listOf("hpl", "kehamilan", "bayi", "hpht", "kelahiran"),
      iconSymbol = "child_care"
    ),
    ToolDefinition(
      id = "health_quit_smoking",
      name = "Penghematan Berhenti Merokok",
      category = ToolCategory.HEALTH,
      description = "Hitung jumlah uang yang terselamatkan dan batang rokok yang dihindari sejak berhenti.",
      tags = listOf("rokok", "berhenti merokok", "hemat uang", "sehat paru"),
      badge = "Cuan",
      iconSymbol = "smoke_free"
    ),
    ToolDefinition(
      id = "health_calorie_burn",
      name = "Estimator Bakar Kalori Olahraga",
      category = ToolCategory.HEALTH,
      description = "Hitung kalori terbakar saat lari, renang, bersepeda, badminton, atau jalan santai.",
      tags = listOf("bakar kalori", "olahraga", "lari", "bersepeda", "renang"),
      iconSymbol = "directions_run"
    ),
    ToolDefinition(
      id = "health_heart_zones",
      name = "Zona Detak Jantung Latihan (HR Max)",
      category = ToolCategory.HEALTH,
      description = "Hitung zona Fat Burn, Kardio, dan Anaerobik berdasarkan usia & detak jantung istirahat.",
      tags = listOf("detak jantung", "heart rate", "kardio", "fat burn", "zona hr"),
      iconSymbol = "favorite"
    ),
    ToolDefinition(
      id = "health_ovulation",
      name = "Kalkulator Masa Subur & Ovulasi",
      category = ToolCategory.HEALTH,
      description = "Perkiraan masa ovulasi dan jendela kesuburan berdasarkan panjang siklus haid.",
      tags = listOf("masa subur", "ovulasi", "siklus haid", "fertilitas"),
      iconSymbol = "favorite_border"
    ),
    ToolDefinition(
      id = "health_macros",
      name = "Kalkulator Makronutrisi (Diet Karbo/Protein/Lemak)",
      category = ToolCategory.HEALTH,
      description = "Bagi target kalori harian menjadi gram Protein, Karbohidrat, dan Lemak seimbang.",
      tags = listOf("makronutrisi", "protein", "karbohidrat", "diet", "gym nutrition"),
      iconSymbol = "restaurant"
    ),

    // -------------------------------------------------------------
    // 8. PENGACAK & KEPUTUSAN (10 Tools)
    // -------------------------------------------------------------
    ToolDefinition(
      id = "rand_coin_flip",
      name = "Lempar Koin (Coin Flip)",
      category = ToolCategory.RANDOM,
      description = "Simulasi lempar koin Gambar vs Angka dengan animasi fisika dan haptic vibrasi.",
      tags = listOf("lempar koin", "flip coin", "gambar angka", "peluang"),
      badge = "Seru",
      iconSymbol = "monetization_on"
    ),
    ToolDefinition(
      id = "rand_dice_roller",
      name = "Lempar Dadu (1-6 Dadu & D20 RPG)",
      category = ToolCategory.RANDOM,
      description = "Kocok dadu 6-sisi standar atau dadu RPG (D4, D6, D8, D10, D12, D20).",
      tags = listOf("dadu", "dice", "kocok dadu", "rpg", "monopoli"),
      badge = "Game",
      iconSymbol = "casino"
    ),
    ToolDefinition(
      id = "rand_wheel_fortune",
      name = "Roda Keberuntungan (Spin Wheel)",
      category = ToolCategory.RANDOM,
      description = "Putar roda pilihan kustom untuk menentukan pemenang arisan atau menu makan.",
      tags = listOf("spin wheel", "roda putar", "arisan", "undi", "lucky draw"),
      badge = "Populer",
      iconSymbol = "donut_large"
    ),
    ToolDefinition(
      id = "rand_number_picker",
      name = "Generator Angka Acak (RNG)",
      category = ToolCategory.RANDOM,
      description = "Pilih angka acak dalam rentang Min sampai Max tanpa duplikat.",
      tags = listOf("angka acak", "rng", "lotre", "nomor undian"),
      iconSymbol = "pin"
    ),
    ToolDefinition(
      id = "rand_password_generator",
      name = "Pembuat Password Super Kuat",
      category = ToolCategory.RANDOM,
      description = "Buat kata sandi acak dengan huruf besar, kecil, angka, simbol, & cek kekuatannya.",
      tags = listOf("password", "kata sandi", "keamanan", "generator sandi"),
      badge = "Keamanan",
      iconSymbol = "key"
    ),
    ToolDefinition(
      id = "rand_uuid_generator",
      name = "Generator UUID / GUID v4",
      category = ToolCategory.RANDOM,
      description = "Hasilkan deretan Universally Unique Identifier versi 4 sekali klik.",
      tags = listOf("uuid", "guid", "developer", "id unik"),
      badge = "Dev",
      iconSymbol = "fingerprint"
    ),
    ToolDefinition(
      id = "rand_team_shuffler",
      name = "Pengacak Tim & Urutan Kelompok",
      category = ToolCategory.RANDOM,
      description = "Masukkan nama anggota, bagi otomatis ke dalam N tim secara acak dan adil.",
      tags = listOf("bagi tim", "acak kelompok", "tim", "futsal", "games"),
      iconSymbol = "groups"
    ),
    ToolDefinition(
      id = "rand_yes_no",
      name = "Pengambil Keputusan (Ya / Tidak)",
      category = ToolCategory.RANDOM,
      description = "Bingung memilih? Tekan tombol untuk jawaban tegas 'Ya', 'Tidak', atau 'Mungkin'.",
      tags = listOf("ya tidak", "yes or no", "keputusan", "pilihan"),
      iconSymbol = "help"
    ),
    ToolDefinition(
      id = "rand_number_guess",
      name = "Mini Game Tebak Angka 1-100",
      category = ToolCategory.RANDOM,
      description = "Tebak angka rahasia komputer dengan petunjuk 'Terlalu Tinggi' atau 'Terlalu Rendah'.",
      tags = listOf("tebak angka", "game", "permainan santai"),
      iconSymbol = "sports_esports"
    ),
    ToolDefinition(
      id = "rand_nickname_gen",
      name = "Generator Nama Panggilan & Alias",
      category = ToolCategory.RANDOM,
      description = "Hasilkan ide nama panggilan keren, gamer tag, dan alias unik.",
      tags = listOf("nickname", "nama keren", "gamertag", "alias"),
      iconSymbol = "badge"
    )
  )

  fun getToolById(id: String): ToolDefinition? {
    return allTools.find { it.id == id }
  }
}
