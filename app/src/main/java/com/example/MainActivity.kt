package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.ToolDefinition
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ToolDetailScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.OmniViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Surface(
          modifier = Modifier.fillMaxSize(),
          color = MaterialTheme.colorScheme.background
        ) {
          OmniApp()
        }
      }
    }
  }
}

@Composable
fun OmniApp(viewModel: OmniViewModel = viewModel()) {
  var selectedToolId by remember { mutableStateOf<String?>(null) }

  if (selectedToolId != null) {
    BackHandler {
      selectedToolId = null
    }

    ToolDetailScreen(
      toolId = selectedToolId!!,
      viewModel = viewModel,
      onNavigateBack = { selectedToolId = null }
    )
  } else {
    HomeScreen(
      viewModel = viewModel,
      onToolClick = { tool: ToolDefinition ->
        viewModel.openTool(tool)
        selectedToolId = tool.id
      }
    )
  }
}
