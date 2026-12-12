package com.example.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Satin charcoal vertical gradient for dialogs and cards (prevents flat solid appearance).
 */
val MonoPanelGradient: Brush = Brush.verticalGradient(
    colors = listOf(MonoPanelTop, MonoSurface, MonoPanelBottom)
)

/**
 * Recessed dark-well vertical gradient (darker at top to create realistic inset shadow depth).
 */
val MonoInsetGradient: Brush = Brush.verticalGradient(
    colors = listOf(MonoInsetFocused, MonoInset, MonoInsetBottom)
)

/**
 * Elevated control gradient for interactive buttons, chips, and badges.
 */
val MonoControlGradient: Brush = Brush.verticalGradient(
    colors = listOf(MonoSurfaceHigh, MonoSurfaceElevated)
)

/**
 * Subtle top-to-bottom luminous rim border for dialogs and elevated cards.
 */
fun monoPanelRimBorder(isActive: Boolean = false, width: Dp = if (isActive) 1.5.dp else 1.dp): BorderStroke {
    return if (isActive) {
        BorderStroke(width, MonoWhite)
    } else {
        BorderStroke(
            width,
            Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF52525E),
                    MonoPanelRim,
                    MonoBorder
                )
            )
        )
    }
}

/**
 * High-contrast recessed dark-well colors for OutlinedTextField ("Cekung Gelap + Garis Tegas").
 * The pitch-black inset container visibly sinks into satin charcoal dialog panels with a crisp silver/white rim.
 */
@Composable
fun monoRecessedFieldColors(): TextFieldColors = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = MonoInsetFocused,
    unfocusedContainerColor = MonoInset,
    disabledContainerColor = MonoInset,
    errorContainerColor = MonoInsetFocused,
    focusedBorderColor = MonoWhite,
    unfocusedBorderColor = MonoFieldRim,
    disabledBorderColor = MonoBorder,
    errorBorderColor = MonoWhite,
    focusedLabelColor = MonoWhite,
    unfocusedLabelColor = MonoSilver,
    errorLabelColor = MonoWhite,
    focusedTextColor = MonoWhite,
    unfocusedTextColor = MonoWhite,
    focusedPlaceholderColor = MonoSubtle,
    unfocusedPlaceholderColor = MonoSubtle,
    focusedLeadingIconColor = MonoWhite,
    unfocusedLeadingIconColor = MonoSilver,
    focusedTrailingIconColor = MonoWhite,
    unfocusedTrailingIconColor = MonoSilver,
    cursorColor = MonoWhite
)

/**
 * Applies a realistic recessed obsidian container ("cekung gelap + garis tegas")
 * with inner top shadow depth and crisp outer rim.
 */
fun Modifier.monoRecessedBox(
    cornerRadius: Dp = 14.dp,
    isHighlighted: Boolean = false
): Modifier {
    val shape = RoundedCornerShape(cornerRadius)
    return this
        .clip(shape)
        .background(MonoInsetGradient)
        .drawWithContent {
            drawContent()
            // Subtle inner top shadow to accentuate recessed depth
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.Black.copy(alpha = 0.55f),
                        Color.Transparent
                    ),
                    startY = 0f,
                    endY = size.height * 0.28f
                )
            )
            // Micro bottom-edge light catch for physical bevel feel
            drawLine(
                color = Color.White.copy(alpha = if (isHighlighted) 0.22f else 0.10f),
                start = Offset(cornerRadius.toPx(), size.height - 1f),
                end = Offset(size.width - cornerRadius.toPx(), size.height - 1f),
                strokeWidth = 1f
            )
        }
        .border(
            width = if (isHighlighted) 1.5.dp else 1.dp,
            brush = if (isHighlighted) {
                Brush.verticalGradient(listOf(MonoWhite, MonoSilver))
            } else {
                Brush.verticalGradient(listOf(MonoPanelRim, MonoFieldRim))
            },
            shape = shape
        )
}
