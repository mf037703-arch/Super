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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoldSavingsScreen(
    initialMetal: String,
    profile: UserProfileEntity,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    var metal by remember { mutableStateOf(initialMetal) }
    var amountText by remember { mutableStateOf("30") }
    var showUpsellSheet by remember { mutableStateOf(false) }
    val amount = amountText.toDoubleOrNull() ?: 30.0
    val ratePerGram = if (metal == "GOLD") 8420.0 else 98.0
    val grams = amount / ratePerGram
    val previewPainter = if (LocalInspectionMode.current) painterResource(R.drawable.img_gold_vault_banner) else null

    Column(modifier = Modifier.fillMaxSize().background(SurfaceWhite).navigationBarsPadding()) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp, backgroundColor = GoldCream)
        LazyColumn(modifier = Modifier.weight(1f)) {
            item {
                Box(modifier = Modifier.fillMaxWidth().background(GoldCream).padding(horizontal = 20.dp, vertical = 10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1.1f)) {
                            Text(
                                text = if (metal == "GOLD") "Save Daily\nin Gold" else "Save Daily\nin Silver",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color(0xFF5D4010),
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("✦ Savings in ${if (metal == "GOLD") "24K Gold" else "999 Silver"}", style = MaterialTheme.typography.bodySmall, color = Color(0xFF5D4010))
                            Text("✦ Pause or stop anytime", style = MaterialTheme.typography.bodySmall, color = Color(0xFF5D4010))
                            Text("✦ Stored in secure lockers", style = MaterialTheme.typography.bodySmall, color = Color(0xFF5D4010))
                        }
                        AsyncImage(
                            model = R.drawable.img_gold_vault_banner,
                            contentDescription = "Gold vault",
                            placeholder = previewPainter,
                            error = previewPainter,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.weight(1f).height(130.dp).clip(RoundedCornerShape(16.dp)),
                        )
                    }
                }
            }
            item {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("GOLD" to "24K Gold", "SILVER" to "999 Silver").forEach { (key, label) ->
                            val selected = metal == key
                            Surface(
                                color = if (selected) BrandPurple else SurfaceMuted,
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier.clickable { metal = key },
                            ) {
                                Text(label, color = if (selected) Color.White else TextPrimary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
                            }
                        }
                    }
                    Text("Amount to save daily", style = MaterialTheme.typography.titleMedium)
                    OutlinedTextField(
                        value = amountText,
                        onValueChange = { amountText = it.filter { c -> c.isDigit() }.take(6) },
                        leadingIcon = { Text("₹", style = MaterialTheme.typography.headlineSmall) },
                        textStyle = MaterialTheme.typography.headlineMedium,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        listOf(10, 30, 50, 100).forEach { chip ->
                            val selected = amountText == chip.toString()
                            Surface(
                                color = if (selected) BrandPurpleLight else SurfaceWhite,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .border(1.dp, if (selected) BrandPurple else DividerSubtle, RoundedCornerShape(10.dp))
                                    .clickable { amountText = chip.toString() },
                            ) {
                                Text("₹$chip", fontWeight = FontWeight.Bold, color = if (selected) BrandPurple else TextPrimary, modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp))
                            }
                        }
                    }
                    Surface(color = BackgroundSoft, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("Your Vault Balance", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            Text(
                                "Gold: ${String.format("%.4f", profile.goldGrams)} g   •   Silver: ${String.format("%.3f", profile.silverGrams)} g",
                                style = MaterialTheme.typography.titleSmall,
                                color = TextPrimary,
                            )
                        }
                    }
                    Surface(color = Color(0xFFECFDF5), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                        Text(
                            "3 Crore+ Indians save in Gold, Silver & Platinum on PhonePayy",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                            color = SuccessGreen,
                            modifier = Modifier.padding(12.dp),
                        )
                    }
                }
            }
        }
        Surface(color = SurfaceWhite, shadowElevation = 8.dp) {
            Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(UpiUtils.formatInr(amount), style = MaterialTheme.typography.titleLarge)
                    Text("${String.format("%.4f", grams)} g $metal", style = MaterialTheme.typography.labelSmall, color = BrandPurple)
                }
                Button(
                    onClick = {
                        if (metal == "GOLD" && !showUpsellSheet) showUpsellSheet = true else {
                            onStartPayment(
                                PaymentRequest(
                                    title = "Save in $metal",
                                    subtitle = "${String.format("%.4f", grams)} g $metal vault deposit",
                                    category = metal,
                                    recipientName = "PhonePayy $metal Vault",
                                    recipientUpi = "vault@phonepayy",
                                    initialAmount = amount,
                                    amountEditable = false,
                                    metalGramsDelta = grams,
                                ),
                            )
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.height(50.dp),
                ) { Text("Continue Setup") }
            }
        }
    }

    if (showUpsellSheet) {
        ModalBottomSheet(onDismissRequest = { showUpsellSheet = false }) {
            Column(modifier = Modifier.padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Filled.Savings, contentDescription = null, tint = Color(0xFF64748B), modifier = Modifier.size(56.dp))
                Spacer(modifier = Modifier.height(10.dp))
                Text("Try saving in Silver instead!", style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("• 999 pure silver saved automatically", style = MaterialTheme.typography.bodyMedium)
                    Text("• Withdraw savings anytime, no lock-in", style = MaterialTheme.typography.bodyMedium)
                    Text("• Pause or stop savings anytime", style = MaterialTheme.typography.bodyMedium)
                }
                Spacer(modifier = Modifier.height(18.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = {
                            showUpsellSheet = false
                            onStartPayment(
                                PaymentRequest(
                                    title = "Buy 24K Gold",
                                    subtitle = "${String.format("%.4f", grams)} g 24K Gold",
                                    category = "GOLD",
                                    recipientName = "PhonePayy Gold Vault",
                                    recipientUpi = "gold@phonepayy",
                                    initialAmount = amount,
                                    amountEditable = false,
                                    metalGramsDelta = grams,
                                ),
                            )
                        },
                        modifier = Modifier.weight(1f),
                    ) { Text("Buy Gold") }
                    Button(
                        onClick = {
                            metal = "SILVER"
                            showUpsellSheet = false
                            val sg = amount / 98.0
                            onStartPayment(
                                PaymentRequest(
                                    title = "Buy 999 Silver",
                                    subtitle = "${String.format("%.3f", sg)} g Silver",
                                    category = "SILVER",
                                    recipientName = "PhonePayy Silver Vault",
                                    recipientUpi = "silver@phonepayy",
                                    initialAmount = amount,
                                    amountEditable = false,
                                    metalGramsDelta = sg,
                                ),
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                        modifier = Modifier.weight(1f),
                    ) { Text("Continue Silver") }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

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

@Composable
fun CreditCardsScreen(
    selectedCardId: String,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onShowMessage: (String) -> Unit,
) {
    val card = CatalogData.creditCards.firstOrNull { it.id == selectedCardId } ?: CatalogData.creditCards.first()
    var applied by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(SurfaceWhite).navigationBarsPadding()) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp)
        LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Text(card.name, style = MaterialTheme.typography.headlineMedium)
                Text("Issued by ${card.issuer} • Great offers on spends", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(modifier = Modifier.height(14.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Brush.linearGradient(listOf(Color(card.cardColorHex), Color(card.accentHex).copy(alpha = 0.85f))))
                        .padding(20.dp),
                ) {
                    Text(card.issuer.uppercase(), color = Color.White, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                    Icon(Icons.Filled.CreditCard, contentDescription = null, tint = Color.White.copy(alpha = 0.9f), modifier = Modifier.size(40.dp).align(Alignment.CenterStart))
                    Surface(color = GoldAccent, shape = RoundedCornerShape(8.dp), modifier = Modifier.align(Alignment.BottomStart)) {
                        Text(if (card.isFree) "LIFETIME FREE" else "SELECT BLACK", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Color.Black, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
                    }
                    Text("RuPay", color = Color.White, fontWeight = FontWeight.ExtraBold, modifier = Modifier.align(Alignment.BottomEnd))
                }
            }
            items(card.benefits) { (title, sub) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(42.dp).clip(CircleShape).background(BrandPurpleLight), contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = SuccessGreen)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(title, style = MaterialTheme.typography.titleSmall)
                        Text(sub, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
            }
            item {
                Surface(color = BrandPurpleLight, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Joining Fee: ${card.joiningFee}", style = MaterialTheme.typography.titleSmall)
                        Text(card.oldFee, style = MaterialTheme.typography.bodySmall.copy(textDecoration = TextDecoration.LineThrough), color = TextSecondary)
                        Text("100% off", color = SuccessGreen, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
        Button(
            onClick = {
                applied = true
                onShowMessage("Application submitted for ${card.name}!")
            },
            colors = ButtonDefaults.buttonColors(containerColor = if (applied) SuccessGreen else BrandPurple),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth().padding(16.dp).height(52.dp),
        ) {
            Text(if (applied) "Application Submitted ✓" else "Apply Now", style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
fun TravelScreen(
    initialMode: String,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onShowMessage: (String) -> Unit,
) {
    val context = LocalContext.current
    var mode by remember { mutableStateOf(initialMode) }
    var tripType by remember { mutableStateOf("One way") }
    var fromCity by remember { mutableStateOf("Lucknow (LKO)") }
    var toCity by remember { mutableStateOf("Mumbai (BOM)") }
    var womenBooking by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(SurfaceWhite).navigationBarsPadding()) {
        PhonePayyTopBar(
            title = when (mode) {
                "BUS" -> "Bus Tickets"
                "TRAIN" -> "Train Tickets"
                "HOTEL" -> "Hotels"
                else -> "Flights"
            },
            onBack = onBack,
            onHelp = onHelp,
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf("FLIGHTS" to Icons.Filled.Flight, "BUS" to Icons.Filled.DirectionsBus, "TRAIN" to Icons.Filled.Train, "HOTEL" to Icons.Filled.Hotel).forEach { (k, ic) ->
                Surface(
                    color = if (mode == k) BrandPurple else SurfaceMuted,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f).height(46.dp).clickable { mode = k },
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(ic, contentDescription = k, tint = if (mode == k) Color.White else TextPrimary)
                    }
                }
            }
        }
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            if (mode == "BUS") {
                Surface(color = Color(0xFFFFF1F2), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("Get 10% off - upto ₹300", style = MaterialTheme.typography.titleSmall, color = Color(0xFF881337))
                            Text("Code: PP300", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        OutlinedButton(onClick = { UpiUtils.copyToClipboard(context, "Coupon code", "PP300") }) {
                            Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("PP300")
                        }
                    }
                }
            } else if (mode == "FLIGHTS") {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("One way", "Roundtrip", "Multicity").forEach { t ->
                        Surface(
                            color = if (tripType == t) Color(0xFF1976D2) else SurfaceMuted,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f).clickable { tripType = t },
                        ) {
                            Box(modifier = Modifier.padding(vertical = 10.dp), contentAlignment = Alignment.Center) {
                                Text(t, color = if (tripType == t) Color.White else TextPrimary, style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            }

            OutlinedTextField(value = fromCity, onValueChange = { fromCity = it }, label = { Text("From") }, modifier = Modifier.fillMaxWidth())
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                OutlinedTextField(value = toCity, onValueChange = { toCity = it }, label = { Text("To") }, modifier = Modifier.fillMaxWidth())
                IconButton(
                    onClick = {
                        val tmp = fromCity
                        fromCity = toCity
                        toCity = tmp
                    },
                ) {
                    Icon(Icons.Filled.SwapHoriz, contentDescription = "Swap cities", tint = BrandPurple)
                }
            }
            if (mode == "BUS") {
                Surface(color = BackgroundSoft, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Booking for women", style = MaterialTheme.typography.titleSmall)
                        Switch(checked = womenBooking, onCheckedChange = { womenBooking = it })
                    }
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = { onShowMessage("Searching $mode from $fromCity to $toCity...") },
                colors = ButtonDefaults.buttonColors(containerColor = if (mode == "FLIGHTS") Color(0xFFE65100) else BrandPurple),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().height(52.dp),
            ) {
                Text(if (mode == "FLIGHTS") "SEARCH FLIGHTS" else "Search ${mode.lowercase().replaceFirstChar { it.uppercase() }}", fontWeight = FontWeight.Bold)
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
