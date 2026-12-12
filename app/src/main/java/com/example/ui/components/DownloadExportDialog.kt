package com.example.ui.components

import android.os.Environment
import android.widget.Toast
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FolderZip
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.GuestSummary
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

@Composable
fun DownloadExportDialog(
    session: PhotoSessionEntity?,
    allPhotos: List<PhotoItemEntity>,
    selectedGuest: GuestSummary? = null,
    onDismiss: () -> Unit
) {
    if (session == null) return

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var exportOption by remember { mutableStateOf(0) } // 0: Liked Only ZIP, 1: All Photos ZIP
    var isDownloading by remember { mutableStateOf(false) }
    var downloadProgress by remember { mutableStateOf(0f) }
    var downloadSuccess by remember { mutableStateOf(false) }
    var downloadedFileName by remember { mutableStateOf("") }

    val likedCount = remember(allPhotos) { allPhotos.count { it.isClientLiked } }
    val totalCount = allPhotos.size

    val targetCount = when (exportOption) {
        0 -> likedCount
        1 -> totalCount
        else -> if (likedCount > 0) likedCount else totalCount
    }

    Dialog(
        onDismissRequest = {
            if (!isDownloading) onDismiss()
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
                            imageVector = Icons.Default.Download,
                            contentDescription = null,
                            tint = MonoWhite
                        )
                    }
                    Column {
                        Text(
                            text = "Unduh File Foto",
                            color = MonoWhite,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Ekspor ke Penyimpanan Lokal HP",
                            color = MonoMuted,
                            fontSize = 12.sp
                        )
                    }
                }

                HorizontalDivider(color = MonoBorder, thickness = 1.dp)

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (downloadSuccess) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .monoRecessedBox(cornerRadius = 16.dp, isHighlighted = true)
                                .padding(horizontal = 16.dp, vertical = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .background(MonoWhite, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = MonoOnWhite,
                                    modifier = Modifier.size(32.dp)
                                )
                            }
                            Text(
                                text = "File Berhasil Diunduh!",
                                color = MonoWhite,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Tersimpan di: Download/FotoSync_Studio/$downloadedFileName",
                                color = MonoSilver,
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    } else if (isDownloading) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .monoRecessedBox(cornerRadius = 16.dp)
                                .padding(horizontal = 16.dp, vertical = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "Membuat Paket File & Mengunduh...",
                                color = MonoWhite,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            LinearProgressIndicator(
                                progress = { downloadProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(CircleShape),
                                color = MonoWhite,
                                trackColor = MonoBorder
                            )
                            Text(
                                text = "${(downloadProgress * 100).toInt()}% selesai ($targetCount file)",
                                color = MonoSilver,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        Text(
                            text = "Pilih Format Unduhan:",
                            color = MonoSilver,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        // Option 0: ZIP of Liked Photos (Recessed Well)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .monoRecessedBox(
                                    cornerRadius = 14.dp,
                                    isHighlighted = exportOption == 0
                                )
                                .clickable { exportOption = 0 }
                                .padding(horizontal = 10.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = exportOption == 0,
                                onClick = { exportOption = 0 },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = MonoWhite,
                                    unselectedColor = MonoMuted
                                )
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = if (selectedGuest != null) "ZIP Favorit ${selectedGuest.clientIp}" else "Paket ZIP Foto Favorit Guest",
                                        color = MonoWhite,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.Default.Favorite,
                                        contentDescription = null,
                                        tint = MonoWhite,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Text(
                                    text = if (selectedGuest != null) {
                                        "$likedCount foto pilihan ${selectedGuest.deviceLabel} • .ZIP"
                                    } else {
                                        "$likedCount foto yang disukai tamu • Format .ZIP"
                                    },
                                    color = MonoMuted,
                                    fontSize = 11.sp
                                )
                            }
                        }

                        // Option 1: ZIP of All Photos (Recessed Well)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .monoRecessedBox(
                                    cornerRadius = 14.dp,
                                    isHighlighted = exportOption == 1
                                )
                                .clickable { exportOption = 1 }
                                .padding(horizontal = 10.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = exportOption == 1,
                                onClick = { exportOption = 1 },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = MonoWhite,
                                    unselectedColor = MonoMuted
                                )
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "Paket ZIP Semua Foto Sesi",
                                        color = MonoWhite,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.Default.FolderZip,
                                        contentDescription = null,
                                        tint = MonoSilver,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Text(
                                    text = "$totalCount foto lengkap dalam sesi • Format .ZIP",
                                    color = MonoMuted,
                                    fontSize = 11.sp
                                )
                            }
                        }

                        // Destination Info (Recessed Well)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .monoRecessedBox(cornerRadius = 12.dp)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = "File akan disimpan langsung ke direktori Download perangkat Anda dan dapat dibuka melalui File Manager.",
                                color = MonoSilver,
                                fontSize = 11.sp,
                                lineHeight = 15.sp
                            )
                        }
                    }
                }

                // Actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (!isDownloading && !downloadSuccess) {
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

                    if (!downloadSuccess) {
                        Button(
                            onClick = {
                                isDownloading = true
                                scope.launch {
                                    val targetPhotos = when (exportOption) {
                                        0 -> allPhotos.filter { it.isClientLiked }
                                        else -> allPhotos
                                    }
                                    val safePhotos = if (targetPhotos.isEmpty()) allPhotos else targetPhotos

                                    val downloadDir = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "FotoSync_Studio")
                                    if (!downloadDir.exists()) downloadDir.mkdirs()

                                    val guestSuffix = selectedGuest?.clientIp?.replace(".", "-")?.let { "_Guest_$it" } ?: ""
                                    val fileName = if (exportOption == 0) {
                                        "${session.folderName}${guestSuffix}_Favorit_Klien.zip"
                                    } else {
                                        "${session.folderName}_Lengkap.zip"
                                    }
                                    val destFile = File(downloadDir, fileName)

                                    val zos = ZipOutputStream(FileOutputStream(destFile))
                                    val count = safePhotos.size
                                    safePhotos.forEachIndexed { idx, photo ->
                                        val entry = ZipEntry(photo.fileName)
                                        zos.putNextEntry(entry)
                                        val sourceInput = if (photo.localUri.startsWith("content://")) {
                                            try { context.contentResolver.openInputStream(android.net.Uri.parse(photo.localUri)) } catch (e: Exception) { null }
                                        } else {
                                            val f = File(photo.localUri)
                                            if (f.exists() && f.isFile) f.inputStream() else null
                                        }

                                        if (sourceInput != null) {
                                            sourceInput.use { input ->
                                                input.copyTo(zos)
                                            }
                                        } else {
                                            val bitmap = android.graphics.Bitmap.createBitmap(1200, 800, android.graphics.Bitmap.Config.ARGB_8888)
                                            val canvas = android.graphics.Canvas(bitmap)
                                            canvas.drawColor(android.graphics.Color.rgb(12, 12, 15))
                                            val paint = android.graphics.Paint().apply {
                                                color = android.graphics.Color.rgb(255, 255, 255)
                                                textSize = 36f
                                                textAlign = android.graphics.Paint.Align.CENTER
                                                isAntiAlias = true
                                            }
                                            canvas.drawText("FotoSYNC Studio - ${photo.fileName}", 600f, 400f, paint)
                                            bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 90, zos)
                                            bitmap.recycle()
                                        }
                                        zos.closeEntry()
                                        downloadProgress = (idx + 1).toFloat() / count.toFloat()
                                        delay(60L)
                                    }
                                    zos.finish()
                                    zos.close()

                                    downloadedFileName = fileName
                                    isDownloading = false
                                    downloadSuccess = true
                                    Toast.makeText(context, "Berhasil diunduh: $fileName", Toast.LENGTH_LONG).show()
                                }
                            },
                            enabled = !isDownloading,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MonoWhite,
                                contentColor = MonoOnWhite
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("start_download_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Download,
                                contentDescription = null,
                                tint = MonoOnWhite,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Unduh Sekarang ($targetCount Foto)",
                                color = MonoOnWhite,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        Button(
                            onClick = onDismiss,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MonoWhite,
                                contentColor = MonoOnWhite
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Text("Tutup", color = MonoOnWhite, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
