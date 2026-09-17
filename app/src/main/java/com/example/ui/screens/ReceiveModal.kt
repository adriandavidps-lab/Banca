package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ui.components.ElevatedGlassCard
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassCard
import com.example.ui.components.LiquidGlassButton
import com.example.ui.components.RefractiveSecondaryButton
import com.example.ui.theme.AuroraAquamarine
import com.example.ui.theme.AuroraEmerald
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary

@Composable
fun ReceiveModal(
  onDismiss: () -> Unit
) {
  val context = LocalContext.current
  var copiedAlias by remember { mutableStateOf(false) }

  val accountAlias = "adrian.aurora.prive"
  val accountNumber = "BO89 0010 0029 4810 2948"

  fun copyToClipboard(label: String, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText(label, text)
    clipboard.setPrimaryClip(clip)
    Toast.makeText(context, "$label copiado al portapapeles", Toast.LENGTH_SHORT).show()
    copiedAlias = true
  }

  Dialog(onDismissRequest = onDismiss) {
    ElevatedGlassCard(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      shape = RoundedCornerShape(24.dp)
    ) {
      // Header
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(
            text = "Recibir Fondos",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary
          )
          Text(
            text = "Código QR Simple & Alias Aurora",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )
        }

        Box(
          modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(Color(0x26FFFFFF))
            .clickable(onClick = onDismiss),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Cerrar",
            tint = TextPrimary,
            modifier = Modifier.size(18.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Stylized Holographic QR Canvas container
      Box(
        modifier = Modifier
          .size(210.dp)
          .align(Alignment.CenterHorizontally)
          .clip(RoundedCornerShape(16.dp))
          .background(Color.White)
          .border(2.dp, AuroraAquamarine, RoundedCornerShape(16.dp))
          .padding(16.dp),
        contentAlignment = Alignment.Center
      ) {
        StylizedQRCodePattern(modifier = Modifier.size(175.dp))
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Alias Copy Field
      GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(
              text = "ALIAS DE PAGO AURORA",
              style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
              color = TextTertiary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = accountAlias,
              style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
              ),
              color = AuroraAquamarine
            )
          }

          Box(
            modifier = Modifier
              .size(38.dp)
              .clip(CircleShape)
              .background(Color(0x222DD4BF))
              .clickable { copyToClipboard("Alias", accountAlias) },
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = if (copiedAlias) Icons.Default.Check else Icons.Default.ContentCopy,
              contentDescription = "Copiar Alias",
              tint = AuroraAquamarine,
              modifier = Modifier.size(18.dp)
            )
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(
              text = "NÚMERO DE CUENTA IBAN",
              style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
              color = TextTertiary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = accountNumber,
              style = MaterialTheme.typography.bodySmall.copy(
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.SemiBold
              ),
              color = TextSecondary
            )
          }

          Box(
            modifier = Modifier
              .size(34.dp)
              .clip(CircleShape)
              .background(Color(0x14FFFFFF))
              .clickable { copyToClipboard("Cuenta", accountNumber) },
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.ContentCopy,
              contentDescription = "Copiar Cuenta",
              tint = TextSecondary,
              modifier = Modifier.size(16.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(18.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        RefractiveSecondaryButton(
          text = "Compartir QR",
          icon = Icons.Default.Share,
          onClick = {
            copyToClipboard("Alias", accountAlias)
          },
          modifier = Modifier.weight(1f)
        )

        LiquidGlassButton(
          text = "Listo",
          onClick = onDismiss,
          modifier = Modifier.weight(1f)
        )
      }
    }
  }
}

@Composable
fun StylizedQRCodePattern(modifier: Modifier = Modifier) {
  // Deterministic QR visual pattern with position squares and pseudo data bits
  Canvas(modifier = modifier) {
    val size = size.width
    val cellSize = size / 21f

    fun drawFinder(cellX: Int, cellY: Int) {
      // Outer 7x7
      drawRect(
        color = Color(0xFF030712),
        topLeft = Offset(cellX * cellSize, cellY * cellSize),
        size = Size(7 * cellSize, 7 * cellSize)
      )
      // Inner 5x5 white
      drawRect(
        color = Color.White,
        topLeft = Offset((cellX + 1) * cellSize, (cellY + 1) * cellSize),
        size = Size(5 * cellSize, 5 * cellSize)
      )
      // Center 3x3 emerald
      drawRect(
        color = Color(0xFF059669),
        topLeft = Offset((cellX + 2) * cellSize, (cellY + 2) * cellSize),
        size = Size(3 * cellSize, 3 * cellSize)
      )
    }

    drawFinder(0, 0)
    drawFinder(14, 0)
    drawFinder(0, 14)

    // Data dots pattern
    for (x in 0 until 21) {
      for (y in 0 until 21) {
        val inFinder1 = x < 8 && y < 8
        val inFinder2 = x >= 13 && y < 8
        val inFinder3 = x < 8 && y >= 13
        if (inFinder1 || inFinder2 || inFinder3) continue

        // Pattern hash
        val isDot = ((x * 7 + y * 13 + (x * y)) % 5) < 2
        if (isDot) {
          drawRect(
            color = if ((x + y) % 6 == 0) Color(0xFF059669) else Color(0xFF030712),
            topLeft = Offset(x * cellSize, y * cellSize),
            size = Size(cellSize * 0.9f, cellSize * 0.9f)
          )
        }
      }
    }
  }
}
