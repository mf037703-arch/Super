package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Subscriptions
import androidx.compose.material.icons.filled.Train
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.BankAccountEntity
import com.example.data.CatalogData
import com.example.data.UserProfileEntity
import com.example.ui.components.BankLogoBadge
import com.example.ui.components.ElectricityBulbIcon
import com.example.ui.components.JioSimCardIcon
import com.example.ui.components.LoanRepaymentBagIcon
import com.example.ui.components.MoneyTransferBalanceIcon
import com.example.ui.components.MoneyTransferBankIcon
import com.example.ui.components.MoneyTransferMobileIcon
import com.example.ui.components.MoneyTransferWalletIcon
import com.example.ui.components.RechargeMobileBoltIcon
import com.example.ui.components.RentHouseIcon
import com.example.ui.components.SectionGridCard
import com.example.ui.components.ServiceTileSpec
import com.example.ui.components.UserAvatar
import com.example.ui.theme.BackgroundSoft
import com.example.ui.theme.BrandIndigoDark
import com.example.ui.theme.BrandIndigoMid
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleBright
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.OfferOrange
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.WarningAmber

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

    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundSoft),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // Rotating Hero Banner matching screenshots (changes on Home tab tap!)
        item {
            HeroHeaderBanner(
                profile = profile,
                hasBank = banks.isNotEmpty(),
                bannerIndex = heroBannerIndex,
                onProfileClick = onProfileClick,
                onHelpClick = onHelpClick,
                onAddBank = onAddBank,
                onGoldClick = { onGoldSavings("GOLD", "DAILY") },
                onGooglePlayClick = onGooglePlay,
                onRechargeClick = onMobileRecharge,
            )
        }

        // Money Transfers card
        item {
            Surface(
                color = SurfaceWhite,
                shape = RoundedCornerShape(18.dp),
                tonalElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Money Transfers",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = TextPrimary,
                        )
                        Surface(
                            color = Color(0xFFFFF3E0),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.clickable {
                                onGenericService("Refer & Earn ₹200", "OFFER", 200.0)
                            },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    Icons.Filled.CurrencyRupee,
                                    contentDescription = null,
                                    tint = OfferOrange,
                                    modifier = Modifier.size(13.dp),
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "Refer → ₹200",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = Color(0xFF5D4037),
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top,
                    ) {
                        PurpleTransferAction(
                            title = "To Mobile\nNumber",
                            iconContent = { MoneyTransferMobileIcon(size = 56.dp) },
                            testTag = "home_to_mobile",
                            onClick = onToMobile,
                            modifier = Modifier.weight(1f),
                        )
                        PurpleTransferAction(
                            title = "To Bank &\nSelf A/c",
                            iconContent = { MoneyTransferBankIcon(size = 56.dp) },
                            testTag = "home_to_bank",
                            onClick = onToBankSelf,
                            modifier = Modifier.weight(1f),
                        )
                        PurpleTransferAction(
                            title = "PhonePayy\nWallet",
                            iconContent = { MoneyTransferWalletIcon(size = 56.dp) },
                            badge = "Offer",
                            testTag = "home_wallet",
                            onClick = onWallet,
                            modifier = Modifier.weight(1f),
                        )
                        PurpleTransferAction(
                            title = "Check\nBalance",
                            iconContent = { MoneyTransferBalanceIcon(size = 56.dp) },
                            testTag = "home_check_balance",
                            onClick = onCheckBalance,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }

        // Quick horizontal offer pills matching Screenshot_20261231-124211
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                QuickOfferPill("Daily Mutual Fund SIP @ ₹10", Icons.Filled.TrendingUp) { onGenericService("Daily Mutual Fund SIP", "INVEST", 10.0) }
                QuickOfferPill("Buy 24K Gold", Icons.Filled.Savings) { onGoldSavings("GOLD", "BUY") }
                QuickOfferPill("10%* off on Travel Booking", Icons.Filled.Flight) { onTravel("FLIGHTS") }
                QuickOfferPill("Instant Play Redeem Codes", Icons.Filled.PlayArrow) { onGooglePlay() }
            }
        }

        // Recharge & Bills with crisp colored icons & red SIM icon matching Screenshot_20261231-124211
        item {
            SectionGridCard(
                title = "Recharge & Bills",
                items = listOf(
                    ServiceTileSpec("Mobile\nRecharge", Icons.Filled.PhoneAndroid, Color(0xFF1565C0), bgTint = Color(0xFFF3F4F6), customIcon = { RechargeMobileBoltIcon(34.dp) }, onClick = onMobileRecharge),
                    ServiceTileSpec("Rent via\nCredit Card", Icons.Filled.Home, Color(0xFFD84315), bgTint = Color(0xFFF3F4F6), customIcon = { RentHouseIcon(34.dp) }, onClick = { onGenericService("Rent Payment", "BILL", 5000.0) }),
                    ServiceTileSpec("Electricity\nBill", Icons.Filled.Lightbulb, Color(0xFFF59E0B), bgTint = Color(0xFFF3F4F6), customIcon = { ElectricityBulbIcon(34.dp) }, onClick = { onGenericService("Electricity Bill", "BILL", 850.0) }),
                    ServiceTileSpec("Loan\nRepayment", Icons.Filled.Money, Color(0xFF7C3AED), bgTint = Color(0xFFF3F4F6), customIcon = { LoanRepaymentBagIcon(34.dp) }, onClick = { onGenericService("Loan Repayment", "BILL", 2400.0) }),
                ),
                promoText = "Get Jio SIM delivered – FREE",
                promoCustomIcon = { JioSimCardIcon(28.dp) },
                onMoreClick = onRechargeHub,
            )
        }

        // Loans
        item {
            SectionGridCard(
                title = "Loans",
                items = listOf(
                    ServiceTileSpec("Personal\nLoan", Icons.Filled.AccountBalanceWallet, BrandPurple, bgTint = BrandPurpleLight, onClick = { onLoans("PERSONAL") }),
                    ServiceTileSpec("Mutual\nFunds Loan", Icons.Filled.TrendingUp, Color(0xFF0E9F6E), bgTint = Color(0xFFECFDF5), onClick = { onLoans("MF") }),
                    ServiceTileSpec("Gold\nLoan", Icons.Filled.Savings, GoldAccent, bgTint = Color(0xFFFFFBEB), onClick = { onLoans("GOLD") }),
                    ServiceTileSpec("Credit\nScore", Icons.Filled.Speed, Color(0xFF0284C7), badge = "Latest", badgeColor = WarningAmber, bgTint = Color(0xFFF0F9FF), onClick = { onLoans("CREDIT_SCORE") }),
                ),
                promoText = "Check credit score for FREE",
                promoIcon = Icons.Filled.Speed,
                onMoreClick = { onLoans("PERSONAL") },
            )
        }

        // Gold, Silver & Platinum
        item {
            SectionGridCard(
                title = "Gold, Silver & Platinum",
                items = listOf(
                    ServiceTileSpec("Daily Gold\nwith ₹10", Icons.Filled.Savings, GoldAccent, bgTint = Color(0xFFFFFBEB), onClick = { onGoldSavings("GOLD", "DAILY") }),
                    ServiceTileSpec("Buy\nGold", Icons.Filled.MonetizationOn, Color(0xFFD97706), bgTint = Color(0xFFFEF3C7), onClick = { onGoldSavings("GOLD", "BUY") }),
                    ServiceTileSpec("Daily Silver\nwith ₹10", Icons.Filled.Savings, Color(0xFF64748B), bgTint = Color(0xFFF1F5F9), onClick = { onGoldSavings("SILVER", "DAILY") }),
                    ServiceTileSpec("Buy\nSilver", Icons.Filled.AutoAwesome, Color(0xFF475569), bgTint = Color(0xFFE2E8F0), onClick = { onGoldSavings("SILVER", "BUY") }),
                ),
                promoText = "Save in pure Platinum daily",
                promoIcon = Icons.Filled.CheckCircle,
                onMoreClick = { onGoldSavings("GOLD", "BUY") },
            )
        }

        // Did you know banner — 5X leverage | PhonePayy Invest matching screenshot
        item {
            Surface(
                shape = RoundedCornerShape(0.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onGenericService("PhonePayy Invest — 5X Leverage", "INVEST", 100.0) },
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.horizontalGradient(listOf(Color(0xFF0A2472), Color(0xFF0D2E8F)))),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Did you know?",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                color = Color.White.copy(alpha = 0.88f),
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "You can trade with 5X leverage",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f, fill = false),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .clip(CircleShape)
                                        .background(Color.White),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = "Explore Invest",
                                        tint = Color(0xFF0A2472),
                                        modifier = Modifier.size(15.dp),
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            com.example.ui.components.PhonePayyMark(size = 34.dp, inverted = true)
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "PhonePayy\nInvest",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                lineHeight = 12.sp,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                    // Subtle carousel progress strip along bottom edge
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth(0.22f)
                            .height(2.5.dp)
                            .background(Color.White),
                    )
                }
            }
        }

        // Insurance (dedicated Bike, Car, Health, Life + full Insurance Hub!)
        item {
            SectionGridCard(
                title = "Insurance",
                items = listOf(
                    ServiceTileSpec("Bike", Icons.Filled.TwoWheeler, Color(0xFF7C3AED), bgTint = BrandPurpleLight, onClick = { onInsurance("BIKE") }),
                    ServiceTileSpec("Car", Icons.Filled.DirectionsCar, Color(0xFF0284C7), bgTint = Color(0xFFEFF6FF), onClick = { onInsurance("CAR") }),
                    ServiceTileSpec("Health", Icons.Filled.MedicalServices, Color(0xFFE11D48), badge = "25% Off*", badgeColor = BrandPurple, bgTint = Color(0xFFFFF1F2), onClick = { onInsurance("HEALTH") }),
                    ServiceTileSpec("Life", Icons.Filled.HealthAndSafety, SuccessGreen, bgTint = Color(0xFFECFDF5), onClick = { onInsurance("LIFE") }),
                ),
                promoText = "₹50K Dengue cover at ₹59/mo",
                promoIcon = Icons.Filled.VolunteerActivism,
                onMoreClick = onInsuranceHub,
            )
        }

        // Mutual Funds
        item {
            SectionGridCard(
                title = "Mutual Funds",
                items = listOf(
                    ServiceTileSpec("Best SIP\nFunds", Icons.Filled.TrendingUp, Color(0xFF1565C0), bgTint = Color(0xFFEFF6FF), onClick = onMutualFundsHub),
                    ServiceTileSpec("High\nGrowth", Icons.Filled.ShowChart, SuccessGreen, bgTint = Color(0xFFECFDF5), onClick = onMutualFundsHub),
                    ServiceTileSpec("Top New\nfunds", Icons.Filled.Savings, Color(0xFFB45309), bgTint = Color(0xFFFFFBEB), onClick = onMutualFundsHub),
                    ServiceTileSpec("Daily SIP\nwith ₹10", Icons.Filled.CurrencyRupee, Color(0xFFC2185B), bgTint = Color(0xFFFDF2F8), onClick = onMutualFundsHub),
                ),
                promoText = "Start a SIP in 5 seconds",
                promoIcon = Icons.Filled.ShowChart,
                onMoreClick = onMutualFundsHub,
            )
        }

        // Deposits & Savings matching screenshot
        item {
            SectionGridCard(
                title = "Deposits & Savings",
                items = listOf(
                    ServiceTileSpec("FD @ 8.25%", Icons.Filled.AccountBalance, Color(0xFF00897B), bgTint = Color(0xFFECFDF5), onClick = onFdRdHub),
                    ServiceTileSpec("Daily\nDeposit", Icons.Filled.Savings, Color(0xFF0284C7), badge = "New", badgeColor = Color(0xFF5B1B9A), bgTint = Color(0xFFEFF6FF), onClick = onFdRdHub),
                    ServiceTileSpec("Monthly\nRD", Icons.Filled.MonetizationOn, Color(0xFF0E9F6E), bgTint = Color(0xFFECFDF5), onClick = onFdRdHub),
                    ServiceTileSpec("Tatkal NPS\nAccount", Icons.Filled.CheckCircle, Color(0xFF1D4ED8), bgTint = Color(0xFFEFF6FF), onClick = onFdRdHub),
                ),
                promoText = "Reach your goals with FDs",
                promoIcon = Icons.Filled.Savings,
                onMoreClick = onFdRdHub,
            )
        }

        // Travel & Transit
        item {
            SectionGridCard(
                title = "Travel & Transit",
                items = listOf(
                    ServiceTileSpec("Flight", Icons.Filled.Flight, Color(0xFF0284C7), bgTint = Color(0xFFEFF6FF), onClick = { onTravel("FLIGHTS") }),
                    ServiceTileSpec("Bus", Icons.Filled.DirectionsBus, Color(0xFFDC2626), bgTint = Color(0xFFFEF2F2), onClick = { onTravel("BUS") }),
                    ServiceTileSpec("Train", Icons.Filled.Train, Color(0xFF1D4ED8), bgTint = Color(0xFFEFF6FF), onClick = { onTravel("TRAIN") }),
                    ServiceTileSpec("Hotel", Icons.Filled.Hotel, Color(0xFFEA580C), bgTint = Color(0xFFFFF7ED), onClick = { onTravel("HOTEL") }),
                ),
                promoText = "Save up to 30% on Hotels",
                promoIcon = Icons.Filled.Hotel,
                onMoreClick = onTravelHub,
            )
        }

        // New Credit Card row with crisp issuer marks & diagonal FREE ribbon on Credit Builder
        item {
            val orderedCards = listOf(
                CatalogData.creditCards.first { it.id == "phonepayy_hdfc" },
                CatalogData.creditCards.first { it.id == "phonepayy_sbi" },
                CatalogData.creditCards.first { it.id == "wish_card" },
                CatalogData.creditCards.first { it.id == "axis_neo" },
            )
            Surface(
                color = SurfaceWhite,
                shape = RoundedCornerShape(18.dp),
                tonalElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "New Credit Card",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = TextPrimary,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        orderedCards.forEach { card ->
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onCreditCard(card.id) },
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(92.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color(card.cardColorHex)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    when (card.id) {
                                        "phonepayy_hdfc" -> com.example.ui.components.BankLogoBadge("HDFC", size = 34.dp)
                                        "phonepayy_sbi" -> com.example.ui.components.BankLogoBadge("SBI", size = 34.dp)
                                        "axis_neo" -> com.example.ui.components.BankLogoBadge("AXIS", size = 30.dp)
                                        else -> Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = Color(0xFFFF7043), modifier = Modifier.size(34.dp))
                                    }
                                    // Tiny gold chip
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.BottomStart)
                                            .padding(start = 8.dp, bottom = 8.dp)
                                            .size(width = 14.dp, height = 10.dp)
                                            .clip(RoundedCornerShape(2.dp))
                                            .background(Color(0xFFF5B041)),
                                    )
                                    // Diagonal green FREE ribbon exclusively on Credit Builder matching screenshot
                                    if (card.id == "wish_card") {
                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.BottomCenter)
                                                .offset(y = (-14).dp)
                                                .rotate(-22f)
                                                .fillMaxWidth(1.35f)
                                                .background(Color(0xFF1B8A2F))
                                                .padding(vertical = 2.dp),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            Text("FREE", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 0.8.sp)
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = card.shortLabel,
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                    color = TextPrimary,
                                    textAlign = TextAlign.Center,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Offers & Rewards (includes real 4-color Google Play triangle shortcut!)
        item {
            Surface(
                color = SurfaceWhite,
                shape = RoundedCornerShape(18.dp),
                tonalElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Offers & Rewards",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = TextPrimary,
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top,
                    ) {
                        CustomOfferTile("Offer\nZone", { Icon(Icons.Filled.CardGiftcard, null, tint = Color(0xFF7C3AED), modifier = Modifier.size(26.dp)) }) {
                            onOfferZone()
                        }
                        CustomOfferTile("Brand\nVouchers", { Icon(Icons.Filled.ConfirmationNumber, null, tint = Color(0xFF9333EA), modifier = Modifier.size(26.dp)) }) {
                            onBrandVouchers()
                        }
                        CustomOfferTile("Subscrip-\ntions", { Icon(Icons.Filled.Subscriptions, null, tint = Color(0xFF0284C7), modifier = Modifier.size(26.dp)) }) {
                            onGenericService("Subscriptions", "BILL", 199.0)
                        }
                        CustomOfferTile("Google\nPlay", { com.example.ui.components.GooglePlayTriangleIcon(size = 28.dp) }) {
                            onGooglePlay()
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            color = SurfaceMuted,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .clickable { onGooglePlay() },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text("Find the best offers for you", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
                                Icon(Icons.Filled.LocalOffer, contentDescription = null, tint = Color(0xFF00A67E), modifier = Modifier.size(22.dp))
                            }
                        }
                        Surface(
                            color = SurfaceMuted,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .clickable(onClick = onGooglePlay),
                        ) {
                            Row(modifier = Modifier.padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text("More", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = BrandPurple)
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }
        }

        // Looking for stocks or ETFs? PhonePayy Invest section matching screenshot
        item {
            Surface(
                color = SurfaceWhite,
                shape = RoundedCornerShape(18.dp),
                tonalElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Looking for stocks or ETFs? Find both on",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = TextPrimary,
                    )
                    Text(
                        text = "PhonePayy Invest",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = Color(0xFF0066D6),
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        StockPreviewCard("S", Color(0xFF28288F), "State Bank of India", "1,071.70", listOf(1038f, 1049f, 1044f, 1061f, 1067f, 1071.7f), "+1.8%") {
                            onGenericService("State Bank of India Stock", "INVEST", 1071.70)
                        }
                        StockPreviewCard("T", Color(0xFF0F172A), "TCS Ltd.", "2,432.40", listOf(2380f, 2398f, 2391f, 2415f, 2421f, 2432.4f), "+1.4%") {
                            onGenericService("TCS Stock", "INVEST", 2432.40)
                        }
                        StockPreviewCard("E", Color(0xFF111827), "Eternal Ltd.", "412.35", listOf(398f, 405f, 401f, 410f, 408f, 412f), "+2.4%") {
                            onGenericService("Eternal Ltd. Stock", "INVEST", 412.35)
                        }
                        StockPreviewCard("H", Color(0xFF004C8F), "HDFC Bank", "1,942.60", listOf(1920f, 1931f, 1928f, 1935f, 1940f, 1942f), "+1.1%") {
                            onGenericService("HDFC Bank Stock", "INVEST", 1942.60)
                        }
                    }
                }
            }
        }

        // Add Bank to show QR card
        item {
            Surface(
                color = SurfaceWhite,
                shape = RoundedCornerShape(18.dp),
                tonalElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    if (banks.isEmpty()) {
                        val bankPreview = if (LocalInspectionMode.current) painterResource(R.drawable.img_add_bank_qr_3d) else null
                        AsyncImage(
                            model = R.drawable.img_add_bank_qr_3d,
                            contentDescription = "Add bank account",
                            placeholder = bankPreview,
                            error = bankPreview,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(86.dp)
                                .clip(RoundedCornerShape(20.dp)),
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(BrandPurpleLight),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Filled.QrCode2,
                                contentDescription = null,
                                tint = BrandPurple,
                                modifier = Modifier.size(34.dp),
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (banks.isEmpty()) "Add bank to show QR" else "Your QR is ready!",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary,
                    )
                    Text(
                        text = if (banks.isEmpty()) "and receive money from friends instantly" else "${banks.first().bankName} • ${banks.first().maskedAccount}",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = if (banks.isEmpty()) onAddBank else onProfileClick,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("home_add_bank_qr_btn"),
                    ) {
                        Text(if (banks.isEmpty()) "Add Bank Account" else "View Profile")
                    }
                }
            }
        }

        // UPI Lite strip
        item {
            Surface(
                color = SurfaceWhite,
                shape = RoundedCornerShape(16.dp),
                tonalElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
                    .clickable(onClick = onActivateUpiLite),
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    BankLogoBadge(
                        bankIdentifier = "UPI_LITE",
                        size = 44.dp,
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("UPI Lite", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
                        Text(
                            if (profile.upiLiteActivated) "Balance: ₹${profile.upiLiteBalance.toInt()} • PIN-free" else "Pay PIN-free",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (profile.upiLiteActivated) SuccessGreen else TextSecondary,
                        )
                    }
                    Text(
                        text = if (profile.upiLiteActivated) "Active" else "Activate",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = if (profile.upiLiteActivated) SuccessGreen else BrandPurple,
                    )
                }
            }
        }
    }
}

