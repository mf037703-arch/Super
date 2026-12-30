package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.PriorityHigh
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import android.media.MediaPlayer
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.BankAccountEntity
import com.example.data.TransactionEntity
import com.example.data.UpiUtils
import com.example.ui.PaymentFlowState
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenBg
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.delay

@Composable
fun PaymentFlowOverlay(
    state: PaymentFlowState,
    banks: List<BankAccountEntity>,
    onConfirmProceed: (amount: Double, note: String, bankId: Int?) -> Unit,
    onSubmitPin: (String) -> Unit,
    onAddBankClick: () -> Unit,
    onViewHistory: (() -> Unit)? = null,
    onDismiss: () -> Unit,
) {
    if (state is PaymentFlowState.Hidden) return

    Dialog(
        onDismissRequest = {
            if (state !is PaymentFlowState.Processing) onDismiss()
        },
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        AnimatedContent(
            targetState = state,
            transitionSpec = {
                (fadeIn(tween(240)) + slideInVertically(tween(260)) { it / 16 }) togetherWith
                    fadeOut(tween(160))
            },
            label = "pay_flow",
        ) { current ->
            when (current) {
                is PaymentFlowState.Hidden -> Unit
                is PaymentFlowState.Confirm -> PayPageWithTotalSheet(
                    state = current,
                    banks = banks,
                    onProceed = onConfirmProceed,
                    onAddBank = {
                        onDismiss()
                        onAddBankClick()
                    },
                    onClose = onDismiss,
                )
                is PaymentFlowState.EnterPin -> SixDigitUpiPinScreen(
                    state = current,
                    onSubmitPin = onSubmitPin,
                    onClose = onDismiss,
                )
                is PaymentFlowState.Processing -> ProcessingPaymentScreen(state = current)
                is PaymentFlowState.Success -> SuccessCelebrationAndCardScreen(
                    state = current,
                    onViewHistory = {
                        onDismiss()
                        onViewHistory?.invoke()
                    },
                    onDone = onDismiss,
                )
            }
        }
    }
}

/**
 * Step 1: Clean "Pay" screen matching screenshot + Step 2: Total Payable bottom sheet overlay.
 */
