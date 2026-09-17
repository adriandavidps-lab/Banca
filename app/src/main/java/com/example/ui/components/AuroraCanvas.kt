package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.ui.theme.AuroraAquamarine
import com.example.ui.theme.AuroraEmerald
import com.example.ui.theme.AuroraIndigo
import com.example.ui.theme.AuroraIridescent
import com.example.ui.theme.ObsidianVoid
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AuroraBackground(
  modifier: Modifier = Modifier,
  content: @Composable () -> Unit = {}
) {
  val infiniteTransition = rememberInfiniteTransition(label = "aurora_transition")

  val phase by infiniteTransition.animateFloat(
    initialValue = 0f,
    targetValue = 6.28318f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 18000, easing = LinearEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "aurora_phase"
  )

  val pulse by infiniteTransition.animateFloat(
    initialValue = 0.85f,
    targetValue = 1.15f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 9000, easing = LinearEasing),
      repeatMode = RepeatMode.Reverse
    ),
    label = "aurora_pulse"
  )

  androidx.compose.foundation.layout.Box(modifier = modifier.fillMaxSize()) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      val canvasWidth = size.width
      val canvasHeight = size.height

      // 1. Deep Obsidian Void solid base
      drawRect(color = ObsidianVoid)

      // 2. Animated Emerald Ambient Glow (Upper Left & Center)
      val emeraldCenter = Offset(
        x = canvasWidth * 0.25f + cos(phase) * (canvasWidth * 0.12f),
        y = canvasHeight * 0.22f + sin(phase) * (canvasHeight * 0.08f)
      )
      drawCircle(
        brush = Brush.radialGradient(
          colors = listOf(
            AuroraEmerald.copy(alpha = 0.38f * pulse),
            AuroraEmerald.copy(alpha = 0.18f * pulse),
            Color.Transparent
          ),
          center = emeraldCenter,
          radius = canvasWidth * 0.75f
        ),
        center = emeraldCenter,
        radius = canvasWidth * 0.75f
      )

      // 3. Animated Aquamarine Prismatic Shimmer (Top Right to Mid)
      val aquaCenter = Offset(
        x = canvasWidth * 0.78f - sin(phase * 0.8f) * (canvasWidth * 0.14f),
        y = canvasHeight * 0.40f + cos(phase * 0.8f) * (canvasHeight * 0.10f)
      )
      drawCircle(
        brush = Brush.radialGradient(
          colors = listOf(
            AuroraAquamarine.copy(alpha = 0.30f * pulse),
            AuroraIridescent.copy(alpha = 0.15f),
            Color.Transparent
          ),
          center = aquaCenter,
          radius = canvasWidth * 0.70f
        ),
        center = aquaCenter,
        radius = canvasWidth * 0.70f
      )

      // 4. Celestial Indigo & Iridescent Deep Basin (Lower Mid)
      val indigoCenter = Offset(
        x = canvasWidth * 0.45f + cos(phase * 0.5f) * (canvasWidth * 0.15f),
        y = canvasHeight * 0.75f - sin(phase * 0.5f) * (canvasHeight * 0.09f)
      )
      drawCircle(
        brush = Brush.radialGradient(
          colors = listOf(
            AuroraIndigo.copy(alpha = 0.24f),
            AuroraIridescent.copy(alpha = 0.10f * pulse),
            Color.Transparent
          ),
          center = indigoCenter,
          radius = canvasWidth * 0.85f
        ),
        center = indigoCenter,
        radius = canvasWidth * 0.85f
      )
    }

    content()
  }
}
