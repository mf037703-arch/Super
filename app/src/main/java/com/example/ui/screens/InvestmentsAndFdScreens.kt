package com.example.ui.screens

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.UpiUtils
import com.example.ui.PaymentRequest
import com.example.ui.components.AnimatedSparklineChart
import com.example.ui.components.PhonePayyTopBar
import com.example.ui.components.TrustedFooterBadge
import com.example.ui.components.bouncyPress
import com.example.ui.theme.BackgroundSoft
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun MutualFundsHubScreen(
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onLoansMf: () -> Unit,
    onGoldSavings: (String, String) -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
    onShowMessage: (String) -> Unit,
) {
    var selectedCategory by remember { mutableStateOf("Large Cap") }
    val categories = remember { listOf("Large Cap", "Mid Cap", "Small Cap", "Flexi Cap", "ELSS Tax Saver", "Index Funds") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundSoft)
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(title = "Mutual Funds", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Build your portfolio dark hero banner
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    shadowElevation = 3.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(Color(0xFF0A2472), Color(0xFF1E1B4B), Color(0xFF4C1D95)),
                                ),
                            )
                            .padding(20.dp),
                    ) {
                        Column {
                            Surface(color = Color.White.copy(alpha = 0.16f), shape = RoundedCornerShape(20.dp)) {
                                Text(
                                    text = "Direct Mutual Funds • 0% Commission",
                                    color = Color(0xFFE0E7FF),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Build your wealth portfolio",
                                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = Color.White,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Start a Daily or Monthly SIP with as little as ₹10",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.8f),
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Button(
                                    onClick = {
                                        onStartPayment(
                                            PaymentRequest(
                                                title = "Daily SIP Investment",
                                                subtitle = "Mutual Fund Starter Basket (Demo)",
                                                category = "INVEST",
                                                recipientName = "PhonePayy Wealth",
                                                recipientUpi = "mf@phonepayy",
                                                initialAmount = 100.0,
                                                amountEditable = true,
                                            ),
                                        )
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.bouncyPress().testTag("mf_start_sip_btn"),
                                ) {
                                    Text("Start ₹100 SIP", color = Color(0xFF1E1B4B), fontWeight = FontWeight.ExtraBold)
                                }
                                Surface(
                                    color = Color.White.copy(alpha = 0.15f),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.clickable { onShowMessage("Sample NAV & historical returns for preview only") },
                                ) {
                                    Text(
                                        text = "Sample Data",
                                        color = Color.White,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Funds in Focus — HDFC card
            item {
                Text(
                    text = "Funds in Focus",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = TextPrimary,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    shadowElevation = 2.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onStartPayment(
                                PaymentRequest(
                                    title = "HDFC Mid-Cap Opportunities",
                                    subtitle = "Direct Plan • Growth (Sample Preview)",
                                    category = "INVEST",
                                    recipientName = "HDFC Mutual Fund",
                                    recipientUpi = "hdfcmf@phonepayy",
                                    initialAmount = 500.0,
                                    amountEditable = true,
                                ),
                            )
                        },
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFF004C8F)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text("HDFC", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "HDFC Mid-Cap Opportunities Fund",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text("Equity • Mid Cap • Very High Risk", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                            AnimatedSparklineChart(
                                points = listOf(140f, 152f, 148f, 165f, 179f, 192f),
                                color = SuccessGreen,
                                modifier = Modifier.size(width = 58.dp, height = 30.dp),
                            )
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        HorizontalDivider(color = DividerSubtle)
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            MetricMini("3Y Returns*", "26.4% p.a.", SuccessGreen)
                            MetricMini("Min. SIP", "₹100", TextPrimary)
                            MetricMini("Fund Size", "₹74,210 Cr", TextPrimary)
                            MetricMini("Rating", "★★★★★", Color(0xFFD97706))
                        }
                    }
                }
            }

            // CRISP categories
            item {
                Surface(color = SurfaceWhite, shape = RoundedCornerShape(18.dp), shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "CRISP Curated Picks",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = TextPrimary,
                        )
                        Text(
                            text = "Quick goal-based buckets for every investor",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            CrispMiniTile("Conservative", "Low risk", Color(0xFF0284C7), Icons.Filled.Security, Modifier.weight(1f)) {
                                onShowMessage("Showing Conservative Debt & Liquid funds (demo)")
                            }
                            CrispMiniTile("Growth", "Long term", SuccessGreen, Icons.Filled.TrendingUp, Modifier.weight(1f)) {
                                onShowMessage("Showing Growth Equity SIP funds (demo)")
                            }
                            CrispMiniTile("Tax Saver", "Sec 80C", BrandPurple, Icons.Filled.Verified, Modifier.weight(1f)) {
                                onShowMessage("Showing ELSS Tax Saver funds (demo)")
                            }
                        }
                    }
                }
            }

            // Gold & Silver funds
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Surface(
                        color = Color(0xFFFFFBEB),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, Color(0xFFFDE68A), RoundedCornerShape(16.dp))
                            .clickable { onGoldSavings("GOLD", "BUY") },
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Icon(Icons.Filled.Savings, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Gold Funds", fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            Text("Track 24K Gold price", fontSize = 12.sp, color = TextSecondary)
                        }
                    }
                    Surface(
                        color = Color(0xFFF1F5F9),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(16.dp))
                            .clickable { onGoldSavings("SILVER", "BUY") },
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = Color(0xFF475569), modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Silver Funds", fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            Text("Diversify with silver", fontSize = 12.sp, color = TextSecondary)
                        }
                    }
                }
            }

            // Loan against Mutual Funds banner
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().clickable(onClick = onLoansMf),
                ) {
                    Row(
                        modifier = Modifier
                            .background(Brush.horizontalGradient(listOf(Color(0xFF312E81), Color(0xFF5B21B6))))
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Loan against Mutual Funds", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                            Text("Keep earning returns • Rates from 10% p.a.", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                        }
                        Box(
                            modifier = Modifier.size(34.dp).clip(CircleShape).background(Color.White),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color(0xFF312E81), modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            // Equity category chips
            item {
                Text(
                    text = "Explore Equity Categories",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = TextPrimary,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    categories.forEach { cat ->
                        val active = selectedCategory == cat
                        Surface(
                            color = if (active) BrandPurple else SurfaceWhite,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .border(1.dp, if (active) BrandPurple else DividerSubtle, RoundedCornerShape(20.dp))
                                .clickable { selectedCategory = cat },
                        ) {
                            Text(
                                text = cat,
                                color = if (active) Color.White else TextPrimary,
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                val sampleFunds = remember(selectedCategory) {
                    listOf(
                        Triple("Parag Parikh $selectedCategory", "22.8% 3Y*", "₹100 Min"),
                        Triple("Nippon India $selectedCategory", "25.1% 3Y*", "₹100 Min"),
                        Triple("SBI $selectedCategory Fund", "19.4% 3Y*", "₹500 Min"),
                    )
                }
                Surface(color = SurfaceWhite, shape = RoundedCornerShape(16.dp), shadowElevation = 1.dp) {
                    Column {
                        sampleFunds.forEachIndexed { idx, (name, ret, min) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onStartPayment(
                                            PaymentRequest(
                                                title = name,
                                                subtitle = "Sample fund preview • $ret",
                                                category = "INVEST",
                                                recipientName = name,
                                                recipientUpi = "mf@phonepayy",
                                                initialAmount = 500.0,
                                                amountEditable = true,
                                            ),
                                        )
                                    }
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Box(
                                    modifier = Modifier.size(38.dp).clip(CircleShape).background(BrandPurpleLight),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(Icons.Filled.ShowChart, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(20.dp))
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(name, fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 14.sp)
                                    Text(min, color = TextSecondary, fontSize = 12.sp)
                                }
                                Text(ret, color = SuccessGreen, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                            }
                            if (idx != sampleFunds.lastIndex) HorizontalDivider(color = DividerSubtle)
                        }
                    }
                }
            }

            // Knowledge Hub
            item {
                KnowledgeHubSection(
                    items = listOf(
                        "What is SIP & compounding?" to "Invest small amounts regularly to average market highs and lows.",
                        "Direct vs Regular Plans" to "Direct plans have lower expense ratios with zero distributor fee.",
                        "How to pick a Low-Risk Fund" to "Match investment horizon with fund volatility and category.",
                    ),
                    onTap = onShowMessage,
                )
            }

            item {
                TrustedFooterBadge(
                    title = "Illustrative Market Preview",
                    subtitle = "Live NAVs, KYC & BSE StarMF orders require live broker integration.",
                )
            }
        }
    }
}

@Composable
fun FdAndRdHubScreen(
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
    onShowMessage: (String) -> Unit,
) {
    var depositAmount by remember { mutableFloatStateOf(25000f) }
    var selectedMonths by remember { mutableIntStateOf(12) }
    val rate = when (selectedMonths) {
        6 -> 7.15
        12 -> 7.85
        24 -> 8.25
        else -> 8.0
    }
    val maturity = remember(depositAmount, selectedMonths, rate) {
        depositAmount.toDouble() * (1.0 + (rate / 100.0) * (selectedMonths / 12.0))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundSoft)
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(title = "Deposits & Savings", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Hero card 8.25%
            item {
                Surface(shape = RoundedCornerShape(22.dp), shadowElevation = 3.dp, modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .background(Brush.linearGradient(listOf(Color(0xFF064E3B), Color(0xFF0F766E))))
                            .padding(20.dp),
                    ) {
                        Text(
                            text = "Earn up to 8.25% returns*",
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = Color.White,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Book Fixed Deposits & Daily RDs without opening a new bank account",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f),
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TrustChip("Insured up to\n₹5 Lakh", Modifier.weight(1f))
                            TrustChip("Instant\nWithdrawal", Modifier.weight(1f))
                            TrustChip("Zero\nPaperwork", Modifier.weight(1f))
                        }
                    }
                }
            }

            // FD & Daily RD dual cards
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(18.dp),
                        shadowElevation = 2.dp,
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                onStartPayment(
                                    PaymentRequest(
                                        title = "Fixed Deposit Booking",
                                        subtitle = "Up to 8.25% p.a. • Demo booking",
                                        category = "INVEST",
                                        recipientName = "PhonePayy FD",
                                        recipientUpi = "fd@phonepayy",
                                        initialAmount = depositAmount.toDouble(),
                                        amountEditable = true,
                                    ),
                                )
                            },
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Surface(color = Color(0xFFDCFCE7), shape = RoundedCornerShape(8.dp)) {
                                Text("Best rate", color = SuccessGreen, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Icon(Icons.Filled.AccountBalance, contentDescription = null, tint = Color(0xFF00897B), modifier = Modifier.size(32.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Fixed Deposit", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                            Text("Up to 8.25% p.a.", color = SuccessGreen, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(18.dp),
                        shadowElevation = 2.dp,
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                onStartPayment(
                                    PaymentRequest(
                                        title = "Daily RD Deposit",
                                        subtitle = "Auto-save starting ₹100/day (Demo)",
                                        category = "INVEST",
                                        recipientName = "PhonePayy Daily RD",
                                        recipientUpi = "rd@phonepayy",
                                        initialAmount = 100.0,
                                        amountEditable = true,
                                    ),
                                )
                            },
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Surface(color = BrandPurpleLight, shape = RoundedCornerShape(8.dp)) {
                                Text("Start ₹100", color = BrandPurple, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Icon(Icons.Filled.CalendarToday, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(32.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Daily RD", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                            Text("Flexible saving", color = BrandPurple, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                }
            }

            // Returns calculator
            item {
                Surface(color = SurfaceWhite, shape = RoundedCornerShape(18.dp), shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Estimate FD Returns", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("Deposit Amount", color = TextSecondary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                            Text(UpiUtils.formatInr(depositAmount.toDouble()), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                        }
                        Slider(
                            value = depositAmount,
                            onValueChange = { depositAmount = it },
                            valueRange = 5000f..500000f,
                            colors = SliderDefaults.colors(thumbColor = Color(0xFF00897B), activeTrackColor = Color(0xFF00897B)),
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(6, 12, 24, 36).forEach { m ->
                                val active = selectedMonths == m
                                Surface(
                                    color = if (active) Color(0xFF00897B) else SurfaceMuted,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.weight(1f).clickable { selectedMonths = m },
                                ) {
                                    Text(
                                        text = "${m}M",
                                        color = if (active) Color.White else TextPrimary,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(vertical = 8.dp),
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Surface(color = Color(0xFFECFDF5), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column {
                                    Text("Estimated Maturity ($rate% p.a.*)", fontSize = 12.sp, color = Color(0xFF065F46), fontWeight = FontWeight.SemiBold)
                                    Text(UpiUtils.formatInr(maturity), style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold), color = SuccessGreen)
                                }
                                Button(
                                    onClick = {
                                        onStartPayment(
                                            PaymentRequest(
                                                title = "Fixed Deposit (${selectedMonths}M)",
                                                subtitle = "Indicative rate $rate% p.a.",
                                                category = "INVEST",
                                                recipientName = "PhonePayy FD",
                                                recipientUpi = "fd@phonepayy",
                                                initialAmount = depositAmount.toDouble(),
                                                amountEditable = false,
                                            ),
                                        )
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00897B)),
                                    shape = RoundedCornerShape(12.dp),
                                ) { Text("Book FD", fontWeight = FontWeight.Bold) }
                            }
                        }
                    }
                }
            }

            item {
                Text("Trusted Providers", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf("Bajaj Finserv" to "8.25%", "Shriram FD" to "8.10%", "Utkarsh SFB" to "8.00%").forEach { (bank, r) ->
                        Surface(
                            color = SurfaceWhite,
                            shape = RoundedCornerShape(14.dp),
                            shadowElevation = 1.dp,
                            modifier = Modifier.weight(1f).clickable { onShowMessage("$bank FD offers up to $r p.a. (indicative)") },
                        ) {
                            Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(bank, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(r, color = SuccessGreen, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                                Text("p.a.*", color = TextSecondary, fontSize = 10.sp)
                            }
                        }
                    }
                }
            }

            item {
                KnowledgeHubSection(
                    items = listOf(
                        "DICGC Insurance up to ₹5 Lakh" to "Eligible bank deposits are protected under RBI/DICGC guidelines.",
                        "How Daily RD helps you save" to "Tiny automated daily deposits build discipline without straining monthly cashflow.",
                    ),
                    onTap = onShowMessage,
                )
            }

            item {
                TrustedFooterBadge(
                    title = "Indicative Demo Rates",
                    subtitle = "Actual FD/RD booking & interest rates depend on partner bank terms.",
                    accent = Color(0xFF00897B),
                )
            }
        }
    }
}

@Composable
private fun TrustChip(text: String, modifier: Modifier) {
    Surface(
        color = Color.White.copy(alpha = 0.14f),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier,
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            lineHeight = 14.sp,
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp),
        )
    }
}

@Composable
private fun MetricMini(label: String, value: String, valueColor: Color) {
    Column {
        Text(label, fontSize = 11.sp, color = TextSecondary, fontWeight = FontWeight.Medium)
        Text(value, fontSize = 13.sp, color = valueColor, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
private fun CrispMiniTile(
    title: String,
    subtitle: String,
    tint: Color,
    icon: ImageVector,
    modifier: Modifier,
    onClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(tint.copy(alpha = 0.08f))
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(26.dp))
        Spacer(modifier = Modifier.height(6.dp))
        Text(title, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary, maxLines = 1)
        Text(subtitle, fontSize = 10.sp, color = TextSecondary, maxLines = 1)
    }
}

@Composable
private fun KnowledgeHubSection(
    items: List<Pair<String, String>>,
    onTap: (String) -> Unit,
) {
    Surface(color = SurfaceWhite, shape = RoundedCornerShape(18.dp), shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Book, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Knowledge Hub", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
            }
            Spacer(modifier = Modifier.height(10.dp))
            items.forEachIndexed { idx, (q, a) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onTap(a) }
                        .padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(q, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TextPrimary)
                        Text(a, fontSize = 12.sp, color = TextSecondary, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = TextSecondary)
                }
                if (idx != items.lastIndex) HorizontalDivider(color = DividerSubtle)
            }
        }
    }
}
