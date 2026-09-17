package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Nfc
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.model.SavingsVault
import com.example.ui.components.ElevatedGlassCard
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassCard
import com.example.ui.components.GlassInputField
import com.example.ui.components.LiquidGlassButton
import com.example.ui.components.RefractiveSecondaryButton
import com.example.ui.components.SpecularElevatedBorderBrush
import com.example.ui.theme.AuroraAquamarine
import com.example.ui.theme.AuroraEmerald
import com.example.ui.theme.AuroraIndigo
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GlassBorderSpecular
import com.example.ui.theme.GlassSurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.ui.theme.YieldGreen
import com.example.viewmodel.WealthUiState
import com.example.viewmodel.WealthViewModel

@Composable
fun CardsVaultsScreen(
  viewModel: WealthViewModel,
  uiState: WealthUiState,
  modifier: Modifier = Modifier
) {
  var showCvv by remember { mutableStateOf(false) }
  var selectedVaultForDeposit by remember { mutableStateOf<SavingsVault?>(null) }
  var depositAmountText by remember { mutableStateOf("") }
  var depositError by remember { mutableStateOf<String?>(null) }

  val currencySymbol = uiState.currency.symbol
  val card = uiState.virtualCard

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 96.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // 1. Header
    item {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 4.dp)
      ) {
        Text(
          text = "Tarjetas & Bóvedas",
          style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
          color = TextPrimary
        )
        Text(
          text = "Gestión de liquidez y reservas con alto rendimiento",
          style = MaterialTheme.typography.bodySmall,
          color = TextSecondary
        )
      }
    }

    // 2. Holographic Glass Neo-Card
    item {
      HolographicGlassCard(
        cardNumber = card.cardNumber,
        holderName = card.holderName,
        expiry = card.expiry,
        cvv = card.cvv,
        showCvv = showCvv,
        onToggleCvv = { showCvv = !showCvv },
        isFrozen = card.isFrozen
      )
    }

    // 3. Card Security & Freeze Controls
    item {
      GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(if (card.isFrozen) Color(0x3338BDF8) else Color(0x22059669)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = if (card.isFrozen) Icons.Default.Lock else Icons.Default.LockOpen,
                contentDescription = null,
                tint = if (card.isFrozen) Color(0xFF38BDF8) else AuroraAquamarine,
                modifier = Modifier.size(18.dp)
              )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(
                text = if (card.isFrozen) "Tarjeta Congelada" else "Tarjeta Activa",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary
              )
              Text(
                text = if (card.isFrozen) "Bloqueada temporalmente para compras" else "Protección cuántica y biometría activa",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
              )
            }
          }

          Switch(
            checked = !card.isFrozen,
            onCheckedChange = { viewModel.toggleCardFreeze() },
            colors = SwitchDefaults.colors(
              checkedThumbColor = Color.White,
              checkedTrackColor = AuroraEmerald,
              uncheckedThumbColor = TextTertiary,
              uncheckedTrackColor = Color(0x33FFFFFF)
            )
          )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Daily Limit Slider
        Column(modifier = Modifier.fillMaxWidth()) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Text(
              text = "Límite de Gasto Diario",
              style = MaterialTheme.typography.labelSmall,
              color = TextSecondary
            )
            Text(
              text = "$currencySymbol ${viewModel.formatAmount(card.dailyLimitBob)}",
              style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
              color = AuroraAquamarine
            )
          }

          Slider(
            value = card.dailyLimitBob.toFloat(),
            onValueChange = { viewModel.updateCardLimit(it.toDouble()) },
            valueRange = 1000f..25000f,
            steps = 24,
            colors = SliderDefaults.colors(
              thumbColor = AuroraAquamarine,
              activeTrackColor = AuroraEmerald,
              inactiveTrackColor = Color(0x26FFFFFF)
            )
          )
        }
      }
    }

    // 4. Bóvedas de Ahorro Section Header
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "BÓVEDAS DE ALTO RENDIMIENTO",
          style = MaterialTheme.typography.labelSmall,
          color = TextTertiary,
          letterSpacing = 1.sp,
          modifier = Modifier.padding(start = 4.dp)
        )
        Text(
          text = "Interés diario",
          style = MaterialTheme.typography.labelSmall,
          color = AuroraAquamarine,
          modifier = Modifier.padding(end = 4.dp)
        )
      }
    }

    // 5. List of Vaults
    items(uiState.vaults, key = { it.id }) { vault ->
      SavingsVaultCard(
        vault = vault,
        currencySymbol = currencySymbol,
        balanceFormatted = viewModel.formatAmount(vault.balanceBob),
        targetFormatted = viewModel.formatAmount(vault.targetBob),
        onDepositClick = {
          selectedVaultForDeposit = vault
          depositAmountText = ""
          depositError = null
        }
      )
    }
  }

  // Deposit into Vault Dialog
  selectedVaultForDeposit?.let { targetVault ->
    val focusManager = LocalFocusManager.current

    Dialog(onDismissRequest = { selectedVaultForDeposit = null }) {
      ElevatedGlassCard(
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp),
        shape = RoundedCornerShape(24.dp)
      ) {
        Text(
          text = "Depositar en Bóveda",
          style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
          color = TextPrimary
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
          text = "${targetVault.name} (${targetVault.apyPercentage}% APY)",
          style = MaterialTheme.typography.bodySmall,
          color = AuroraAquamarine
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
          text = "Disponible en Cuenta: $currencySymbol ${viewModel.formatAmount(uiState.liquidBalanceBob)}",
          style = MaterialTheme.typography.bodySmall,
          color = TextSecondary
        )

        Spacer(modifier = Modifier.height(10.dp))

        GlassInputField(
          value = depositAmountText,
          onValueChange = {
            if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d{0,2}$"))) {
              depositAmountText = it
              depositError = null
            }
          },
          placeholder = "0.00",
          prefix = currencySymbol,
          keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Decimal,
            imeAction = ImeAction.Done
          ),
          keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() })
        )

        if (depositError != null) {
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = depositError ?: "",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFFFFB4AB)
          )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          RefractiveSecondaryButton(
            text = "Cancelar",
            onClick = { selectedVaultForDeposit = null },
            modifier = Modifier.weight(1f)
          )

          LiquidGlassButton(
            text = "Depositar",
            onClick = {
              val amt = depositAmountText.toDoubleOrNull()
              if (amt == null || amt <= 0) {
                depositError = "Ingresa un monto válido"
              } else {
                val success = viewModel.depositToVault(targetVault.id, amt)
                if (success) {
                  selectedVaultForDeposit = null
                } else {
                  depositError = "Saldo insuficiente en tu cuenta"
                }
              }
            },
            modifier = Modifier.weight(1f)
          )
        }
      }
    }
  }
}

