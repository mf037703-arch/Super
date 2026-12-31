package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LockReset
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material.icons.filled.Train
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.UpiUtils
import com.example.data.UserProfileEntity
import com.example.ui.PaymentRequest
import com.example.ui.components.ConfirmtktLogoMark
import com.example.ui.components.GoibiboPhonePayyMark
import com.example.ui.components.PhonePayyTopBar
import com.example.ui.components.RedBusPhonePayyMark
import com.example.ui.components.SafeGoldBadge
import com.example.ui.theme.BackgroundSoft
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.GoldCream
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoldSavingsScreen(
    initialMetal: String,
    initialMode: String = "DAILY",
    profile: UserProfileEntity,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    var metal by remember { mutableStateOf(initialMetal) }
    var mode by remember { mutableStateOf(initialMode) } // "DAILY" or "BUY"
    var buyInGrams by remember { mutableStateOf(false) }
    var inputText by remember { mutableStateOf(if (initialMode == "BUY") "1000" else "30") }
    var showBreakupSheet by remember { mutableStateOf(false) }

    val liveRatePerGram = if (metal == "GOLD") 12669.05 else 98.40
    val effectiveRate = liveRatePerGram * 1.03 // includes 3% GST
    val inputVal = inputText.toDoubleOrNull() ?: 0.0
    val payableRupees = if (mode == "BUY" && buyInGrams) inputVal * effectiveRate else inputVal
    val grams = if (mode == "BUY" && buyInGrams) inputVal else inputVal / effectiveRate
    val gstAmount = payableRupees - (payableRupees / 1.03)
    val baseGoldValue = payableRupees / 1.03

    if (mode == "BUY") {
        // SafeGold One-time Buy Screen matching Screenshot_20261231-124222
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF6F6F9))
                .navigationBarsPadding(),
        ) {
            Surface(color = SurfaceWhite, modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 38.dp, start = 4.dp, end = 4.dp, bottom = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("top_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                    }
                    Row(
                        modifier = Modifier
                            .clickable { metal = if (metal == "GOLD") "SILVER" else "GOLD" }
                            .padding(horizontal = 6.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        SafeGoldBadge()
                        Icon(Icons.Filled.KeyboardArrowDown, contentDescription = "Switch metal", tint = TextPrimary, modifier = Modifier.size(18.dp))
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(onClick = onHelp) {
                        Icon(Icons.AutoMirrored.Filled.HelpOutline, contentDescription = "Help", tint = TextPrimary)
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item {
                    // Quick switch tab between Buy Once and Save Daily
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        GoldPillChip("Buy Once", selected = true) {}
                        GoldPillChip("Save Daily", selected = false) {
                            mode = "DAILY"
                            inputText = "30"
                        }
                        GoldPillChip(if (metal == "GOLD") "24K Gold" else "999 Silver", selected = false) {
                            metal = if (metal == "GOLD") "SILVER" else "GOLD"
                        }
                    }
                }

                item {
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFF3F4F6)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(Icons.Filled.Schedule, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(26.dp))
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "Buy ${metal.lowercase()} at today's price",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                        color = TextPrimary,
                                    )
                                    Text(
                                        text = "Make a single payment for ${metal.lowercase()} savings",
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = TextSecondary,
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            HorizontalDivider(color = DividerSubtle)
                            Spacer(modifier = Modifier.height(16.dp))

                            // Radio toggles: Buy in rupees / Buy in grams
                            Row(horizontalArrangement = Arrangement.spacedBy(20.dp), verticalAlignment = Alignment.CenterVertically) {
                                RadioToggleOption("Buy in rupees", selected = !buyInGrams) {
                                    if (buyInGrams) {
                                        buyInGrams = false
                                        inputText = payableRupees.toInt().coerceAtLeast(100).toString()
                                    }
                                }
                                RadioToggleOption("Buy in grams", selected = buyInGrams) {
                                    if (!buyInGrams) {
                                        buyInGrams = true
                                        inputText = String.format("%.4f", grams.coerceAtLeast(0.01))
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // Purple bordered value box with live right-hand conversion
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .border(1.8.dp, BrandPurple, RoundedCornerShape(12.dp))
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                if (!buyInGrams) {
                                    Text("₹ ", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                }
                                BasicTextField(
                                    value = inputText,
                                    onValueChange = { raw ->
                                        inputText = raw.filter { it.isDigit() || (buyInGrams && it == '.') }.take(8)
                                    },
                                    singleLine = true,
                                    textStyle = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary),
                                    cursorBrush = SolidColor(BrandPurple),
                                    keyboardOptions = KeyboardOptions(keyboardType = if (buyInGrams) KeyboardType.Decimal else KeyboardType.Number),
                                    modifier = Modifier.weight(1f).testTag("gold_buy_input"),
                                )
                                Text(
                                    text = if (buyInGrams) "= ${UpiUtils.formatInr(payableRupees)}" else "= ${String.format("%.6f", grams)}g",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TextPrimary,
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(7.dp).clip(CircleShape).background(Color(0xFFEF4444)))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "LIVE  Buy Price: ₹${String.format("%,.2f", liveRatePerGram)}/g + 3% GST",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF374151),
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))
                            Text("Recommended", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = TextSecondary)
                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                val presets = if (buyInGrams) listOf("0.5", "1", "2", "5") else listOf("2000", "3000", "5000", "10000")
                                presets.forEach { preset ->
                                    val sel = inputText == preset
                                    Surface(
                                        color = if (sel) Color(0xFFF3E8FF) else SurfaceWhite,
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier
                                            .border(1.2.dp, BrandPurple, RoundedCornerShape(10.dp))
                                            .clickable { inputText = preset },
                                    ) {
                                        Text(
                                            text = if (buyInGrams) "${preset}g" else "₹$preset",
                                            color = TextPrimary,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 15.sp,
                                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Surface(color = SurfaceWhite, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("Your Locker Balance", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = TextSecondary)
                            Text(
                                "Gold: ${String.format("%.4f", profile.goldGrams)} g   •   Silver: ${String.format("%.3f", profile.silverGrams)} g",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = TextPrimary,
                            )
                        }
                    }
                }
            }

            // Bottom T&C + Full-width purple PROCEED button
            Column(modifier = Modifier.fillMaxWidth().background(Color(0xFFF6F6F9))) {
                Text(
                    text = buildAnnotatedString {
                        append("By continuing you agree to the ")
                        withStyle(SpanStyle(color = BrandPurple, fontWeight = FontWeight.Bold)) { append("T&Cs, Privacy Policy") }
                        append(" & creation of a gold account.")
                    },
                    fontSize = 12.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 10.dp),
                )
                Button(
                    onClick = {
                        if (payableRupees >= 1.0) {
                            onStartPayment(
                                PaymentRequest(
                                    title = "Buy ${if (metal == "GOLD") "24K Gold" else "999 Silver"}",
                                    subtitle = "${String.format("%.5f", grams)} g via SafeGold",
                                    category = metal,
                                    recipientName = "SafeGold PhonePayy Vault",
                                    recipientUpi = "safegold@phonepayy",
                                    initialAmount = payableRupees,
                                    amountEditable = false,
                                    metalGramsDelta = grams,
                                ),
                            )
                        }
                    },
                    enabled = payableRupees >= 1.0,
                    shape = RoundedCornerShape(0.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B00D6)),
                    modifier = Modifier.fillMaxWidth().height(56.dp).testTag("gold_buy_proceed_btn"),
                ) {
                    Text("PROCEED", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, letterSpacing = 0.8.sp)
                }
            }
        }
        return
    }

    // Save Daily in Gold matching Screenshot_20261231-124215
    val previewPainter = if (LocalInspectionMode.current) painterResource(R.drawable.img_gold_vault_banner) else null
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp, backgroundColor = GoldCream)
        LazyColumn(modifier = Modifier.weight(1f)) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.verticalGradient(listOf(GoldCream, Color(0xFFF3E6D3))))
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1.1f)) {
                            Text(
                                text = if (metal == "GOLD") "Save Daily\nin Gold" else "Save Daily\nin Silver",
                                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = Color(0xFF70480C),
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            SparkleBullet("Savings in ${if (metal == "GOLD") "24K Gold" else "999 Silver"}")
                            SparkleBullet("Pause or stop anytime")
                            SparkleBullet("Stored in secure lockers")
                        }
                        AsyncImage(
                            model = R.drawable.img_gold_vault_banner,
                            contentDescription = "Gold vault",
                            placeholder = previewPainter,
                            error = previewPainter,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .weight(1f)
                                .height(132.dp)
                                .clip(RoundedCornerShape(18.dp)),
                        )
                    }
                }
            }
            item {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        GoldPillChip("Save Daily", selected = true) {}
                        GoldPillChip("Buy Once", selected = false) {
                            mode = "BUY"
                            inputText = "1000"
                        }
                        GoldPillChip(if (metal == "GOLD") "24K Gold" else "999 Silver", selected = false) {
                            metal = if (metal == "GOLD") "SILVER" else "GOLD"
                        }
                    }

                    Text("Amount to save daily", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it.filter { c -> c.isDigit() }.take(6) },
                        leadingIcon = { Text("₹", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold)) },
                        textStyle = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().testTag("gold_daily_input"),
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        listOf(10, 30, 50, 100).forEach { chip ->
                            val selected = inputText == chip.toString()
                            Surface(
                                color = if (selected) Color(0xFFF3E8FF) else SurfaceWhite,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .border(1.2.dp, if (selected) BrandPurple else Color(0xFFE5E7EB), RoundedCornerShape(10.dp))
                                    .clickable { inputText = chip.toString() },
                            ) {
                                Text(
                                    text = "₹$chip",
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (selected) BrandPurple else TextPrimary,
                                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
                                )
                            }
                        }
                    }
                    Surface(color = Color(0xFFF6F6F9), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = buildAnnotatedString {
                                withStyle(SpanStyle(color = SuccessGreen, fontWeight = FontWeight.ExtraBold)) { append("3 Crore+ ") }
                                withStyle(SpanStyle(color = TextPrimary, fontWeight = FontWeight.Bold)) {
                                    append("Indians save in Gold, Silver & Platinum on PhonePayy")
                                }
                            },
                            fontSize = 14.sp,
                            modifier = Modifier.padding(14.dp),
                        )
                    }
                    Text(
                        text = buildAnnotatedString {
                            append("By continuing you agree to the ")
                            withStyle(SpanStyle(color = BrandPurple, fontWeight = FontWeight.Bold)) { append("T&Cs, Privacy Policy") }
                            append(" & creation of a gold account.")
                        },
                        fontSize = 12.sp,
                        color = TextSecondary,
                    )
                }
            }
        }

        // Sticky bottom bar matching screenshot (₹30 / View Breakup + purple Continue Setup)
        Surface(color = SurfaceWhite, shadowElevation = 10.dp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(modifier = Modifier.clickable { showBreakupSheet = true }) {
                    Text(UpiUtils.formatInr(payableRupees), fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                    Text(
                        text = "View Breakup",
                        color = BrandPurple,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        textDecoration = TextDecoration.Underline,
                    )
                }
                Button(
                    onClick = {
                        onStartPayment(
                            PaymentRequest(
                                title = "Save Daily in $metal",
                                subtitle = "${String.format("%.4f", grams)} g $metal daily locker",
                                category = metal,
                                recipientName = "PhonePayy $metal Vault",
                                recipientUpi = "vault@phonepayy",
                                initialAmount = payableRupees.coerceAtLeast(10.0),
                                amountEditable = false,
                                metalGramsDelta = grams,
                            ),
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B00D6)),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.height(52.dp).testTag("gold_daily_continue_btn"),
                ) {
                    Text("Continue Setup", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(horizontal = 8.dp))
                }
            }
        }
    }

    if (showBreakupSheet) {
        ModalBottomSheet(onDismissRequest = { showBreakupSheet = false }) {
            Column(modifier = Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Payment Breakup", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold))
                BreakupRow("Metal Weight", "${String.format("%.5f", grams)} g ($metal)")
                BreakupRow("Gold Value (excl. GST)", UpiUtils.formatInr(baseGoldValue, true))
                BreakupRow("GST (3%)", UpiUtils.formatInr(gstAmount, true))
                HorizontalDivider(color = DividerSubtle)
                BreakupRow("Total Payable", UpiUtils.formatInr(payableRupees, true), bold = true)
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = { showBreakupSheet = false },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                ) { Text("Got it", fontWeight = FontWeight.Bold) }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun GoldPillChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        color = if (selected) BrandPurple else Color(0xFFEDE9FE),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.clickable(onClick = onClick),
    ) {
        Text(
            text = label,
            color = if (selected) Color.White else BrandPurple,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
        )
    }
}

