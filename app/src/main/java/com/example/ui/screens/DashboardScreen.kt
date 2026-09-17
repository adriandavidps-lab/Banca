package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ContactItem
import com.example.model.Currency
import com.example.model.TransactionItem
import com.example.model.TransactionType
import com.example.ui.components.ElevatedGlassCard
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassCard
import com.example.ui.components.GlassChip
import com.example.ui.components.GlassPebbleAvatar
import com.example.ui.components.KPICard
import com.example.ui.components.LiquidGlassButton
import com.example.ui.components.SpecularElevatedBorderBrush
import com.example.ui.theme.AuroraAquamarine
import com.example.ui.theme.AuroraEmerald
import com.example.ui.theme.AuroraIndigo
import com.example.ui.theme.AuroraIridescent
import com.example.ui.theme.AuroraPurple
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GlassBorderSpecular
import com.example.ui.theme.GlassSurface
import com.example.ui.theme.GlassSurfaceElevated
import com.example.ui.theme.GlassSurfaceSubtle
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.ui.theme.YieldGreen
import com.example.viewmodel.WealthUiState
import com.example.viewmodel.WealthViewModel

@Composable
fun DashboardScreen(
  viewModel: WealthViewModel,
  uiState: WealthUiState,
  onNavigateToSend: (ContactItem?) -> Unit,
  onOpenReceive: () -> Unit,
  onNavigateToVaults: () -> Unit,
  onNavigateToAnalytics: () -> Unit,
  modifier: Modifier = Modifier
) {
  val currencySymbol = uiState.currency.symbol

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 96.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // 1. Header with Profile, Security Shield & Currency Toggle
    item {
      DashboardHeader(
        currency = uiState.currency,
        onToggleCurrency = { viewModel.toggleCurrency() }
      )
    }

    // 2. Hero Wealth Statement Glass Card
    item {
      HeroWealthCard(
        totalBalanceFormatted = viewModel.formatAmount(uiState.totalWealthBob),
        monthlyYieldFormatted = viewModel.formatAmount(uiState.monthlyYieldBob),
        monthlyYieldPercent = uiState.monthlyYieldPercent,
        currencySymbol = currencySymbol,
        onSendClick = { onNavigateToSend(null) },
        onReceiveClick = onOpenReceive,
        onVaultsClick = onNavigateToVaults,
        onAnalyticsClick = onNavigateToAnalytics
      )
    }

    // 3. Metric KPI Cards Row
    item {
      Text(
        text = "MÉTRICAS CLAVE",
        style = MaterialTheme.typography.labelSmall,
        color = TextTertiary,
        letterSpacing = 1.sp,
        modifier = Modifier.padding(start = 4.dp, top = 4.dp, bottom = 4.dp)
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        KPICard(
          category = "Liquidez",
          value = viewModel.formatAmount(uiState.liquidBalanceBob),
          currencySymbol = currencySymbol,
          subtitle = "Inmediata y transferible",
          modifier = Modifier.weight(1f),
          badgeText = "Libre",
          isPositive = true,
          onClick = { onNavigateToSend(null) }
        )

        KPICard(
          category = "Bóvedas",
          value = viewModel.formatAmount(uiState.vaultsBalanceBob),
          currencySymbol = currencySymbol,
          subtitle = "6.2% APY Compuesto",
          modifier = Modifier.weight(1f),
          badgeText = "+6.2%",
          isPositive = true,
          onClick = onNavigateToVaults
        )
      }
    }

    // 4. Asset Allocation Visualizer
    item {
      AssetAllocationBar(
        liquidAmount = viewModel.formatAmount(uiState.liquidBalanceBob),
        vaultsAmount = viewModel.formatAmount(uiState.vaultsBalanceBob),
        investmentsAmount = viewModel.formatAmount(uiState.investmentsBalanceBob),
        currencySymbol = currencySymbol
      )
    }

    // 5. Quick Peer-to-Peer Transfers (Contacts Row)
    item {
      Column(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = "TRANSFERENCIAS DIRECTAS",
            style = MaterialTheme.typography.labelSmall,
            color = TextTertiary,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(start = 4.dp)
          )

          Text(
            text = "Ver contactos",
            style = MaterialTheme.typography.labelSmall,
            color = AuroraAquamarine,
            modifier = Modifier
              .clickable { onNavigateToSend(null) }
              .padding(end = 4.dp)
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
          horizontalArrangement = Arrangement.spacedBy(14.dp),
          contentPadding = PaddingValues(horizontal = 2.dp)
        ) {
          // Add new contact button
          item {
            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              modifier = Modifier
                .clickable { onNavigateToSend(null) }
                .padding(vertical = 4.dp)
            ) {
              Box(
                modifier = Modifier
                  .size(52.dp)
                  .clip(CircleShape)
                  .background(Color(0x1A2DD4BF))
                  .border(1.dp, AuroraAquamarine.copy(alpha = 0.5f), CircleShape),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  imageVector = Icons.Default.Add,
                  contentDescription = "Nuevo Envío",
                  tint = AuroraAquamarine,
                  modifier = Modifier.size(24.dp)
                )
              }
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = "Nuevo",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
              )
            }
          }

          items(uiState.contacts) { contact ->
            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              modifier = Modifier
                .clickable { onNavigateToSend(contact) }
                .padding(vertical = 4.dp)
            ) {
              GlassPebbleAvatar(
                avatarUrl = contact.avatarUrl,
                name = contact.name,
                size = 52.dp
              )
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = contact.name.split(" ").first(),
                style = MaterialTheme.typography.labelSmall,
                color = TextPrimary
              )
            }
          }
        }
      }
    }

    // 6. Recent Transactions Feed
    item {
      Column(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = "MOVIMIENTOS RECIENTES",
            style = MaterialTheme.typography.labelSmall,
            color = TextTertiary,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(start = 4.dp)
          )

          Text(
            text = "Historial",
            style = MaterialTheme.typography.labelSmall,
            color = AuroraAquamarine,
            modifier = Modifier
              .clickable { onNavigateToAnalytics() }
              .padding(end = 4.dp)
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Transaction Filter Chips
        LazyRow(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          contentPadding = PaddingValues(horizontal = 2.dp)
        ) {
          val filters = listOf(
            TransactionType.ALL to "Todos",
            TransactionType.INFLOW to "Ingresos",
            TransactionType.OUTFLOW to "Egresos",
            TransactionType.YIELD to "Rendimiento"
          )

          items(filters) { (type, label) ->
            GlassChip(
              text = label,
              isSelected = uiState.selectedFilter == type,
              onClick = { viewModel.setTransactionFilter(type) }
            )
          }
        }
      }
    }

    // Filtered transaction list items
    val filteredTransactions = uiState.transactions.filter { tx ->
      when (uiState.selectedFilter) {
        TransactionType.ALL -> true
        TransactionType.INFLOW -> tx.type == TransactionType.INFLOW
        TransactionType.OUTFLOW -> tx.type == TransactionType.OUTFLOW
        TransactionType.YIELD -> tx.type == TransactionType.YIELD
        TransactionType.INVESTMENT -> tx.type == TransactionType.INVESTMENT
      }
    }

    items(filteredTransactions, key = { it.id }) { tx ->
      TransactionRowItem(
        transaction = tx,
        currencySymbol = currencySymbol,
        amountFormatted = viewModel.formatAmount(tx.amountBob)
      )
    }

    if (filteredTransactions.isEmpty()) {
      item {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = "No hay transacciones en esta categoría",
            style = MaterialTheme.typography.bodyMedium,
            color = TextTertiary
          )
        }
      }
    }
  }
}

