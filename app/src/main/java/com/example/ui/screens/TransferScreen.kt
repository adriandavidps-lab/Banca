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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.model.ContactItem
import com.example.ui.components.ElevatedGlassCard
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassCard
import com.example.ui.components.GlassChip
import com.example.ui.components.GlassInputField
import com.example.ui.components.GlassPebbleAvatar
import com.example.ui.components.LiquidGlassButton
import com.example.ui.components.RefractiveSecondaryButton
import com.example.ui.theme.AuroraAquamarine
import com.example.ui.theme.AuroraEmerald
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GlassBorderSpecular
import com.example.ui.theme.GlassSurfaceModal
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.ui.theme.YieldGreen
import com.example.viewmodel.WealthUiState
import com.example.viewmodel.WealthViewModel

@Composable
fun TransferScreen(
  viewModel: WealthViewModel,
  uiState: WealthUiState,
  initialContact: ContactItem?,
  onBack: () -> Unit,
  modifier: Modifier = Modifier
) {
  var selectedContact by remember { mutableStateOf<ContactItem?>(initialContact) }
  var recipientName by remember { mutableStateOf(initialContact?.name ?: "") }
  var amountText by remember { mutableStateOf("") }
  var conceptText by remember { mutableStateOf("") }
  var errorMessage by remember { mutableStateOf<String?>(null) }
  var showReceiptDialog by remember { mutableStateOf(false) }

  val focusManager = LocalFocusManager.current
  val currencySymbol = uiState.currency.symbol

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 96.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // 1. Top Bar with back button
    item {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Box(
          modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color(0x26FFFFFF))
            .border(1.dp, GlassBorder, CircleShape)
            .clickable(onClick = onBack),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.ArrowBack,
            contentDescription = "Atrás",
            tint = TextPrimary,
            modifier = Modifier.size(20.dp)
          )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column {
          Text(
            text = "Enviar Fondos",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary
          )
          Text(
            text = "Transferencia instantánea sin comisiones",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )
        }
      }
    }

    // 2. Source Account Card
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
                .background(Color(0x22059669)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.AccountBalance,
                contentDescription = null,
                tint = AuroraAquamarine,
                modifier = Modifier.size(18.dp)
              )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = "Cuenta Aurora Privé",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                color = TextPrimary
              )
              Text(
                text = "Disponible: $currencySymbol ${viewModel.formatAmount(uiState.liquidBalanceBob)}",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
              )
            }
          }

          GlassBadge(text = "Principal", isPositive = true)
        }
      }
    }

    // 3. Destinatario Selection
    item {
      Column(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = "DESTINATARIO",
            style = MaterialTheme.typography.labelSmall,
            color = TextTertiary,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(start = 4.dp)
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Contact Avatars selector
        LazyRow(
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          contentPadding = PaddingValues(horizontal = 2.dp)
        ) {
          items(uiState.contacts) { contact ->
            val isSelected = selectedContact?.id == contact.id
            val borderBrush = if (isSelected) AuroraAquamarine else Color.Transparent

            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(if (isSelected) Color(0x33059669) else Color(0x14FFFFFF))
                .border(1.dp, if (isSelected) AuroraAquamarine else GlassBorder, RoundedCornerShape(12.dp))
                .clickable {
                  selectedContact = contact
                  recipientName = contact.name
                }
                .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
              GlassPebbleAvatar(
                avatarUrl = contact.avatarUrl,
                name = contact.name,
                size = 42.dp
              )
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = contact.name.split(" ").first(),
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = if (isSelected) AuroraAquamarine else TextPrimary
              )
              Text(
                text = contact.bank,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                color = TextTertiary
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Manual Input or QR Option
        GlassInputField(
          value = recipientName,
          onValueChange = {
            recipientName = it
            selectedContact = null
          },
          placeholder = "Nombre, Alias bancario o número de cuenta",
          prefix = "Para"
        )
      }
    }

    // 4. Monto a Transferir
    item {
      ElevatedGlassCard(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = "MONTO A TRANSFERIR",
          style = MaterialTheme.typography.labelSmall,
          color = TextTertiary,
          letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Large Amount input
        GlassInputField(
          value = amountText,
          onValueChange = {
            if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d{0,2}$"))) {
              amountText = it
              errorMessage = null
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

        Spacer(modifier = Modifier.height(12.dp))

        // Quick amount preset chips
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          val presets = listOf(50.0, 100.0, 500.0, 1000.0)
          presets.forEach { preset ->
            Box(
              modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0x1AFFFFFF))
                .border(1.dp, GlassBorder, RoundedCornerShape(8.dp))
                .clickable {
                  amountText = preset.toInt().toString()
                  focusManager.clearFocus()
                }
                .padding(vertical = 8.dp),
              contentAlignment = Alignment.Center
            ) {
              Text(
                text = "+${preset.toInt()}",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = TextPrimary
              )
            }
          }
        }
      }
    }

    // 5. Concepto / Detalle
    item {
      Column(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = "CONCEPTO O MOTIVO",
          style = MaterialTheme.typography.labelSmall,
          color = TextTertiary,
          letterSpacing = 1.sp,
          modifier = Modifier.padding(start = 4.dp, bottom = 6.dp)
        )

        GlassInputField(
          value = conceptText,
          onValueChange = { conceptText = it },
          placeholder = "Ej. Alquiler, Servicios, Aporte de proyecto"
        )
      }
    }

    // 6. Security and Fee Breakdown Slip
    item {
      GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Text(
            text = "Red de Liquidación",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )
          Text(
            text = "Aurora Mesh Instant",
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
            color = AuroraAquamarine
          )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Text(
            text = "Comisión de Red",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )
          Text(
            text = "$currencySymbol 0.00 (Gratis)",
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = YieldGreen
          )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Text(
            text = "Garantía de Seguridad",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.Security,
              contentDescription = null,
              tint = AuroraAquamarine,
              modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "256-bit Encriptado",
              style = MaterialTheme.typography.bodySmall,
              color = TextPrimary
            )
          }
        }
      }
    }

    // Error message if any
    if (errorMessage != null) {
      item {
        Text(
          text = errorMessage ?: "",
          style = MaterialTheme.typography.bodySmall,
          color = Color(0xFFFFB4AB),
          modifier = Modifier.padding(start = 4.dp)
        )
      }
    }

    // 7. Primary Action Button
    item {
      Spacer(modifier = Modifier.height(4.dp))

      LiquidGlassButton(
        text = "Confirmar y Enviar $currencySymbol ${amountText.ifEmpty { "0.00" }}",
        icon = Icons.Default.Send,
        onClick = {
          val amount = amountText.toDoubleOrNull()
          if (amount == null || amount <= 0) {
            errorMessage = "Ingresa un monto válido"
          } else if (recipientName.isBlank()) {
            errorMessage = "Selecciona o escribe el destinatario"
          } else {
            val success = viewModel.sendMoney(
              contact = selectedContact,
              recipientName = recipientName,
              amountInput = amount,
              concept = conceptText
            )
            if (success) {
              errorMessage = null
              showReceiptDialog = true
            } else {
              errorMessage = "Saldo insuficiente en tu cuenta para esta operación"
            }
          }
        },
        modifier = Modifier.fillMaxWidth()
      )
    }
  }

  // Transfer Receipt Dialog
  if (showReceiptDialog) {
    Dialog(onDismissRequest = {
      showReceiptDialog = false
      viewModel.clearTransferStatus()
      onBack()
    }) {
      ElevatedGlassCard(
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp),
        shape = RoundedCornerShape(24.dp)
      ) {
        Column(
          modifier = Modifier.fillMaxWidth(),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          // Animated Check Circle
          Box(
            modifier = Modifier
              .size(64.dp)
              .clip(CircleShape)
              .background(Color(0x33059669))
              .border(2.dp, AuroraAquamarine, CircleShape),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.Check,
              contentDescription = "Éxito",
              tint = AuroraAquamarine,
              modifier = Modifier.size(36.dp)
            )
          }

          Spacer(modifier = Modifier.height(16.dp))

          Text(
            text = "¡Transferencia Exitosa!",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary
          )

          Spacer(modifier = Modifier.height(6.dp))

          Text(
            text = "Los fondos han sido acreditados instantáneamente",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )

          Spacer(modifier = Modifier.height(20.dp))

          // Summary details
          GlassCard(modifier = Modifier.fillMaxWidth()) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text("Monto Enviado", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
              Text(
                "$currencySymbol $amountText",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = AuroraAquamarine
              )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text("Destinatario", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
              Text(recipientName, style = MaterialTheme.typography.bodySmall, color = TextPrimary)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text("ID de Transacción", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
              Text(
                "AUR-${System.currentTimeMillis().toString().takeLast(8)}",
                style = MaterialTheme.typography.bodySmall,
                color = TextTertiary
              )
            }
          }

          Spacer(modifier = Modifier.height(24.dp))

          LiquidGlassButton(
            text = "Aceptar y Volver",
            onClick = {
              showReceiptDialog = false
              viewModel.clearTransferStatus()
              onBack()
            },
            modifier = Modifier.fillMaxWidth()
          )
        }
      }
    }
  }
}
