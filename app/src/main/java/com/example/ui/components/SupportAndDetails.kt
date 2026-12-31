package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CallMade
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.TransactionEntity
import com.example.data.UpiUtils
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenBg
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

val SuccessBannerGreen = Color(0xFF288B2E)

/**
 * Full-screen Transaction Details view matching the screenshot layout with expandable Transfer Details,
 * copyable IDs, quick action circles, Contact PhonePayy Support options sheet, and UPI | ICICI Bank footer.
 */
@Composable
fun TransactionDetailsDialog(
    tx: TransactionEntity,
    onDismiss: () -> Unit,
    onSendAgain: ((TransactionEntity) -> Unit)? = null,
    onViewHistory: (() -> Unit)? = null,
) {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(true) }
    var showSupportSheet by remember { mutableStateOf(false) }

    val txId = remember(tx.id, tx.utrNumber) { UpiUtils.buildTransactionId(tx.id, tx.utrNumber) }
    val maskedUpi = remember(tx.recipientUpi) { UpiUtils.maskUpiId(tx.recipientUpi) }
    val last4 = remember(tx.bankUsed) { UpiUtils.extractLast4(tx.bankUsed) }
    val avatarColor = remember(tx.recipientName) { Color(UpiUtils.pickAvatarColor(tx.recipientName)) }
    val shareReceiptBody = remember(tx, txId) {
        buildString {
            appendLine("PhonePayy — Transaction Receipt")
            appendLine("Status: Transaction Successful")
            appendLine("Amount: ${UpiUtils.formatInr(tx.amount, showDecimals = tx.amount % 1.0 != 0.0)}")
            appendLine("Paid to: ${tx.recipientName} ($maskedUpi)")
            appendLine("Banking Name: ${tx.recipientName.uppercase()}")
            appendLine("Transaction ID: $txId")
            appendLine("Debited from: XXXXXXXX$last4")
            appendLine("UTR: ${tx.utrNumber}")
            if (!tx.redeemCode.isNullOrBlank()) appendLine("Redeem Code: ${tx.redeemCode}")
            appendLine("Time: ${UpiUtils.formatReceiptTimeOnDate(tx.timestamp)}")
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF3F4F6))
                .navigationBarsPadding(),
        ) {
            // Solid green header matching screenshot
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SuccessBannerGreen)
                    .statusBarsPadding()
                    .padding(horizontal = 4.dp, vertical = 10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = onDismiss, modifier = Modifier.testTag("tx_details_back_btn")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White,
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (tx.isDebit) "Transaction Successful" else "Amount Credited",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = Color.White,
                        )
                        Text(
                            text = UpiUtils.formatReceiptTimeOnDate(tx.timestamp),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.90f),
                        )
                    }
                    IconButton(onClick = { showSupportSheet = true }) {
                        Icon(
                            imageVector = Icons.Outlined.HelpOutline,
                            contentDescription = "Help",
                            tint = Color.White,
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Paid to Card
                item {
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(18.dp),
                        tonalElevation = 0.5.dp,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = if (tx.isDebit) "Paid to" else "Received from",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = TextPrimary,
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(avatarColor),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        text = UpiUtils.initials(tx.recipientName).take(1),
                                        color = Color.White,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                    )
                                }
                                Spacer(modifier = Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = tx.recipientName,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = TextPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        text = maskedUpi,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = TextSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                Text(
                                    text = UpiUtils.formatInr(tx.amount, showDecimals = tx.amount % 1.0 != 0.0),
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                    color = TextPrimary,
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Banking Name  :  ",
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                    color = TextPrimary,
                                )
                                Text(
                                    text = tx.recipientName.uppercase(),
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                Icon(
                                    imageVector = Icons.Rounded.Verified,
                                    contentDescription = "Verified",
                                    tint = SuccessBannerGreen,
                                    modifier = Modifier.size(16.dp),
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            HorizontalDivider(color = DividerSubtle)
                            Spacer(modifier = Modifier.height(10.dp))

                            // Expandable Transfer Details header
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { expanded = !expanded }
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ReceiptLong,
                                    contentDescription = null,
                                    tint = TextPrimary,
                                    modifier = Modifier.size(20.dp),
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Transfer Details",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = TextPrimary,
                                    modifier = Modifier.weight(1f),
                                )
                                Icon(
                                    imageVector = if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                                    contentDescription = if (expanded) "Collapse" else "Expand",
                                    tint = TextSecondary,
                                )
                            }

                            AnimatedVisibility(
                                visible = expanded,
                                enter = expandVertically() + fadeIn(),
                                exit = shrinkVertically() + fadeOut(),
                            ) {
                                Column(modifier = Modifier.padding(top = 8.dp)) {
                                    Text("Transaction ID", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = txId,
                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                fontWeight = FontWeight.Bold,
                                                fontFamily = JetBrainsMono,
                                            ),
                                            color = TextPrimary,
                                            modifier = Modifier.weight(1f),
                                        )
                                        IconButton(onClick = { UpiUtils.copyToClipboard(context, "Transaction ID", txId) }) {
                                            Icon(
                                                imageVector = Icons.Filled.ContentCopy,
                                                contentDescription = "Copy Transaction ID",
                                                tint = BrandPurple,
                                                modifier = Modifier.size(18.dp),
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text("Debited from", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        BankLogoBadge(
                                            bankIdentifier = tx.bankUsed,
                                            size = 36.dp,
                                            withWhiteRing = true,
                                        )
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "XXXXXXXX$last4",
                                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                                color = TextPrimary,
                                            )
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    text = "UTR: ${tx.utrNumber}",
                                                    style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMono),
                                                    color = TextSecondary,
                                                )
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Icon(
                                                    imageVector = Icons.Filled.ContentCopy,
                                                    contentDescription = "Copy UTR",
                                                    tint = BrandPurple,
                                                    modifier = Modifier
                                                        .size(16.dp)
                                                        .clickable { UpiUtils.copyToClipboard(context, "UTR", tx.utrNumber) },
                                                )
                                            }
                                        }
                                        Text(
                                            text = UpiUtils.formatInr(tx.amount, showDecimals = tx.amount % 1.0 != 0.0),
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = TextPrimary,
                                        )
                                    }
                                }
                            }

                            // Redeem code block if applicable
                            if (!tx.redeemCode.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(14.dp))
                                Surface(
                                    color = SuccessGreenBg,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .border(1.dp, SuccessGreen, RoundedCornerShape(14.dp)),
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                    ) {
                                        Text(
                                            text = if (tx.storeType == "APP_STORE") "APPLE APP STORE CODE" else "GOOGLE PLAY REDEEM CODE",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.8.sp),
                                            color = SuccessBannerGreen,
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = tx.redeemCode,
                                            style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMono, fontWeight = FontWeight.Bold),
                                            color = TextPrimary,
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            OutlinedButton(
                                                onClick = { UpiUtils.copyToClipboard(context, "Redeem code", tx.redeemCode) },
                                                shape = RoundedCornerShape(10.dp),
                                            ) {
                                                Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text("Copy")
                                            }
                                            if (tx.storeType != "APP_STORE") {
                                                Button(
                                                    onClick = { UpiUtils.openGooglePlayRedeem(context, tx.redeemCode) },
                                                    colors = ButtonDefaults.buttonColors(containerColor = SuccessBannerGreen),
                                                    shape = RoundedCornerShape(10.dp),
                                                ) {
                                                    Icon(Icons.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text("Redeem Now")
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(18.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                ReceiptCircleAction("Send\nAgain", Icons.Filled.CallMade) {
                                    onDismiss()
                                    onSendAgain?.invoke(tx)
                                }
                                ReceiptCircleAction("View\nHistory", Icons.Filled.History) {
                                    onDismiss()
                                    onViewHistory?.invoke()
                                }
                                ReceiptCircleAction("Split\nExpense", Icons.Filled.Group) {
                                    UpiUtils.shareText(
                                        context,
                                        "Split Expense",
                                        "Hi! Let's split ${UpiUtils.formatInr(tx.amount)} paid to ${tx.recipientName} on PhonePayy.",
                                    )
                                }
                                ReceiptCircleAction("Share\nReceipt", Icons.Filled.Share) {
                                    UpiUtils.shareText(context, "PhonePayy Receipt", shareReceiptBody)
                                }
                            }
                        }
                    }
                }

                // Contact Support row
                item {
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showSupportSheet = true }
                            .testTag("contact_support_row"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFF3F4F6)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.HelpOutline,
                                    contentDescription = null,
                                    tint = TextPrimary,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Contact PhonePayy Support",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = TextPrimary,
                                modifier = Modifier.weight(1f),
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                tint = TextSecondary,
                            )
                        }
                    }
                }

                // Powered by footer
                item {
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = "Powered by",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                            color = TextSecondary,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            UpiLogoMark(fontSizeSp = 15f, showTagline = true)
                            BankLogoBadge(bankIdentifier = "ICICI", size = 20.dp)
                            Text(
                                text = "ICICI Bank",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF005B7F),
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }

    if (showSupportSheet) {
        SupportOptionsDialog(
            tx = tx,
            txId = txId,
            onDismiss = { showSupportSheet = false },
        )
    }
}