@Composable
fun DashboardHeader(
  currency: Currency,
  onToggleCurrency: () -> Unit,
  modifier: Modifier = Modifier
) {
  Row(
    modifier = modifier
      .fillMaxWidth()
      .padding(vertical = 8.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    // Left: Avatar and User Status
    Row(verticalAlignment = Alignment.CenterVertically) {
      GlassPebbleAvatar(
        avatarUrl = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150&auto=format&fit=crop&q=80",
        name = "Adrián D.",
        size = 46.dp
      )

      Spacer(modifier = Modifier.width(12.dp))

      Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = "Adrián David",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary
          )
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.padding(top = 2.dp)
        ) {
          Box(
            modifier = Modifier
              .size(6.dp)
              .clip(CircleShape)
              .background(AuroraAquamarine)
          )
          Spacer(modifier = Modifier.width(5.dp))
          Text(
            text = "AURORA PRIVÉ",
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
            color = AuroraAquamarine,
            letterSpacing = 0.5.sp
          )
        }
      }
    }

    // Right: Currency Switcher & Notification Badge
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      // Currency Switcher Button
      Box(
        modifier = Modifier
          .clip(CircleShape)
          .background(Color(0x2E0F172A))
          .border(1.dp, GlassBorderSpecular, CircleShape)
          .clickable(onClick = onToggleCurrency)
          .padding(horizontal = 12.dp, vertical = 6.dp)
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = currency.symbol,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = AuroraAquamarine
          )
          Spacer(modifier = Modifier.width(4.dp))
          Icon(
            imageVector = Icons.Default.SwapHoriz,
            contentDescription = "Cambiar Moneda",
            tint = TextSecondary,
            modifier = Modifier.size(14.dp)
          )
        }
      }

      // Notification glass bubble
      Box(
        modifier = Modifier
          .size(40.dp)
          .clip(CircleShape)
          .background(Color(0x26FFFFFF))
          .border(1.dp, GlassBorder, CircleShape),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = Icons.Default.Notifications,
          contentDescription = "Notificaciones",
          tint = TextPrimary,
          modifier = Modifier.size(18.dp)
        )
        // Indicator dot
        Box(
          modifier = Modifier
            .size(7.dp)
            .align(Alignment.TopEnd)
            .padding(top = 8.dp, end = 8.dp)
            .clip(CircleShape)
            .background(AuroraEmerald)
        )
      }
    }
  }
}

