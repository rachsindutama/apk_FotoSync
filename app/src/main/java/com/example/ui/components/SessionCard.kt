package com.example.ui.components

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
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PhotoSessionEntity
import com.example.ui.theme.MonoControlGradient
import com.example.ui.theme.MonoFieldRim
import com.example.ui.theme.MonoInset
import com.example.ui.theme.MonoMuted
import com.example.ui.theme.MonoOnWhite
import com.example.ui.theme.MonoPanelGradient
import com.example.ui.theme.MonoPanelRim
import com.example.ui.theme.MonoSilver
import com.example.ui.theme.MonoSubtle
import com.example.ui.theme.MonoSurface
import com.example.ui.theme.MonoWhite
import com.example.ui.theme.monoPanelRimBorder
import com.example.ui.theme.monoRecessedBox

@Composable
fun SessionCard(
    session: PhotoSessionEntity,
    isSelected: Boolean,
    isServerRunning: Boolean = false,
    serverUrl: String? = null,
    onSelect: () -> Unit,
    onToggleServer: () -> Unit,
    onOpenServerDialog: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cardShape = RoundedCornerShape(16.dp)
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .clickable(onClick = onSelect)
            .testTag("session_card_${session.id}"),
        color = MonoSurface,
        shape = cardShape,
        border = monoPanelRimBorder(isActive = isSelected),
        tonalElevation = 0.dp,
        shadowElevation = if (isSelected) 12.dp else 5.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MonoPanelGradient)
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                // Folder Icon Medallion (Inverted White when selected, Raised Graphite when inactive)
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .then(
                            if (isSelected) {
                                Modifier.background(MonoWhite, CircleShape)
                            } else {
                                Modifier.background(MonoControlGradient, CircleShape)
                            }
                        )
                        .border(
                            1.dp,
                            if (isSelected) MonoWhite else MonoFieldRim,
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isSelected) Icons.Default.FolderOpen else Icons.Default.Folder,
                        contentDescription = null,
                        tint = if (isSelected) MonoOnWhite else MonoSilver,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = session.clientName,
                            color = MonoWhite,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .background(MonoInset, RoundedCornerShape(8.dp))
                                .border(0.75.dp, MonoPanelRim, RoundedCornerShape(8.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = session.category,
                                color = MonoSilver,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Text(
                        text = session.folderName,
                        color = MonoMuted,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarToday,
                            contentDescription = null,
                            tint = MonoSubtle,
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = session.sessionDate,
                            color = MonoMuted,
                            fontSize = 11.sp
                        )
                    }

                    if (isServerRunning && !serverUrl.isNullOrEmpty()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            modifier = Modifier
                                .monoRecessedBox(cornerRadius = 8.dp, isHighlighted = true)
                                .clickable(onClick = onOpenServerDialog)
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                .testTag("session_server_url_${session.id}")
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .background(MonoWhite, CircleShape)
                            )
                            Text(
                                text = "Live: $serverUrl",
                                color = MonoWhite,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Server / QR Toggle for this specific session (Inverted White when running)
                IconButton(
                    onClick = onToggleServer,
                    modifier = Modifier
                        .then(
                            if (isServerRunning) {
                                Modifier.background(MonoWhite, CircleShape)
                            } else {
                                Modifier.background(MonoControlGradient, CircleShape)
                            }
                        )
                        .border(
                            1.dp,
                            if (isServerRunning) MonoWhite else MonoFieldRim,
                            CircleShape
                        )
                        .size(38.dp)
                        .testTag("session_server_btn_${session.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.QrCode,
                        contentDescription = "Buka QR Klien Sesi Ini",
                        tint = if (isServerRunning) MonoOnWhite else MonoWhite,
                        modifier = Modifier.size(18.dp)
                    )
                }

                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.size(38.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = "Hapus Sesi",
                        tint = MonoMuted,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}
