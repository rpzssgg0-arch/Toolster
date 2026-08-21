package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Architecture
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.AspectRatio
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Colorize
import androidx.compose.material.icons.filled.Compress
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Contrast
import androidx.compose.material.icons.filled.CropFree
import androidx.compose.material.icons.filled.DataObject
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.DonutLarge
import androidx.compose.material.icons.filled.Draw
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.FlashlightOn
import androidx.compose.material.icons.filled.FormatShapes
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Gradient
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.IntegrationInstructions
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RequestQuote
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RotateRight
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Scale
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Screenshot
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.SmokeFree
import androidx.compose.material.icons.filled.SortByAlpha
import androidx.compose.material.icons.filled.SoupKitchen
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.SquareFoot
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material.icons.filled.SwapCalls
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material.icons.filled.TextFormat
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.filled.ViewColumn
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ToolCategory
import com.example.model.ToolDefinition

@Composable
fun DynamicToolIcon(
  symbol: String,
  contentDescription: String?,
  tint: Color,
  modifier: Modifier = Modifier
) {
  val icon: ImageVector = when (symbol) {
    "calculate" -> Icons.Default.Calculate
    "percent" -> Icons.Default.Percent
    "receipt" -> Icons.Default.Receipt
    "account_balance" -> Icons.Default.AccountBalance
    "trending_up" -> Icons.Default.TrendingUp
    "data_object" -> Icons.Default.DataObject
    "functions" -> Icons.Default.Functions
    "verified" -> Icons.Default.Verified
    "analytics" -> Icons.Default.Analytics
    "cake" -> Icons.Default.Cake
    "date_range" -> Icons.Default.DateRange
    "savings" -> Icons.Default.Savings
    "storefront" -> Icons.Default.Storefront
    "request_quote" -> Icons.Default.RequestQuote
    "grid_view" -> Icons.Default.GridView
    "square_foot" -> Icons.Default.SquareFoot
    "straighten" -> Icons.Default.Straighten
    "scale" -> Icons.Default.Scale
    "thermostat" -> Icons.Default.Thermostat
    "speed" -> Icons.Default.Speed
    "water_drop" -> Icons.Default.WaterDrop
    "crop_free" -> Icons.Default.CropFree
    "compress" -> Icons.Default.Compress
    "bolt" -> Icons.Default.Bolt
    "electric_bolt" -> Icons.Default.ElectricBolt
    "storage" -> Icons.Default.Storage
    "wifi" -> Icons.Default.Wifi
    "timer" -> Icons.Default.Timer
    "rotate_right" -> Icons.Default.RotateRight
    "local_gas_station" -> Icons.Default.LocalGasStation
    "build" -> Icons.Default.Build
    "graphic_eq" -> Icons.Default.GraphicEq
    "text_fields" -> Icons.Default.TextFields
    "soup_kitchen" -> Icons.Default.SoupKitchen
    "pin" -> Icons.Default.TextFormat
    "text_format" -> Icons.Default.TextFormat
    "swap_calls" -> Icons.Default.SwapCalls
    "more_horiz" -> Icons.Default.MoreHoriz
    "lock" -> Icons.Default.Lock
    "code" -> Icons.Default.Code
    "link" -> Icons.AutoMirrored.Filled.Sort
    "article" -> Icons.Default.Article
    "auto_awesome" -> Icons.Default.AutoAwesome
    "cleaning_services" -> Icons.Default.CleaningServices
    "sort_by_alpha" -> Icons.Default.SortByAlpha
    "filter_alt" -> Icons.Default.FilterAlt
    "integration_instructions" -> Icons.Default.IntegrationInstructions
    "repeat" -> Icons.Default.Repeat
    "terminal" -> Icons.Default.Terminal
    "fingerprint" -> Icons.Default.Fingerprint
    "alarm" -> Icons.Default.Schedule
    "hourglass_empty" -> Icons.Default.HourglassEmpty
    "public" -> Icons.Default.Public
    "music_note" -> Icons.Default.MusicNote
    "touch_app" -> Icons.Default.TouchApp
    "badge" -> Icons.Default.Badge
    "fitness_center" -> Icons.Default.FitnessCenter
    "edit_note" -> Icons.Default.EditNote
    "checklist" -> Icons.Default.Checklist
    "local_drink" -> Icons.Default.LocalDrink
    "local_fire_department" -> Icons.Default.LocalFireDepartment
    "schedule" -> Icons.Default.Schedule
    "event_available" -> Icons.Default.EventAvailable
    "colorize" -> Icons.Default.Colorize
    "palette" -> Icons.Default.Palette
    "contrast" -> Icons.Default.Contrast
    "gradient" -> Icons.Default.Gradient
    "qr_code_2" -> Icons.Default.QrCode2
    "view_column" -> Icons.Default.ViewColumn
    "aspect_ratio" -> Icons.Default.AspectRatio
    "screenshot" -> Icons.Default.Screenshot
    "draw" -> Icons.Default.Draw
    "light_mode" -> Icons.Default.LightMode
    "tv" -> Icons.Default.Tv
    "account_circle" -> Icons.Default.AccountCircle
    "flashlight_on" -> Icons.Default.FlashlightOn
    "volume_up" -> Icons.Default.VolumeUp
    "architecture" -> Icons.Default.Architecture
    "explore" -> Icons.Default.Explore
    "info" -> Icons.Default.Info
    "vibration" -> Icons.Default.Vibration
    "waves" -> Icons.Default.Waves
    "keyboard" -> Icons.Default.Keyboard
    "flash_on" -> Icons.Default.FlashOn
    "directions_walk" -> Icons.Default.DirectionsWalk
    "battery_charging_full" -> Icons.Default.BatteryChargingFull
    "warning" -> Icons.Default.Warning
    "monitor_weight" -> Icons.Default.MonitorWeight
    "bedtime" -> Icons.Default.Bedtime
    "self_improvement" -> Icons.Default.SelfImprovement
    "child_care" -> Icons.Default.ChildCare
    "smoke_free" -> Icons.Default.SmokeFree
    "directions_run" -> Icons.Default.DirectionsRun
    "favorite" -> Icons.Default.Favorite
    "favorite_border" -> Icons.Default.FavoriteBorder
    "restaurant" -> Icons.Default.Restaurant
    "monetization_on" -> Icons.Default.MonetizationOn
    "casino" -> Icons.Default.Casino
    "donut_large" -> Icons.Default.DonutLarge
    "key" -> Icons.Default.Key
    "groups" -> Icons.Default.Groups
    "help" -> Icons.Default.Help
    "sports_esports" -> Icons.Default.SportsEsports
    "apps" -> Icons.Default.Apps
    "star" -> Icons.Default.Star
    "swap_horiz" -> Icons.Default.SwapHoriz
    "format_shapes" -> Icons.Default.FormatShapes
    "smartphone" -> Icons.Default.Smartphone
    else -> Icons.Default.Build
  }

  Icon(
    imageVector = icon,
    contentDescription = contentDescription,
    tint = tint,
    modifier = modifier
  )
}

