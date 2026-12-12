package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AlternateEmail
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.SocialAccountEntry
import com.example.data.model.SocialLinkHelper
import com.example.data.model.SocialPlatform
import com.example.data.model.SocialResolutionResult
import com.example.data.model.StudioSocialProfile
import com.example.ui.theme.MonoBorder
import com.example.ui.theme.MonoControlGradient
import com.example.ui.theme.MonoFieldRim
import com.example.ui.theme.MonoMuted
import com.example.ui.theme.MonoOnWhite
import com.example.ui.theme.MonoPanelGradient
import com.example.ui.theme.MonoSilver
import com.example.ui.theme.MonoSubtle
import com.example.ui.theme.MonoSurface
import com.example.ui.theme.MonoSurfaceElevated
import com.example.ui.theme.MonoWhite
import com.example.ui.theme.monoPanelRimBorder
import com.example.ui.theme.monoRecessedBox
import com.example.ui.theme.monoRecessedFieldColors

@Composable
fun StudioSocialSettingsDialog(
    currentProfile: StudioSocialProfile,
    onSaveAccounts: (vendorName: String, accounts: Map<SocialPlatform, SocialAccountEntry>, lastEditedPlatform: SocialPlatform) -> Unit,
    onRemovePlatform: (SocialPlatform) -> Unit,
    onClearAll: () -> Unit,
    onDismiss: () -> Unit
) {
    var vendorName by remember { mutableStateOf(currentProfile.vendorName) }
    var selectedPlatform by remember {
        mutableStateOf(
            if (currentProfile.accountFor(currentProfile.lastEditedPlatform) != null) {
                currentProfile.lastEditedPlatform
            } else {
                currentProfile.configuredAccounts.firstOrNull()?.platform ?: currentProfile.lastEditedPlatform
            }
        )
    }

    val draftUrls = remember {
        mutableStateMapOf<SocialPlatform, String>().apply {
            SocialPlatform.entries.forEach { platform ->
                this[platform] = currentProfile.accountFor(platform)?.socialUrl ?: ""
            }
        }
    }
    val draftNames = remember {
        mutableStateMapOf<SocialPlatform, String>().apply {
            SocialPlatform.entries.forEach { platform ->
                this[platform] = currentProfile.accountFor(platform)?.socialName ?: ""
            }
        }
    }

    var inputError by remember { mutableStateOf<String?>(null) }

    val activeHandleOrUrl = draftUrls[selectedPlatform] ?: ""
    val activeDisplayName = draftNames[selectedPlatform] ?: ""

    val liveResolution = remember(selectedPlatform, activeHandleOrUrl) {
        if (activeHandleOrUrl.isBlank()) null else SocialLinkHelper.resolve(selectedPlatform, activeHandleOrUrl)
    }

    val fieldColors = monoRecessedFieldColors()

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .widthIn(max = 420.dp)
                .imePadding(),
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
                    .padding(horizontal = 20.dp, vertical = 18.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .background(MonoControlGradient, CircleShape)
                            .border(1.dp, MonoFieldRim, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Public,
                            contentDescription = null,
                            tint = MonoWhite,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Link Sosial Media",
                            color = MonoWhite,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Atur link Sosial Media anda dari sini.",
                            color = MonoMuted,
                            fontSize = 12.sp,
                            lineHeight = 16.sp,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    color = MonoBorder
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(11.dp)
                ) {
                    OutlinedTextField(
                        value = vendorName,
                        onValueChange = { vendorName = it },
                        label = { Text("Nama Vendor / Studio") },
                        placeholder = { Text("Contoh: PVS Photography", color = MonoSubtle) },
                        supportingText = {
                            Text(
                                text = "Ditampilkan di header halaman web tamu",
                                color = MonoMuted,
                                fontSize = 11.sp
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Storefront,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("vendor_name_input"),
                        shape = RoundedCornerShape(14.dp),
                        colors = fieldColors
                    )

                    val filledCount = SocialPlatform.entries.count { !(draftUrls[it].isNullOrBlank()) }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Pilih Platform:",
                            color = MonoSilver,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (filledCount > 0) {
                            Text(
                                text = "$filledCount platform terisi",
                                color = MonoWhite,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(SocialPlatform.entries) { platform ->
                            val isSelected = selectedPlatform == platform
                            val isPlatformFilled = !draftUrls[platform].isNullOrBlank()
                            Row(
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .then(
                                        if (isSelected) {
                                            Modifier.background(MonoWhite)
                                        } else {
                                            Modifier.background(MonoControlGradient)
                                        }
                                    )
                                    .border(
                                        width = if (isSelected) 1.5.dp else 1.dp,
                                        color = when {
                                            isSelected -> MonoWhite
                                            isPlatformFilled -> MonoWhite.copy(alpha = 0.7f)
                                            else -> MonoFieldRim
                                        },
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clickable {
                                        selectedPlatform = platform
                                        inputError = null
                                    }
                                    .padding(horizontal = 14.dp, vertical = 10.dp)
                                    .testTag("platform_chip_${platform.name.lowercase()}"),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (isPlatformFilled) {
                                    Box(
                                        modifier = Modifier
                                            .size(7.dp)
                                            .background(
                                                if (isSelected) MonoOnWhite else MonoWhite,
                                                CircleShape
                                            )
                                    )
                                }
                                Text(
                                    text = platform.displayName,
                                    color = if (isSelected) MonoOnWhite else MonoSilver,
                                    fontSize = 13.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = activeHandleOrUrl,
                        onValueChange = { next ->
                            draftUrls[selectedPlatform] = next
                            if (inputError != null) inputError = null
                        },
                        label = {
                            Text(
                                if (selectedPlatform == SocialPlatform.WEBSITE) {
                                    "Alamat Website Studio"
                                } else {
                                    "Username atau Link ${selectedPlatform.displayName}"
                                }
                            )
                        },
                        placeholder = {
                            Text(
                                text = if (selectedPlatform == SocialPlatform.WEBSITE) {
                                    "studioanda.com atau https://studioanda.com"
                                } else {
                                    "${selectedPlatform.exampleHandle} atau ${selectedPlatform.baseUrl}${selectedPlatform.exampleHandle.trimStart('@')}"
                                },
                                color = MonoSubtle,
                                fontSize = 12.sp
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = if (selectedPlatform == SocialPlatform.WEBSITE) Icons.Default.Link else Icons.Default.AlternateEmail,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        isError = inputError != null,
                        supportingText = inputError?.let { err ->
                            { Text(err, color = MonoWhite, fontSize = 11.sp, fontWeight = FontWeight.SemiBold) }
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("social_url_input"),
                        shape = RoundedCornerShape(14.dp),
                        colors = fieldColors
                    )

                    // Live Official URL Preview Card (Recessed Box + Crisp Rim)
                    when (liveResolution) {
                        is SocialResolutionResult.Success -> {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(cornerRadius = 12.dp, isHighlighted = true)
                                    .padding(11.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = MonoWhite,
                                    modifier = Modifier.size(18.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Tujuan ${liveResolution.platform.displayName} Resmi:",
                                        color = MonoSilver,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = liveResolution.officialUrl,
                                        color = MonoWhite,
                                        fontSize = 12.sp,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }

                        is SocialResolutionResult.Error -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .monoRecessedBox(cornerRadius = 12.dp, isHighlighted = true)
                                    .padding(11.dp)
                            ) {
                                Text(
                                    text = liveResolution.message,
                                    color = MonoWhite,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }

                        null -> Unit
                    }

                    OutlinedTextField(
                        value = activeDisplayName,
                        onValueChange = { next ->
                            draftNames[selectedPlatform] = next
                        },
                        label = { Text("Nama Tampilan ${selectedPlatform.displayName}") },
                        placeholder = { Text("Contoh: PVS Studio Foto", color = MonoSubtle) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Badge,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("social_name_input"),
                        shape = RoundedCornerShape(14.dp),
                        colors = fieldColors
                    )

                    val hasCurrentPlatformInput = activeHandleOrUrl.isNotBlank() ||
                        activeDisplayName.isNotBlank() ||
                        currentProfile.accountFor(selectedPlatform) != null

                    if (hasCurrentPlatformInput || currentProfile.isConfigured) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (hasCurrentPlatformInput) {
                                TextButton(
                                    onClick = {
                                        draftUrls[selectedPlatform] = ""
                                        draftNames[selectedPlatform] = ""
                                        inputError = null
                                        if (currentProfile.accountFor(selectedPlatform) != null) {
                                            onRemovePlatform(selectedPlatform)
                                        }
                                    },
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("remove_single_social_btn")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Hapus ${selectedPlatform.displayName}",
                                        tint = MonoSilver,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Hapus ${selectedPlatform.displayName}",
                                        color = MonoSilver,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            } else {
                                Spacer(modifier = Modifier.width(1.dp))
                            }

                            if (currentProfile.isConfigured) {
                                TextButton(
                                    onClick = onClearAll,
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("clear_social_settings_btn")
                                ) {
                                    Text(
                                        text = "Matikan Semua",
                                        color = MonoWhite,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                HorizontalDivider(
                    modifier = Modifier.padding(top = 10.dp, bottom = 12.dp),
                    color = MonoBorder
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        border = BorderStroke(1.dp, MonoFieldRim),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = MonoSurfaceElevated,
                            contentColor = MonoSilver
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text("Batal", color = MonoSilver, fontWeight = FontWeight.SemiBold)
                    }
                    Button(
                        onClick = {
                            val resolvedMap = mutableMapOf<SocialPlatform, SocialAccountEntry>()
                            for (platform in SocialPlatform.entries) {
                                val rawInput = draftUrls[platform]?.trim() ?: ""
                                if (rawInput.isNotEmpty()) {
                                    when (val check = SocialLinkHelper.resolve(platform, rawInput)) {
                                        is SocialResolutionResult.Error -> {
                                            selectedPlatform = platform
                                            inputError = check.message
                                            return@Button
                                        }
                                        is SocialResolutionResult.Success -> {
                                            val customName = draftNames[platform]?.trim() ?: ""
                                            resolvedMap[platform] = SocialAccountEntry(
                                                platform = platform,
                                                socialName = customName.ifBlank { check.suggestedDisplayName },
                                                socialUrl = check.officialUrl
                                            )
                                        }
                                    }
                                }
                            }
                            onSaveAccounts(vendorName, resolvedMap, selectedPlatform)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MonoWhite,
                            contentColor = MonoOnWhite
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("save_social_settings_btn")
                    ) {
                        Text("Simpan", color = MonoOnWhite, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
