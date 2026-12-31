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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CallMade
import androidx.compose.material.icons.filled.CallReceived
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ArrowCircleDown
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AlertEntity
import com.example.data.TransactionEntity
import com.example.data.UpiUtils
import com.example.ui.theme.BackgroundSoft
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenBg
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.WarningAmber

private data class SearchEntry(val label: String, val subtitle: String, val icon: ImageVector, val action: () -> Unit)

@Composable
fun SearchScreen(
    onHelp: () -> Unit,
    onMobileRecharge: () -> Unit,
    onGooglePlay: () -> Unit,
    onLoans: (String) -> Unit,
    onAddBank: () -> Unit,
    onCheckBalance: () -> Unit,
    onToMobile: () -> Unit,
    onTravel: (String) -> Unit,
    onCreditCards: () -> Unit,
    onGoldSavings: () -> Unit,
) {
    var query by remember { mutableStateOf("") }
    val allEntries = remember {
        listOf(
            SearchEntry("Mobile Recharge", "Prepaid plans & data packs", Icons.Filled.PhoneAndroid, onMobileRecharge),
            SearchEntry("Google Play Redeem Code", "Instant code & Play Store redeem", Icons.Filled.PlayArrow, onGooglePlay),
            SearchEntry("To Mobile Number", "Pay any phone number instantly", Icons.Filled.PhoneAndroid, onToMobile),
            SearchEntry("Add Bank Account", "Link SBI, HDFC, PNB, Kotak & more", Icons.Filled.AccountBalance, onAddBank),
            SearchEntry("Check Balance", "Bank, Wallet, UPI Lite balance", Icons.Filled.Money, onCheckBalance),
            SearchEntry("Credit Score", "Check CIBIL score for free", Icons.Filled.Speed) { onLoans("CREDIT_SCORE") },
            SearchEntry("Personal Loan", "Instant offers up to ₹7 Lakhs", Icons.Filled.Money) { onLoans("PERSONAL") },
            SearchEntry("FASTag Recharge", "Vehicle toll recharge", Icons.Filled.DirectionsCar, onMobileRecharge),
            SearchEntry("Daily Gold Savings", "Save daily in 24K Gold", Icons.Filled.Savings, onGoldSavings),
            SearchEntry("Flight Tickets", "One way, Roundtrip & Multicity", Icons.Filled.LocalOffer) { onTravel("FLIGHTS") },
            SearchEntry("Bus Tickets", "Flat 10% off with PP300", Icons.Filled.DirectionsCar) { onTravel("BUS") },
            SearchEntry("Credit Cards", "Axis NEO RuPay & SBI Card", Icons.Filled.CreditCard, onCreditCards),
        )
    }
    val filtered = remember(query) {
        if (query.isBlank()) allEntries else allEntries.filter {
            it.label.contains(query, ignoreCase = true) || it.subtitle.contains(query, ignoreCase = true)
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .statusBarsPadding(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Search", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
                IconButton(onClick = onHelp) {
                    Icon(Icons.Outlined.HelpOutline, contentDescription = stringResource(R.string.cd_help))
                }
            }
        }
        item {
            val glowBrush = com.example.ui.components.animatedAiGlowBrush()
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Ask PhonePayy AI or search services...", fontWeight = FontWeight.SemiBold) },
                leadingIcon = {
                    Icon(
                        Icons.Filled.Star,
                        contentDescription = null,
                        tint = BrandPurple,
                        modifier = Modifier.size(20.dp),
                    )
                },
                trailingIcon = {
                    IconButton(onClick = { query = "Recharge" }) {
                        Icon(
                            Icons.Filled.Search,
                            contentDescription = "Quick search",
                            tint = BrandPurple,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(28.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SurfaceWhite,
                    unfocusedContainerColor = SurfaceWhite,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(width = 1.8.dp, brush = glowBrush, shape = RoundedCornerShape(28.dp))
                    .clip(RoundedCornerShape(28.dp))
                    .testTag("search_input"),
            )
        }
        item {
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                listOf("Google Play", "Credit Score", "Mobile Recharge", "Add Bank", "Gold", "Flight", "Loan").forEach { chip ->
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .border(1.dp, DividerSubtle, RoundedCornerShape(20.dp))
                            .clickable { query = chip },
                    ) {
                        Text(
                            chip,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = TextPrimary,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        )
                    }
                }
            }
        }
        item {
            Text("Popular", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                PopularSearchIcon("Credit\nScore", Icons.Filled.Speed, Color(0xFF0284C7)) { onLoans("CREDIT_SCORE") }
                PopularSearchIcon("Mobile\nRecharge", Icons.Filled.PhoneAndroid, BrandPurple, onMobileRecharge)
                PopularSearchIcon("Play\nCode", Icons.Filled.PlayArrow, SuccessGreen, onGooglePlay)
                PopularSearchIcon("Add\nBank", Icons.Filled.AccountBalance, Color(0xFFE65100), onAddBank)
            }
        }
        item {
            Text(
                if (query.isBlank()) "All Services" else "Matches (${filtered.size})",
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
            )
        }
        items(filtered) { item ->
            Surface(
                color = BackgroundSoft,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = item.action),
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(BrandPurpleLight),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(item.icon, contentDescription = null, tint = BrandPurple)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(item.label, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text(item.subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun PopularSearchIcon(label: String, icon: ImageVector, color: Color, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .width(78.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceMuted),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, contentDescription = label, tint = color, modifier = Modifier.size(28.dp))
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(label, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), textAlign = TextAlign.Center, color = TextPrimary)
    }
}

@Composable
fun AlertsScreen(
    alerts: List<AlertEntity>,
    onHelp: () -> Unit,
    onMarkAllRead: () -> Unit,
    onOpenOffers: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .statusBarsPadding(),
        contentPadding = PaddingValues(bottom = 24.dp),
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Alerts", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (alerts.any { !it.isRead }) {
                        Text(
                            "Mark read",
                            color = BrandPurple,
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier
                                .clickable(onClick = onMarkAllRead)
                                .padding(horizontal = 8.dp),
                        )
                    }
                    IconButton(onClick = onHelp) {
                        Icon(Icons.Outlined.HelpOutline, contentDescription = stringResource(R.string.cd_help))
                    }
                }
            }
        }

        if (alerts.isEmpty()) {
            item {
                Text(
                    text = "YOU'RE ALL CAUGHT UP!",
                    style = MaterialTheme.typography.titleSmall.copy(letterSpacing = 1.5.sp),
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 44.dp),
                )
            }
        } else {
            items(alerts, key = { it.id }) { alert ->
                Surface(
                    color = if (alert.isRead) SurfaceWhite else BrandPurpleLight.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(
                                    when (alert.type) {
                                        "REDEEM" -> SuccessGreenBg
                                        "PAYMENT" -> BrandPurpleLight
                                        else -> Color(0xFFFFF8E1)
                                    },
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = when (alert.type) {
                                    "REDEEM" -> Icons.Filled.CardGiftcard
                                    "BANK" -> Icons.Filled.AccountBalance
                                    else -> Icons.Filled.Notifications
                                },
                                contentDescription = null,
                                tint = if (alert.type == "REDEEM") SuccessGreen else BrandPurple,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(alert.title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                            Text(alert.message, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(UpiUtils.formatTimestamp(alert.timestamp), style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        }
                    }
                }
                HorizontalDivider(color = DividerSubtle)
            }
        }

        // Curated offers section matching Alerts screenshot
        item {
            Spacer(modifier = Modifier.height(20.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(Color(0xFFFFF6ED), SurfaceWhite)))
                    .padding(horizontal = 16.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    "EXPLORE",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold),
                    color = Color(0xFFB45309),
                )
                Text(
                    "50+ curated offers",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = Color(0xFF9A3412),
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    CuratedOfferCard("Offers for you", "Exciting off...", Icons.Filled.CardGiftcard, Color(0xFF00BFA5), Modifier.weight(1f), onOpenOffers)
                    CuratedOfferCard("Most Popular", "Top picks to...", Icons.Filled.Star, WarningAmber, Modifier.weight(1f), onOpenOffers)
                    CuratedOfferCard("All Offers", "", Icons.AutoMirrored.Filled.ArrowForward, BrandPurple, Modifier.weight(1f), onOpenOffers)
                }
            }
        }
    }
}