@Composable
fun ToolCard(
  tool: ToolDefinition,
  isFavorite: Boolean,
  onToolClick: () -> Unit,
  onFavoriteClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val (cardBg, badgeBg) = getEditorialCardColors(tool.category)
  val abbr = getToolAbbreviation(tool)

  Card(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(24.dp))
      .clickable { onToolClick() }
      .testTag("tool_card_${tool.id}"),
    shape = RoundedCornerShape(24.dp),
    colors = CardDefaults.cardColors(
      containerColor = cardBg
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      verticalArrangement = Arrangement.SpaceBetween
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        // High-contrast Editorial Badge
        Box(
          modifier = Modifier
            .size(42.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(badgeBg),
          contentAlignment = Alignment.Center
        ) {
          DynamicToolIcon(
            symbol = tool.iconSymbol,
            contentDescription = tool.name,
            tint = Color.White,
            modifier = Modifier.size(22.dp)
          )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          if (tool.badge != null) {
            Box(
              modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(badgeBg.copy(alpha = 0.12f))
                .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
              Text(
                text = tool.badge,
                style = MaterialTheme.typography.labelSmall.copy(
                  fontWeight = FontWeight.Bold,
                  fontSize = 10.sp
                ),
                color = badgeBg
              )
            }
            Spacer(modifier = Modifier.width(4.dp))
          }

          IconButton(
            onClick = onFavoriteClick,
            modifier = Modifier
              .size(32.dp)
              .testTag("fav_btn_${tool.id}")
          ) {
            Icon(
              imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
              contentDescription = if (isFavorite) "Hapus dari Favorit" else "Tambah Favorit",
              tint = if (isFavorite) Color(0xFFF43F5E) else Color(0xFF49454F).copy(alpha = 0.6f),
              modifier = Modifier.size(19.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      Text(
        text = tool.name,
        style = MaterialTheme.typography.titleMedium.copy(
          fontWeight = FontWeight.Bold,
          letterSpacing = (-0.2).sp
        ),
        color = Color(0xFF1D1B20),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )

      Spacer(modifier = Modifier.height(3.dp))

      Text(
        text = tool.description,
        style = MaterialTheme.typography.bodySmall,
        color = Color(0xFF49454F),
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        lineHeight = 15.sp
      )
    }
  }
}

fun getEditorialCardColors(category: ToolCategory): Pair<Color, Color> {
  return when (category) {
    ToolCategory.MATH -> Color(0xFFFFDBCF) to Color(0xFF390C00) // Peach & Espresso
    ToolCategory.CONVERTER -> Color(0xFFD3E3FD) to Color(0xFF041E49) // Sky & Navy
    ToolCategory.TEXT -> Color(0xFFC4EED0) to Color(0xFF072711) // Mint & Forest
    ToolCategory.TIME -> Color(0xFFFFD8E4) to Color(0xFF31111D) // Pink & Wine
    ToolCategory.DESIGN -> Color(0xFFF2DAFF) to Color(0xFF280D41) // Violet & Deep Violet
    ToolCategory.DEVICE -> Color(0xFFCCE8E8) to Color(0xFF002021) // Teal & Deep Teal
    ToolCategory.HEALTH -> Color(0xFFE8DEF8) to Color(0xFF21005D) // Lavender & Plum
    ToolCategory.RANDOM -> Color(0xFFFEE5A5) to Color(0xFF251A00) // Yellow & Bronze
    ToolCategory.FAVORITES -> Color(0xFFFFE7BA) to Color(0xFF422006) // Warm Gold & Dark Umber
    ToolCategory.ALL -> Color(0xFFE8DEF8) to Color(0xFF21005D) // Lavender & Plum
  }
}

fun getToolAbbreviation(tool: ToolDefinition): String {
  val words = tool.name.split(" ", "-", "_").filter { it.isNotBlank() }
  return if (words.size >= 2) {
    (words[0].take(1) + words[1].take(1)).uppercase()
  } else {
    tool.name.take(2).uppercase()
  }
}

@Composable
fun CategoryFilterRow(
  selectedCategory: ToolCategory,
  onCategorySelected: (ToolCategory) -> Unit,
  favoriteCount: Int,
  modifier: Modifier = Modifier
) {
  LazyRow(
    modifier = modifier.fillMaxWidth(),
    contentPadding = PaddingValues(horizontal = 0.dp),
    horizontalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    items(ToolCategory.values()) { category ->
      val isSelected = category == selectedCategory
      val bgCol = if (isSelected) Color(0xFFEADDFF) else Color.White
      val textCol = if (isSelected) Color(0xFF21005D) else Color(0xFF49454F)

      Surface(
        modifier = Modifier
          .clip(RoundedCornerShape(14.dp))
          .clickable { onCategorySelected(category) }
          .then(
            if (!isSelected) Modifier.border(1.dp, Color(0xFFCAC4D0), RoundedCornerShape(14.dp))
            else Modifier
          )
          .testTag("cat_chip_${category.name}"),
        shape = RoundedCornerShape(14.dp),
        color = bgCol,
        tonalElevation = 0.dp
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 15.dp, vertical = 9.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.Center
        ) {
          DynamicToolIcon(
            symbol = category.iconName,
            contentDescription = null,
            tint = textCol,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = category.shortName,
            style = MaterialTheme.typography.labelLarge.copy(
              fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
            ),
            color = textCol
          )
          if (category == ToolCategory.FAVORITES && favoriteCount > 0) {
            Spacer(modifier = Modifier.width(5.dp))
            Box(
              modifier = Modifier
                .size(18.dp)
                .clip(CircleShape)
                .background(if (isSelected) Color(0xFF21005D) else Color(0xFFF59E0B)),
              contentAlignment = Alignment.Center
            ) {
              Text(
                text = favoriteCount.toString(),
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold),
                color = Color.White
              )
            }
          }
        }
      }
    }
  }
}

@Composable
fun OmniSearchBar(
  query: String,
  onQueryChange: (String) -> Unit,
  placeholderText: String = "Search features (bmi, promo, morse, wifi...)",
  modifier: Modifier = Modifier
) {
  OutlinedTextField(
    value = query,
    onValueChange = onQueryChange,
    modifier = modifier
      .fillMaxWidth()
      .testTag("search_input_field"),
    placeholder = {
      Text(
        text = placeholderText,
        style = MaterialTheme.typography.bodyMedium,
        color = Color(0xFF49454F).copy(alpha = 0.7f),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
    },
    leadingIcon = {
      Icon(
        imageVector = Icons.Default.Search,
        contentDescription = "Cari",
        tint = Color(0xFF49454F),
        modifier = Modifier.size(22.dp)
      )
    },
    trailingIcon = {
      AnimatedVisibility(visible = query.isNotEmpty()) {
        IconButton(onClick = { onQueryChange("") }) {
          Icon(
            imageVector = Icons.Default.Clear,
            contentDescription = "Hapus Pencarian",
            tint = Color(0xFF49454F),
            modifier = Modifier.size(20.dp)
          )
        }
      }
    },
    shape = RoundedCornerShape(28.dp),
    colors = OutlinedTextFieldDefaults.colors(
      focusedBorderColor = Color(0xFF21005D),
      unfocusedBorderColor = Color(0xFFCAC4D0),
      focusedContainerColor = Color(0xFFF3EDF7),
      unfocusedContainerColor = Color(0xFFF3EDF7),
      focusedTextColor = Color(0xFF1D1B20),
      unfocusedTextColor = Color(0xFF1D1B20)
    ),
    singleLine = true
  )
}

@Composable
fun CopyableResultBox(
  label: String,
  resultText: String,
  modifier: Modifier = Modifier,
  helperNote: String? = null
) {
  val context = LocalContext.current

  Card(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(20.dp))
      .border(
        1.dp,
        Color(0xFFCAC4D0),
        RoundedCornerShape(20.dp)
      ),
    colors = CardDefaults.cardColors(
      containerColor = Color(0xFFF3EDF7)
    )
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = label.uppercase(),
          style = MaterialTheme.typography.labelMedium.copy(
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.2.sp
          ),
          color = Color(0xFF21005D)
        )

        FilledTonalButton(
          onClick = {
            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText(label, resultText)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(context, "Disalin ke clipboard!", Toast.LENGTH_SHORT).show()
          },
          shape = RoundedCornerShape(10.dp),
          colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = Color(0xFFEADDFF),
            contentColor = Color(0xFF21005D)
          ),
          contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
          modifier = Modifier.height(32.dp)
        ) {
          Icon(
            imageVector = Icons.Default.ContentCopy,
            contentDescription = "Salin",
            modifier = Modifier.size(14.dp)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text("Salin", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      Text(
        text = resultText.ifEmpty { "-" },
        style = MaterialTheme.typography.headlineMedium.copy(
          fontWeight = FontWeight.ExtraBold,
          fontFamily = FontFamily.Monospace,
          letterSpacing = (-0.2).sp
        ),
        color = Color(0xFF1D1B20)
      )

      if (helperNote != null) {
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = helperNote,
          style = MaterialTheme.typography.bodySmall,
          color = Color(0xFF49454F)
        )
      }
    }
  }
}