@Composable
fun HolographicGlassCard(
  cardNumber: String,
  holderName: String,
  expiry: String,
  cvv: String,
  showCvv: Boolean,
  onToggleCvv: () -> Unit,
  isFrozen: Boolean,
  modifier: Modifier = Modifier
) {
  val cardBrush = if (isFrozen) {
    Brush.linearGradient(
      listOf(
        Color(0xD90F172A),
        Color(0xCC1E293B),
        Color(0xB3030712)
      )
    )
  } else {
    Brush.linearGradient(
      listOf(
        Color(0xE6059669),
        Color(0xCC0F172A),
        Color(0xD9047857),
        Color(0xBF2DD4BF)
      )
    )
  }

  Box(
    modifier = modifier
      .fillMaxWidth()
      .height(210.dp)
      .clip(RoundedCornerShape(20.dp))
      .background(cardBrush)
      .border(1.2.dp, SpecularElevatedBorderBrush, RoundedCornerShape(20.dp))
      .padding(20.dp)
  ) {
    Column(
      modifier = Modifier.fillMaxSize(),
      verticalArrangement = Arrangement.SpaceBetween
    ) {
      // Card Header: Brand & NFC Contactless Icon
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = "AURORA",
            style = MaterialTheme.typography.titleMedium.copy(
              fontWeight = FontWeight.Bold,
              letterSpacing = 2.sp
            ),
            color = Color.White
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "PRIVÉ",
            style = MaterialTheme.typography.labelSmall.copy(
              fontWeight = FontWeight.Bold,
              letterSpacing = 1.sp
            ),
            color = AuroraAquamarine
          )
        }

        Icon(
          imageVector = Icons.Default.Nfc,
          contentDescription = "Contactless",
          tint = Color.White.copy(alpha = 0.8f),
          modifier = Modifier.size(22.dp)
        )
      }

      // Chip Graphic
      Box(
        modifier = Modifier
          .width(36.dp)
          .height(26.dp)
          .clip(RoundedCornerShape(4.dp))
          .background(Color(0xFFD4AF37))
          .border(0.8.dp, Color(0xFFF9FAFB), RoundedCornerShape(4.dp))
      )

      // Card Number
      Text(
        text = cardNumber,
        style = MaterialTheme.typography.titleLarge.copy(
          fontFamily = FontFamily.Monospace,
          letterSpacing = 2.sp,
          fontWeight = FontWeight.SemiBold
        ),
        color = Color.White
      )

      // Card Footer: Name, Expiry, CVV
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
      ) {
        Column {
          Text(
            text = "TITULAR",
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
            color = Color.White.copy(alpha = 0.6f)
          )
          Text(
            text = holderName,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.White
          )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text(
            text = "EXPIRA",
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
            color = Color.White.copy(alpha = 0.6f)
          )
          Text(
            text = expiry,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.White
          )
        }

        Column(horizontalAlignment = Alignment.End) {
          Text(
            text = "CVV",
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
            color = Color.White.copy(alpha = 0.6f)
          )
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable(onClick = onToggleCvv)
          ) {
            Text(
              text = if (showCvv) cvv else "•••",
              style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
              ),
              color = Color.White
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
              imageVector = if (showCvv) Icons.Default.VisibilityOff else Icons.Default.Visibility,
              contentDescription = "Ver CVV",
              tint = Color.White.copy(alpha = 0.8f),
              modifier = Modifier.size(14.dp)
            )
          }
        }
      }
    }
  }
}

