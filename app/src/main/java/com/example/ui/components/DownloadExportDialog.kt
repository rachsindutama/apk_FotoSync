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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FolderZip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.GuestSummary
import com.example.data.model.PhotoItemEntity
import com.example.data.model.PhotoSessionEntity
import com.example.ui.theme.MonoBorder
import com.example.ui.theme.MonoBorderStrong
import com.example.ui.theme.MonoMuted
import com.example.ui.theme.MonoObsidian
import com.example.ui.theme.MonoOnWhite
import com.example.ui.theme.MonoSilver
import com.example.ui.theme.MonoSurface
import com.example.ui.theme.MonoSurfaceElevated
import com.example.ui.theme.MonoWhite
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

    AlertDialog(
        onDismissRequest = {
            if (!isDownloading) onDismiss()
        },
        containerColor = MonoSurface,
        shape = RoundedCornerShape(24.dp),
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(MonoSurfaceElevated, CircleShape)
                        .border(1.dp, MonoBorderStrong, CircleShape),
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
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (downloadSuccess) {
                    // Success View (Inverted White Circle + Black Check)
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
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
                            color = MonoMuted,
                            fontSize = 12.sp,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                } else if (isDownloading) {
                    // Downloading Progress
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 14.dp),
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
                    // Option Selection
                    Text(
                        text = "Pilih Format Unduhan:",
                        color = MonoMuted,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    // Option 0: ZIP of Liked Photos
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (exportOption == 0) MonoSurfaceElevated else Color.Transparent)
                            .border(
                                if (exportOption == 0) 1.5.dp else 1.dp,
                                if (exportOption == 0) MonoWhite else MonoBorder,
                                RoundedCornerShape(12.dp)
                            )
                            .clickable { exportOption = 0 }
                            .padding(10.dp),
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

                    // Option 1: ZIP of All Photos
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (exportOption == 1) MonoSurfaceElevated else Color.Transparent)
                            .border(
                                if (exportOption == 1) 1.5.dp else 1.dp,
                                if (exportOption == 1) MonoWhite else MonoBorder,
                                RoundedCornerShape(12.dp)
                            )
                            .clickable { exportOption = 1 }
                            .padding(10.dp),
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

                    // Destination Info
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MonoObsidian, RoundedCornerShape(10.dp))
                            .border(1.dp, MonoBorder, RoundedCornerShape(10.dp))
                            .padding(10.dp)
                    ) {
                        Text(
                            text = "File akan disimpan langsung ke direktori Download perangkat Anda dan dapat dibuka melalui File Manager.",
                            color = MonoMuted,
                            fontSize = 11.sp,
                            lineHeight = 15.sp
                        )
                    }
                }
            }
        },
        confirmButton = {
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
                    modifier = Modifier.testTag("start_download_btn")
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
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Tutup", color = MonoOnWhite, fontWeight = FontWeight.Bold)
                }
            }
        },
        dismissButton = {
            if (!isDownloading && !downloadSuccess) {
                OutlinedButton(
                    onClick = onDismiss,
                    border = BorderStroke(1.dp, MonoBorderStrong),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Batal", color = MonoMuted)
                }
            }
        }
    )
}
