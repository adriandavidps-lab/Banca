package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.AuroraAquamarine
import com.example.ui.theme.AuroraEmerald
import com.example.ui.theme.AuroraIridescent
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GlassBorderSpecular
import com.example.ui.theme.GlassEmeraldGlow
import com.example.ui.theme.GlassSpecularGlow
import com.example.ui.theme.GlassSurface
import com.example.ui.theme.GlassSurfaceElevated
import com.example.ui.theme.GlassSurfaceModal
import com.example.ui.theme.GlassSurfaceSubtle
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.ui.theme.YieldGreen
import com.example.ui.theme.YieldGreenBg

// Glass Border Brush (simulating specular top-left light catching edge)
val SpecularBorderBrush = Brush.linearGradient(
  0.0f to Color(0x66FFFFFF),
  0.45f to Color(0x1AFFFFFF),
  1.0f to Color(0x40059669),
  start = Offset(0f, 0f),
  end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
)

val SpecularElevatedBorderBrush = Brush.linearGradient(
  0.0f to Color(0x8CFFFFFF),
  0.35f to Color(0x2EFFFFFF),
  1.0f to Color(0x662DD4BF),
  start = Offset(0f, 0f),
  end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
)

@Composable
fun GlassCard(
  modifier: Modifier = Modifier,
  shape: Shape = RoundedCornerShape(16.dp),
  backgroundColor: Color = GlassSurface,
  borderBrush: Brush = SpecularBorderBrush,
  borderWidth: Dp = 1.dp,
  content: @Composable ColumnScope.() -> Unit
) {
  Box(
    modifier = modifier
      .clip(shape)
      .background(backgroundColor)
      .border(borderWidth, borderBrush, shape)
      .drawBehind {
        // Inner top specular rim highlight
        drawLine(
          color = Color(0x33FFFFFF),
          start = Offset(16f, 1f),
          end = Offset(size.width - 16f, 1f),
          strokeWidth = 1.5f
        )
      }
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      content = content
    )
  }
}

@Composable
fun ElevatedGlassCard(
  modifier: Modifier = Modifier,
  shape: Shape = RoundedCornerShape(20.dp),
  content: @Composable ColumnScope.() -> Unit
) {
  GlassCard(
    modifier = modifier,
    shape = shape,
    backgroundColor = GlassSurfaceElevated,
    borderBrush = SpecularElevatedBorderBrush,
    borderWidth = 1.2.dp,
    content = content
  )
}

@Composable
fun LiquidGlassButton(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  icon: ImageVector? = null,
  isPrimary: Boolean = true,
  testTag: String = "liquid_glass_button"
) {
  val interactionSource = remember { MutableInteractionSource() }
  val isPressed by interactionSource.collectIsPressedAsState()
  val scale by animateFloatAsState(targetValue = if (isPressed) 0.96f else 1.0f, label = "button_scale")

  val backgroundBrush = if (isPrimary) {
    Brush.linearGradient(
      listOf(
        Color(0xD9059669), // rgba(5, 150, 105, 0.85)
        Color(0xB310B981)  // rgba(16, 185, 129, 0.70)
      )
    )
  } else {
    Brush.linearGradient(
      listOf(
        Color(0x1FFFFFFF),
        Color(0x0AFFFFFF)
      )
    )
  }

  val borderBrush = if (isPrimary) {
    Brush.verticalGradient(
      listOf(
        Color(0x80FFFFFF),
        Color(0x332DD4BF)
      )
    )
  } else {
    Brush.verticalGradient(
      listOf(
        Color(0x40FFFFFF),
        Color(0x1AFFFFFF)
      )
    )
  }

  Box(
    modifier = modifier
      .scale(scale)
      .testTag(testTag)
      .clip(RoundedCornerShape(12.dp))
      .background(backgroundBrush)
      .border(1.dp, borderBrush, RoundedCornerShape(12.dp))
      .clickable(
        interactionSource = interactionSource,
        indication = null,
        onClick = onClick
      )
      .padding(horizontal = 20.dp, vertical = 13.dp),
    contentAlignment = Alignment.Center
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center
    ) {
      if (icon != null) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = if (isPrimary) Color.White else TextPrimary,
          modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
      }
      Text(
        text = text,
        style = MaterialTheme.typography.labelLarge.copy(
          fontWeight = FontWeight.Bold,
          letterSpacing = 0.2.sp
        ),
        color = if (isPrimary) Color.White else TextPrimary
      )
    }
  }
}

@Composable
fun RefractiveSecondaryButton(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  icon: ImageVector? = null,
  testTag: String = "refractive_button"
) {
  LiquidGlassButton(
    text = text,
    onClick = onClick,
    modifier = modifier,
    icon = icon,
    isPrimary = false,
    testTag = testTag
  )
}

@Composable
fun GlassChip(
  text: String,
  isSelected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  isPositiveYield: Boolean = false,
  icon: ImageVector? = null
) {
  val bgColor by animateColorAsState(
    targetValue = when {
      isSelected -> Color(0x4D059669) // Selected emerald
      isPositiveYield -> YieldGreenBg
      else -> GlassSurfaceSubtle
    },
    label = "chip_bg"
  )

  val borderColor = when {
    isSelected -> AuroraAquamarine.copy(alpha = 0.6f)
    isPositiveYield -> YieldGreen.copy(alpha = 0.35f)
    else -> GlassBorder
  }

  val textColor = when {
    isSelected -> AuroraAquamarine
    isPositiveYield -> YieldGreen
    else -> TextSecondary
  }

  Box(
    modifier = modifier
      .clip(CircleShape)
      .background(bgColor)
      .border(1.dp, borderColor, CircleShape)
      .clickable(onClick = onClick)
      .padding(horizontal = 14.dp, vertical = 6.dp),
    contentAlignment = Alignment.Center
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center
    ) {
      if (icon != null) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = textColor,
          modifier = Modifier.size(13.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
      }
      Text(
        text = text,
        style = MaterialTheme.typography.labelMedium.copy(
          fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        ),
        color = textColor
      )
    }
  }
}