@Composable
private fun CuratedOfferCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    tint: Color,
    modifier: Modifier,
    onClick: () -> Unit,
) {
    Surface(
        color = SurfaceWhite,
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 2.dp,
        modifier = modifier
            .height(130.dp)
            .clickable(onClick = onClick),
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(tint.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = null, tint = tint)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, style = MaterialTheme.typography.titleSmall, color = TextPrimary, textAlign = TextAlign.Center, maxLines = 1)
            if (subtitle.isNotBlank()) {
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
fun HistoryScreen(
    transactions: List<TransactionEntity>,
    onHelp: () -> Unit,
    onSendAgain: ((TransactionEntity) -> Unit)? = null,
) {
    val context = LocalContext.current
    var filter by remember { mutableStateOf("ALL") }
    var searchQuery by remember { mutableStateOf("") }
    var showFilterDialog by remember { mutableStateOf(false) }
    var selectedTx by remember { mutableStateOf<TransactionEntity?>(null) }

    val filtered = remember(transactions, filter, searchQuery) {
        transactions.filter { tx ->
            val catMatch = when (filter) {
                "ALL" -> true
                "REDEEM" -> tx.category == "REDEEM_CODE"
                "RECHARGE" -> tx.category == "RECHARGE" || tx.category == "BILL"
                "TRANSFER" -> tx.category == "TRANSFER"
                else -> true
            }
            val queryMatch = searchQuery.isBlank() ||
                tx.recipientName.contains(searchQuery, ignoreCase = true) ||
                tx.title.contains(searchQuery, ignoreCase = true) ||
                tx.recipientUpi.contains(searchQuery, ignoreCase = true)
            catMatch && queryMatch
        }
    }

    val groupedByMonth = remember(filtered) {
        filtered.groupBy { UpiUtils.formatMonthYear(it.timestamp) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .statusBarsPadding(),
    ) {
        // Help button top-right + History title + My Statements pill
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(top = 6.dp),
            horizontalArrangement = Arrangement.End,
        ) {
            IconButton(onClick = onHelp) {
                Icon(Icons.Outlined.HelpOutline, contentDescription = stringResource(R.string.cd_help), tint = TextPrimary)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "History",
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = TextPrimary,
            )
            Surface(
                color = SurfaceWhite,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .border(1.dp, Color(0xFFD5D7DC), RoundedCornerShape(24.dp))
                    .clip(RoundedCornerShape(24.dp))
                    .clickable {
                        val total = transactions.filter { it.isDebit }.sumOf { it.amount }
                        val summary = buildString {
                            appendLine("PhonePayy Account Statement")
                            appendLine("Total Transactions: ${transactions.size}")
                            appendLine("Total Spent: ${UpiUtils.formatInr(total, showDecimals = true)}")
                            transactions.take(15).forEach {
                                appendLine("• ${it.recipientName}: ${UpiUtils.formatInr(it.amount)} (${UpiUtils.formatShortDate(it.timestamp)})")
                            }
                        }
                        UpiUtils.shareText(context, "PhonePayy Statement", summary)
                    }
                    .testTag("history_statements_btn"),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowCircleDown,
                        contentDescription = null,
                        tint = TextPrimary,
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "My Statements",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Lavender-tinted rounded Search transactions bar with vertical divider + filter icon
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(52.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(Color(0xFFF3EFFB))
                .padding(start = 16.dp, end = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Filled.Search, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Box(modifier = Modifier.weight(1f)) {
                if (searchQuery.isEmpty()) {
                    Text(
                        text = "Search transactions",
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                        color = Color(0xFF9CA3AF),
                    )
                }
                androidx.compose.foundation.text.BasicTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    singleLine = true,
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = 16.sp, color = TextPrimary),
                    modifier = Modifier.fillMaxWidth().testTag("history_search_input"),
                )
            }
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(24.dp)
                    .background(Color(0xFFDCD8E6)),
            )
            IconButton(
                onClick = { showFilterDialog = true },
                modifier = Modifier.testTag("history_filter_btn"),
            ) {
                Icon(
                    imageVector = Icons.Filled.Tune,
                    contentDescription = "Filter transactions",
                    tint = if (filter != "ALL") BrandPurple else TextPrimary,
                    modifier = Modifier.size(20.dp),
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (filtered.isEmpty()) {
            val previewPainter = if (LocalInspectionMode.current) painterResource(R.drawable.img_empty_history) else null
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                AsyncImage(
                    model = R.drawable.img_empty_history,
                    contentDescription = "No transactions yet",
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(180.dp),
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    stringResource(R.string.empty_history_title),
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    stringResource(R.string.empty_history_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                )
            }
        } else {
            LazyColumn(contentPadding = PaddingValues(bottom = 24.dp)) {
                groupedByMonth.forEach { (monthLabel, monthTxs) ->
                    val monthTotal = monthTxs.filter { it.isDebit }.sumOf { it.amount }
                    item(key = "header_$monthLabel") {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFF7F7FA))
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = monthLabel,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color(0xFF4B5563),
                            )
                            Text(
                                text = "${UpiUtils.formatInr(monthTotal, showDecimals = monthTotal % 1.0 != 0.0)}  >",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color(0xFF4B5563),
                            )
                        }
                    }

                    items(monthTxs, key = { it.id }) { tx ->
                        val isProcessing = tx.status.equals("PROCESSING", ignoreCase = true)
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedTx = tx }
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color(0xFFF3F4F6)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = when {
                                            tx.category == "REDEEM_CODE" -> Icons.Filled.PlayArrow
                                            tx.isDebit -> Icons.Filled.CallMade
                                            else -> Icons.Filled.CallReceived
                                        },
                                        contentDescription = null,
                                        tint = if (tx.category == "REDEEM_CODE") SuccessGreen else TextPrimary,
                                        modifier = Modifier.size(22.dp),
                                    )
                                }
                                Spacer(modifier = Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (tx.isDebit) "Paid to" else "Received from",
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                        color = Color(0xFF6B7280),
                                    )
                                    Text(
                                        text = tx.recipientName,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = TextPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        text = UpiUtils.formatRelativeTime(tx.timestamp),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFF6B7280),
                                    )
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = UpiUtils.formatInr(tx.amount, showDecimals = tx.amount % 1.0 != 0.0),
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                        color = if (tx.isDebit) TextPrimary else SuccessGreen,
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    if (isProcessing) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text("Processing  ", style = MaterialTheme.typography.labelSmall, color = Color(0xFF6B7280))
                                            Icon(
                                                imageVector = Icons.Filled.Notifications,
                                                contentDescription = null,
                                                tint = Color(0xFFF59E0B),
                                                modifier = Modifier.size(14.dp),
                                            )
                                        }
                                    } else {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = if (tx.isDebit) "Debited from  " else "Credited to  ",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = Color(0xFF6B7280),
                                            )
                                            com.example.ui.components.BankLogoBadge(
                                                bankIdentifier = tx.bankUsed,
                                                size = 18.dp,
                                            )
                                        }
                                    }
                                }
                            }
                            if (!tx.redeemCode.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Surface(
                                    color = SuccessGreenBg,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = tx.redeemCode,
                                            style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMono),
                                            color = TextPrimary,
                                            modifier = Modifier.weight(1f),
                                        )
                                        Text(
                                            text = if (tx.storeType == "APP_STORE") "Copy" else "Redeem →",
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = SuccessGreen,
                                            modifier = Modifier.clickable {
                                                if (tx.storeType == "APP_STORE") {
                                                    UpiUtils.copyToClipboard(context, "App Store code", tx.redeemCode)
                                                } else {
                                                    UpiUtils.openGooglePlayRedeem(context, tx.redeemCode)
                                                }
                                            },
                                        )
                                    }
                                }
                            }
                        }
                        HorizontalDivider(color = Color(0xFFF3F4F6))
                    }
                }
            }
        }
    }

    if (showFilterDialog) {
        Dialog(onDismissRequest = { showFilterDialog = false }) {
            Surface(color = SurfaceWhite, shape = RoundedCornerShape(22.dp)) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Filter Transactions", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    Spacer(modifier = Modifier.height(12.dp))
                    listOf("ALL" to "All Transactions", "TRANSFER" to "Transfers", "RECHARGE" to "Recharges & Bills", "REDEEM" to "Redeem Codes").forEach { (key, label) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    filter = key
                                    showFilterDialog = false
                                }
                                .padding(vertical = 12.dp, horizontal = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(label, style = MaterialTheme.typography.titleSmall, color = if (filter == key) BrandPurple else TextPrimary)
                            if (filter == key) {
                                Text("Active", color = BrandPurple, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }

    selectedTx?.let { tx ->
        com.example.ui.components.TransactionDetailsDialog(
            tx = tx,
            onDismiss = { selectedTx = null },
            onSendAgain = onSendAgain,
        )
    }
}