@Composable
private fun ReceiptCircleAction(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .width(72.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(BrandPurple),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.size(22.dp))
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold, lineHeight = 14.sp),
            color = TextPrimary,
            textAlign = TextAlign.Center,
        )
    }
}

/**
 * Legitimate, helpful Support Options dialog shown when tapping Contact PhonePayy Support.
 */
@Composable
private fun SupportOptionsDialog(
    tx: TransactionEntity,
    txId: String,
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    var selectedTopic by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            color = SurfaceWhite,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = "PhonePayy Support",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary,
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, contentDescription = "Close")
                    }
                }
                Text(
                    text = "How can we help with this ${UpiUtils.formatInr(tx.amount)} payment?",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                )
                Spacer(modifier = Modifier.height(14.dp))

                if (selectedTopic != null) {
                    val (topicTitle, guidanceText, accentColor) = when (selectedTopic) {
                        "PROCESSING" -> Triple(
                            "Processing (Bank Server Down)",
                            "If your bank server is slow or down, payments can stay pending. Usually auto-resolves or auto-refunds to your source bank within 48 hours.",
                            Color(0xFFEA8415),
                        )
                        "FAILED" -> Triple(
                            "Failed (Wrong UPI PIN)",
                            "Payments declined due to an incorrect UPI PIN do not debit your account. Wait 2 minutes and retry with your correct 6-digit UPI PIN.",
                            Color(0xFFDC2626),
                        )
                        "CREDITED" -> Triple(
                            "Credited",
                            "Use the UTR below to confirm credit directly with the recipient's bank statement or support desk.",
                            SuccessBannerGreen,
                        )
                        else -> Triple(
                            selectedTopic!!,
                            "Our 24×7 support team has logged your query.",
                            BrandPurple,
                        )
                    }
                    Surface(
                        color = accentColor.copy(alpha = 0.08f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, accentColor.copy(alpha = 0.35f), RoundedCornerShape(14.dp)),
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.VerifiedUser, contentDescription = null, tint = accentColor)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(topicTitle, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold), color = accentColor)
                            }
                            Text(guidanceText, style = MaterialTheme.typography.bodySmall, color = TextPrimary)
                            Text(
                                text = "Ref ID: $txId\nUTR: ${tx.utrNumber}",
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMono, fontWeight = FontWeight.SemiBold),
                                color = TextSecondary,
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = { UpiUtils.copyToClipboard(context, "Payment Ref", "TXN: $txId | UTR: ${tx.utrNumber}") },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f),
                        ) { Text("Copy UTR", fontWeight = FontWeight.Bold) }
                        Button(
                            onClick = onDismiss,
                            colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f),
                        ) { Text("Done", fontWeight = FontWeight.Bold) }
                    }
                } else {
                    SupportOptionRow(
                        title = "Processing (Bank Server Down)",
                        subtitle = "Check delay status & auto-refund rules",
                        icon = Icons.Filled.Schedule,
                        tint = Color(0xFFEA8415),
                    ) {
                        selectedTopic = "PROCESSING"
                    }
                    SupportOptionRow(
                        title = "Failed (Wrong UPI PIN)",
                        subtitle = "Declined transaction & PIN retry help",
                        icon = Icons.Filled.ReportProblem,
                        tint = Color(0xFFDC2626),
                    ) {
                        selectedTopic = "FAILED"
                    }
                    SupportOptionRow(
                        title = "Credited",
                        subtitle = "Verify credit confirmation using UTR",
                        icon = Icons.Filled.VerifiedUser,
                        tint = SuccessBannerGreen,
                    ) {
                        selectedTopic = "CREDITED"
                    }
                    SupportOptionRow(
                        title = "Copy UTR & Reference ID",
                        subtitle = "Share with recipient bank",
                        icon = Icons.Filled.ContentCopy,
                        tint = BrandPurple,
                    ) {
                        UpiUtils.copyToClipboard(context, "Payment Ref", "TXN: $txId | UTR: ${tx.utrNumber}")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(Icons.Filled.Shield, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "These are support help topics. Verified receipt status cannot be altered manually.",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SupportOptionRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    tint: Color,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(tint.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = TextPrimary)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = TextSecondary)
    }
}
