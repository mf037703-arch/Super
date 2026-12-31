package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CatalogData
import com.example.data.RedeemCodeEntity
import com.example.data.UpiUtils
import com.example.ui.PaymentRequest
import com.example.ui.components.BgmiEmblemIcon
import com.example.ui.components.ClashEmblemIcon
import com.example.ui.components.GeminiStarBadgeIcon
import com.example.ui.components.GoogleOneLogoIcon
import com.example.ui.components.GooglePlayTriangleIcon
import com.example.ui.components.PhonePayyTopBar
import com.example.ui.components.PokeBallIcon
import com.example.ui.theme.BackgroundSoft
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenBg
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun GooglePlayScreen(
    redeemCodes: List<RedeemCodeEntity>,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
    onMarkRedeemClicked: (Int) -> Unit,
) {
    val context = LocalContext.current
    var amountText by remember { mutableStateOf("160") }
    var selectedBonus by remember { mutableStateOf("") }
    var activeBanner by remember { mutableIntStateOf(0) }
    val amount = amountText.toDoubleOrNull() ?: 0.0
    val playCodes = remember(redeemCodes) { redeemCodes.filter { it.storeType == "GOOGLE_PLAY" } }

    val bannerOffers = remember {
        listOf(
            Triple("Get Flat ₹100 cashback", "when you purchase a", "Google Play Recharge Code."),
            Triple("Instant 16-digit Code", "delivered safely for", "Games, Apps & Subscriptions."),
            Triple("Zero Convenience Fee", "redeem directly on your", "Google Play Store Balance."),
        )
    }

    val startPlayPayment: () -> Unit = {
        if (amount >= 10.0) {
            onStartPayment(
                PaymentRequest(
                    title = "Google Play Redeem Code",
                    subtitle = if (selectedBonus.isNotBlank()) "Play Code + $selectedBonus" else "Instant Digital Code",
                    category = "REDEEM_CODE",
                    recipientName = "Google Play Recharge",
                    recipientUpi = "googleplay@phonepayy",
                    initialAmount = amount,
                    amountEditable = false,
                    isRedeemCode = true,
                    storeType = "GOOGLE_PLAY",
                    bonusLabel = selectedBonus,
                ),
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F1F8))
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(title = "Google Play", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Purple Cashback Promo Banner matching Screenshot_20261231-000130
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(176.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color(0xFF230842), Color(0xFF3F1378), Color(0xFF561D9E)),
                            ),
                        )
                        .clickable { activeBanner = (activeBanner + 1) % bannerOffers.size },
                ) {
                    // Decorative gold coins & sparkles
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height
                        drawCircle(color = Color(0xFFE9B97E), radius = 16.dp.toPx(), center = Offset(w * 0.67f, h * 0.14f))
                        drawCircle(color = Color(0xFFD9954B), radius = 11.dp.toPx(), center = Offset(w * 0.67f, h * 0.14f))
                        drawCircle(color = Color(0xFFF0B45A), radius = 12.dp.toPx(), center = Offset(w * 0.94f, h * 0.87f))
                        drawCircle(color = Color.White.copy(alpha = 0.25f), radius = 4.dp.toPx(), center = Offset(w * 0.93f, h * 0.24f))
                        drawCircle(color = Color(0xFFFDE047).copy(alpha = 0.55f), radius = 3.dp.toPx(), center = Offset(w * 0.63f, h * 0.78f))
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.Center,
                        ) {
                            AnimatedContent(
                                targetState = bannerOffers[activeBanner],
                                transitionSpec = { fadeIn(tween(220)) togetherWith fadeOut(tween(160)) },
                                label = "play_banner",
                            ) { (headline, sub, boldLine) ->
                                Column {
                                    Text(
                                        text = headline,
                                        color = Color.White,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        lineHeight = 22.sp,
                                    )
                                    Text(
                                        text = sub,
                                        color = Color.White.copy(alpha = 0.82f),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium,
                                    )
                                    Text(
                                        text = boldLine,
                                        color = Color.White,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                color = Color.White,
                                shape = RoundedCornerShape(18.dp),
                                modifier = Modifier.clickable { startPlayPayment() },
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = "Purchase now",
                                        color = Color(0xFF230842),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                    )
                                    Icon(
                                        Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                        contentDescription = null,
                                        tint = Color(0xFF230842),
                                        modifier = Modifier.size(14.dp),
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Google Play is a trademark of Google LLC.",
                                color = Color.White.copy(alpha = 0.55f),
                                fontSize = 8.sp,
                            )
                        }

                        // Right white rounded RECHARGE Google Play card matching screenshot
                        Surface(
                            color = Color.White,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .size(width = 104.dp, height = 108.dp)
                                .shadow(6.dp, RoundedCornerShape(16.dp)),
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize().padding(8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                            ) {
                                Text(
                                    text = "RECHARGE",
                                    color = Color(0xFF4B5563),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.4.sp,
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                GooglePlayTriangleIcon(size = 42.dp)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Google Play",
                                    color = Color(0xFF4B5563),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                        }
                    }

                    // Bottom carousel indicator pills
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        bannerOffers.indices.forEach { idx ->
                            val isAct = idx == activeBanner
                            Box(
                                modifier = Modifier
                                    .height(5.dp)
                                    .width(if (isAct) 18.dp else 5.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = if (isAct) 1f else 0.45f)),
                            )
                        }
                    }
                }
            }

            // Enter Amount Card matching Screenshot_20261231-000130
            item {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Enter Amount",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = TextPrimary,
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedTextField(
                            value = amountText,
                            onValueChange = { amountText = it.filter { c -> c.isDigit() }.take(6) },
                            leadingIcon = {
                                Text(
                                    "₹",
                                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = TextPrimary,
                                )
                            },
                            textStyle = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = Color(0xFF9CA3AF),
                                focusedBorderColor = BrandPurple,
                                unfocusedContainerColor = SurfaceWhite,
                                focusedContainerColor = SurfaceWhite,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("play_amount_input"),
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            listOf(40, 160, 800, 5000).forEach { chip ->
                                val selected = amountText == chip.toString()
                                Surface(
                                    color = if (selected) Color(0xFF0B6B2B) else SurfaceWhite,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(44.dp)
                                        .border(
                                            1.2.dp,
                                            if (selected) Color(0xFF0B6B2B) else Color(0xFF7C3AED),
                                            RoundedCornerShape(10.dp),
                                        )
                                        .clickable { amountText = chip.toString() }
                                        .testTag("play_chip_$chip"),
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "₹${if (chip >= 1000) "5,000" else chip}",
                                            color = if (selected) Color.White else Color(0xFF5F259F),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Add more value card with crisp brand icons
            item {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(vertical = 16.dp, horizontal = 14.dp)) {
                        Text(
                            text = "Add more value into your code and redeem",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = TextPrimary,
                            modifier = Modifier.padding(horizontal = 2.dp, vertical = 2.dp),
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        CatalogData.playAddons.forEachIndexed { idx, addon ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        val next = (amount.toInt() + addon.amount).coerceAtMost(50000)
                                        amountText = next.toString()
                                        selectedBonus = addon.title
                                    }
                                    .padding(vertical = 12.dp, horizontal = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                when (addon.title) {
                                    "BGMI" -> BgmiEmblemIcon(size = 48.dp)
                                    "Google One" -> GoogleOneLogoIcon(size = 48.dp)
                                    "Clash of Clans" -> ClashEmblemIcon(size = 48.dp)
                                    "Pokemon Go" -> PokeBallIcon(size = 48.dp)
                                    "Google Gemini" -> GeminiStarBadgeIcon(size = 48.dp)
                                    else -> Box(
                                        modifier = Modifier
                                            .size(48.dp)
                                            .clip(CircleShape)
                                            .background(Color(addon.colorHex)),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = addon.monogram,
                                            color = Color.White,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 18.sp,
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = addon.title,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                        color = TextPrimary,
                                    )
                                    Text(
                                        text = addon.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextSecondary,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Add ₹${addon.amount}",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                    color = BrandPurple,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp),
                                )
                            }
                            if (idx != CatalogData.playAddons.lastIndex) {
                                HorizontalDivider(color = DividerSubtle)
                            }
                        }
                    }
                }
            }

            // Saved generated redeem codes history
            if (playCodes.isNotEmpty()) {
                item {
                    Text(
                        "Your Generated Redeem Codes",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
                    )
                }
                items(playCodes, key = { it.id }) { item ->
                    Surface(
                        color = SuccessGreenBg,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, SuccessGreen, RoundedCornerShape(16.dp)),
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Google Play • ${UpiUtils.formatInr(item.amount)}", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = SuccessGreen)
                                Text(UpiUtils.formatShortDate(item.createdAt), style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                item.code,
                                style = MaterialTheme.typography.titleLarge.copy(fontFamily = JetBrainsMono, letterSpacing = 1.2.sp, fontWeight = FontWeight.ExtraBold),
                                color = TextPrimary,
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = { UpiUtils.copyToClipboard(context, "Redeem code", item.code) }) {
                                    Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Copy")
                                }
                                Button(
                                    onClick = {
                                        onMarkRedeemClicked(item.id)
                                        UpiUtils.openGooglePlayRedeem(context, item.code)
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                                ) {
                                    Icon(Icons.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Redeem on Play Store")
                                }
                            }
                        }
                    }
                }
            }
        }

        // Full-width bottom purple Proceed to Pay bar matching screenshot
        Button(
            onClick = startPlayPayment,
            enabled = amount >= 10.0,
            shape = RoundedCornerShape(0.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B21A8)),
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
                .testTag("play_proceed_pay_btn"),
        ) {
            Text(
                text = "Proceed to Pay ${UpiUtils.formatInr(amount)}",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = Color.White,
            )
        }
    }
}

