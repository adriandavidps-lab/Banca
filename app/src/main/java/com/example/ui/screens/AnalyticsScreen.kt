package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Timeline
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ChartDataPoint
import com.example.model.TimeFrame
import com.example.ui.components.ElevatedGlassCard
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassCard
import com.example.ui.components.GlassChip
import com.example.ui.theme.AuroraAquamarine
import com.example.ui.theme.AuroraEmerald
import com.example.ui.theme.AuroraIndigo
import com.example.ui.theme.AuroraIridescent
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GlassBorderSpecular
import com.example.ui.theme.GlassSurface
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.ui.theme.YieldGreen
import com.example.ui.theme.YieldGreenBg
import com.example.viewmodel.WealthUiState
import com.example.viewmodel.WealthViewModel

@Composable
fun AnalyticsScreen(
  viewModel: WealthViewModel,
  uiState: WealthUiState,
  modifier: Modifier = Modifier
) {
  val currencySymbol = uiState.currency.symbol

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
          text = "Rendimiento & Métricas",
          style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
          color = TextPrimary
        )
        Text(
          text = "Análisis dinámico en tiempo real de tu patrimonio",
          style = MaterialTheme.typography.bodySmall,
          color = TextSecondary
        )
      }
    }

    // 2. Interactive Aurora Performance Chart Card
    item {
      ElevatedGlassCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(
              text = "EVOLUCIÓN PATRIMONIAL",
              style = MaterialTheme.typography.labelSmall,
              color = TextTertiary,
              letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.Bottom) {
              Text(
                text = "$currencySymbol ",
                style = MaterialTheme.typography.titleMedium,
                color = TextSecondary
              )
              Text(
                text = viewModel.formatAmount(uiState.totalWealthBob),
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary
              )
            }
          }

          GlassBadge(
            text = "+14.8% Rendimiento",
            isPositive = true,
            icon = Icons.AutoMirrored.Filled.TrendingUp
          )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Custom Canvas Bezier Graph
        AuroraBezierChart(
          dataPoints = uiState.chartData,
          modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Timeframe selector row
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          TimeFrame.values().forEach { timeFrame ->
            val isSelected = uiState.selectedTimeFrame == timeFrame
            Box(
              modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(if (isSelected) Color(0x33059669) else Color(0x14FFFFFF))
                .border(1.dp, if (isSelected) AuroraAquamarine else Color.Transparent, RoundedCornerShape(8.dp))
                .clickable { viewModel.setTimeFrame(timeFrame) }
                .padding(horizontal = 14.dp, vertical = 6.dp),
              contentAlignment = Alignment.Center
            ) {
              Text(
                text = timeFrame.label,
                style = MaterialTheme.typography.labelSmall.copy(
                  fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                ),
                color = if (isSelected) AuroraAquamarine else TextSecondary
              )
            }
          }
        }
      }
    }

    // 3. Cash Flow Summary (Entradas vs Salidas)
    item {
      Text(
        text = "FLUJO DE FONDOS DEL MES",
        style = MaterialTheme.typography.labelSmall,
        color = TextTertiary,
        letterSpacing = 1.sp,
        modifier = Modifier.padding(start = 4.dp, top = 4.dp)
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        // Entradas Card
        GlassCard(modifier = Modifier.weight(1f)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(YieldGreenBg),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.ArrowDownward,
                contentDescription = null,
                tint = YieldGreen,
                modifier = Modifier.size(16.dp)
              )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Ingresos",
              style = MaterialTheme.typography.labelSmall,
              color = TextSecondary
            )
          }
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = "+$currencySymbol ${viewModel.formatAmount(42800.00)}",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = YieldGreen
          )
          Spacer(modifier = Modifier.height(2.dp))
          Text(
            text = "+22% vs mes anterior",
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
            color = TextTertiary
          )
        }

        // Salidas Card
        GlassCard(modifier = Modifier.weight(1f)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(Color(0x33F97316)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.ArrowUpward,
                contentDescription = null,
                tint = Color(0xFFFB923C),
                modifier = Modifier.size(16.dp)
              )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Egresos",
              style = MaterialTheme.typography.labelSmall,
              color = TextSecondary
            )
          }
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = "-$currencySymbol ${viewModel.formatAmount(9240.50)}",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary
          )
          Spacer(modifier = Modifier.height(2.dp))
          Text(
            text = "Bajo control del presupuesto",
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
            color = TextTertiary
          )
        }
      }
    }

    // 4. Detailed Wealth Asset Categories
    item {
      GlassCard(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = "RENDIMIENTO POR INSTRUMENTO",
          style = MaterialTheme.typography.labelSmall,
          color = TextTertiary,
          letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        AssetCategoryRow(
          name = "Bóvedas de Ahorro Inteligente",
          type = "Renta Fija Compuesta",
          apy = "6.2% - 8.8% APY",
          amount = "$currencySymbol ${viewModel.formatAmount(uiState.vaultsBalanceBob)}",
          color = AuroraAquamarine
        )

        Spacer(modifier = Modifier.height(12.dp))

        AssetCategoryRow(
          name = "Portafolio Cripto & DeFi",
          type = "Staking Ethereum & BTC",
          apy = "+19.4% Este Año",
          amount = "$currencySymbol ${viewModel.formatAmount(uiState.investmentsBalanceBob)}",
          color = AuroraIndigo
        )

        Spacer(modifier = Modifier.height(12.dp))

        AssetCategoryRow(
          name = "Liquidez en Cuenta Neo",
          type = "Disponibilidad Inmediata",
          apy = "Cero Comisiones",
          amount = "$currencySymbol ${viewModel.formatAmount(uiState.liquidBalanceBob)}",
          color = AuroraEmerald
        )
      }
    }

    // 5. Compounding Interest Projection Tip
    item {
      GlassCard(
        modifier = Modifier.fillMaxWidth(),
        backgroundColor = Color(0x33059669)
      ) {
        Row(verticalAlignment = Alignment.Top) {
          Icon(
            imageVector = Icons.Default.Info,
            contentDescription = null,
            tint = AuroraAquamarine,
            modifier = Modifier.size(20.dp)
          )
          Spacer(modifier = Modifier.width(12.dp))
          Column {
            Text(
              text = "Proyección de Interés Compuesto",
              style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
              color = TextPrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = "Manteniendo tu saldo actual en Bóvedas Aurora, proyectas generar más de $currencySymbol ${viewModel.formatAmount(uiState.vaultsBalanceBob * 0.082)} adicionales en los próximos 12 meses.",
              style = MaterialTheme.typography.bodySmall,
              color = TextSecondary,
              lineHeight = 18.sp
            )
          }
        }
      }
    }
  }
}

