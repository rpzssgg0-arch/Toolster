package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.model.ToolDefinition
import com.example.model.ToolRegistry
import com.example.ui.tools.*
import com.example.viewmodel.OmniViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToolDetailScreen(
  toolId: String,
  viewModel: OmniViewModel,
  onNavigateBack: () -> Unit
) {
  val tool = ToolRegistry.getToolById(toolId) ?: ToolRegistry.allTools.first()
  val favorites by viewModel.favoriteIds.collectAsState()
  val isFav = favorites.contains(tool.id)

  Scaffold(
    containerColor = Color(0xFFFEF7FF),
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text(
              text = tool.name,
              style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.2).sp
              ),
              color = Color(0xFF21005D),
              maxLines = 1
            )
            Text(
              text = tool.category.displayName.uppercase(),
              style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.sp,
                fontSize = 10.sp
              ),
              color = Color(0xFF49454F)
            )
          }
        },
        navigationIcon = {
          IconButton(onClick = onNavigateBack) {
            Icon(
              Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Kembali",
              tint = Color(0xFF21005D)
            )
          }
        },
        actions = {
          IconButton(onClick = { viewModel.toggleFavorite(tool.id) }) {
            Icon(
              imageVector = if (isFav) Icons.Filled.Star else Icons.Outlined.StarOutline,
              contentDescription = "Favorit",
              tint = if (isFav) Color(0xFFF59E0B) else Color(0xFF49454F)
            )
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = Color(0xFFFEF7FF)
        )
      )
    }
  ) { paddingValues ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
    ) {
      RenderTool(toolId = tool.id, viewModel = viewModel)
    }
  }
}

