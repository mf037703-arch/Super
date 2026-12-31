package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Train
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.CatalogData
import com.example.data.UpiUtils
import com.example.data.UserProfileEntity
import com.example.ui.PaymentRequest
import com.example.ui.components.AnimatedProcessingRing
import com.example.ui.components.PhonePayyTopBar
import com.example.ui.theme.BackgroundSoft
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldCream
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.delay

@Composable
fun LoansScreen(
    initialType: String,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onShowMessage: (String) -> Unit,
) {
    var tab by remember { mutableStateOf(initialType) }
    var loading by remember { mutableStateOf(initialType == "PERSONAL") }
    var goldLoanAmt by remember { mutableFloatStateOf(100000f) }
    var pincode by remember { mutableStateOf("230204") }

    LaunchedEffect(tab) {
        if (tab == "PERSONAL") {
            loading = true
            delay(850L)
            loading = false
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(BackgroundSoft)) {
        PhonePayyTopBar(title = "Loans & Credit", onBack = onBack, onHelp = onHelp)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceWhite)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf("PERSONAL" to "Personal", "GOLD" to "Gold", "MF" to "MF Loan", "CREDIT_SCORE" to "CIBIL").forEach { (key, label) ->
                Surface(
                    color = if (tab == key) BrandPurple else SurfaceMuted,
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.weight(1f).clickable { tab = key },
                ) {
                    Box(modifier = Modifier.padding(vertical = 8.dp), contentAlignment = Alignment.Center) {
                        Text(label, color = if (tab == key) Color.White else TextPrimary, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                    }
                }
            }
        }

        when {
            tab == "PERSONAL" && loading -> {
                Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    AnimatedProcessingRing(size = 84.dp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Creating the best loan journey for you", style = MaterialTheme.typography.titleMedium)
                    Text("Please do not press back or close the app", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                }
            }
            tab == "PERSONAL" -> {
                LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    item {
                        Surface(color = BrandPurpleLight, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(18.dp)) {
                                Text("Loan upto ₹7 Lakhs", style = MaterialTheme.typography.headlineSmall)
                                Text("★ Instant disbursal  •  ★ 4+ Trusted Lenders", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                        }
                    }
                    items(CatalogData.loanOffers) { offer ->
                        Surface(
                            color = SurfaceWhite,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth().clickable {
                                onShowMessage("Checking eligibility with ${offer.lender}...")
                            },
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                if (offer.badge.isNotBlank()) {
                                    Surface(color = Color(0xFF1D4ED8), shape = RoundedCornerShape(6.dp)) {
                                        Text(offer.badge, color = Color.White, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(Color(offer.colorHex)), contentAlignment = Alignment.Center) {
                                        Text(offer.lender.take(2).uppercase(), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(offer.lender, style = MaterialTheme.typography.titleMedium)
                                        Text(offer.interestRate, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                    }
                                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(offer.note, style = MaterialTheme.typography.labelSmall, color = SuccessGreen)
                            }
                        }
                    }
                }
            }
            tab == "GOLD" -> {
                val grams = goldLoanAmt / 8420f
                val city = CatalogData.pincodeCities[pincode] ?: "Enter valid 6-digit pincode"
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Get Loan against Gold from Trusted Partners", style = MaterialTheme.typography.headlineSmall)
                    Text("No credit score • Minimal documentation", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    Surface(color = SurfaceWhite, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Loan amount", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(UpiUtils.formatInr(goldLoanAmt.toDouble()), style = MaterialTheme.typography.headlineMedium)
                                Text("= ${String.format("%.2f", grams)} g", style = MaterialTheme.typography.titleMedium, color = GoldAccent)
                            }
                            Slider(value = goldLoanAmt, onValueChange = { goldLoanAmt = it }, valueRange = 10000f..1000000f)
                        }
                    }
                    OutlinedTextField(
                        value = pincode,
                        onValueChange = { pincode = it.filter { c -> c.isDigit() }.take(6) },
                        label = { Text("Pincode") },
                        supportingText = { Text(city) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Button(
                        onClick = { onShowMessage("Found 4 Gold Loan branches near $pincode") },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                    ) { Text("Find Nearby Branches") }
                }
            }
            tab == "MF" -> {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("Loan against Mutual Funds", style = MaterialTheme.typography.titleMedium)
                    Text("Interest starting @ 10% p.a.", style = MaterialTheme.typography.headlineSmall, color = BrandPurple)
                    Surface(color = SurfaceWhite, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("1. Fetch mutual funds & get loan offers", style = MaterialTheme.typography.titleSmall)
                            Text("Enter PAN and OTP to fetch mutual funds instantly.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            HorizontalDivider(color = DividerSubtle)
                            Text("2. Select loan amount", style = MaterialTheme.typography.titleSmall)
                            Text("Choose how much you want to borrow at low rates.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                    }
                    Button(
                        onClick = { onShowMessage("Link PAN in Profile to fetch Mutual Fund holdings") },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                    ) { Text("Get Loan Offers") }
                }
            }
            else -> {
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Icon(Icons.Filled.Speed, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(84.dp))
                    Text("782", style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.ExtraBold), color = SuccessGreen)
                    Text("Excellent Credit Score", style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Based on simulated CIBIL report • Updated today", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreditCardsScreen(
    selectedCardId: String,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onShowMessage: (String) -> Unit,
) {
    var activeCardId by remember(selectedCardId) { mutableStateOf(selectedCardId) }
    val card = remember(activeCardId) {
        CatalogData.creditCards.firstOrNull { it.id == activeCardId } ?: CatalogData.creditCards.first()
    }
    var isUnlocking by remember(activeCardId) { mutableStateOf(true) }
    var applied by remember(activeCardId) { mutableStateOf(false) }
    var consentChecked by remember { mutableStateOf(true) }
    var showExitSheet by remember { mutableStateOf(false) }

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_sbi_select_black_card)
    } else null

    LaunchedEffect(activeCardId) {
        isUnlocking = true
        delay(850L)
        isUnlocking = false
    }

    androidx.activity.compose.BackHandler(enabled = !applied) {
        showExitSheet = true
    }

    Column(modifier = Modifier.fillMaxSize().background(SurfaceWhite).navigationBarsPadding()) {
        PhonePayyTopBar(
            title = "",
            onBack = { if (!applied) showExitSheet = true else onBack() },
            onHelp = onHelp,
        )

        if (isUnlocking) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                com.example.ui.components.PurplePillLoader(
                    title = "Unlocking card benefits for you",
                    subtitle = "Fetching pre-approved offers from ${card.issuer}",
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Switcher pills across all 4 cards
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        CatalogData.creditCards.forEach { offer ->
                            val sel = offer.id == card.id
                            Surface(
                                color = if (sel) Color(0xFF111827) else SurfaceMuted,
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { activeCardId = offer.id },
                            ) {
                                Text(
                                    text = when (offer.id) {
                                        "phonepayy_sbi" -> "SBI"
                                        "phonepayy_hdfc" -> "HDFC"
                                        "axis_neo" -> "Axis"
                                        else -> "Wish"
                                    },
                                    color = if (sel) Color.White else TextPrimary,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 8.dp),
                                )
                            }
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = card.name,
                                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = TextPrimary,
                            )
                            Text(
                                text = "Issued by ${card.issuer} • Digital approval",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                color = TextSecondary,
                            )
                        }
                        if (card.id == "wish_card") {
                            Surface(color = Color(0xFFDCFCE7), shape = RoundedCornerShape(10.dp)) {
                                Text(
                                    "100% Approval*",
                                    color = SuccessGreen,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))

                    // Realistic brushed metal card artwork + animated metallic sheen
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(206.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(22.dp)),
                    ) {
                        if (card.id == "phonepayy_sbi") {
                            AsyncImage(
                                model = R.drawable.img_sbi_select_black_card,
                                contentDescription = card.name,
                                placeholder = previewPainter,
                                error = previewPainter,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize(),
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.linearGradient(
                                            listOf(
                                                Color(card.cardColorHex),
                                                Color(card.accentHex).copy(alpha = 0.85f),
                                                Color(card.cardColorHex),
                                            ),
                                        ),
                                    ),
                            )
                        }
                        // Animated metallic sheen sweep
                        com.example.ui.components.CardMetallicSheen(modifier = Modifier.fillMaxSize())

                        Box(modifier = Modifier.fillMaxSize().padding(20.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth().align(Alignment.TopStart),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = card.issuer.uppercase(),
                                    color = Color.White,
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 1.4.sp,
                                    fontSize = 14.sp,
                                )
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF7C3AED).copy(alpha = 0.88f)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text("पे", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                                }
                            }

                            if (card.id != "phonepayy_sbi") {
                                Icon(
                                    Icons.Filled.CreditCard,
                                    contentDescription = null,
                                    tint = GoldAccent,
                                    modifier = Modifier.size(38.dp).align(Alignment.CenterStart),
                                )
                            }

                            Surface(
                                color = if (card.isFree) Color(0xFF16A34A) else GoldAccent,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.align(Alignment.BottomStart),
                            ) {
                                Text(
                                    text = when (card.id) {
                                        "phonepayy_sbi" -> "SELECT BLACK"
                                        "phonepayy_hdfc" -> "LIFETIME FREE"
                                        "wish_card" -> "CREDIT BUILDER"
                                        else -> "LIFETIME FREE"
                                    },
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (card.isFree) Color.White else Color.Black,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                            Text(
                                text = "RuPay",
                                color = Color.White,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 15.sp,
                                modifier = Modifier.align(Alignment.BottomEnd),
                            )
                        }
                    }
                }

                // Highlight green marquee-style strip for SBI Select Black
                if (card.id == "phonepayy_sbi") {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(Brush.horizontalGradient(listOf(Color(0xFF065F46), Color(0xFF16A34A), Color(0xFF065F46))))
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "★  100% JOINING FEE BACK AS VOUCHER  •  SAVE ₹80,000/YR*  ★",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.6.sp,
                                maxLines = 1,
                            )
                        }
                    }
                }

                // Benefits list
                items(card.benefits) { (title, sub) ->
                    Surface(
                        color = BackgroundSoft,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Box(
                                modifier = Modifier.size(40.dp).clip(CircleShape).background(BrandPurpleLight),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(22.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                                Text(sub, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                        }
                    }
                }

                // Fee comparison pill
                item {
                    Surface(
                        color = BrandPurpleLight,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text("Joining Fee: ${card.joiningFee}", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold))
                            Text(card.oldFee, style = MaterialTheme.typography.bodySmall.copy(textDecoration = TextDecoration.LineThrough), color = TextSecondary)
                            Text("Special offer", color = SuccessGreen, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                        }
                    }
                }

                // Consent checkbox
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { consentChecked = !consentChecked }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        androidx.compose.material3.Checkbox(
                            checked = consentChecked,
                            onCheckedChange = { consentChecked = it },
                        )
                        Text(
                            text = "I agree to share basic KYC details with ${card.issuer} for eligibility preview (demo flow).",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                        )
                    }
                }
            }

            Button(
                onClick = {
                    applied = true
                    onShowMessage("Demo eligibility request noted for ${card.name}")
                },
                enabled = consentChecked,
                colors = ButtonDefaults.buttonColors(containerColor = if (applied) SuccessGreen else BrandPurple),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp)
                    .height(54.dp)
                    .testTag("credit_card_apply_btn"),
            ) {
                Text(
                    text = if (applied) "Request Noted ✓" else "Apply Now",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                )
            }
        }
    }

    if (showExitSheet) {
        ModalBottomSheet(
            onDismissRequest = { showExitSheet = false },
            containerColor = SurfaceWhite,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 22.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Are you sure you want to exit?",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = TextPrimary,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Your pre-approved benefits on ${card.name} may not be reserved later.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(18.dp))
                Button(
                    onClick = { showExitSheet = false },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                ) {
                    Text("Continue Application", fontWeight = FontWeight.ExtraBold)
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        showExitSheet = false
                        onBack()
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                ) {
                    Text("Exit", color = TextPrimary, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun GenericServiceScreen(
    title: String,
    category: String,
    defaultAmount: Double,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    var consumerId by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf(defaultAmount.toInt().toString()) }
    val amount = amountText.toDoubleOrNull() ?: defaultAmount

    Column(modifier = Modifier.fillMaxSize().background(SurfaceWhite).navigationBarsPadding()) {
        PhonePayyTopBar(title = title, onBack = onBack, onHelp = onHelp)
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Surface(color = BrandPurpleLight, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(title, style = MaterialTheme.typography.titleLarge, color = BrandPurple)
                    Text("Instant confirmation • Zero convenience fee on UPI", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                }
            }
            OutlinedTextField(
                value = consumerId,
                onValueChange = { consumerId = it },
                label = { Text("Account / Consumer ID / Number") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = amountText,
                onValueChange = { amountText = it.filter { c -> c.isDigit() }.take(7) },
                label = { Text("Amount (₹)") },
                leadingIcon = { Text("₹", style = MaterialTheme.typography.titleLarge) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {
                    onStartPayment(
                        PaymentRequest(
                            title = title,
                            subtitle = if (consumerId.isNotBlank()) "ID: $consumerId" else title,
                            category = category,
                            recipientName = title,
                            recipientUpi = "${title.lowercase().filter { it.isLetterOrDigit() }.take(12)}@bharat",
                            initialAmount = amount,
                            amountEditable = true,
                        ),
                    )
                },
                colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().height(52.dp),
            ) {
                Text("Proceed to Pay ${UpiUtils.formatInr(amount)}", fontWeight = FontWeight.Bold)
            }
        }
    }
}