private val BrandPurpleDeepCompat = Color(0xFF50228F)

private data class HeroPromoSpec(
    val subtitle: String,
    val title: String,
    val cta: String,
    val topColor: Color,
    val midColor: Color,
    val imageRes: Int,
    val actionKey: String,
)

@Composable
private fun HeroHeaderBanner(
    profile: UserProfileEntity,
    hasBank: Boolean,
    bannerIndex: Int,
    onProfileClick: () -> Unit,
    onHelpClick: () -> Unit,
    onAddBank: () -> Unit,
    onGoldClick: () -> Unit,
    onGooglePlayClick: () -> Unit,
    onRechargeClick: () -> Unit,
) {
    val promos = listOf(
        HeroPromoSpec(
            subtitle = "Zero wait • Zero fee UPI",
            title = if (hasBank) "UPI Ready on PhonePayy" else "Add your Bank A/c on PhonePayy",
            cta = if (hasBank) "View Profile" else "Add Bank Account",
            topColor = BrandIndigoDark,
            midColor = BrandIndigoMid,
            imageRes = R.drawable.img_home_hero_banner,
            actionKey = if (hasBank) "PROFILE" else "BANK",
        ),
        HeroPromoSpec(
            subtitle = "24K Pure Digital Gold Vault",
            title = "Save Daily in Gold with ₹10",
            cta = "Start Gold Savings",
            topColor = Color(0xFF422006),
            midColor = Color(0xFF92400E),
            imageRes = R.drawable.img_gold_vault_banner,
            actionKey = "GOLD",
        ),
        HeroPromoSpec(
            subtitle = "Instant Code Delivery",
            title = "Google Play Redeem Codes",
            cta = "Get Code Now",
            topColor = Color(0xFF064E3B),
            midColor = Color(0xFF047857),
            imageRes = R.drawable.img_home_hero_banner,
            actionKey = "PLAY",
        ),
        HeroPromoSpec(
            subtitle = "Cashback on Every Recharge",
            title = "Mobile & Bill Payments",
            cta = "Recharge Now",
            topColor = Color(0xFF3B0764),
            midColor = Color(0xFF6B21A8),
            imageRes = R.drawable.img_send_money_banner,
            actionKey = "RECHARGE",
        ),
    )
    val current = promos[bannerIndex % promos.size]
    val previewPainter = if (LocalInspectionMode.current) painterResource(current.imageRes) else null

    val onPromoClick: () -> Unit = {
        when (current.actionKey) {
            "PROFILE" -> onProfileClick()
            "BANK" -> onAddBank()
            "GOLD" -> onGoldClick()
            "PLAY" -> onGooglePlayClick()
            else -> onRechargeClick()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(255.dp)
            .background(Brush.verticalGradient(listOf(current.topColor, current.midColor))),
    ) {
        AsyncImage(
            model = current.imageRes,
            contentDescription = null,
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(145.dp)
                .align(Alignment.BottomCenter),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0f to current.topColor,
                        0.45f to current.topColor.copy(alpha = 0.88f),
                        0.75f to current.topColor.copy(alpha = 0.25f),
                        1f to Color.Transparent,
                    ),
                ),
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                UserAvatar(
                    name = profile.displayName,
                    photoUri = profile.photoUri,
                    size = 42.dp,
                    backgroundColor = WarningAmber,
                    useStarWhenEmpty = true,
                    modifier = Modifier
                        .clickable(onClick = onProfileClick)
                        .testTag("home_profile_avatar"),
                )
                IconButton(onClick = onHelpClick, modifier = Modifier.testTag("home_help_btn")) {
                    Icon(
                        imageVector = Icons.Outlined.HelpOutline,
                        contentDescription = stringResource(R.string.cd_help),
                        tint = Color.White,
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            AnimatedContent(
                targetState = current,
                transitionSpec = {
                    (fadeIn(tween(260)) + slideInVertically(tween(260)) { it / 3 }) togetherWith
                        fadeOut(tween(180))
                },
                label = "hero_banner_rotate",
            ) { promo ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = promo.subtitle,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color.White.copy(alpha = 0.9f),
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = promo.title,
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(24.dp))
                            .clickable(onClick = onPromoClick)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                            .testTag("home_hero_cta"),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = promo.cta,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = Color.White,
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(Color.White),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = promo.topColor,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            // Crisp carousel indicator dots showing active promo ad
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.padding(bottom = 8.dp),
            ) {
                promos.indices.forEach { idx ->
                    val active = idx == (bannerIndex % promos.size)
                    Box(
                        modifier = Modifier
                            .height(5.dp)
                            .width(if (active) 18.dp else 6.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = if (active) 0.95f else 0.45f)),
                    )
                }
            }
        }
    }
}

