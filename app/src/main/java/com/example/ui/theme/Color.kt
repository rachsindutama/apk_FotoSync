package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Pure Monochrome Obsidian & White Palette (Zero Hue)
val MonoObsidian = Color(0xFF09090B)
val MonoSurface = Color(0xFF121215)
val MonoSurfaceElevated = Color(0xFF1B1B1F)
val MonoSurfaceHigh = Color(0xFF232328)
val MonoBorder = Color(0xFF2A2A30)
val MonoBorderStrong = Color(0xFF3F3F46)

val MonoWhite = Color(0xFFFFFFFF)
val MonoOnWhite = Color(0xFF09090B)
val MonoSilver = Color(0xFFE4E4E7)
val MonoMuted = Color(0xFF9A9AA2)
val MonoSubtle = Color(0xFF52525B)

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
