package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.GuestSummary
import com.example.data.model.PhotoSessionEntity
import com.example.data.model.StudioSocialProfile
import com.example.ui.theme.MonoBorder
import com.example.ui.theme.MonoControlGradient
import com.example.ui.theme.MonoFieldRim
import com.example.ui.theme.MonoMuted
import com.example.ui.theme.MonoOnWhite
import com.example.ui.theme.MonoPanelGradient
import com.example.ui.theme.MonoSilver
import com.example.ui.theme.MonoSurface
import com.example.ui.theme.MonoSurfaceElevated
import com.example.ui.theme.MonoSurfaceHigh
import com.example.ui.theme.MonoWhite
import com.example.ui.theme.monoPanelRimBorder
import com.example.ui.theme.monoRecessedBox

@Composable
fun ClientServerDialog(
    session: PhotoSessionEntity?,
    isServerRunning: Boolean,
    serverUrl: String,
    likesCount: Int,
    socialProfile: StudioSocialProfile,
    connectedGuests: List<GuestSummary>,
    onOpenSocialSettings: () -> Unit,
    onToggleServer: () -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var copied by remember { mutableStateOf(false) }

    Dialog(
        onDismissRequest = onDismiss,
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
                            imageVector = Icons.Default.QrCode2,
                            contentDescription = null,
                            tint = MonoWhite
                        )
                    }
                    Column {
                        Text(
                            text = "Portal Klien (QR Code)",
                            color = MonoWhite,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Akses Tautan Privat Lokal",
                            color = MonoMuted,
                            fontSize = 12.sp
                        )
                    }
                }

                HorizontalDivider(color = MonoBorder, thickness = 1.dp)

                // Scrollable Body
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 460.dp)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Status Pill (Inverted White when Active, Raised Graphite when Off)
                    Row(
                        modifier = Modifier
                            .then(
                                if (isServerRunning) {
                                    Modifier.background(MonoWhite, RoundedCornerShape(20.dp))
                                } else {
                                    Modifier.background(MonoControlGradient, RoundedCornerShape(20.dp))
                                }
                            )
                            .border(
                                1.dp,
                                if (isServerRunning) MonoWhite else MonoFieldRim,
                                RoundedCornerShape(20.dp)
                            )
                            .padding(horizontal = 14.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(
                                    if (isServerRunning) MonoOnWhite else MonoMuted,
                                    CircleShape
                                )
                        )
                        Text(
                            text = if (isServerRunning) "Web Server Aktif (Real-time)" else "Server Dimatikan",
                            color = if (isServerRunning) MonoOnWhite else MonoSilver,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    // Studio Social Follow Gate Config Summary + Edit Button (Recessed Well)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .monoRecessedBox(
                                cornerRadius = 14.dp,
                                isHighlighted = socialProfile.isConfigured
                            )
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Public,
                                contentDescription = null,
                                tint = if (socialProfile.isConfigured) MonoWhite else MonoSilver,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                val accounts = socialProfile.configuredAccounts
                                val vendorLabel = socialProfile.vendorName.trim()
                                Text(
                                    text = when {
                                        vendorLabel.isNotEmpty() && accounts.isNotEmpty() ->
                                            "$vendorLabel • ${accounts.size} Sosmed Aktif"
                                        vendorLabel.isNotEmpty() ->
                                            "Vendor: $vendorLabel"
                                        accounts.isNotEmpty() ->
                                            "Wajib Follow Aktif (${accounts.size} Sosmed)"
                                        else ->
                                            "Nama Vendor & Link Sosmed"
                                    },
                                    color = MonoWhite,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = if (accounts.isNotEmpty()) {
                                        socialProfile.summaryLabel
                                    } else if (vendorLabel.isNotEmpty()) {
                                        "Header web tamu: $vendorLabel (tanpa wajib follow)"
                                    } else {
                                        "Belum diatur (tamu langsung masuk galeri)"
                                    },
                                    color = if (socialProfile.hasAnyIdentityOrSocial) MonoSilver else MonoMuted,
                                    fontSize = 11.sp,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                        TextButton(
                            onClick = onOpenSocialSettings,
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("qr_edit_social_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Atur Sosmed Studio",
                                tint = MonoWhite,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (socialProfile.isConfigured) "Ubah" else "Atur",
                                color = MonoWhite,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    if (isServerRunning && serverUrl.isNotEmpty()) {
                        // QR Code inside subtle recessed stage
                        Box(
                            modifier = Modifier
                                .monoRecessedBox(cornerRadius = 18.dp, isHighlighted = true)
                                .padding(10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            QrCodeView(
                                content = serverUrl,
                                size = 180.dp
                            )
                        }

                        // URL Box with Copy Button (Recessed Well)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .monoRecessedBox(cornerRadius = 14.dp, isHighlighted = copied)
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Tautan Langsung Klien:",
                                        color = MonoMuted,
                                        fontSize = 10.sp
                                    )
                                    Text(
                                        text = serverUrl,
                                        color = MonoWhite,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                        val clip = ClipData.newPlainText("FotoSync URL", serverUrl)
                                        clipboard.setPrimaryClip(clip)
                                        copied = true
                                        Toast.makeText(context, "Tautan berhasil disalin!", Toast.LENGTH_SHORT).show()
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (copied) Icons.Default.Check else Icons.Default.ContentCopy,
                                        contentDescription = "Salin Tautan",
                                        tint = MonoWhite,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }

                        // Network instructions (Recessed Well)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .monoRecessedBox(cornerRadius = 14.dp)
                                .padding(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Wifi,
                                    contentDescription = null,
                                    tint = MonoWhite,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "Setiap perangkat/IP tamu memiliki daftar favorit terpisah agar tidak saling menimpa.",
                                    color = MonoSilver,
                                    fontSize = 11.sp,
                                    lineHeight = 16.sp
                                )
                            }
                        }

                        // Connected Guests List (Per-IP / Device)
                        if (connectedGuests.isNotEmpty()) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(cornerRadius = 14.dp)
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "Tamu Terdeteksi (${connectedGuests.size} Perangkat/IP)",
                                    color = MonoWhite,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                connectedGuests.take(5).forEach { guest ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Smartphone,
                                                contentDescription = null,
                                                tint = MonoSilver,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "${guest.clientIp} • ${guest.deviceLabel}",
                                                color = MonoSilver,
                                                fontSize = 11.sp,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "${guest.likedCount} suka",
                                            color = MonoWhite,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        } else if (likesCount > 0) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(cornerRadius = 12.dp, isHighlighted = true)
                                    .padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Favorite,
                                    contentDescription = null,
                                    tint = MonoWhite,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "$likesCount aktivitas favorit diterima dari tamu",
                                    color = MonoWhite,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .monoRecessedBox(cornerRadius = 14.dp)
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Nyalakan server lokal untuk membagikan akses pemilihan foto ke tamu.",
                                color = MonoSilver,
                                fontSize = 13.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                // Action Buttons Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End),
                    verticalAlignment = Alignment.CenterVertically
                ) {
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
                        Text("Tutup", color = MonoSilver, fontWeight = FontWeight.SemiBold)
                    }

                    Button(
                        onClick = onToggleServer,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isServerRunning) MonoSurfaceHigh else MonoWhite,
                            contentColor = if (isServerRunning) MonoWhite else MonoOnWhite
                        ),
                        border = if (isServerRunning) BorderStroke(1.2.dp, MonoWhite) else null,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("toggle_server_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.PowerSettingsNew,
                            contentDescription = null,
                            tint = if (isServerRunning) MonoWhite else MonoOnWhite,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isServerRunning) "Matikan Server" else "Nyalakan Server",
                            color = if (isServerRunning) MonoWhite else MonoOnWhite,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
