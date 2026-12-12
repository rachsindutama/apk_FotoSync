package com.example.ui.components

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.PhotoItemEntity
import com.example.data.model.PhotoSessionEntity
import com.example.ui.theme.MonoBorder
import com.example.ui.theme.MonoControlGradient
import com.example.ui.theme.MonoFieldRim
import com.example.ui.theme.MonoMuted
import com.example.ui.theme.MonoOnWhite
import com.example.ui.theme.MonoPanelGradient
import com.example.ui.theme.MonoSilver
import com.example.ui.theme.MonoSurface
import com.example.ui.theme.MonoSurfaceElevated
import com.example.ui.theme.MonoWhite
import com.example.ui.theme.monoPanelRimBorder
import com.example.ui.theme.monoRecessedBox
import com.example.ui.viewmodel.BackupState

@Composable
fun DriveBackupDialog(
    session: PhotoSessionEntity?,
    allPhotos: List<PhotoItemEntity>,
    backupState: BackupState,
    onConfirmBackup: (onlyLiked: Boolean) -> Unit,
    onDismiss: () -> Unit
) {
    if (session == null) return

    var onlyLiked by remember { mutableStateOf(false) }
    val likedPhotosCount = remember(allPhotos) { allPhotos.count { it.isClientLiked } }
    val totalCount = allPhotos.size

    val targetCount = if (onlyLiked) likedPhotosCount else totalCount
    val totalBytes = remember(onlyLiked, allPhotos) {
        val list = if (onlyLiked) allPhotos.filter { it.isClientLiked } else allPhotos
        list.sumOf { it.fileSize }
    }
    val sizeMb = remember(totalBytes) {
        String.format("%.1f MB", totalBytes / (1024f * 1024f))
    }

    Dialog(
        onDismissRequest = {
            if (backupState !is BackupState.Uploading) onDismiss()
        },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .widthIn(max = 520.dp),
            shape = RoundedCornerShape(24.dp),
            color = MonoSurface,
            border = monoPanelRimBorder(),
            tonalElevation = 0.dp,
            shadowElevation = 24.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MonoPanelGradient)
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(MonoControlGradient, CircleShape)
                            .border(1.dp, MonoFieldRim, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.CloudUpload,
                            contentDescription = null,
                            tint = MonoWhite
                        )
                    }
                    Column {
                        Text(
                            text = "Ekspor ke Google Drive",
                            color = MonoWhite,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Konfirmasi Cadangan Manual",
                            color = MonoMuted,
                            fontSize = 12.sp
                        )
                    }
                }

                HorizontalDivider(color = MonoBorder, thickness = 1.dp)

                // Body
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 440.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    when (backupState) {
                        is BackupState.Idle -> {
                            // Warning banner (Recessed Well)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(cornerRadius = 14.dp)
                                    .padding(12.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = null,
                                        tint = MonoWhite,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Column {
                                        Text(
                                            text = "Proteksi Kuota & Privasi",
                                            color = MonoWhite,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "Sesuai pengaturan, sistem tidak melakukan auto-upload. Konfirmasi Anda dibutuhkan untuk memulai pencadangan.",
                                            color = MonoSilver,
                                            fontSize = 12.sp
                                        )
                                    }
                                }
                            }

                            // Target folder (Recessed Well)
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(cornerRadius = 14.dp)
                                    .padding(12.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Folder,
                                        contentDescription = null,
                                        tint = MonoWhite,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Folder Tujuan Google Drive:",
                                        color = MonoMuted,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                Text(
                                    text = "FotoSync_Studio/${session.folderName}",
                                    color = MonoWhite,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }

                            // Options
                            Text(
                                text = "Pilih Cakupan Foto:",
                                color = MonoSilver,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )

                            // Option 1: All photos (Recessed Well)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(
                                        cornerRadius = 14.dp,
                                        isHighlighted = !onlyLiked
                                    )
                                    .clickable { onlyLiked = false }
                                    .padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = !onlyLiked,
                                    onClick = { onlyLiked = false },
                                    colors = RadioButtonDefaults.colors(
                                        selectedColor = MonoWhite,
                                        unselectedColor = MonoMuted
                                    )
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = "Semua Foto Sesi ($totalCount foto)",
                                        color = MonoWhite,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Termasuk foto yang belum direview",
                                        color = MonoMuted,
                                        fontSize = 11.sp
                                    )
                                }
                            }

                            // Option 2: Only Client Liked (Recessed Well)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(
                                        cornerRadius = 14.dp,
                                        isHighlighted = onlyLiked
                                    )
                                    .clickable { onlyLiked = true }
                                    .padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = onlyLiked,
                                    onClick = { onlyLiked = true },
                                    colors = RadioButtonDefaults.colors(
                                        selectedColor = MonoWhite,
                                        unselectedColor = MonoMuted
                                    )
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = "Foto Favorit Klien Saja ($likedPhotosCount foto)",
                                            color = MonoWhite,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Icon(
                                            imageVector = Icons.Default.Favorite,
                                            contentDescription = null,
                                            tint = MonoWhite,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                    Text(
                                        text = "Hanya foto yang diberi tanda suka",
                                        color = MonoMuted,
                                        fontSize = 11.sp
                                    )
                                }
                            }

                            // Summary box (Recessed Well)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(cornerRadius = 12.dp)
                                    .padding(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Total Data yang Diunggah:",
                                        color = MonoSilver,
                                        fontSize = 13.sp
                                    )
                                    Text(
                                        text = "$targetCount File ($sizeMb)",
                                        color = MonoWhite,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        is BackupState.Uploading -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(cornerRadius = 16.dp)
                                    .padding(horizontal = 16.dp, vertical = 20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CloudUpload,
                                    contentDescription = null,
                                    tint = MonoWhite,
                                    modifier = Modifier.size(48.dp)
                                )
                                Text(
                                    text = "Mengunggah Cadangan ke Google Drive...",
                                    color = MonoWhite,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                LinearProgressIndicator(
                                    progress = { backupState.progress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(CircleShape),
                                    color = MonoWhite,
                                    trackColor = MonoBorder
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = backupState.currentFile,
                                        color = MonoMuted,
                                        fontSize = 12.sp
                                    )
                                    Text(
                                        text = "${backupState.uploadedCount}/${backupState.totalCount} File (${(backupState.progress * 100).toInt()}%)",
                                        color = MonoWhite,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        is BackupState.Success -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(cornerRadius = 16.dp, isHighlighted = true)
                                    .padding(horizontal = 16.dp, vertical = 20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
                                        .background(MonoWhite, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CloudDone,
                                        contentDescription = null,
                                        tint = MonoOnWhite,
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                                Text(
                                    text = "Cadangan Berhasil Diekspor!",
                                    color = MonoWhite,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${backupState.count} foto berhasil disimpan di ${backupState.folderName}",
                                    color = MonoSilver,
                                    fontSize = 13.sp,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        is BackupState.Error -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(cornerRadius = 14.dp, isHighlighted = true)
                                    .padding(14.dp)
                            ) {
                                Text(
                                    text = backupState.message,
                                    color = MonoWhite,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }

                // Actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (backupState is BackupState.Idle) {
                        OutlinedButton(
                            onClick = onDismiss,
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = MonoSurfaceElevated,
                                contentColor = MonoSilver
                            ),
                            border = BorderStroke(1.dp, MonoFieldRim),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Text("Batal", color = MonoSilver, fontWeight = FontWeight.SemiBold)
                        }
                    }

                    when (backupState) {
                        is BackupState.Idle -> {
                            Button(
                                onClick = { onConfirmBackup(onlyLiked) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MonoWhite,
                                    contentColor = MonoOnWhite
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("confirm_backup_button")
                            ) {
                                Text(
                                    text = "Konfirmasi & Unggah ($targetCount Foto)",
                                    color = MonoOnWhite,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        is BackupState.Success, is BackupState.Error -> {
                            Button(
                                onClick = onDismiss,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MonoWhite,
                                    contentColor = MonoOnWhite
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.heightIn(min = 48.dp)
                            ) {
                                Text(
                                    text = "Selesai",
                                    color = MonoOnWhite,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        else -> {}
                    }
                }
            }
        }
    }
}