@Composable
fun RenderTool(toolId: String, viewModel: OmniViewModel) {
  when (toolId) {
    // 1-16: Math & Finance
    "math_std_calc" -> StandardCalculatorView()
    "math_discount" -> DiscountCalculatorView()
    "math_split_bill" -> SplitBillCalculatorView()
    "math_loan_emi" -> LoanEmiCalculatorView()
    "math_percent_change" -> PercentageCalculatorView()
    "math_base_converter" -> BaseConverterView()
    "math_gcd_lcm" -> GcdLcmView()
    "math_prime_checker" -> PrimeCheckerCalcView()
    "math_statistics" -> StatisticsCalcView()
    "math_age_calculator" -> AgeCalculatorView()
    "math_date_diff" -> DateDiffCalculatorView()
    "math_compound_interest" -> CompoundInterestCalculatorView()
    "math_profit_margin" -> ProfitMarginCalculatorView()
    "math_tax_vat" -> TaxVatCalculatorView()
    "math_matrix" -> Matrix2x2CalculatorView()
    "math_geometry_calc" -> GeometryCalculatorView()

    // 17-34: Unit Converters
    "conv_length" -> LengthConverterView()
    "conv_weight" -> WeightConverterView()
    "conv_temperature" -> TemperatureConverterView()
    "conv_speed" -> SpeedConverterView()
    "conv_volume" -> VolumeConverterView()
    "conv_area" -> AreaConverterView()
    "conv_pressure" -> PressureConverterView()
    "conv_energy" -> EnergyConverterView()
    "conv_power" -> PowerConverterView()
    "conv_digital_storage" -> DataStorageConverterView()
    "conv_bandwidth" -> BandwidthConverterView()
    "conv_time" -> TimeUnitConverterView()
    "conv_angle" -> AngleConverterView()
    "conv_fuel_economy" -> FuelEconomyConverterView()
    "conv_torque" -> TorqueConverterView()
    "conv_frequency" -> FrequencyConverterView()
    "conv_typography" -> TypographyConverterView()
    "conv_cooking" -> CookingConverterView()

    // 35-50: Text & Code
    "text_counter" -> TextCounterView()
    "text_case_converter" -> CaseConverterView()
    "text_reverser" -> TextReverserToolView()
    "text_morse" -> MorseCodeToolView()
    "text_caesar_cipher" -> CaesarCipherToolView()
    "text_base64" -> Base64ToolView()
    "text_url_codec" -> UrlCodecToolView()
    "text_lorem_ipsum" -> LoremIpsumToolView()
    "text_fancy_unicode" -> FancyUnicodeToolView()
    "text_cleaner" -> TextCleanerToolView()
    "text_sorter" -> TextSorterToolView()
    "text_deduplicate" -> LineDeduplicatorToolView()
    "text_json_formatter" -> JsonFormatterToolView()
    "text_repeater" -> TextRepeaterToolView()
    "text_binary_codec" -> BinaryTextCodecToolView()
    "text_hash_generator" -> HashGeneratorToolView()

    // 51-64: Time & Productivity
    "time_stopwatch" -> StopwatchToolView()
    "time_pomodoro" -> PomodoroTimerToolView()
    "time_countdown" -> CountdownToolView()
    "time_world_clock" -> WorldClockToolView()
    "time_metronome" -> MetronomeToolView(viewModel)
    "time_tap_bpm" -> TapTempoToolView(viewModel)
    "time_work_calculator" -> WorkHoursCalcToolView()
    "time_interval_hiit" -> IntervalHiitToolView(viewModel)
    "time_scratchpad" -> ScratchpadNotesToolView(viewModel)
    "time_task_checklist" -> TaskChecklistToolView(viewModel)
    "time_hydration" -> HydrationTrackerToolView(viewModel)
    "time_habit_tracker" -> HabitStreakToolView(viewModel)
    "time_military_clock" -> MilitaryClockToolView()
    "time_working_days" -> WorkingDaysToolView()

    // 65-76: Design & Color
    "design_color_picker" -> ColorPickerToolView()
    "design_palette_generator" -> PaletteGeneratorToolView()
    "design_contrast_checker" -> ContrastCheckerToolView()
    "design_gradient_maker" -> GradientMakerToolView()
    "design_qr_generator" -> QrCodeGeneratorToolView()
    "design_barcode_generator" -> BarcodeGeneratorToolView()
    "design_aspect_ratio" -> AspectRatioToolView()
    "design_ppi_dpi" -> PpiDpiCalculatorToolView()
    "design_signature_pad" -> SignaturePadToolView()
    "design_screen_light" -> ScreenLightToolView()
    "design_dead_pixel_test" -> DeadPixelTestToolView()
    "design_avatar_generator" -> AvatarGeneratorToolView()

    // 77-90: Device & Hardware
    "dev_flashlight" -> FlashlightToolView(viewModel)
    "dev_compass" -> CompassToolView(viewModel)
    "dev_spirit_level" -> SpiritLevelToolView(viewModel)
    "dev_sound_meter" -> SoundMeterToolView(viewModel)
    "dev_vibration_tester" -> VibrationTesterToolView(viewModel)
    "dev_device_info" -> DeviceInfoToolView()
    "dev_battery_info" -> BatteryInfoToolView()
    "dev_network_info" -> NetworkInfoToolView()
    "dev_speedometer_sim" -> SpeedometerToolView()
    "dev_altimeter" -> AltimeterToolView()
    "dev_metal_detector" -> MetalDetectorToolView()
    "dev_screen_ruler" -> ScreenRulerToolView()
    "dev_lux_meter" -> LuxMeterToolView()
    "dev_audio_tone_gen" -> AudioToneGenToolView()

    // 91-102: Health & Fitness
    "health_bmi" -> BmiCalculatorToolView()
    "health_bmr_tdee" -> BmrTdeeCalculatorToolView()
    "health_body_fat" -> BodyFatCalculatorToolView()
    "health_ideal_weight" -> IdealWeightToolView()
    "health_heart_rate_zones" -> HeartRateZonesToolView()
    "health_water_intake" -> WaterIntakeToolView()
    "health_calorie_burn" -> CalorieBurnToolView()
    "health_macro_split" -> MacroSplitToolView()
    "health_sleep_calculator" -> SleepCyclesToolView()
    "health_pregnancy_due_date" -> PregnancyDueToolView()
    "health_blood_donor" -> BloodDonorToolView()
    "health_breathing_bubble" -> BreathingBubbleToolView(viewModel)

    // 103-112: Random & Games
    "rnd_dice_roller" -> DiceRollerToolView(viewModel)
    "rnd_coin_flipper" -> CoinFlipperToolView(viewModel)
    "rnd_number_gen" -> RandomNumberGenToolView()
    "rnd_password_gen" -> PasswordGenToolView()
    "rnd_decision_wheel" -> DecisionWheelToolView(viewModel)
    "rnd_rock_paper_scissors" -> RockPaperScissorsToolView(viewModel)
    "rnd_uuid_v4" -> UuidGeneratorToolView()
    "rnd_tally_counter" -> TallyCounterToolView(viewModel)
    "rnd_list_shuffler" -> ListShufflerToolView()
    "rnd_card_picker" -> CardPickerToolView(viewModel)

    else -> StandardCalculatorView()
  }
}
