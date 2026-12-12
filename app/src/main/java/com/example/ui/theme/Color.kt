package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Pure Monochrome Obsidian & White Depth Palette (Zero Hue)
val MonoObsidian = Color(0xFF09090B)       // App canvas backdrop
val MonoInsetFocused = Color(0xFF040406)   // Deepest recessed well (focused input)
val MonoInset = Color(0xFF070709)          // Recessed well (idle input & inset box)
val MonoInsetBottom = Color(0xFF0C0C0F)    // Bottom edge of recessed well gradient

val MonoSurface = Color(0xFF131317)        // Base panel & card surface
val MonoPanelTop = Color(0xFF1A1A20)       // Subtle top-lit satin panel highlight
val MonoPanelBottom = Color(0xFF111115)    // Lower satin panel tone
val MonoSurfaceElevated = Color(0xFF1B1B21)// Secondary elevated control surface
val MonoSurfaceHigh = Color(0xFF23232A)    // Raised pill / hovered control surface

val MonoBorder = Color(0xFF2C2C34)         // Standard hairline divider
val MonoPanelRim = Color(0xFF3A3A44)       // Crisp outer rim for dialogs & cards
val MonoBorderStrong = Color(0xFF454550)   // Emphasized control border
val MonoFieldRim = Color(0xFF52525E)       // High-contrast idle border for recessed inputs

val MonoWhite = Color(0xFFFFFFFF)          // Primary CTA, focus rim, active tab/icon
val MonoOnWhite = Color(0xFF070709)        // Crisp obsidian foreground on white controls
val MonoSilver = Color(0xFFE4E4E7)         // High-contrast secondary text & icons
val MonoMuted = Color(0xFF9E9EA7)          // Supporting labels & metadata
val MonoSubtle = Color(0xFF63636E)         // Placeholders & quiet empty-state icons

// Neutral Darkroom aliases mapped strictly to pure monochrome
val DarkroomBase = MonoObsidian
val DarkroomSurface = MonoSurface
val DarkroomSurfaceElevated = MonoSurfaceElevated
val DarkroomSurfaceBorder = MonoBorder
val DarkroomTextPrimary = MonoWhite
val DarkroomTextSecondary = MonoMuted

// Light monochrome equivalents (if explicitly requested)
val LightBackground = Color(0xFFFAFAFA)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceElevated = Color(0xFFF4F4F5)
val LightSurfaceBorder = Color(0xFFE4E4E7)
val LightTextPrimary = Color(0xFF09090B)
val LightTextSecondary = Color(0xFF52525B)