@Composable
fun SavingsVaultCard(
  vault: SavingsVault,
  currencySymbol: String,
  balanceFormatted: String,
  targetFormatted: String,
  onDepositClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  GlassCard(modifier = modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
          modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(if (vault.accentEmerald) Color(0x33059669) else Color(0x3338BDF8)),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.Savings,
            contentDescription = null,
            tint = if (vault.accentEmerald) AuroraAquamarine else Color(0xFF38BDF8),
            modifier = Modifier.size(18.dp)
          )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column {
          Text(
            text = vault.name,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary
          )
          Text(
            text = vault.description,
            style = MaterialTheme.typography.bodySmall,
            color = TextTertiary
          )
        }
      }

      GlassBadge(
        text = "+${vault.apyPercentage}% APY",
        isPositive = true
      )
    }

    Spacer(modifier = Modifier.height(14.dp))

    // Balance and Target
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.Bottom
    ) {
      Column {
        Text(
          text = "Saldo en Bóveda",
          style = MaterialTheme.typography.labelSmall,
          color = TextSecondary
        )
        Text(
          text = "$currencySymbol $balanceFormatted",
          style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
          color = TextPrimary
        )
      }

      Column(horizontalAlignment = Alignment.End) {
        Text(
          text = "Meta Proyectada",
          style = MaterialTheme.typography.labelSmall,
          color = TextTertiary
        )
        Text(
          text = "$currencySymbol $targetFormatted",
          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
          color = TextSecondary
        )
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    // Progress Bar
    val progress = (vault.balanceBob / vault.targetBob).coerceIn(0.0, 1.0).toFloat()
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(6.dp)
        .clip(CircleShape)
        .background(Color(0x1FFFFFFF))
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth(progress)
          .height(6.dp)
          .clip(CircleShape)
          .background(
            if (vault.accentEmerald) AuroraEmerald else AuroraAquamarine
          )
      )
    }

    Spacer(modifier = Modifier.height(14.dp))

    LiquidGlassButton(
      text = "Depositar en Bóveda",
      icon = Icons.Default.Add,
      onClick = onDepositClick,
      modifier = Modifier.fillMaxWidth(),
      isPrimary = false
    )
  }
}