@Composable
private fun SparkleBullet(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 3.dp)) {
        Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = Color(0xFFD97706), modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF5D4010))
    }
}

@Composable
private fun RadioToggleOption(label: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable(onClick = onClick),
    ) {
        Box(
            modifier = Modifier
                .size(22.dp)
                .clip(CircleShape)
                .background(if (selected) Color(0xFF1B8A2F) else Color.Transparent)
                .border(1.8.dp, if (selected) Color(0xFF1B8A2F) else TextPrimary, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            if (selected) {
                Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(label, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
    }
}

@Composable
private fun BreakupRow(label: String, value: String, bold: Boolean = false) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = if (bold) TextPrimary else TextSecondary, fontWeight = if (bold) FontWeight.ExtraBold else FontWeight.Medium)
        Text(value, color = TextPrimary, fontWeight = if (bold) FontWeight.ExtraBold else FontWeight.Bold)
    }
}

// =====================================================================
// TRAVEL SCREEN (Flights goibibo, Bus redBus, Train Confirmtkt, Hotels)
// =====================================================================
@Composable
fun TravelScreen(
    initialMode: String,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onShowMessage: (String) -> Unit,
    onStartPayment: (PaymentRequest) -> Unit = {},
) {
    val context = LocalContext.current
    var mode by remember { mutableStateOf(initialMode) }

    when (mode) {
        "TRAIN" -> TrainConfirmtktScreen(
            onBack = onBack,
            onHelp = onHelp,
            onSwitchMode = { mode = it },
            onShowMessage = onShowMessage,
            onStartPayment = onStartPayment,
        )
        "BUS" -> BusRedBusScreen(
            context = context,
            onBack = onBack,
            onHelp = onHelp,
            onSwitchMode = { mode = it },
            onShowMessage = onShowMessage,
            onStartPayment = onStartPayment,
        )
        else -> FlightsGoibiboScreen(
            mode = mode,
            onBack = onBack,
            onHelp = onHelp,
            onSwitchMode = { mode = it },
            onShowMessage = onShowMessage,
            onStartPayment = onStartPayment,
        )
    }
}

