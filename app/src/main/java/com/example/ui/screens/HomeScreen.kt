package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ToolCategory
import com.example.model.ToolDefinition
import com.example.model.ToolRegistry
import com.example.ui.components.CategoryFilterRow
import com.example.ui.components.DynamicToolIcon
import com.example.ui.components.OmniSearchBar
import com.example.ui.components.ToolCard
import com.example.ui.components.getEditorialCardColors
import com.example.viewmodel.OmniViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
  viewModel: OmniViewModel,
  onToolClick: (ToolDefinition) -> Unit
) {
  val searchQuery by viewModel.searchQuery.collectAsState()
  val selectedCategory by viewModel.selectedCategory.collectAsState()
  val displayedTools by viewModel.displayedTools.collectAsState()
  val favorites by viewModel.favoriteIds.collectAsState()
  val favoriteTools = ToolRegistry.allTools.filter { favorites.contains(it.id) }

  Scaffold(
    containerColor = Color(0xFFFEF7FF)
  ) { paddingValues ->
    LazyVerticalGrid(
      columns = GridCells.Fixed(2),
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .statusBarsPadding(),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      // 1. Editorial Header
      item(span = { GridItemSpan(2) }) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp, bottom = 4.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFF21005D)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.Build,
                contentDescription = "Logo",
                tint = Color.White,
                modifier = Modifier.size(22.dp)
              )
            }

            Surface(
              shape = RoundedCornerShape(20.dp),
              color = Color(0xFFEADDFF),
              tonalElevation = 0.dp
            ) {
              Text(
                text = "112 UTILITIES",
                style = MaterialTheme.typography.labelSmall.copy(
                  fontWeight = FontWeight.Bold,
                  letterSpacing = 1.sp
                ),
                color = Color(0xFF21005D),
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
              )
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          Text(
            text = "OMNI\nTOOLS",
            style = MaterialTheme.typography.displayLarge.copy(
              fontWeight = FontWeight.Black,
              fontSize = 42.sp,
              lineHeight = 44.sp,
              letterSpacing = (-1.5).sp
            ),
            color = Color(0xFF21005D)
          )

          Text(
            text = "112 PRO UTILITIES ACTIVE",
            style = MaterialTheme.typography.labelSmall.copy(
              fontWeight = FontWeight.Bold,
              letterSpacing = 2.sp,
              fontSize = 11.sp
            ),
            color = Color(0xFF49454F).copy(alpha = 0.85f),
            modifier = Modifier.padding(top = 6.dp, bottom = 8.dp)
          )
        }
      }

      // 2. Pill Search Bar
      item(span = { GridItemSpan(2) }) {
        OmniSearchBar(
          query = searchQuery,
          onQueryChange = { viewModel.onSearchQueryChanged(it) }
        )
      }

      // 3. Category Filter Chips
      item(span = { GridItemSpan(2) }) {
        CategoryFilterRow(
          selectedCategory = selectedCategory,
          onCategorySelected = { viewModel.onCategorySelected(it) },
          favoriteCount = favorites.size
        )
      }

      // 4. Favorites Section (if any & on ALL view with no search query)
      if (searchQuery.isBlank() && selectedCategory == ToolCategory.ALL && favoriteTools.isNotEmpty()) {
        item(span = { GridItemSpan(2) }) {
          Column(
            modifier = Modifier.padding(top = 4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = Color(0xFFF59E0B),
                modifier = Modifier.size(18.dp)
              )
              Text(
                text = "Favorit Saya (${favoriteTools.size})",
                style = MaterialTheme.typography.titleMedium.copy(
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF1D1B20)
                )
              )
            }

            LazyRow(
              horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              items(favoriteTools) { favTool ->
                val (favCardBg, favBadgeBg) = getEditorialCardColors(favTool.category)

                Card(
                  modifier = Modifier
                    .width(160.dp)
                    .clickable { onToolClick(favTool) },
                  shape = RoundedCornerShape(20.dp),
                  colors = CardDefaults.cardColors(
                    containerColor = favCardBg
                  ),
                  elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                  Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                  ) {
                    Box(
                      modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(favBadgeBg),
                      contentAlignment = Alignment.Center
                    ) {
                      DynamicToolIcon(
                        symbol = favTool.iconSymbol,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                      )
                    }
                    Text(
                      text = favTool.name,
                      style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                      color = Color(0xFF1D1B20),
                      maxLines = 1
                    )
                    Text(
                      text = favTool.category.displayName,
                      style = MaterialTheme.typography.labelSmall,
                      color = Color(0xFF49454F),
                      maxLines = 1
                    )
                  }
                }
              }
            }
          }
        }
      }

      // 5. Section Header Title
      item(span = { GridItemSpan(2) }) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = if (searchQuery.isNotBlank()) "Hasil Pencarian"
            else selectedCategory.displayName,
            style = MaterialTheme.typography.titleMedium.copy(
              fontWeight = FontWeight.ExtraBold,
              color = Color(0xFF21005D)
            )
          )

          Text(
            text = "${displayedTools.size} fitur",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = Color(0xFF49454F)
          )
        }
      }

      // 6. Empty State
      if (displayedTools.isEmpty()) {
        item(span = { GridItemSpan(2) }) {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 48.dp),
            contentAlignment = Alignment.Center
          ) {
            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Icon(
                imageVector = Icons.Default.SearchOff,
                contentDescription = null,
                tint = Color(0xFF49454F),
                modifier = Modifier.size(48.dp)
              )
              Text(
                text = "Tidak ada alat yang cocok dengan \"$searchQuery\"",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF49454F)
              )
            }
          }
        }
      } else {
        // 7. Editorial Tool Cards
        items(displayedTools, key = { it.id }) { tool ->
          val isFav = favorites.contains(tool.id)
          ToolCard(
            tool = tool,
            isFavorite = isFav,
            onToolClick = { onToolClick(tool) },
            onFavoriteClick = { viewModel.toggleFavorite(tool.id) }
          )
        }
      }

      item(span = { GridItemSpan(2) }) {
        Spacer(modifier = Modifier.height(24.dp))
      }
    }
  }
}