@Composable
private fun PurpleTransferAction(
    title: String,
    iconContent: @Composable () -> Unit,
    badge: String? = null,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp)
            .testTag(testTag),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(contentAlignment = Alignment.Center) {
            iconContent()
            if (badge != null) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .offset(y = (-6).dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(OfferOrange)
                        .padding(horizontal = 6.dp, vertical = 1.dp),
                ) {
                    Text(badge, color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold, lineHeight = 14.sp),
            color = TextPrimary,
            textAlign = TextAlign.Center,
            maxLines = 2,
        )
    }
}

@Composable
private fun QuickOfferPill(text: String, icon: ImageVector, onClick: () -> Unit) {
    Surface(
        color = SurfaceWhite,
        shape = RoundedCornerShape(14.dp),
        tonalElevation = 1.dp,
        modifier = Modifier
            .height(50.dp)
            .clickable(onClick = onClick),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(SurfaceMuted),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                color = TextPrimary,
            )
        }
    }
}

@Composable
private fun CustomOfferTile(
    title: String,
    iconContent: @Composable () -> Unit,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .width(74.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(SurfaceMuted),
            contentAlignment = Alignment.Center,
        ) {
            iconContent()
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, lineHeight = 14.sp),
            color = TextPrimary,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun StockPreviewCard(
    symbol: String,
    color: Color,
    name: String,
    price: String,
    sparkPoints: List<Float>,
    changeLabel: String,
    onClick: () -> Unit,
) {
    Surface(
        color = SurfaceWhite,
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 0.dp,
        shadowElevation = 1.dp,
        modifier = Modifier
            .width(178.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(color),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(symbol, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                }
                com.example.ui.components.AnimatedSparklineChart(
                    points = sparkPoints,
                    color = SuccessGreen,
                    modifier = Modifier.size(width = 62.dp, height = 30.dp),
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = name,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = price,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = TextPrimary,
                )
                Text(
                    text = changeLabel,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = SuccessGreen,
                )
            }
            Text(
                text = "Previous closing price",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                maxLines = 1,
            )
        }
    }
}