@Composable
private fun FlightsGoibiboScreen(
    mode: String,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onSwitchMode: (String) -> Unit,
    onShowMessage: (String) -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    var tripType by remember { mutableStateOf("One way") }
    var fromCity by remember { mutableStateOf("Lucknow (LKO)") }
    var toCity by remember { mutableStateOf("Mumbai (BOM)") }
    var studentFare by remember { mutableStateOf(false) }
    var gstFare by remember { mutableStateOf(false) }
    var showResults by remember { mutableStateOf(false) }

    if (showResults) {
        androidx.activity.compose.BackHandler { showResults = false }
        FlightResultsScreen(
            fromCity = fromCity,
            toCity = toCity,
            onBack = { showResults = false },
            onHelp = onHelp,
            onStartPayment = onStartPayment,
        )
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFF6D38)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = if (mode == "HOTEL") Icons.Filled.Hotel else Icons.Filled.Flight,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp),
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text = if (mode == "HOTEL") "Hotels" else "Flights",
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = TextPrimary,
                        )
                        GoibiboPhonePayyMark()
                    }
                }
            }

            // Segmented Trip Pill matching Screenshot_20261231-124252
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .border(1.dp, Color(0xFFD1D5DB), RoundedCornerShape(10.dp)),
                ) {
                    listOf("One way", "Roundtrip", "Multicity").forEach { t ->
                        val active = tripType == t
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(if (active) Color(0xFF1976D2) else SurfaceWhite)
                                .clickable { tripType = t }
                                .padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = t,
                                color = if (active) Color.White else TextPrimary,
                                fontWeight = if (active) FontWeight.ExtraBold else FontWeight.SemiBold,
                                fontSize = 14.sp,
                            )
                        }
                    }
                }
            }

            // FROM / TRAVELLING TO cards with swap button in the center
            item {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFF9FAFB))
                                .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(12.dp))
                                .padding(14.dp),
                        ) {
                            Text("FROM", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                            Spacer(modifier = Modifier.height(6.dp))
                            BasicTextField(
                                value = fromCity,
                                onValueChange = { fromCity = it },
                                singleLine = true,
                                textStyle = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFF0F9FF))
                                .border(1.4.dp, Color(0xFF93C5FD), RoundedCornerShape(12.dp))
                                .padding(14.dp),
                        ) {
                            Text("TRAVELLING TO", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1976D2))
                            Spacer(modifier = Modifier.height(6.dp))
                            BasicTextField(
                                value = toCity,
                                onValueChange = { toCity = it },
                                singleLine = true,
                                textStyle = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(10.dp),
                        shadowElevation = 2.dp,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .size(40.dp)
                            .border(1.dp, Color(0xFFD1D5DB), RoundedCornerShape(10.dp))
                            .clickable {
                                val tmp = fromCity
                                fromCity = toCity
                                toCity = tmp
                            },
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Filled.SwapHoriz, contentDescription = "Swap cities", tint = TextSecondary)
                        }
                    }
                }
            }

            // Date row
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFF9FAFB))
                            .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(12.dp))
                            .clickable { onShowMessage("Departure date: Fri, 1 Jan 2027") }
                            .padding(14.dp),
                    ) {
                        Text("DEPARTURE DATE", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("1 Jan 2027", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFF9FAFB))
                            .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(12.dp))
                            .clickable { tripType = "Roundtrip"; onShowMessage("Return date enabled (+10% savings)") }
                            .padding(14.dp),
                    ) {
                        Text("+ ADD RETURN DATE", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1976D2))
                        Spacer(modifier = Modifier.height(2.dp))
                        Text("Save more on round trips!", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0D9488))
                    }
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFF9FAFB))
                        .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(12.dp))
                        .clickable { onShowMessage("1 Adult • Economy Class") }
                        .padding(14.dp),
                ) {
                    Text("TRAVELLER & CLASS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("1 Traveller • Economy", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                }
            }

            item {
                Text("SPECIAL FARES", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = TextSecondary)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SpecialFareCard("Student", "Extra discounts/baggage", selected = studentFare) { studentFare = !studentFare }
                    SpecialFareCard("Have a GST number?", "Upto 10% Extra Savings !", selected = gstFare) { gstFare = !gstFare }
                }
            }

            item {
                Row(verticalAlignment = Alignment.Top, modifier = Modifier.padding(top = 6.dp)) {
                    Icon(Icons.Filled.Info, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        "By clicking on search, you agree that Goibibo and PhonePayy may share your details for login and optimization. T&C apply.",
                        fontSize = 12.sp,
                        color = TextSecondary,
                    )
                }
            }

            item {
                Button(
                    onClick = { showResults = true },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6D38)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth().height(54.dp).testTag("flights_search_btn"),
                ) {
                    Text(
                        text = if (mode == "HOTEL") "SEARCH HOTELS" else "SEARCH FLIGHTS",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                    )
                }
            }

            item {
                // Quick switch chips to Bus / Train
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    GoldPillChip("Switch to Bus", false) { onSwitchMode("BUS") }
                    GoldPillChip("Switch to Train", false) { onSwitchMode("TRAIN") }
                }
            }
        }
    }
}