@Composable
fun AuroraBezierChart(
  dataPoints: List<ChartDataPoint>,
  modifier: Modifier = Modifier
) {
  if (dataPoints.isEmpty()) return

  Canvas(modifier = modifier) {
    val width = size.width
    val height = size.height

    val minVal = dataPoints.minOf { it.valueBob } * 0.98
    val maxVal = dataPoints.maxOf { it.valueBob } * 1.02
    val range = if (maxVal == minVal) 1.0 else maxVal - minVal

    val stepX = width / (dataPoints.size - 1)

    val points = dataPoints.mapIndexed { index, dp ->
      val x = index * stepX
      val normalizedY = ((dp.valueBob - minVal) / range).toFloat()
      val y = height - (normalizedY * (height * 0.82f)) - (height * 0.09f)
      Offset(x, y)
    }

    // Build smooth cubic bezier line and filled area
    val strokePath = Path()
    val fillPath = Path()

    strokePath.moveTo(points.first().x, points.first().y)
    fillPath.moveTo(points.first().x, height)
    fillPath.lineTo(points.first().x, points.first().y)

    for (i in 0 until points.size - 1) {
      val p0 = points[i]
      val p1 = points[i + 1]
      val controlX1 = p0.x + (p1.x - p0.x) / 2
      val controlY1 = p0.y
      val controlX2 = p0.x + (p1.x - p0.x) / 2
      val controlY2 = p1.y

      strokePath.cubicTo(controlX1, controlY1, controlX2, controlY2, p1.x, p1.y)
      fillPath.cubicTo(controlX1, controlY1, controlX2, controlY2, p1.x, p1.y)
    }

    fillPath.lineTo(points.last().x, height)
    fillPath.close()

    // 1. Draw glowing gradient under curve
    drawPath(
      path = fillPath,
      brush = Brush.verticalGradient(
        listOf(
          AuroraAquamarine.copy(alpha = 0.35f),
          AuroraEmerald.copy(alpha = 0.15f),
          Color.Transparent
        )
      )
    )

    // 2. Draw sharp glowing bezier curve
    drawPath(
      path = strokePath,
      brush = Brush.horizontalGradient(
        listOf(
          AuroraEmerald,
          AuroraAquamarine,
          Color.White
        )
      ),
      style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
    )

    // 3. Draw data points and halo on last point
    points.forEachIndexed { index, point ->
      if (index == points.size - 1) {
        // Glowing halo on latest value
        drawCircle(
          color = AuroraAquamarine.copy(alpha = 0.4f),
          radius = 12.dp.toPx(),
          center = point
        )
        drawCircle(
          color = Color.White,
          radius = 5.dp.toPx(),
          center = point
        )
      } else {
        drawCircle(
          color = AuroraAquamarine,
          radius = 3.5.dp.toPx(),
          center = point
        )
      }
    }
  }
}

@Composable
fun AssetCategoryRow(
  name: String,
  type: String,
  apy: String,
  amount: String,
  color: Color
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically
  ) {
    Box(
      modifier = Modifier
        .size(10.dp)
        .clip(CircleShape)
        .background(color)
    )
    Spacer(modifier = Modifier.width(10.dp))
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = name,
        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
        color = TextPrimary
      )
      Text(
        text = type,
        style = MaterialTheme.typography.bodySmall,
        color = TextTertiary
      )
    }
    Column(horizontalAlignment = Alignment.End) {
      Text(
        text = amount,
        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
        color = TextPrimary
      )
      Text(
        text = apy,
        style = MaterialTheme.typography.labelSmall,
        color = AuroraAquamarine
      )
    }
  }
}
