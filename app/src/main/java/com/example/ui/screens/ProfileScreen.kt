package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AlternateEmail
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.BankAccountEntity
import com.example.data.UpiUtils
import com.example.data.UserProfileEntity
import com.example.ui.components.PhonePayyTopBar
import com.example.ui.components.RealQrCodeCard
import com.example.ui.components.UserAvatar
import com.example.ui.theme.BackgroundSoft
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleDeep
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.WarningAmber

@Composable
fun ProfileScreen(
    profile: UserProfileEntity,
    banks: List<BankAccountEntity>,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onAddBank: () -> Unit,
    onCreditCards: (String) -> Unit,
    onGooglePlay: () -> Unit,
    onOpenFingerprint: () -> Unit = {},
    onOpenWallet: () -> Unit = {},
    onLogout: () -> Unit = {},
    onSaveProfile: (name: String, mobile: String, handle: String, customPrefix: String, photoUri: String?) -> Unit,
    onPickUserPhoto: (android.net.Uri) -> Unit,
    onToggleFingerprint: (Boolean) -> Unit,
    onToggleShake: (Boolean) -> Unit,
    onShowMessage: (String) -> Unit,
) {
    val context = LocalContext.current
    var showEditDialog by remember { mutableStateOf(false) }
    var showQrDialog by remember { mutableStateOf(false) }
    var showUpiIdsDialog by remember { mutableStateOf(false) }
    val bankQrPreview = if (androidx.compose.ui.platform.LocalInspectionMode.current) {
        androidx.compose.ui.res.painterResource(com.example.R.drawable.img_add_bank_qr_3d)
    } else null

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        if (uri != null) onPickUserPhoto(uri)
    }

    val primaryUpi = remember(profile) {
        UpiUtils.generateUpiId(profile.mobileNumber, profile.displayName, profile.primaryUpiHandle, profile.customUpiPrefix)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite),
    ) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 32.dp),
        ) {
            // Profile Header with editable PFP & auto-generated UPI ID
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .clickable {
                                photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                            }
                            .testTag("profile_pfp_edit_btn"),
                    ) {
                        UserAvatar(
                            name = profile.displayName,
                            photoUri = profile.photoUri,
                            size = 62.dp,
                            backgroundColor = WarningAmber,
                            useStarWhenEmpty = false,
                        )
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(BrandPurple)
                                .border(2.dp, Color.White, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Filled.PhotoCamera, contentDescription = "Edit photo", tint = Color.White, modifier = Modifier.size(13.dp))
                        }
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = profile.displayName,
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary,
                        )
                        Text(
                            text = "+91 ${profile.mobileNumber}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                        )
                        Text(
                            text = primaryUpi,
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMono),
                            color = BrandPurple,
                            modifier = Modifier.clickable {
                                UpiUtils.copyToClipboard(context, "UPI ID", primaryUpi)
                            },
                        )
                    }
                    Text(
                        text = "Manage",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = BrandPurple,
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { showEditDialog = true }
                            .padding(horizontal = 10.dp, vertical = 12.dp)
                            .testTag("profile_manage_btn"),
                    )
                }
            }

            // Setup pending / My QR card
            item {
                if (banks.isEmpty()) {
                    Surface(
                        color = Color(0xFFFDF2F2),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(Icons.Filled.Warning, contentDescription = null, tint = ErrorRed)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                "Receive money on PhonePayy from any UPI app",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                color = TextPrimary,
                                modifier = Modifier.weight(1f),
                            )
                            Button(
                                onClick = onAddBank,
                                colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                            ) {
                                Text("Proceed", fontSize = 12.sp)
                            }
                        }
                    }
                }
            }

            // Bank Account / Direct Inline QR Card (no Show QR button needed!)
            item {
                val upiUri = remember(primaryUpi, profile.displayName) {
                    "upi://pay?pa=$primaryUpi&pn=${android.net.Uri.encode(profile.displayName)}&cu=INR"
                }
                Surface(
                    color = BackgroundSoft,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        if (banks.isEmpty()) {
                            coil.compose.AsyncImage(
                                model = com.example.R.drawable.img_add_bank_qr_3d,
                                contentDescription = "Add bank account",
                                placeholder = bankQrPreview,
                                error = bankQrPreview,
                                contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                                modifier = Modifier
                                    .size(92.dp)
                                    .clip(RoundedCornerShape(22.dp)),
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text("Add bank account", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold))
                            Text("to show QR & receive money", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = onAddBank,
                                colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.testTag("profile_add_bank_btn"),
                            ) {
                                Text("Add Bank Account")
                            }
                        } else {
                            // Show real scannable QR code directly inline!
                            RealQrCodeCard(
                                upiUri = upiUri,
                                displayName = profile.displayName,
                                upiId = primaryUpi,
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            banks.forEach { bank ->
                                Surface(
                                    color = SurfaceWhite,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        com.example.ui.components.BankLogoBadge(
                                            bankIdentifier = bank.shortCode,
                                            size = 40.dp,
                                            withWhiteRing = true,
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(bank.bankName, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                            Text("${bank.maskedAccount} • ${bank.ifsc}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                        }
                                        if (bank.isPrimary) {
                                            Surface(color = Color(0xFFE6F7F1), shape = RoundedCornerShape(8.dp)) {
                                                Text(
                                                    "Primary",
                                                    color = SuccessGreen,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                OutlinedButton(
                                    onClick = { UpiUtils.copyToClipboard(context, "UPI ID", primaryUpi) },
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Copy UPI")
                                }
                                Button(
                                    onClick = onAddBank,
                                    colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Text("+ Add Bank")
                                }
                            }
                        }
                    }
                }
            }

            // Suggested for you horizontal strip
            item {
                Text(
                    "Suggested for you",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = TextPrimary,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                )
                androidx.compose.foundation.lazy.LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    val suggestions = listOf(
                        Triple("PhonePayy SBI\nCard", "Save ₹80K/yr*", Color(0xFF111827)) to { onCreditCards("phonepayy_sbi") },
                        Triple("Try UPI\nCircle", "Share safely", Color(0xFF4C1D95)) to { onShowMessage("Add a bank account to invite family to UPI Circle") },
                        Triple("Wish Credit\nCard", "100% Approval*", Color(0xFF6D28D9)) to { onCreditCards("wish_card") },
                        Triple("Save your\ncard", "Quick checkout", Color(0xFF0F766E)) to { onCreditCards("phonepayy_hdfc") },
                    )
                    items(suggestions.size) { idx ->
                        val (info, action) = suggestions[idx]
                        Surface(
                            color = info.third,
                            shape = RoundedCornerShape(16.dp),
                            shadowElevation = 2.dp,
                            modifier = Modifier
                                .width(134.dp)
                                .height(86.dp)
                                .clickable(onClick = action),
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(info.first, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp, lineHeight = 14.sp)
                                Text(info.second, color = Color.White.copy(alpha = 0.78f), fontWeight = FontWeight.SemiBold, fontSize = 10.sp)
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }

            // Payment Methods section
            item {
                Text(
                    "Payment Methods",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = TextPrimary,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                )
                SettingsListRow("Bank Accounts", if (banks.isEmpty()) "Link SBI, HDFC, PNB & more" else "${banks.size} linked account(s)", Icons.Filled.AccountBalance) { onAddBank() }
                SettingsListRow("RuPay Credit Card", "Pay UPI merchants on credit", Icons.Filled.CreditCard) { onCreditCards("axis_neo") }
                SettingsListRow("PhonePayy Wallet", if (profile.walletActivated) "Balance: ₹${profile.walletBalance.toInt()}" else "Activate instant wallet", Icons.Filled.Settings) { onOpenWallet() }
                SettingsListRow("Credit Cards", "RuPay • VISA • Mastercard", Icons.Filled.CreditCard) { onCreditCards("phonepayy_hdfc") }
                SettingsListRow("UPI Circle", "Let family pay securely", Icons.Filled.Security) { onShowMessage("Add a primary bank account to set up UPI Circle") }
            }

            // Payment Instruments section
            item {
                Text(
                    "Payment Instruments",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = TextPrimary,
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 6.dp),
                )
                SettingsListRow("UPI Lite", if (profile.upiLiteActivated) "Active • ₹${profile.upiLiteBalance.toInt()}" else "PIN-free small payments", Icons.Filled.QrCode2) { onOpenWallet() }
                SettingsListRow("Credit Line on UPI", "Avail credit from your bank", Icons.Filled.CreditCard) { onCreditCards("phonepayy_sbi") }
                SettingsListRow("Debit Cards", "Manage your saved cards", Icons.Filled.CreditCard) { onShowMessage("Add a bank account to view linked debit cards") }
                SettingsListRow("PhonePayy Gift Card", "Gift for your loved ones", Icons.Filled.CardGiftcard) { onGooglePlay() }
            }

            // Safety Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp)
                        .background(Brush.horizontalGradient(listOf(BrandPurpleDeep, Color(0xFF3A1A78))))
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Did you know?", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.8f))
                            Text("These quick tips keep UPI safe", style = MaterialTheme.typography.titleMedium, color = Color.White)
                        }
                        Icon(Icons.Filled.Security, contentDescription = null, tint = WarningAmber, modifier = Modifier.size(38.dp))
                    }
                }
            }

            // Payment Settings section matching screenshots
            item {
                Text(
                    "Payment Settings",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                )
                SettingsListRow("AutoPay", "Manage your IPOs, SIPs & more", Icons.Filled.Autorenew) { onShowMessage("No active AutoPay mandates") }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenFingerprint() }
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    SettingsIconCircle(Icons.Filled.Fingerprint, BrandPurple)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Pay with Fingerprint", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                        Text("Up to ₹10,000 without UPI PIN", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Switch(checked = profile.fingerprintEnabled, onCheckedChange = onToggleFingerprint)
                }
                HorizontalDivider(color = DividerSubtle)
                SettingsListRow("International", "Scan & Pay at Global Merchants", Icons.Filled.Language) { onShowMessage("International UPI available in 7 countries") }
                SettingsListRow("UPI Settings", "Manage UPI IDs and UPI Number", Icons.Filled.AlternateEmail) { showUpiIdsDialog = true }
                SettingsListRow("Preferences & Security", "Languages, reminders, themes, screen lock", Icons.Filled.Tune) { showEditDialog = true }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    SettingsIconCircle(Icons.Filled.PhoneAndroid, TextPrimary)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Shake to Scan", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                        Text("Open QR scanner by shaking phone", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Switch(checked = profile.shakeToScanEnabled, onCheckedChange = onToggleShake)
                }
                HorizontalDivider(color = DividerSubtle)
                SettingsListRow("Refer and earn ₹200", "Invite friends to PhonePayy", Icons.Filled.CardGiftcard) {
                    UpiUtils.shareText(context, "Join PhonePayy", "Join me on PhonePayy! Pay & earn ₹200 using my UPI ID: $primaryUpi")
                }
                SettingsListRow("Help and support", "24x7 customer care", Icons.Outlined.HelpOutline) { onHelp() }
                SettingsListRow("About PhonePayy", "Version 2.4.0 • Instant UPI", Icons.Filled.Info) { onShowMessage("PhonePayy v2.4.0 — Secure local demo") }

                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onLogout() }
                        .padding(horizontal = 16.dp, vertical = 16.dp)
                        .testTag("profile_logout_btn"),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Log out", tint = ErrorRed)
                    Spacer(modifier = Modifier.width(14.dp))
                    Text("Log out", color = ErrorRed, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold))
                }
            }
        }
    }

    if (showEditDialog) {
        EditProfileDialog(
            profile = profile,
            onDismiss = { showEditDialog = false },
            onPickPhoto = {
                photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            },
            onRemovePhoto = {
                onSaveProfile(profile.displayName, profile.mobileNumber, profile.primaryUpiHandle, profile.customUpiPrefix, null)
            },
            onSave = { name, mobile, handle, customPrefix ->
                onSaveProfile(name, mobile, handle, customPrefix, profile.photoUri)
                showEditDialog = false
            },
        )
    }

    if (showQrDialog) {
        val upiUri = "upi://pay?pa=$primaryUpi&pn=${android.net.Uri.encode(profile.displayName)}&cu=INR"
        Dialog(onDismissRequest = { showQrDialog = false }) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                RealQrCodeCard(upiUri = upiUri, displayName = profile.displayName, upiId = primaryUpi)
                Spacer(modifier = Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = { UpiUtils.copyToClipboard(context, "UPI ID", primaryUpi) },
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = SurfaceWhite),
                    ) {
                        Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Copy UPI")
                    }
                    Button(
                        onClick = { showQrDialog = false },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                    ) { Text("Close") }
                }
            }
        }
    }

    if (showUpiIdsDialog) {
        val generated = UpiUtils.allGeneratedUpiIds(profile)
        Dialog(onDismissRequest = { showUpiIdsDialog = false }) {
            Surface(color = SurfaceWhite, shape = RoundedCornerShape(22.dp)) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Auto-generated UPI IDs", style = MaterialTheme.typography.titleLarge)
                    Text("Generated automatically from your name & mobile", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    Spacer(modifier = Modifier.height(12.dp))
                    generated.forEach { id ->
                        Surface(
                            color = BackgroundSoft,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable { UpiUtils.copyToClipboard(context, "UPI ID", id) },
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(id, style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMono), color = TextPrimary)
                                Icon(Icons.Filled.ContentCopy, contentDescription = "Copy", tint = BrandPurple, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(onClick = { showUpiIdsDialog = false }, colors = ButtonDefaults.buttonColors(containerColor = BrandPurple), modifier = Modifier.fillMaxWidth()) {
                        Text("Done")
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsIconCircle(icon: ImageVector, tint: Color) {
    Box(
        modifier = Modifier
            .size(38.dp)
            .clip(CircleShape)
            .background(tint.copy(alpha = 0.12f)),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
    }
}

@Composable
private fun SettingsListRow(title: String, subtitle: String, icon: ImageVector, onClick: () -> Unit) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SettingsIconCircle(icon, BrandPurple)
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = TextSecondary)
        }
        HorizontalDivider(color = DividerSubtle)
    }
}

@Composable
private fun EditProfileDialog(
    profile: UserProfileEntity,
    onDismiss: () -> Unit,
    onPickPhoto: () -> Unit,
    onRemovePhoto: () -> Unit,
    onSave: (String, String, String, String) -> Unit,
) {
    var name by remember { mutableStateOf(profile.displayName) }
    var mobile by remember { mutableStateOf(profile.mobileNumber) }
    var handle by remember { mutableStateOf(profile.primaryUpiHandle) }
    var customPrefix by remember { mutableStateOf(profile.customUpiPrefix) }
    val previewUpi = UpiUtils.generateUpiId(mobile, name, handle, customPrefix)

    Dialog(onDismissRequest = onDismiss) {
        Surface(color = SurfaceWhite, shape = RoundedCornerShape(22.dp)) {
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Edit Profile & UPI ID", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(14.dp))
                Box(modifier = Modifier.clickable(onClick = onPickPhoto)) {
                    UserAvatar(name = name, photoUri = profile.photoUri, size = 72.dp, backgroundColor = WarningAmber)
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(BrandPurple)
                            .border(2.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Filled.Edit, contentDescription = "Change photo", tint = Color.White, modifier = Modifier.size(14.dp))
                    }
                }
                Text("Tap photo to change PFP", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = BrandPurple, modifier = Modifier.padding(top = 6.dp))
                if (!profile.photoUri.isNullOrBlank()) {
                    Text(
                        text = "Remove photo",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = ErrorRed,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onRemovePhoto)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                            .testTag("edit_profile_remove_photo_btn"),
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Full Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("edit_profile_name_input"),
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = mobile,
                    onValueChange = { mobile = it.filter { c -> c.isDigit() }.take(10) },
                    label = { Text("Mobile Number") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("edit_profile_mobile_input"),
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = customPrefix,
                    onValueChange = { customPrefix = it.filter { c -> c.isLetterOrDigit() || c == '.' || c == '_' } },
                    label = { Text("Custom UPI prefix (optional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("ybl", "ibl", "axl").forEach { h ->
                        FilterChip(
                            selected = handle == h,
                            onClick = { handle = h },
                            label = { Text("@$h") },
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Surface(color = BrandPurpleLight, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Auto UPI ID: $previewUpi",
                        style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMono),
                        color = BrandPurple,
                        modifier = Modifier.padding(10.dp),
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) { Text("Cancel") }
                    Button(
                        onClick = { onSave(name, mobile, handle, customPrefix) },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                        modifier = Modifier.weight(1f).testTag("edit_profile_save_btn"),
                    ) { Text("Save") }
                }
            }
        }
    }
}