@Composable
private fun SpecialFareCard(title: String, subtitle: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        color = if (selected) Color(0xFFEFF6FF) else SurfaceWhite,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .border(1.2.dp, if (selected) Color(0xFF1976D2) else Color(0xFFE5E7EB), RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
    ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
            Text(subtitle, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF0D9488))
        }
    }
}

@Composable
private fun BusRedBusScreen(
    context: android.content.Context,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onSwitchMode: (String) -> Unit,
    onShowMessage: (String) -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    var showPromo by remember { mutableStateOf(true) }
    var fromCity by remember { mutableStateOf("Hyderabad") }
    var toCity by remember { mutableStateOf("Tirupati") }
    var dateChoice by remember { mutableIntStateOf(0) } // 0 = Today, 1 = Tomorrow
    var womenBooking by remember { mutableStateOf(false) }
    var showResults by remember { mutableStateOf(false) }

    if (showResults) {
        androidx.activity.compose.BackHandler { showResults = false }
        BusResultsScreen(
            fromCity = fromCity,
            toCity = toCity,
            dateLabel = if (dateChoice == 0) "31 Dec" else "1 Jan",
            womenBooking = womenBooking,
            onBack = { showResults = false },
            onHelp = onHelp,
            onStartPayment = onStartPayment,
        )
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .navigationBarsPadding(),
    ) {
        // Dark PhonePayy top strip matching Screenshot_20261231-124259
        Surface(color = Color(0xFF111111), modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 38.dp, start = 12.dp, end = 12.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable(onClick = onBack)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("PhonePayy", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                }
                Surface(color = Color.White.copy(alpha = 0.18f), shape = RoundedCornerShape(16.dp), modifier = Modifier.clickable(onClick = onHelp)) {
                    Text("About ▾", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp))
                }
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            AnimatedVisibility(visible = showPromo) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.horizontalGradient(listOf(Color(0xFFFFF7ED), Color(0xFFFCE7F3))))
                        .padding(14.dp),
                ) {
                    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(28.dp).clip(CircleShape).background(Color(0xFF0B8F38)), contentAlignment = Alignment.Center) {
                                Text("%", color = Color.White, fontWeight = FontWeight.ExtraBold)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Get 10% off - upto ₹300", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary, modifier = Modifier.weight(1f))
                            IconButton(onClick = { showPromo = false }) {
                                Icon(Icons.Filled.Close, contentDescription = "Dismiss promo", tint = TextPrimary)
                            }
                        }
                        Text("COUPON CODE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondary, letterSpacing = 1.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            color = SurfaceWhite,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .border(1.5.dp, Color(0xFF6B7280), RoundedCornerShape(20.dp))
                                .clickable { UpiUtils.copyToClipboard(context, "Coupon code", "PP300") },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 18.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text("PP300", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = TextPrimary)
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(Icons.Filled.ContentCopy, contentDescription = "Copy PP300", tint = TextPrimary, modifier = Modifier.size(16.dp))
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Use code at checkout", fontSize = 11.sp, color = TextSecondary)
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                RedBusPhonePayyMark(modifier = Modifier.fillMaxWidth())
                Text("Bus Tickets", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)

                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color(0xFFD1D5DB), RoundedCornerShape(18.dp)),
                ) {
                    Column {
                        Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.DirectionsBus, contentDescription = null, tint = TextPrimary)
                            Spacer(modifier = Modifier.width(12.dp))
                            BasicTextField(
                                value = fromCity,
                                onValueChange = { fromCity = it },
                                singleLine = true,
                                textStyle = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary),
                                decorationBox = { inner ->
                                    if (fromCity.isEmpty()) Text("From", color = TextSecondary, fontSize = 16.sp)
                                    inner()
                                },
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        HorizontalDivider(color = DividerSubtle)
                        Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.DirectionsBus, contentDescription = null, tint = TextPrimary)
                            Spacer(modifier = Modifier.width(12.dp))
                            BasicTextField(
                                value = toCity,
                                onValueChange = { toCity = it },
                                singleLine = true,
                                textStyle = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary),
                                decorationBox = { inner ->
                                    if (toCity.isEmpty()) Text("To", color = TextSecondary, fontSize = 16.sp)
                                    inner()
                                },
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        HorizontalDivider(color = DividerSubtle)
                        Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.CalendarMonth, contentDescription = null, tint = TextPrimary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Date of Journey", fontSize = 11.sp, color = TextSecondary)
                                Text(
                                    if (dateChoice == 0) "31 Dec, 2026 (Today)" else "1 Jan, 2027 (Tomorrow)",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TextPrimary,
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Surface(
                                    color = if (dateChoice == 0) Color(0xFFF3E8FF) else Color(0xFFF3F4F6),
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier.clickable { dateChoice = 0 },
                                ) {
                                    Text("Today", color = TextPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp))
                                }
                                Surface(
                                    color = if (dateChoice == 1) Color(0xFFF3E8FF) else Color(0xFFF3F4F6),
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier.clickable { dateChoice = 1 },
                                ) {
                                    Text("Tmrw", color = TextPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp))
                                }
                            }
                        }
                    }
                }

                // Booking for women switch card
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color(0xFFD1D5DB), RoundedCornerShape(16.dp)),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier.size(40.dp).clip(CircleShape).background(Color(0xFFFCE7F3)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Filled.Person, contentDescription = null, tint = Color(0xFFBE185D))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Booking for women", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            Text("Know more", fontSize = 12.sp, color = Color(0xFF2563EB), fontWeight = FontWeight.Bold, textDecoration = TextDecoration.Underline)
                        }
                        Switch(
                            checked = womenBooking,
                            onCheckedChange = { womenBooking = it },
                            colors = SwitchDefaults.colors(checkedTrackColor = BrandPurple),
                        )
                    }
                }

                Text(
                    "By searching, you let redBus fetch your name and mobile number from PhonePayy for login and booking. T&C",
                    fontSize = 12.sp,
                    color = TextSecondary,
                )

                Button(
                    onClick = { showResults = true },
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B00D6)),
                    modifier = Modifier.fillMaxWidth().height(54.dp).testTag("bus_search_btn"),
                ) {
                    Icon(Icons.Filled.Search, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Search buses", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                }
            }
        }

        // Bottom strip matching screenshot
        TravelFooterBar(
            items = listOf(
                Triple("Home", Icons.Filled.Home) { onBack() },
                Triple("Bookings", Icons.Filled.ReceiptLong) { onShowMessage("No active bus bookings yet") },
                Triple("Help", Icons.AutoMirrored.Filled.HelpOutline) { onHelp() },
                Triple("Train", Icons.Filled.Train) { onSwitchMode("TRAIN") },
            ),
        )
    }
}