@Composable
private fun PayPageWithTotalSheet(
    state: PaymentFlowState.Confirm,
    banks: List<BankAccountEntity>,
    onProceed: (Double, String, Int?) -> Unit,
    onAddBank: () -> Unit,
    onClose: () -> Unit,
) {
    var amountText by remember(state.amount) {
        mutableStateOf(
            if (state.amount > 0) {
                if (state.amount % 1.0 == 0.0) state.amount.toInt().toString() else state.amount.toString()
            } else {
                ""
            },
        )
    }
    var note by remember { mutableStateOf(state.note) }
    var showTotalPayableSheet by remember { mutableStateOf(false) }
    var selectedBankId by remember(state.selectedBankId, banks) {
        mutableStateOf(state.selectedBankId ?: banks.firstOrNull()?.id)
    }
    var useUpiLite by remember { mutableStateOf(false) }

    val amountValue = amountText.toDoubleOrNull() ?: 0.0
    val isValidAmount = amountValue > 0.0
    val avatarColor = remember(state.request.recipientName) {
        Color(UpiUtils.pickAvatarColor(state.request.recipientName))
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Main Pay Page
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF4F5F7))
                .navigationBarsPadding(),
        ) {
            // Crisp white header bar
            Surface(color = SurfaceWhite, modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .height(58.dp)
                        .padding(horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = onClose, modifier = Modifier.testTag("pay_close_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                    }
                    Text(
                        text = "Pay",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary,
                        modifier = Modifier.weight(1f),
                    )
                    val payHelpCtx = androidx.compose.ui.platform.LocalContext.current
                    IconButton(onClick = {
                        android.widget.Toast.makeText(
                            payHelpCtx,
                            "PhonePayy 24×7 Support • Payments protected by UPI PIN",
                            android.widget.Toast.LENGTH_SHORT,
                        ).show()
                    }) {
                        Icon(Icons.Outlined.HelpOutline, contentDescription = "Help", tint = TextPrimary)
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Main Pay Card
            Surface(
                color = SurfaceWhite,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(avatarColor),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = UpiUtils.firstLetter(state.request.recipientName),
                                color = Color.White,
                                fontSize = 23.sp,
                                fontWeight = FontWeight.ExtraBold,
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = state.request.recipientName.uppercase(),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = state.request.recipientUpi,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Purple-outlined Enter amount field matching screenshot
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .border(2.dp, Color(0xFF7C1FD6), RoundedCornerShape(10.dp))
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "₹",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = TextPrimary,
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Box(modifier = Modifier.weight(1f)) {
                            if (amountText.isEmpty()) {
                                Text(
                                    text = "Enter amount",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF9CA3AF),
                                )
                            }
                            BasicTextField(
                                value = amountText,
                                onValueChange = {
                                    if (state.request.amountEditable) {
                                        amountText = it.filter { c -> c.isDigit() || c == '.' }.take(8)
                                    }
                                },
                                readOnly = !state.request.amountEditable,
                                textStyle = TextStyle(
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TextPrimary,
                                ),
                                singleLine = true,
                                cursorBrush = SolidColor(BrandPurple),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("pay_amount_input"),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Optional message field matching screenshot
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, Color(0xFFD5D7DC), RoundedCornerShape(10.dp))
                            .padding(horizontal = 16.dp),
                        contentAlignment = Alignment.CenterStart,
                    ) {
                        if (note.isEmpty()) {
                            Text(
                                text = "Add a message (optional)",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFFBCBFC6),
                            )
                        }
                        BasicTextField(
                            value = note,
                            onValueChange = { note = it.take(40) },
                            textStyle = TextStyle(fontSize = 15.sp, color = TextPrimary),
                            singleLine = true,
                            cursorBrush = SolidColor(BrandPurple),
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Full-width bottom CTA ("Proceed To Pay")
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(if (isValidAmount) BrandPurple else Color(0xFFD4D4D8))
                    .clickable(enabled = isValidAmount) { showTotalPayableSheet = true }
                    .testTag("pay_proceed_button"),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "Proceed To Pay",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (isValidAmount) Color.White else Color(0xFF6B7280),
                )
            }
        }

        // Step 2: Total Payable bottom sheet overlay
        AnimatedVisibility(
            visible = showTotalPayableSheet,
            enter = fadeIn(tween(200)),
            exit = fadeOut(tween(180)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.50f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                    ) { showTotalPayableSheet = false },
                contentAlignment = Alignment.BottomCenter,
            ) {
                Surface(
                    color = Color(0xFFF3F4F6),
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                        ) {},
                ) {
                    Column(
                        modifier = Modifier
                            .navigationBarsPadding()
                            .padding(bottom = 14.dp),
                    ) {
                        // Header: Total Payable  ₹amount  X
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(SurfaceWhite)
                                .padding(horizontal = 20.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "Total Payable",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = TextPrimary,
                                modifier = Modifier.weight(1f),
                            )
                            Text(
                                text = UpiUtils.formatInr(amountValue, showDecimals = amountValue % 1.0 != 0.0),
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                color = TextPrimary,
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            IconButton(onClick = { showTotalPayableSheet = false }) {
                                Icon(Icons.Filled.Close, contentDescription = "Close", tint = TextPrimary)
                            }
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            val primaryBank = banks.firstOrNull { it.id == selectedBankId } ?: banks.firstOrNull()
                            val otherBanks = banks.filter { it.id != primaryBank?.id }

                            // Selected bank card
                            if (primaryBank != null) {
                                val last4 = UpiUtils.extractLast4(primaryBank.maskedAccount)
                                Surface(
                                    color = SurfaceWhite,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { useUpiLite = false },
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        BankLogoBadge(bankIdentifier = primaryBank.shortCode, size = 38.dp)
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "${primaryBank.bankName} - $last4",
                                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                                color = TextPrimary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text("• • $last4  ", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                                UpiLogoMark(fontSizeSp = 11f, showTagline = true)
                                            }
                                        }
                                        Text(
                                            text = UpiUtils.formatInr(amountValue, showDecimals = amountValue % 1.0 != 0.0),
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                            color = TextPrimary,
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Box(
                                            modifier = Modifier
                                                .size(22.dp)
                                                .clip(CircleShape)
                                                .background(if (!useUpiLite) SuccessBannerGreen else Color.Transparent)
                                                .border(
                                                    width = if (!useUpiLite) 0.dp else 1.5.dp,
                                                    color = if (!useUpiLite) Color.Transparent else Color(0xFF4B5563),
                                                    shape = CircleShape,
                                                ),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            if (!useUpiLite) {
                                                Icon(Icons.Filled.Check, contentDescription = "Selected", tint = Color.White, modifier = Modifier.size(14.dp))
                                            }
                                        }
                                    }
                                }
                            } else {
                                Surface(
                                    color = SurfaceWhite,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(onClick = onAddBank),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Icon(Icons.Filled.AccountBalance, contentDescription = null, tint = BrandPurple)
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text("No bank linked yet", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                            Text("Tap to link SBI, HDFC, BoB & more", style = MaterialTheme.typography.bodySmall, color = BrandPurple)
                                        }
                                        Text("Add", color = BrandPurple, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }

                            // Other bank accounts card
                            if (otherBanks.isNotEmpty()) {
                                Surface(
                                    color = SurfaceWhite,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(
                                            text = "Other bank accounts",
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                            color = TextSecondary,
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                        otherBanks.take(4).forEachIndexed { idx, bank ->
                                            val last4 = UpiUtils.extractLast4(bank.maskedAccount)
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clickable {
                                                        selectedBankId = bank.id
                                                        useUpiLite = false
                                                    }
                                                    .padding(vertical = 10.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                            ) {
                                                BankLogoBadge(bankIdentifier = bank.shortCode, size = 36.dp)
                                                Spacer(modifier = Modifier.width(12.dp))
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(
                                                        text = "${bank.bankName} - $last4",
                                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                                                        color = TextPrimary,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis,
                                                    )
                                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                                        Text("• • $last4  ", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                                        UpiLogoMark(fontSizeSp = 11f, showTagline = true)
                                                    }
                                                }
                                                Box(
                                                    modifier = Modifier
                                                        .size(22.dp)
                                                        .clip(CircleShape)
                                                        .border(1.5.dp, Color(0xFF4B5563), CircleShape),
                                                )
                                            }
                                            if (idx < otherBanks.take(4).lastIndex) {
                                                HorizontalDivider(color = Color(0xFFF3F4F6))
                                            }
                                        }
                                    }
                                }
                            }

                            // UPI Lite row
                            Surface(
                                color = SurfaceWhite,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { useUpiLite = true },
                            ) {
                                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                                    Text(
                                        text = "UPI Lite",
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                        color = TextSecondary,
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        BankLogoBadge(bankIdentifier = "UPI_LITE", size = 30.dp)
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text(
                                            text = "UPI Lite",
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = TextPrimary,
                                            modifier = Modifier.weight(1f),
                                        )
                                        Box(
                                            modifier = Modifier
                                                .size(22.dp)
                                                .clip(CircleShape)
                                                .background(if (useUpiLite) SuccessBannerGreen else Color.Transparent)
                                                .border(
                                                    width = if (useUpiLite) 0.dp else 1.5.dp,
                                                    color = if (useUpiLite) Color.Transparent else Color(0xFF4B5563),
                                                    shape = CircleShape,
                                                ),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            if (useUpiLite) {
                                                Icon(Icons.Filled.Check, contentDescription = "Selected", tint = Color.White, modifier = Modifier.size(14.dp))
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Purple rounded pill "Pay ₹amount" button
                        Button(
                            onClick = { onProceed(amountValue, note, selectedBankId) },
                            shape = RoundedCornerShape(28.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B00D6)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 6.dp)
                                .height(54.dp)
                                .testTag("total_payable_pay_btn"),
                        ) {
                            Text(
                                text = "Pay ${UpiUtils.formatInr(amountValue, showDecimals = amountValue % 1.0 != 0.0)}",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White,
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Step 3: Crisp 6-Digit UPI PIN screen matching the screenshot (warm peach pill banner,
 * 6 circular dots, amber warning, soft rounded pill keypad, purple Pay pill).
 */
@Composable
private fun SixDigitUpiPinScreen(
    state: PaymentFlowState.EnterPin,
    onSubmitPin: (String) -> Unit,
    onClose: () -> Unit,
) {
    var pin by remember { mutableStateOf("") }
    val last4 = state.bank?.let { UpiUtils.extractLast4(it.maskedAccount) } ?: "8080"
    val bankLabel = "${state.bank?.bankName ?: "PhonePayy UPI"} - $last4"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        // Top header: UPI logo + X
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            UpiLogoMark(fontSizeSp = 22f, showTagline = true)
            IconButton(onClick = onClose, modifier = Modifier.testTag("pin_close_btn")) {
                Icon(Icons.Filled.Close, contentDescription = "Close", tint = Color(0xFF8E9099), modifier = Modifier.size(30.dp))
            }
        }

        // Bank name - last4
        Text(
            text = bankLabel,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary,
            modifier = Modifier.padding(horizontal = 16.dp),
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Warm peach payment summary pill
        Surface(
            color = Color(0xFFFFDFC8),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Pay ${UpiUtils.formatInr(state.amount, showDecimals = state.amount % 1.0 != 0.0)}",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = TextPrimary,
                    )
                    Text(
                        text = "To ${state.request.recipientName}",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("₹", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = TextPrimary,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFF0A7D43)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            Icons.Filled.Storefront,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(0.6f))

        // Enter your PIN + 6 circular indicators
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Enter your PIN",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = TextPrimary,
            )
            Spacer(modifier = Modifier.height(28.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                repeat(6) { idx ->
                    val filled = idx < pin.length
                    val dotScale by animateFloatAsState(
                        targetValue = if (filled) 1f else 0f,
                        animationSpec = spring(dampingRatio = 0.55f, stiffness = Spring.StiffnessMedium),
                        label = "pin_dot_$idx",
                    )
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .border(
                                width = 1.6.dp,
                                color = if (filled) TextPrimary else Color(0xFF374151),
                                shape = CircleShape,
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(14.dp)
                                .scale(dotScale)
                                .clip(CircleShape)
                                .background(TextPrimary),
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Demo PIN: enter any 6 digits",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Amber warning row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFBBF24)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    Icons.Filled.PriorityHigh,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(14.dp),
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Never enter your UPI PIN to receive money",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary,
            )
        }

        // Elevated rounded pill keypad matching screenshot
        val keyRows = listOf(
            listOf("1", "2", "3"),
            listOf("4", "5", "6"),
            listOf("7", "8", "9"),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFEBECEF))
                .padding(horizontal = 10.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            keyRows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    row.forEach { digit ->
                        PillKeypadButton(
                            modifier = Modifier
                                .weight(1f)
                                .height(60.dp)
                                .testTag("pin_key_$digit"),
                            bgColor = SurfaceWhite,
                            onClick = { if (pin.length < 6) pin += digit },
                        ) {
                            Text(
                                text = digit,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary,
                            )
                        }
                    }
                }
            }
            // Bottom row: Backspace pill | 0 pill | Purple Pay pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                PillKeypadButton(
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                        .testTag("pin_key_DEL"),
                    bgColor = Color(0xFFC5C7D4),
                    onClick = { if (pin.isNotEmpty()) pin = pin.dropLast(1) },
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Backspace,
                        contentDescription = "Delete",
                        tint = TextPrimary,
                        modifier = Modifier.size(26.dp),
                    )
                }
                PillKeypadButton(
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                        .testTag("pin_key_0"),
                    bgColor = SurfaceWhite,
                    onClick = { if (pin.length < 6) pin += "0" },
                ) {
                    Text(
                        text = "0",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                    )
                }
                val canSubmit = pin.length >= 6
                PillKeypadButton(
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                        .testTag("pin_key_OK"),
                    bgColor = if (canSubmit) Color(0xFF4A2587) else Color(0xFF7B63A6),
                    onClick = { onSubmitPin(pin) },
                ) {
                    Text(
                        text = "Pay",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                    )
                }
            }
        }
    }
}

@Composable
private fun PillKeypadButton(
    modifier: Modifier,
    bgColor: Color,
    onClick: () -> Unit,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(30.dp))
            .clip(RoundedCornerShape(30.dp))
            .background(bgColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}

/**
 * Step 4: Pure white Processing screen with sliding orange capsule loader matching screenshot.
 */
@Composable
private fun ProcessingPaymentScreen(state: PaymentFlowState.Processing) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.weight(1f))
        OrangePillProcessingLoader(width = 132.dp, height = 44.dp)
        Spacer(modifier = Modifier.height(34.dp))
        Text(
            text = "Processing payment of ${UpiUtils.formatInr(state.amount, showDecimals = state.amount % 1.0 != 0.0)}",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
            color = TextPrimary,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "please do not press back or close app",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 42.dp),
        )
    }
}

/**
 * Step 5: Full-screen green confetti celebration splash (~850ms) transitioning smoothly into
 * the Payments Successful white summary card + View Details / Share Receipt / Redeem Code.
 */
@Composable
private fun SuccessCelebrationAndCardScreen(
    state: PaymentFlowState.Success,
    onViewHistory: () -> Unit,
    onDone: () -> Unit,
) {
    val context = LocalContext.current
    val tx = state.transaction
    var showSummaryCard by remember(tx.id) { mutableStateOf(false) }
    var showDetailsDialog by remember { mutableStateOf(false) }

    val maskedUpi = remember(tx.recipientUpi) { UpiUtils.maskUpiId(tx.recipientUpi) }
    val avatarColor = remember(tx.recipientName) { Color(UpiUtils.pickAvatarColor(tx.recipientName)) }
    val txId = remember(tx.id, tx.utrNumber) { UpiUtils.buildTransactionId(tx.id, tx.utrNumber) }

    val mediaPlayer = remember(tx.id) {
        try {
            MediaPlayer.create(context.applicationContext, R.raw.payment_success_sound)
        } catch (_: Exception) {
            null
        }
    }
    DisposableEffect(tx.id) {
        onDispose {
            try {
                if (mediaPlayer?.isPlaying == true) mediaPlayer.stop()
                mediaPlayer?.release()
            } catch (_: Exception) {
            }
        }
    }

    LaunchedEffect(tx.id) {
        try {
            mediaPlayer?.setOnCompletionListener { player ->
                try {
                    player.release()
                } catch (_: Exception) {
                }
            }
            mediaPlayer?.start()
        } catch (_: Exception) {
        }
        delay(880L)
        showSummaryCard = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (showSummaryCard) Color(0xFFF3F4F6) else SuccessBannerGreen),
    ) {
        // Green top backdrop that shrinks nicely when card appears
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(if (showSummaryCard) 340.dp else 1200.dp)
                .background(SuccessBannerGreen),
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (!showSummaryCard) {
                Spacer(modifier = Modifier.weight(1f))
                ConfettiSuccessBadge(size = 172.dp, animateBurst = true)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Payments Successful",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = Color.White,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = UpiUtils.formatSuccessDateTime(tx.timestamp),
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = Color(0xFFEAF782),
                )
                Spacer(modifier = Modifier.weight(1.2f))
            } else {
                // Header with confetti badge + title + timestamp
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Spacer(modifier = Modifier.height(10.dp))
                    ConfettiSuccessBadge(size = 136.dp, animateBurst = false)
                    Text(
                        text = "Payments Successful",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = Color.White,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = UpiUtils.formatSuccessDateTime(tx.timestamp),
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = Color(0xFFEAF782),
                    )
                    Spacer(modifier = Modifier.height(18.dp))

                    // Summary card sliding up smoothly
                    AnimatedVisibility(
                        visible = showSummaryCard,
                        enter = slideInVertically(tween(340)) { it / 4 } + fadeIn(tween(300)),
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Surface(
                                color = SurfaceWhite,
                                shape = RoundedCornerShape(18.dp),
                                shadowElevation = 2.dp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp),
                            ) {
                                Column(modifier = Modifier.padding(18.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(58.dp)
                                                .clip(CircleShape)
                                                .background(avatarColor),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            Text(
                                                text = UpiUtils.firstLetter(tx.recipientName),
                                                color = Color.White,
                                                fontSize = 25.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(16.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = tx.recipientName,
                                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                                color = TextPrimary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                            Text(
                                                text = maskedUpi,
                                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                                                color = TextSecondary,
                                                maxLines = 1,
                                            )
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically,
                                            ) {
                                                Text(
                                                    text = UpiUtils.formatInr(tx.amount, showDecimals = tx.amount % 1.0 != 0.0),
                                                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                                                    color = TextPrimary,
                                                )
                                                Text(
                                                    text = "Split Expense",
                                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                    color = Color(0xFF4A148C),
                                                    modifier = Modifier
                                                        .clip(RoundedCornerShape(8.dp))
                                                        .clickable {
                                                            UpiUtils.shareText(
                                                                context,
                                                                "Split Expense",
                                                                "Split ${UpiUtils.formatInr(tx.amount)} paid to ${tx.recipientName} via PhonePayy.",
                                                            )
                                                        }
                                                        .padding(horizontal = 6.dp, vertical = 4.dp),
                                                )
                                            }
                                        }
                                    }

                                    // Redeem code block if Google Play / App Store purchase
                                    if (!tx.redeemCode.isNullOrBlank()) {
                                        Spacer(modifier = Modifier.height(16.dp))
                                        Surface(
                                            color = SuccessGreenBg,
                                            shape = RoundedCornerShape(14.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .border(1.5.dp, SuccessGreen, RoundedCornerShape(14.dp)),
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(14.dp),
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                            ) {
                                                Text(
                                                    text = if (tx.storeType == "APP_STORE") "APPLE APP STORE CODE" else "GOOGLE PLAY REDEEM CODE",
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
                                                    color = SuccessBannerGreen,
                                                )
                                                Spacer(modifier = Modifier.height(6.dp))
                                                Text(
                                                    text = tx.redeemCode,
                                                    style = MaterialTheme.typography.titleMedium.copy(
                                                        fontFamily = JetBrainsMono,
                                                        fontWeight = FontWeight.Bold,
                                                        letterSpacing = 1.2.sp,
                                                    ),
                                                    color = TextPrimary,
                                                    modifier = Modifier.testTag("generated_redeem_code_text"),
                                                )
                                                Spacer(modifier = Modifier.height(10.dp))
                                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                                    OutlinedButton(
                                                        onClick = { UpiUtils.copyToClipboard(context, "Redeem code", tx.redeemCode) },
                                                        shape = RoundedCornerShape(10.dp),
                                                        modifier = Modifier.testTag("copy_redeem_code_btn"),
                                                    ) {
                                                        Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                                        Spacer(modifier = Modifier.width(6.dp))
                                                        Text("Copy")
                                                    }
                                                    if (tx.storeType != "APP_STORE") {
                                                        Button(
                                                            onClick = { UpiUtils.openGooglePlayRedeem(context, tx.redeemCode) },
                                                            shape = RoundedCornerShape(10.dp),
                                                            colors = ButtonDefaults.buttonColors(containerColor = SuccessBannerGreen),
                                                            modifier = Modifier.testTag("redeem_now_playstore_btn"),
                                                        ) {
                                                            Icon(Icons.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                                            Spacer(modifier = Modifier.width(6.dp))
                                                            Text("Redeem Now")
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(16.dp))
                                    HorizontalDivider(color = Color(0xFFECEEF2))
                                    Spacer(modifier = Modifier.height(12.dp))

                                    // View Details | Share Receipt row matching screenshot
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clip(RoundedCornerShape(12.dp))
                                                .clickable { showDetailsDialog = true }
                                                .padding(vertical = 8.dp, horizontal = 4.dp)
                                                .testTag("view_details_btn"),
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(44.dp)
                                                    .clip(CircleShape)
                                                    .background(BrandPurpleLight),
                                                contentAlignment = Alignment.Center,
                                            ) {
                                                Icon(
                                                    Icons.Filled.ReceiptLong,
                                                    contentDescription = "View Details",
                                                    tint = BrandPurple,
                                                    modifier = Modifier.size(22.dp),
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Text("View Details", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = TextPrimary)
                                        }

                                        Box(
                                            modifier = Modifier
                                                .width(1.dp)
                                                .height(32.dp)
                                                .background(Color(0xFFECEEF2)),
                                        )

                                        Row(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clip(RoundedCornerShape(12.dp))
                                                .clickable {
                                                    val body = buildString {
                                                        appendLine("PhonePayy Receipt")
                                                        appendLine("Amount: ${UpiUtils.formatInr(tx.amount)}")
                                                        appendLine("Paid to: ${tx.recipientName} ($maskedUpi)")
                                                        appendLine("Txn ID: $txId")
                                                        appendLine("UTR: ${tx.utrNumber}")
                                                        if (!tx.redeemCode.isNullOrBlank()) appendLine("Code: ${tx.redeemCode}")
                                                        appendLine("Time: ${UpiUtils.formatReceiptTimeOnDate(tx.timestamp)}")
                                                    }
                                                    UpiUtils.shareText(context, "PhonePayy Receipt", body)
                                                }
                                                .padding(vertical = 8.dp, horizontal = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(44.dp)
                                                    .clip(CircleShape)
                                                    .background(BrandPurpleLight),
                                                contentAlignment = Alignment.Center,
                                            ) {
                                                Icon(
                                                    Icons.Filled.Share,
                                                    contentDescription = "Share Receipt",
                                                    tint = BrandPurple,
                                                    modifier = Modifier.size(22.dp),
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Text("Share Receipt", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = TextPrimary)
                                        }
                                    }
                                }
                            }

                            // Clean brand rewards banner matching the bottom promo card slot
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            Brush.linearGradient(
                                                colors = listOf(Color(0xFF9DF5BD), Color(0xFFB3FCE9)),
                                            ),
                                        )
                                        .padding(20.dp),
                                ) {
                                    Column {
                                        Surface(color = Color(0xFF7C3AED), shape = RoundedCornerShape(6.dp)) {
                                            Text(
                                                "Rewards",
                                                color = Color.White,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = "FLAT 40% OFF",
                                            fontSize = 26.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Color(0xFF064E3B),
                                        )
                                        Text(
                                            text = "Unlocked on partner vouchers & bill pays",
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                            color = Color(0xFF065F46),
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                        Surface(
                                            color = TextPrimary,
                                            shape = RoundedCornerShape(20.dp),
                                            modifier = Modifier.clickable { onViewHistory() },
                                        ) {
                                            Text(
                                                text = "View History",
                                                color = Color.White,
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp),
                                            )
                                        }
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }

                // Bottom white bar with bold purple "Done" matching screenshot
                Surface(
                    color = SurfaceWhite,
                    shadowElevation = 6.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .clickable(onClick = onDone)
                            .testTag("payment_done_button"),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "Done",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF4A148C),
                        )
                    }
                }
            }
        }
    }

    if (showDetailsDialog) {
        TransactionDetailsDialog(
            tx = tx,
            onDismiss = { showDetailsDialog = false },
            onViewHistory = onViewHistory,
        )
    }
}