@Composable
fun HeroWealthCard(
  totalBalanceFormatted: String,
  monthlyYieldFormatted: String,
  monthlyYieldPercent: Double,
  currencySymbol: String,
  onSendClick: () -> Unit,
  onReceiveClick: () -> Unit,
  onVaultsClick: () -> Unit,
  onAnalyticsClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  ElevatedGlassCard(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(24.dp)
  ) {
    // Top Row: Category label and Shield
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "PATRIMONIO TOTAL CONSOLIDADO",
        style = MaterialTheme.typography.labelSmall,
        color = TextTertiary,
        letterSpacing = 1.sp
      )

      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
          .clip(CircleShape)
          .background(Color(0x22059669))
          .padding(horizontal = 8.dp, vertical = 2.dp)
      ) {
        Icon(
          imageVector = Icons.Default.Shield,
          contentDescription = null,
          tint = AuroraAquamarine,
          modifier = Modifier.size(11.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = "EN LÍNEA",
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
          color = AuroraAquamarine
        )
      }
    }

    Spacer(modifier = Modifier.height(14.dp))

    // Main Balance Figure (Liquid Aurora Currency Stat)
    Row(verticalAlignment = Alignment.Bottom) {
      Text(
        text = "$currencySymbol ",
        style = MaterialTheme.typography.titleLarge.copy(
          fontSize = 24.sp,
          fontWeight = FontWeight.Medium
        ),
        color = TextSecondary,
        modifier = Modifier.padding(bottom = 6.dp)
      )
      Text(
        text = totalBalanceFormatted,
        style = MaterialTheme.typography.displayLarge.copy(
          fontWeight = FontWeight.Bold,
          letterSpacing = (-0.5).sp
        ),
        color = TextPrimary
      )
    }

    Spacer(modifier = Modifier.height(8.dp))

    // Positive Yield Badge
    Row(verticalAlignment = Alignment.CenterVertically) {
      GlassBadge(
        text = "+$monthlyYieldPercent% Este mes (+$currencySymbol $monthlyYieldFormatted)",
        isPositive = true,
        icon = Icons.AutoMirrored.Filled.TrendingUp
      )
    }

    Spacer(modifier = Modifier.height(22.dp))

    // 4 Liquid Glass Quick Action Triggers
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      // 1. Enviar
      QuickActionButton(
        text = "Enviar",
        icon = Icons.Default.ArrowUpward,
        onClick = onSendClick,
        isHighlight = true,
        modifier = Modifier.weight(1f)
      )

      // 2. Recibir
      QuickActionButton(
        text = "Recibir",
        icon = Icons.Default.ArrowDownward,
        onClick = onReceiveClick,
        isHighlight = false,
        modifier = Modifier.weight(1f)
      )

      // 3. Bóvedas
      QuickActionButton(
        text = "Bóvedas",
        icon = Icons.Default.Savings,
        onClick = onVaultsClick,
        isHighlight = false,
        modifier = Modifier.weight(1f)
      )

      // 4. Métricas
      QuickActionButton(
        text = "Métricas",
        icon = Icons.AutoMirrored.Filled.TrendingUp,
        onClick = onAnalyticsClick,
        isHighlight = false,
        modifier = Modifier.weight(1f)
      )
    }
  }
}