@Composable
private fun TrainConfirmtktScreen(
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onSwitchMode: (String) -> Unit,
    onShowMessage: (String) -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    var fromStation by remember { mutableStateOf("NDLS") }
    var toStation by remember { mutableStateOf("LKO") }
    var dateChoice by remember { mutableIntStateOf(0) } // 0 = Today, 1 = Tomorrow, 2 = Day After
    var showResults by remember { mutableStateOf(false) }

    if (showResults) {
        androidx.activity.compose.BackHandler { showResults = false }
        TrainResultsScreen(
            fromStation = fromStation,
            toStation = toStation,
            dateLabel = when (dateChoice) {
                1 -> "Fri, 01 Jan"
                2 -> "Sat, 02 Jan"
                else -> "Thu, 31 Dec"
            },
            onBack = { showResults = false },
            onHelp = onHelp,
            onStartPayment = onStartPayment,
        )
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp)

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ConfirmtktLogoMark()
            Spacer(modifier = Modifier.height(18.dp))

            Box(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(Icons.Filled.Train, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(26.dp))
                        Spacer(modifier = Modifier.width(14.dp))
                        BasicTextField(
                            value = fromStation,
                            onValueChange = { fromStation = it },
                            singleLine = true,
                            textStyle = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextPrimary),
                            decorationBox = { inner ->
                                if (fromStation.isEmpty()) Text("Enter From", color = Color(0xFF9CA3AF), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                inner()
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                    HorizontalDivider(color = DividerSubtle)
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(Icons.Filled.Train, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(26.dp))
                        Spacer(modifier = Modifier.width(14.dp))
                        BasicTextField(
                            value = toStation,
                            onValueChange = { toStation = it },
                            singleLine = true,
                            textStyle = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextPrimary),
                            decorationBox = { inner ->
                                if (toStation.isEmpty()) Text("Enter To", color = Color(0xFF9CA3AF), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                inner()
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                    HorizontalDivider(color = DividerSubtle)
                }

                // Swap button on the right
                Surface(
                    color = SurfaceWhite,
                    shape = CircleShape,
                    shadowElevation = 2.dp,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(44.dp)
                        .border(1.dp, DividerSubtle, CircleShape)
                        .clickable {
                            val tmp = fromStation
                            fromStation = toStation
                            toStation = tmp
                        },
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.SwapVert, contentDescription = "Swap stations", tint = TextSecondary)
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Filled.CalendarMonth, contentDescription = null, tint = BrandPurple)
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = when (dateChoice) {
                        1 -> "Fri, 01 Jan"
                        2 -> "Sat, 02 Jan"
                        else -> "Thu, 31 Dec"
                    },
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextPrimary,
                )
                Spacer(modifier = Modifier.width(12.dp))
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Today", "Tomorrow", "Day After").forEachIndexed { idx, label ->
                        val active = dateChoice == idx
                        Surface(
                            color = SurfaceWhite,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .border(1.2.dp, if (active) BrandPurple else Color(0xFFD1D5DB), RoundedCornerShape(8.dp))
                                .clickable { dateChoice = idx },
                        ) {
                            Text(
                                text = label,
                                color = if (active) BrandPurple else TextSecondary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "By continuing, you allow ConfirmTkt to fetch your name and number from PhonePayy for login and ticket booking. T&C Apply.",
                fontSize = 12.sp,
                color = TextSecondary,
            )
            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = { showResults = true },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B00D6)),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().height(54.dp).testTag("train_search_btn"),
            ) {
                Text("SEARCH TRAINS", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, letterSpacing = 0.6.sp)
            }

            Spacer(modifier = Modifier.height(14.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.ConfirmationNumber, contentDescription = null, tint = Color(0xFF1E3A8A), modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("IRCTC Authorised Partner", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF374151))
            }

            Spacer(modifier = Modifier.height(24.dp))
            Column(modifier = Modifier.fillMaxWidth()) {
                Text("IRCTC SERVICES", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary, letterSpacing = 0.6.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    shadowElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth().border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(18.dp)),
                ) {
                    Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.weight(1f).clickable { onShowMessage("Opening IRCTC UserID registration...") },
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Box(modifier = Modifier.size(44.dp).clip(CircleShape).background(Color(0xFFF3E8FF)), contentAlignment = Alignment.Center) {
                                Icon(Icons.Filled.PersonAdd, contentDescription = null, tint = BrandPurple)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Create\nIRCTC UserID", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        }
                        Row(
                            modifier = Modifier.weight(1f).clickable { onShowMessage("Opening IRCTC password reset...") },
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Box(modifier = Modifier.size(44.dp).clip(CircleShape).background(Color(0xFFF3E8FF)), contentAlignment = Alignment.Center) {
                                Icon(Icons.Filled.LockReset, contentDescription = null, tint = BrandPurple)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Reset\nIRCTC Password", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        }
                    }
                }
            }
        }

        TravelFooterBar(
            items = listOf(
                Triple("Home", Icons.Filled.Home) { onBack() },
                Triple("Wallet", Icons.Filled.AccountBalanceWallet) { onShowMessage("ConfirmTkt Wallet: ₹0.00") },
                Triple("Trips", Icons.Filled.ConfirmationNumber) { onShowMessage("No upcoming train trips") },
                Triple("Flights", Icons.Filled.Flight) { onSwitchMode("FLIGHTS") },
                Triple("Support", Icons.Filled.SupportAgent) { onHelp() },
            ),
        )
    }
}

@Composable
private fun TravelFooterBar(items: List<Triple<String, ImageVector, () -> Unit>>) {
    Surface(color = SurfaceWhite, shadowElevation = 8.dp, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
        ) {
            items.forEachIndexed { idx, (label, icon, onClick) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable(onClick = onClick).padding(horizontal = 8.dp, vertical = 4.dp),
                ) {
                    Icon(icon, contentDescription = label, tint = if (idx == 0) BrandPurple else TextSecondary, modifier = Modifier.size(22.dp))
                    Text(label, fontSize = 11.sp, fontWeight = if (idx == 0) FontWeight.Bold else FontWeight.Medium, color = if (idx == 0) BrandPurple else TextSecondary)
                }
            }
        }
    }
}