@Composable
fun GlassBadge(
  text: String,
  modifier: Modifier = Modifier,
  isPositive: Boolean = true,
  icon: ImageVector? = null
) {
  val bgColor = if (isPositive) YieldGreenBg else Color(0x33F97316)
  val borderColor = if (isPositive) YieldGreen.copy(alpha = 0.3f) else Color(0x4DF97316)
  val textColor = if (isPositive) YieldGreen else Color(0xFFFB923C)

  Box(
    modifier = modifier
      .clip(CircleShape)
      .background(bgColor)
      .border(1.dp, borderColor, CircleShape)
      .padding(horizontal = 10.dp, vertical = 3.dp),
    contentAlignment = Alignment.Center
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      if (icon != null) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = textColor,
          modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
      }
      Text(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        color = textColor
      )
    }
  }
}

@Composable
fun KPICard(
  category: String,
  value: String,
  currencySymbol: String,
  subtitle: String,
  modifier: Modifier = Modifier,
  badgeText: String? = null,
  isPositive: Boolean = true,
  onClick: (() -> Unit)? = null
) {
  val cardModifier = if (onClick != null) {
    modifier.clickable(onClick = onClick)
  } else {
    modifier
  }

  GlassCard(
    modifier = cardModifier,
    shape = RoundedCornerShape(16.dp)
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = category.uppercase(),
        style = MaterialTheme.typography.labelSmall,
        color = TextTertiary,
        letterSpacing = 0.5.sp
      )

      if (badgeText != null) {
        GlassBadge(text = badgeText, isPositive = isPositive)
      } else {
        // Specular status orb
        Box(
          modifier = Modifier
            .size(8.dp)
            .clip(CircleShape)
            .background(AuroraAquamarine)
            .border(1.dp, Color.White.copy(alpha = 0.5f), CircleShape)
        )
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    Row(verticalAlignment = Alignment.Bottom) {
      Text(
        text = "$currencySymbol ",
        style = MaterialTheme.typography.titleMedium.copy(
          fontWeight = FontWeight.Medium
        ),
        color = TextSecondary,
        modifier = Modifier.padding(bottom = 2.dp)
      )
      Text(
        text = value,
        style = MaterialTheme.typography.headlineMedium.copy(
          fontWeight = FontWeight.Bold
        ),
        color = TextPrimary
      )
    }

    Spacer(modifier = Modifier.height(4.dp))

    Text(
      text = subtitle,
      style = MaterialTheme.typography.bodySmall,
      color = TextSecondary
    )
  }
}

@Composable
fun GlassInputField(
  value: String,
  onValueChange: (String) -> Unit,
  placeholder: String,
  modifier: Modifier = Modifier,
  prefix: String? = null,
  keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
  keyboardActions: KeyboardActions = KeyboardActions.Default,
  trailingIcon: @Composable (() -> Unit)? = null,
  testTag: String = "glass_input_field"
) {
  Box(
    modifier = modifier
      .fillMaxWidth()
      .height(48.dp)
      .testTag(testTag)
      .clip(RoundedCornerShape(10.dp))
      .background(Color(0x800F172A))
      .border(
        width = 1.dp,
        brush = Brush.horizontalGradient(
          listOf(
            GlassBorderSpecular,
            GlassBorder
          )
        ),
        shape = RoundedCornerShape(10.dp)
      )
      .padding(horizontal = 14.dp),
    contentAlignment = Alignment.CenterStart
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically
    ) {
      if (prefix != null) {
        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0x33FFFFFF))
            .padding(horizontal = 8.dp, vertical = 3.dp)
        ) {
          Text(
            text = prefix,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = AuroraAquamarine
          )
        }
        Spacer(modifier = Modifier.width(10.dp))
      }

      Box(modifier = Modifier.weight(1f)) {
        if (value.isEmpty()) {
          Text(
            text = placeholder,
            style = MaterialTheme.typography.bodyMedium,
            color = TextTertiary
          )
        }
        BasicTextField(
          value = value,
          onValueChange = onValueChange,
          singleLine = true,
          textStyle = TextStyle(
            color = TextPrimary,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium
          ),
          cursorBrush = SolidColor(AuroraAquamarine),
          keyboardOptions = keyboardOptions,
          keyboardActions = keyboardActions,
          modifier = Modifier.fillMaxWidth()
        )
      }

      if (trailingIcon != null) {
        trailingIcon()
      }
    }
  }
}

@Composable
fun GlassPebbleAvatar(
  avatarUrl: String?,
  name: String,
  modifier: Modifier = Modifier,
  size: Dp = 44.dp,
  fallbackIcon: ImageVector? = null
) {
  Box(
    modifier = modifier
      .size(size)
      .clip(CircleShape)
      .background(Color(0x1FFFFFFF))
      .border(1.dp, SpecularBorderBrush, CircleShape),
    contentAlignment = Alignment.Center
  ) {
    if (!avatarUrl.isNullOrBlank()) {
      AsyncImage(
        model = avatarUrl,
        contentDescription = name,
        modifier = Modifier
          .size(size)
          .clip(CircleShape)
      )
    } else if (fallbackIcon != null) {
      Icon(
        imageVector = fallbackIcon,
        contentDescription = name,
        tint = AuroraAquamarine,
        modifier = Modifier.size(size * 0.5f)
      )
    } else {
      Text(
        text = name.take(2).uppercase(),
        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
        color = TextPrimary
      )
    }
  }
}