@Composable
fun QuickActionButton(
  text: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  onClick: () -> Unit,
  isHighlight: Boolean,
  modifier: Modifier = Modifier
) {
  val bgBrush = if (isHighlight) {
    Brush.linearGradient(
      listOf(
        Color(0xD9059669),
        Color(0xB310B981)
      )
    )
  } else {
    Brush.linearGradient(
      listOf(
        Color(0x26FFFFFF),
        Color(0x0FFFFFFF)
      )
    )
  }

  val borderBrush = if (isHighlight) {
    Brush.verticalGradient(
      listOf(
        Color(0x80FFFFFF),
        Color(0x402DD4BF)
      )
    )
  } else {
    Brush.verticalGradient(
      listOf(
        Color(0x40FFFFFF),
        Color(0x14FFFFFF)
      )
    )
  }

  Box(
    modifier = modifier
      .clip(RoundedCornerShape(14.dp))
      .background(bgBrush)
      .border(1.dp, borderBrush, RoundedCornerShape(14.dp))
      .clickable(onClick = onClick)
      .padding(vertical = 12.dp),
    contentAlignment = Alignment.Center
  ) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
      Icon(
        imageVector = icon,
        contentDescription = text,
        tint = if (isHighlight) Color.White else TextPrimary,
        modifier = Modifier.size(20.dp)
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = text,
        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
        color = if (isHighlight) Color.White else TextPrimary
      )
    }
  }
}

@Composable
fun AssetAllocationBar(
  liquidAmount: String,
  vaultsAmount: String,
  investmentsAmount: String,
  currencySymbol: String,
  modifier: Modifier = Modifier
) {
  GlassCard(modifier = modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "DISTRIBUCIÓN DE ACTIVOS",
        style = MaterialTheme.typography.labelSmall,
        color = TextTertiary,
        letterSpacing = 1.sp
      )
      Text(
        text = "100% Asignado",
        style = MaterialTheme.typography.labelSmall,
        color = AuroraAquamarine
      )
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Multi-color allocation bar
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .height(10.dp)
        .clip(CircleShape)
        .background(Color(0x1FFFFFFF))
    ) {
      // Liquidity ~52%
      Box(
        modifier = Modifier
          .fillMaxHeight()
          .weight(0.52f)
          .background(AuroraEmerald)
      )
      // Vaults ~30%
      Box(
        modifier = Modifier
          .fillMaxHeight()
          .weight(0.30f)
          .background(AuroraAquamarine)
      )
      // Investments ~18%
      Box(
        modifier = Modifier
          .fillMaxHeight()
          .weight(0.18f)
          .background(AuroraIndigo)
      )
    }

    Spacer(modifier = Modifier.height(14.dp))

    // Allocation Legend
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      AllocationLegendItem(
        label = "Liquidez (52%)",
        amount = "$currencySymbol $liquidAmount",
        dotColor = AuroraEmerald
      )
      AllocationLegendItem(
        label = "Bóvedas (30%)",
        amount = "$currencySymbol $vaultsAmount",
        dotColor = AuroraAquamarine
      )
      AllocationLegendItem(
        label = "Inversión (18%)",
        amount = "$currencySymbol $investmentsAmount",
        dotColor = AuroraIndigo
      )
    }
  }
}

@Composable
fun AllocationLegendItem(
  label: String,
  amount: String,
  dotColor: Color
) {
  Column {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Box(
        modifier = Modifier
          .size(6.dp)
          .clip(CircleShape)
          .background(dotColor)
      )
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
        color = TextSecondary
      )
    }
    Spacer(modifier = Modifier.height(2.dp))
    Text(
      text = amount,
      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
      color = TextPrimary
    )
  }
}

@Composable
fun TransactionRowItem(
  transaction: TransactionItem,
  currencySymbol: String,
  amountFormatted: String,
  modifier: Modifier = Modifier
) {
  GlassCard(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(14.dp)
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Glass Pebble Avatar with Category Icon or Image
      GlassPebbleAvatar(
        avatarUrl = transaction.avatarUrl,
        name = transaction.title,
        size = 42.dp,
        fallbackIcon = if (transaction.isPositive) Icons.Default.ArrowDownward else Icons.Default.ArrowUpward
      )

      Spacer(modifier = Modifier.width(12.dp))

      // Transaction Title and Counterparty
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = transaction.title,
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
          color = TextPrimary,
          maxLines = 1
        )
        Spacer(modifier = Modifier.height(2.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = transaction.category,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )
          Text(
            text = " • ",
            style = MaterialTheme.typography.bodySmall,
            color = TextTertiary
          )
          Text(
            text = transaction.date,
            style = MaterialTheme.typography.bodySmall,
            color = TextTertiary
          )
        }
      }

      // Amount & Status
      Column(horizontalAlignment = Alignment.End) {
        val sign = if (transaction.isPositive) "+" else "-"
        val amountColor = if (transaction.isPositive) YieldGreen else TextPrimary

        Text(
          text = "$sign$currencySymbol $amountFormatted",
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
          color = amountColor
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
          text = transaction.status.label,
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
          color = if (transaction.isPositive) YieldGreen else AuroraAquamarine
        )
      }
    }
  }
}