@Composable
fun AppStoreScreen(
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    var amountText by remember { mutableStateOf("200") }
    val amount = amountText.toDoubleOrNull() ?: 0.0
    var expandedIdx by remember { mutableStateOf(-1) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(title = "App Store Code", onBack = onBack, onHelp = onHelp)
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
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
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    listOf(200, 1000, 2000, 5000).forEach { chip ->
                        Surface(
                            color = SurfaceWhite,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .border(1.2.dp, BrandPurple, RoundedCornerShape(10.dp))
                                .clickable { amountText = chip.toString() },
                        ) {
                            Text(
                                "₹$chip",
                                color = BrandPurple,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
                            )
                        }
                    }
                }
            }

            item {
                Text("Enjoy apps, games, music, movies and more with the App Store Code", style = MaterialTheme.typography.titleMedium)
            }

            item {
                Text("How to Redeem App Store Code ?", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                val items = listOf(
                    "iPhone or iPad" to "Open App Store → tap Profile → Redeem Gift Card or Code → enter your 16-digit code.",
                    "Mac device" to "Open App Store on Mac → click your name → Redeem Gift Card.",
                    "Android device (only for Apple Music)" to "Open Apple Music → Account → Redeem Gift Card or Code.",
                )
                items.forEachIndexed { idx, (head, body) ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expandedIdx = if (expandedIdx == idx) -1 else idx }
                            .padding(vertical = 12.dp),
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(head, style = MaterialTheme.typography.titleSmall)
                            Icon(if (expandedIdx == idx) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown, contentDescription = null)
                        }
                        AnimatedVisibility(visible = expandedIdx == idx) {
                            Text(body, style = MaterialTheme.typography.bodySmall, color = TextSecondary, modifier = Modifier.padding(top = 6.dp))
                        }
                    }
                    HorizontalDivider(color = DividerSubtle)
                }
            }
        }

        Button(
            onClick = {
                onStartPayment(
                    PaymentRequest(
                        title = "App Store Code",
                        subtitle = "Apple Media Services Voucher",
                        category = "REDEEM_CODE",
                        recipientName = "App Store Code",
                        recipientUpi = "appstore@phonepayy",
                        initialAmount = amount,
                        amountEditable = false,
                        isRedeemCode = true,
                        storeType = "APP_STORE",
                    ),
                )
            },
            enabled = amount >= 100.0,
            shape = RoundedCornerShape(0.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
            modifier = Modifier.fillMaxWidth().height(58.dp),
        ) {
            Text("Proceed to Pay ${UpiUtils.formatInr(amount)}", style = MaterialTheme.typography.titleMedium, color = Color.White)
        }
    }
}
