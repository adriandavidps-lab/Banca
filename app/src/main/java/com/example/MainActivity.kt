package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.ContactItem
import com.example.ui.components.AuroraBackground
import com.example.ui.components.SpecularElevatedBorderBrush
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.CardsVaultsScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.ReceiveModal
import com.example.ui.screens.TransferScreen
import com.example.ui.theme.AuroraAquamarine
import com.example.ui.theme.AuroraEmerald
import com.example.ui.theme.GlassSurfaceElevated
import com.example.ui.theme.LiquidAuroraTheme
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.viewmodel.WealthViewModel

enum class MainNavigationTab(val label: String, val icon: ImageVector) {
  DASHBOARD("Patrimonio", Icons.Default.AccountBalanceWallet),
  TRANSFER("Enviar", Icons.Default.Send),
  ANALYTICS("Métricas", Icons.AutoMirrored.Filled.TrendingUp),
  CARDS_VAULTS("Bóvedas", Icons.Default.CreditCard)
}

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      LiquidAuroraTheme {
        LiquidAuroraApp()
      }
    }
  }
}

@Composable
fun LiquidAuroraApp(viewModel: WealthViewModel = viewModel()) {
  val uiState by viewModel.uiState.collectAsState()
  var currentTab by remember { mutableStateOf(MainNavigationTab.DASHBOARD) }
  var selectedContactForTransfer by remember { mutableStateOf<ContactItem?>(null) }
  var showReceiveModal by remember { mutableStateOf(false) }

  val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
  val navBarPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

  AuroraBackground {
    Scaffold(
      containerColor = Color.Transparent,
      modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(top = statusBarPadding)
      ) {
        // Active Screen Content
        AnimatedContent(
          targetState = currentTab,
          transitionSpec = { fadeIn() togetherWith fadeOut() },
          label = "screen_transition"
        ) { tab ->
          when (tab) {
            MainNavigationTab.DASHBOARD -> {
              DashboardScreen(
                viewModel = viewModel,
                uiState = uiState,
                onNavigateToSend = { contact ->
                  selectedContactForTransfer = contact
                  currentTab = MainNavigationTab.TRANSFER
                },
                onOpenReceive = { showReceiveModal = true },
                onNavigateToVaults = { currentTab = MainNavigationTab.CARDS_VAULTS },
                onNavigateToAnalytics = { currentTab = MainNavigationTab.ANALYTICS }
              )
            }
            MainNavigationTab.TRANSFER -> {
              TransferScreen(
                viewModel = viewModel,
                uiState = uiState,
                initialContact = selectedContactForTransfer,
                onBack = {
                  selectedContactForTransfer = null
                  currentTab = MainNavigationTab.DASHBOARD
                }
              )
            }
            MainNavigationTab.ANALYTICS -> {
              AnalyticsScreen(
                viewModel = viewModel,
                uiState = uiState
              )
            }
            MainNavigationTab.CARDS_VAULTS -> {
              CardsVaultsScreen(
                viewModel = viewModel,
                uiState = uiState
              )
            }
          }
        }

        // Floating Translucent Glass Dock Navigation Bar at Bottom
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .align(Alignment.BottomCenter)
            .padding(bottom = navBarPadding + 12.dp, start = 20.dp, end = 20.dp)
        ) {
          GlassDockNavBar(
            currentTab = currentTab,
            onTabSelected = { tab ->
              if (tab == MainNavigationTab.TRANSFER) {
                selectedContactForTransfer = null
              }
              currentTab = tab
            }
          )
        }

        // Modal for Receiving Funds (QR / Alias)
        if (showReceiveModal) {
          ReceiveModal(onDismiss = { showReceiveModal = false })
        }
      }
    }
  }
}

@Composable
fun GlassDockNavBar(
  currentTab: MainNavigationTab,
  onTabSelected: (MainNavigationTab) -> Unit,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(26.dp))
      .background(Color(0xCC0F172A))
      .border(1.2.dp, SpecularElevatedBorderBrush, RoundedCornerShape(26.dp))
      .padding(horizontal = 8.dp, vertical = 6.dp)
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceAround,
      verticalAlignment = Alignment.CenterVertically
    ) {
      MainNavigationTab.values().forEach { tab ->
        val isSelected = currentTab == tab

        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          modifier = Modifier
            .clip(RoundedCornerShape(18.dp))
            .background(if (isSelected) Color(0x33059669) else Color.Transparent)
            .clickable { onTabSelected(tab) }
            .padding(horizontal = 14.dp, vertical = 6.dp)
            .testTag("nav_${tab.name.lowercase()}")
        ) {
          Icon(
            imageVector = tab.icon,
            contentDescription = tab.label,
            tint = if (isSelected) AuroraAquamarine else TextSecondary,
            modifier = Modifier.size(20.dp)
          )

          Spacer(modifier = Modifier.height(2.dp))

          Text(
            text = tab.label,
            style = MaterialTheme.typography.labelSmall.copy(
              fontSize = 10.sp,
              fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
            ),
            color = if (isSelected) AuroraAquamarine else TextTertiary
          )
        }
      }
    }
  }
}
