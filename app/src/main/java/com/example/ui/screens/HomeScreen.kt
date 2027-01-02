package com.example.ui.screens

import android.app.Activity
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.example.data.BankAccountEntity
import com.example.data.CatalogData
import com.example.data.UserProfileEntity
import com.example.ui.components.BankLogoBadge
import com.example.ui.components.CardMetallicSheen
import com.example.ui.components.ElectricityBulbIcon
import com.example.ui.components.GooglePlayTriangleIcon
import com.example.ui.components.LoanRepaymentBagIcon
import com.example.ui.components.RechargeMobileBoltIcon
import com.example.ui.components.RentHouseIcon
import com.example.ui.components.UpiLiteNoteBoltIcon
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun HomeScreen(
    profile: UserProfileEntity,
    banks: List<BankAccountEntity>,
    heroBannerIndex: Int = 0,
    scrollToTopTrigger: Int = 0,
    onProfileClick: () -> Unit,
    onHelpClick: () -> Unit,
    onToMobile: () -> Unit,
    onToBankSelf: () -> Unit,
    onWallet: () -> Unit,
    onCheckBalance: () -> Unit,
    onAddBank: () -> Unit,
    onMobileRecharge: () -> Unit,
    onRechargeHub: () -> Unit,
    onGooglePlay: () -> Unit,
    onGoldSavings: (String, String) -> Unit,
    onLoans: (String) -> Unit,
    onCreditCard: (String) -> Unit,
    onTravel: (String) -> Unit,
    onInsurance: (String) -> Unit,
    onBrandVouchers: () -> Unit,
    onOfferZone: () -> Unit,
    onGenericService: (String, String, Double) -> Unit,
    onActivateUpiLite: () -> Unit,
    onShowMyQr: () -> Unit,
    onMutualFundsHub: () -> Unit = {},
    onFdRdHub: () -> Unit = {},
    onTravelHub: () -> Unit = {},
    onInsuranceHub: () -> Unit = {},
) {
    val listState = rememberLazyListState()
    LaunchedEffect(scrollToTopTrigger) {
        if (scrollToTopTrigger > 0) {
            listState.animateScrollToItem(0)
        }
    }

    // Ensure status bar icons are white above the deep navy/purple hero header
    val view = LocalView.current
    DisposableEffect(view) {
        val window = (view.context as? Activity)?.window
        val controller = window?.let { WindowCompat.getInsetsController(it, view) }
        val prevLight = controller?.isAppearanceLightStatusBars ?: true
        controller?.isAppearanceLightStatusBars = false
        onDispose {
            controller?.isAppearanceLightStatusBars = prevLight
        }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F2F6)),
        contentPadding = PaddingValues(bottom = 16.dp),
    ) {
        // 1. TOP HERO BANNER
        item {
            SsHeroHeaderBanner(
                profile = profile,
                hasBank = banks.isNotEmpty(),
                bannerIndex = heroBannerIndex,
                onProfileClick = onProfileClick,
                onHelpClick = onHelpClick,
                onAddBank = onAddBank,
                onToMobile = onToMobile,
                onGoldClick = { onGoldSavings("GOLD", "DAILY") },
                onGooglePlayClick = onGooglePlay,
                onRechargeClick = onMobileRecharge,
            )
        }

        // 2. MONEY TRANSFERS
        item {
            SsMoneyTransfersSection(
                onToMobile = onToMobile,
                onToBankSelf = onToBankSelf,
                onWallet = onWallet,
                onCheckBalance = onCheckBalance,
                onReferClick = { onGenericService("Refer & Earn ₹200", "OFFER", 200.0) },
            )
        }

        // 3. HORIZONTAL PROMO STRIP
        item {
            SsHorizontalQuickStrip(
                onGoldClick = { onGoldSavings("GOLD", "DAILY") },
                onSipClick = onMutualFundsHub,
                onTravelClick = { onTravel("FLIGHTS") },
            )
        }

        // 4. RECHARGE & BILLS
        item {
            SsGridSection(
                title = "Recharge & Bills",
                tiles = listOf(
                    SsTileSpec("Mobile\nRecharge", iconContent = { RechargeMobileBoltIcon(34.dp) }, tag = "bill_mobile", onClick = onMobileRecharge),
                    SsTileSpec("Rent via\nCredit Card", iconContent = { RentHouseIcon(34.dp) }, tag = "bill_rent") { onGenericService("Rent Payment", "BILL", 5000.0) },
                    SsTileSpec("Electricity\nBill", iconContent = { ElectricityBulbIcon(34.dp) }, tag = "bill_electricity") { onGenericService("Electricity Bill", "BILL", 850.0) },
                    SsTileSpec("Loan\nRepayment", iconContent = { LoanRepaymentBagIcon(34.dp) }, tag = "bill_loan_repay") { onGenericService("Loan Repayment", "BILL", 2400.0) },
                ),
                promoText = "Book an LPG cylinder",
                promoTrailingIcon = { SsCylinderIcon(28.dp) },
                onPromoClick = { onGenericService("Book LPG Cylinder", "BILL", 853.0) },
                onMoreClick = onRechargeHub,
            )
        }

        item { SsSectionSeparator() }

        // 5. LOANS
        item {
            SsGridSection(
                title = "Loans",
                tiles = listOf(
                    SsTileSpec("Personal\nLoan", iconContent = { SsPersonLoanIcon(34.dp) }, tag = "loan_personal") { onLoans("PERSONAL") },
                    SsTileSpec("Mutual\nFunds Loan", iconContent = { SsMutualFundLoanIcon(34.dp) }, tag = "loan_mf") { onLoans("MF") },
                    SsTileSpec("Gold\nLoan", iconContent = { SsGoldLoanIcon(34.dp) }, tag = "loan_gold") { onLoans("GOLD") },
                    SsTileSpec("Credit\nScore", bottomBadge = "Latest", iconContent = { SsCreditScoreGaugeIcon(34.dp) }, tag = "loan_credit_score") { onLoans("CREDIT_SCORE") },
                ),
                promoText = "Get up to ₹10L loan",
                promoTrailingIcon = { SsPersonLoanIcon(28.dp) },
                onPromoClick = { onLoans("PERSONAL") },
                onMoreClick = { onLoans("PERSONAL") },
            )
        }

        item { SsSectionSeparator() }

        // 6. GOLD, SILVER & PLATINUM
        item {
            SsGridSection(
                title = "Gold, Silver & Platinum",
                tiles = listOf(
                    SsTileSpec("Daily Gold\nwith ₹10", iconContent = { SsSavingsJarIcon(isGold = true, size = 34.dp) }, tag = "metal_daily_gold") { onGoldSavings("GOLD", "DAILY") },
                    SsTileSpec("Buy\nGold", iconContent = { SsGold24kBarIcon(34.dp) }, tag = "metal_buy_gold") { onGoldSavings("GOLD", "BUY") },
                    SsTileSpec("Daily Silver\nwith ₹10", iconContent = { SsSavingsJarIcon(isGold = false, size = 34.dp) }, tag = "metal_daily_silver") { onGoldSavings("SILVER", "DAILY") },
                    SsTileSpec("Buy\nSilver", iconContent = { SsSilverCoinIcon(34.dp) }, tag = "metal_buy_silver") { onGoldSavings("SILVER", "BUY") },
                ),
                promoText = "Save in pure Platinum daily",
                promoTrailingIcon = { SsPlatinumRingIcon(26.dp) },
                onPromoClick = { onGoldSavings("GOLD", "BUY") },
                onMoreClick = { onGoldSavings("GOLD", "BUY") },
            )
        }

        // 7. DID YOU KNOW? LIVE RUNNING AD BANNER
        item {
            SsDidYouKnowSipBanner(
                onMutualFundsClick = onMutualFundsHub,
                onGoldClick = { onGoldSavings("GOLD", "DAILY") },
                onLoansClick = { onLoans("PERSONAL") },
                onInsuranceClick = onInsuranceHub,
            )
        }

        // 8. INSURANCE
        item {
            SsGridSection(
                title = "Insurance",
                tiles = listOf(
                    SsTileSpec("Bike", iconContent = { SsBikeScooterIcon(36.dp) }, tag = "ins_bike") { onInsurance("BIKE") },
                    SsTileSpec("Car", iconContent = { SsCarIcon(36.dp) }, tag = "ins_car") { onInsurance("CAR") },
                    SsTileSpec("Health", badge = "25% Off *", badgeColor = Color(0xFF0A8A2A), iconContent = { SsHealthKitIcon(36.dp) }, tag = "ins_health") { onInsurance("HEALTH") },
                    SsTileSpec("Life", iconContent = { SsLifeUmbrellaIcon(36.dp) }, tag = "ins_life") { onInsurance("LIFE") },
                ),
                promoText = "₹50K Dengue cover at ₹59/mo",
                promoTrailingIcon = { SsDengueMosquitoIcon(28.dp) },
                onPromoClick = onInsuranceHub,
                onMoreClick = onInsuranceHub,
            )
        }

        item { SsSectionSeparator() }

        // 9. MUTUAL FUNDS
        item {
            SsGridSection(
                title = "Mutual Funds",
                tiles = listOf(
                    SsTileSpec("Best SIP\nFunds", iconContent = { SsBestSipCalendarIcon(36.dp) }, onClick = onMutualFundsHub),
                    SsTileSpec("High Growth\nFunds", iconContent = { SsHighGrowthArrowIcon(36.dp) }, onClick = onMutualFundsHub),
                    SsTileSpec("Top New\nfunds", iconContent = { SsPodiumBagIcon(36.dp) }, onClick = onMutualFundsHub),
                    SsTileSpec("Daily SIP\nwith ₹10", iconContent = { SsPinkTenNotesIcon(36.dp) }, onClick = onMutualFundsHub),
                ),
                promoText = "Start a SIP in 5 seconds",
                promoTrailingIcon = { SsSipCalculatorIcon(28.dp) },
                onPromoClick = onMutualFundsHub,
                onMoreClick = onMutualFundsHub,
            )
        }

        item { SsSectionSeparator() }

        // 10. DEPOSITS & SAVINGS
        item {
            SsGridSection(
                title = "Deposits & Savings",
                tiles = listOf(
                    SsTileSpec("FD @ 8.25%", iconContent = { SsFdSafeBoxIcon(36.dp) }, onClick = onFdRdHub),
                    SsTileSpec("Daily\nDeposit", badge = "New", badgeColor = Color(0xFFB91C1C), iconContent = { SsSavingsJarIcon(isGold = false, size = 36.dp) }, onClick = onFdRdHub),
                    SsTileSpec("Monthly\nRD", iconContent = { SsMonthlyRdIcon(36.dp) }, onClick = onFdRdHub),
                    SsTileSpec("Tatkal NPS\nAccount", iconContent = { SsTatkalNpsIcon(36.dp) }, onClick = onFdRdHub),
                ),
                promoText = "Reach your goals with FDs",
                promoTrailingIcon = { SsFdNotesBundleIcon(30.dp) },
                onPromoClick = onFdRdHub,
                onMoreClick = onFdRdHub,
            )
        }

        item { SsSectionSeparator() }

        // 11. TRAVEL & TRANSIT
        item {
            SsGridSection(
                title = "Travel & Transit",
                tiles = listOf(
                    SsTileSpec("Flight", iconContent = { SsFlightPlaneIcon(36.dp) }) { onTravel("FLIGHTS") },
                    SsTileSpec("Bus", iconContent = { SsVolvoBusIcon(36.dp) }) { onTravel("BUS") },
                    SsTileSpec("Train", iconContent = { SsVandeBharatTrainIcon(36.dp) }) { onTravel("TRAIN") },
                    SsTileSpec("Hotel", iconContent = { SsOrangeHotelIcon(36.dp) }) { onTravel("HOTEL") },
                ),
                promoText = "Save up to 30% on Hotels",
                promoTrailingIcon = { SsOrangeHotelIcon(28.dp) },
                onPromoClick = onTravelHub,
                onMoreClick = onTravelHub,
            )
        }

        item { SsSectionSeparator() }

        // 12. NEW CREDIT CARD
        item {
            val orderedCards = listOf(
                CatalogData.creditCards.first { it.id == "phonepayy_hdfc" },
                CatalogData.creditCards.first { it.id == "phonepayy_sbi" },
                CatalogData.creditCards.first { it.id == "wish_card" },
                CatalogData.creditCards.first { it.id == "axis_neo" },
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceWhite)
                    .padding(horizontal = 14.dp, vertical = 16.dp),
            ) {
                Text(
                    text = "New Credit Card",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 17.sp,
                    ),
                    color = Color(0xFF1A1822),
                    modifier = Modifier.padding(horizontal = 2.dp),
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    orderedCards.forEach { card ->
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { onCreditCard(card.id) },
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(104.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(card.cardColorHex))
                                    .let {
                                        if (card.id == "phonepayy_sbi") it.border(1.5.dp, Color(0xFF00B4D8), RoundedCornerShape(12.dp)) else it
                                    },
                                contentAlignment = Alignment.Center,
                            ) {
                                when (card.id) {
                                    "phonepayy_hdfc" -> BankLogoBadge("HDFC", size = 34.dp)
                                    "phonepayy_sbi" -> BankLogoBadge("SBI", size = 34.dp)
                                    "axis_neo" -> BankLogoBadge("AXIS", size = 30.dp)
                                    else -> Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = Color(0xFFFF7043), modifier = Modifier.size(34.dp))
                                }
                                CardMetallicSheen(modifier = Modifier.fillMaxSize())
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(start = 7.dp, bottom = 7.dp)
                                        .size(width = 14.dp, height = 10.dp)
                                        .clip(RoundedCornerShape(2.dp))
                                        .background(Color(0xFFF5B041)),
                                )
                                if (card.id == "wish_card") {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.BottomCenter)
                                            .offset(y = (-16).dp)
                                            .rotate(-24f)
                                            .fillMaxWidth(1.4f)
                                            .background(Color(0xFF15803D))
                                            .padding(vertical = 2.dp),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text("FREE", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 0.8.sp)
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(7.dp))
                            Text(
                                text = card.shortLabel,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    lineHeight = 14.5.sp,
                                    fontSize = 11.5.sp,
                                ),
                                color = Color(0xFF211F29),
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }
        }

        item { SsSectionSeparator() }

        // 13. OFFERS & REWARDS
        item {
            SsGridSection(
                title = "Offers & Rewards",
                tiles = listOf(
                    SsTileSpec("Offer\nZone", iconContent = { SsOfferGiftIcon(34.dp) }, onClick = onOfferZone),
                    SsTileSpec("Brand\nVouchers", iconContent = { SsBrandVouchersIcon(34.dp) }, onClick = onBrandVouchers),
                    SsTileSpec("Subscriptions", iconContent = { SsSubscriptionsIcon(34.dp) }) { onGenericService("Subscriptions", "BILL", 199.0) },
                    SsTileSpec("Google\nPlay", iconContent = { GooglePlayTriangleIcon(28.dp) }, onClick = onGooglePlay),
                ),
                promoText = "Find the best offers for you",
                promoTrailingIcon = { SsPercentSealIcon(26.dp) },
                onPromoClick = onOfferZone,
                onMoreClick = onGooglePlay,
            )
        }

        item { SsSectionSeparator() }

        // 14. LOOKING FOR STOCKS OR ETFs? + EXPLORE + DISCLAIMER
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceWhite),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(0.8.dp)
                        .background(Color(0xFFE4E3EE)),
                )
                Column(modifier = Modifier.padding(top = 18.dp, bottom = 14.dp)) {
                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        Text(
                            text = "Looking for stocks or ETFs? Find both on",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp,
                            ),
                            color = Color(0xFF1A1822),
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "PhonePayy Invest",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp,
                            ),
                            color = Color(0xFF0066D6),
                        )
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        SsStockCard(
                            ticker = "SBI",
                            name = "State Bank of India",
                            price = "1,083.00",
                            sparkPoints = listOf(1038f, 1068f, 1054f, 1072f, 1042f, 1058f, 1055f, 1064f, 1040f, 1040f, 1088f, 1076f, 1073f),
                            sparkColor = Color(0xFF15803D),
                        ) {
                            onGenericService("State Bank of India Stock", "INVEST", 1083.00)
                        }
                        SsStockCard(
                            ticker = "TCS",
                            name = "Tata Consultancy Services",
                            price = "2,518.90",
                            sparkPoints = listOf(2558f, 2528f, 2520f, 2526f, 2512f, 2504f, 2518f, 2522f, 2514f, 2508f, 2536f, 2538f),
                            sparkColor = Color(0xFFDC2626),
                        ) {
                            onGenericService("Tata Consultancy Services Stock", "INVEST", 2518.90)
                        }
                        SsStockCard(
                            ticker = "ETERNAL",
                            name = "Eternal Ltd.",
                            price = "412.35",
                            sparkPoints = listOf(398f, 405f, 401f, 410f, 404f, 409f, 415f, 412.35f),
                            sparkColor = Color(0xFF15803D),
                        ) {
                            onGenericService("Eternal Ltd. Stock", "INVEST", 412.35)
                        }
                        SsStockCard(
                            ticker = "HDFC",
                            name = "HDFC Bank",
                            price = "1,942.60",
                            sparkPoints = listOf(1920f, 1931f, 1926f, 1935f, 1932f, 1940f, 1945f, 1942.6f),
                            sparkColor = Color(0xFF15803D),
                        ) {
                            onGenericService("HDFC Bank Stock", "INVEST", 1942.60)
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onGenericService("PhonePayy Invest", "INVEST", 500.0) }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Explore PhonePayy Invest",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 15.sp,
                            ),
                            color = BrandPurple,
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .size(22.dp)
                                .clip(CircleShape)
                                .background(BrandPurple),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(13.dp),
                            )
                        }
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(0.8.dp)
                        .background(Color(0xFFE4E3EE)),
                )
            }
        }

        // Grey securities market disclaimer strip
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFECEBEF))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
            ) {
                Text(
                    text = "Investments in securities market are subject to market risks, read all the related documents carefully before investing. The securities are quoted as an example and not as a recommendation. Kindly refer to https://phonepayyinvest.com/ for more details.",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 11.sp,
                        lineHeight = 15.sp,
                    ),
                    color = Color(0xFF4A4854),
                )
            }
        }

        // 15. ADD BANK TO SHOW QR CARD
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceWhite)
                    .padding(horizontal = 24.dp, vertical = 18.dp),
            ) {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(22.dp),
                    shadowElevation = 2.dp,
                    tonalElevation = 0.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(0.8.dp, Color(0xFFE7E6EE), RoundedCornerShape(22.dp)),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        if (banks.isEmpty()) {
                            SsAddBankQrArtwork(size = 96.dp)
                        } else {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(BrandPurpleLight)
                                    .clickable(onClick = onShowMyQr),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.QrCode2,
                                    contentDescription = "Show my QR",
                                    tint = BrandPurple,
                                    modifier = Modifier.size(40.dp),
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = if (banks.isEmpty()) "Add bank to show QR" else "Your QR is ready!",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 17.sp,
                            ),
                            color = TextPrimary,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (banks.isEmpty()) "and receive money from friends" else "${banks.first().bankName} • ${banks.first().maskedAccount}",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Medium,
                                fontSize = 13.5.sp,
                            ),
                            color = TextSecondary,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Button(
                            onClick = if (banks.isEmpty()) onAddBank else onProfileClick,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5F0ED9)),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("home_add_bank_qr_btn"),
                        ) {
                            Text(
                                text = if (banks.isEmpty()) "Add Bank Account" else "View Profile",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                            )
                        }
                    }
                }
            }
        }

        item { SsSectionSeparator() }

        // 16. UPI LITE STRIP
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceWhite)
                    .clickable(onClick = onActivateUpiLite)
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                UpiLiteNoteBoltIcon(size = 44.dp)
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "UPI Lite",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.5.sp,
                        ),
                        color = TextPrimary,
                    )
                    Text(
                        text = if (profile.upiLiteActivated) "Balance: ₹${profile.upiLiteBalance.toInt()} • PIN-free" else "Pay PIN-free",
                        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                        color = if (profile.upiLiteActivated) SuccessGreen else TextSecondary,
                    )
                }
                Text(
                    text = if (profile.upiLiteActivated) "Active" else "Activate",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 14.5.sp,
                    ),
                    color = if (profile.upiLiteActivated) SuccessGreen else BrandPurple,
                )
            }
        }
    }
}
