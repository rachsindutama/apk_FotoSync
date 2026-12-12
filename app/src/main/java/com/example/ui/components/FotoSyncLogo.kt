package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

private val LogoObsidianTop = Color(0xFF1A1A1E)
private val LogoObsidianBottom = Color(0xFF070709)
private val LogoHairlineBorder = Color(0x2EFFFFFF)
private val LogoSilverText = Color(0xFFE4E4E7)

/**
 * Monochrome obsidian badge containing the FotoSYNC 50:50 Camera & Big Leaf vector emblem.
 */
@Composable
fun FotoSyncLogoMark(
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    cornerRadius: Dp = 11.dp
) {
    val shape = RoundedCornerShape(cornerRadius)
    Box(
        modifier = modifier
            .size(size)
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = listOf(LogoObsidianTop, LogoObsidianBottom)
                )
            )
            .border(1.dp, LogoHairlineBorder, shape),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_fotosync_mark),
            contentDescription = "Logo FotoSYNC Kamera dan Daun",
            modifier = Modifier
                .size(size * 0.82f)
                .padding(0.5.dp)
        )
    }
}

/**
 * Monochrome architectural wordmark: "Foto" (clean light silver-white) + "SYNC" (bold tracked uppercase pure white).
 */
@Composable
fun FotoSyncWordmark(
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 17.sp
) {
    val styledText = buildAnnotatedString {
        withStyle(
            SpanStyle(
                color = LogoSilverText,
                fontWeight = FontWeight.Light,
                letterSpacing = (-0.2).sp
            )
        ) {
            append("Foto")
        }
        withStyle(
            SpanStyle(
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.9.sp
            )
        ) {
            append("SYNC")
        }
    }
    Text(
        text = styledText,
        fontSize = fontSize,
        lineHeight = fontSize * 1.15f,
        maxLines = 1,
        modifier = modifier
    )
}

/**
 * Horizontal brand lockup combining the 50:50 Camera & Leaf mark and "FotoSYNC" wordmark.
 */
@Composable
fun FotoSyncLogoLockup(
    modifier: Modifier = Modifier,
    markSize: Dp = 40.dp,
    fontSize: TextUnit = 17.sp
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        FotoSyncLogoMark(size = markSize)
        Spacer(modifier = Modifier.width(10.dp))
        FotoSyncWordmark(fontSize = fontSize)
    }
}
