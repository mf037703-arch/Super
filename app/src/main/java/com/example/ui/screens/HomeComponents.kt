package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.rounded.CurrencyRupee
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.UserProfileEntity
import com.example.ui.components.bouncyPress
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.WarningAmber
import kotlinx.coroutines.delay

private val HeroNavyBg = Color(0xFF0A033C)
private val HeroMidBg = Color(0xFF1A0A66)
private val TileGrayBg = Color(0xFFF6F6F9)
private val TileBorderColor = Color(0xFFE4E3EE)
private val StripBandBg = Color(0xFFF2F1F6)

internal data class SsHeroSlide(
    val subtitle: String,
    val title: String,
    val ctaLabel: String,
    val actionKey: String,
)

/**
 * Exact replica of top dark navy-purple hero banner in Screenshot_20270102-124045.png:
 * yellow '*' circle top-left, outlined '?' top-right, centered subtitle + full uncropped headline,
 * 'Move Ahead' + white arrow circle CTA, and bank/skyline/smartphone/coins/kit bottom art.
 */
@Composable
internal fun SsHeroHeaderBanner(
    profile: UserProfileEntity,
    hasBank: Boolean,
    bannerIndex: Int,
    onProfileClick: () -> Unit,
    onHelpClick: () -> Unit,
    onAddBank: () -> Unit,
    onToMobile: () -> Unit,
    onGoldClick: () -> Unit,
    onGooglePlayClick: () -> Unit,
    onRechargeClick: () -> Unit,
) {
    val slides = remember(hasBank) {
        listOf(
            SsHeroSlide(
                subtitle = "Send money, Recharge, Pay Bills",
                title = if (hasBank) "UPI Ready on PhonePayy" else "Add your Bank A/c on PhonePayy",
                ctaLabel = "Move Ahead",
                actionKey = if (hasBank) "SEND" else "BANK",
            ),
            SsHeroSlide(
                subtitle = "24K Pure Digital Gold Vault",
                title = "Save Daily in Gold with ₹10",
                ctaLabel = "Start Now",
                actionKey = "GOLD",
            ),
            SsHeroSlide(
                subtitle = "Instant Code Delivery",
                title = "Google Play Redeem Codes",
                ctaLabel = "Get Code",
                actionKey = "PLAY",
            ),
            SsHeroSlide(
                subtitle = "Cashback on Every Recharge",
                title = "Mobile & Bill Payments",
                ctaLabel = "Recharge Now",
                actionKey = "RECHARGE",
            ),
        )
    }

    var autoSlide by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(4000L)
            autoSlide += 1
        }
    }

    val activeIdx = (bannerIndex + autoSlide) % slides.size
    val current = slides[activeIdx]
    val handleCta: () -> Unit = {
        when (current.actionKey) {
            "SEND" -> onToMobile()
            "BANK" -> onAddBank()
            "GOLD" -> onGoldClick()
            "PLAY" -> onGooglePlayClick()
            else -> onRechargeClick()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Brush.verticalGradient(listOf(HeroNavyBg, HeroMidBg))),
    ) {
        // Bottom full-width bank + skyline + smartphone + card + kit artwork
        SsHeroArtwork(
            modifier = Modifier
                .fillMaxWidth()
                .height(138.dp)
                .align(Alignment.BottomCenter),
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(top = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Top bar: Yellow '*' badge left, white outlined '?' icon right
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(CircleShape)
                        .clickable(onClick = onProfileClick)
                        .testTag("home_profile_avatar"),
                    contentAlignment = Alignment.Center,
                ) {
                    if (!profile.photoUri.isNullOrBlank()) {
                        AsyncImage(
                            model = profile.photoUri,
                            contentDescription = profile.displayName,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .border(1.5.dp, WarningAmber, CircleShape),
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(WarningAmber),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "✳",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                            )
                        }
                    }
                }

                IconButton(
                    onClick = onHelpClick,
                    modifier = Modifier.testTag("home_help_btn"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.HelpOutline,
                        contentDescription = stringResource(R.string.cd_help),
                        tint = Color.White,
                        modifier = Modifier.size(26.dp),
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            AnimatedContent(
                targetState = current,
                transitionSpec = {
                    (slideInHorizontally(tween(340)) { it / 6 } + fadeIn(tween(320))) togetherWith
                        (slideOutHorizontally(tween(260)) { -it / 6 } + fadeOut(tween(220)))
                },
                label = "ss_hero_slide",
            ) { slide ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = slide.subtitle,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.5.sp,
                        ),
                        color = Color.White.copy(alpha = 0.94f),
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = slide.title,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 21.sp,
                            lineHeight = 26.sp,
                        ),
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .bouncyPress()
                            .clip(RoundedCornerShape(24.dp))
                            .clickable(onClick = handleCta)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                            .testTag("home_hero_cta"),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = slide.ctaLabel,
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 15.sp,
                            ),
                            color = Color.White,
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
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = slide.ctaLabel,
                                tint = HeroNavyBg,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(94.dp))

            // Live carousel indicator pills
            Row(
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 8.dp),
            ) {
                repeat(slides.size) { idx ->
                    Box(
                        modifier = Modifier
                            .height(4.dp)
                            .width(if (idx == activeIdx) 18.dp else 5.dp)
                            .clip(CircleShape)
                            .background(if (idx == activeIdx) Color.White else Color.White.copy(alpha = 0.35f)),
                    )
                }
            }
        }
    }
}

/**
 * Exact replica of Money Transfers white section in Screenshot_20270102-124045.png:
 * 'Money Transfers' left, peach 'Refer -> ₹200' pill right, 4 purple gradient circle buttons.
 */
@Composable
internal fun SsMoneyTransfersSection(
    onToMobile: () -> Unit,
    onToBankSelf: () -> Unit,
    onWallet: () -> Unit,
    onCheckBalance: () -> Unit,
    onReferClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceWhite)
            .padding(horizontal = 16.dp, vertical = 16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Money Transfers",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 17.sp,
                ),
                color = Color(0xFF1A1822),
            )
            Row(
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFFFAEFE4))
                    .clickable(onClick = onReferClick)
                    .padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(19.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFEA580C)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CurrencyRupee,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(12.dp),
                    )
                }
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = "Refer → ₹200",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                    ),
                    color = Color(0xFF6E4726),
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            SsTransferCircleItem(
                label = "To Mobile\nNumber",
                iconContent = { SsTransferMobileCircle(58.dp) },
                tag = "home_to_mobile",
                onClick = onToMobile,
                modifier = Modifier.weight(1f),
            )
            SsTransferCircleItem(
                label = "To Bank &\nSelf A/c",
                iconContent = { SsTransferBankCircle(58.dp) },
                tag = "home_to_bank",
                onClick = onToBankSelf,
                modifier = Modifier.weight(1f),
            )
            SsTransferCircleItem(
                label = "PhonePayy\nWallet",
                iconContent = { SsTransferWalletCircle(58.dp) },
                badge = "Offer",
                tag = "home_wallet",
                onClick = onWallet,
                modifier = Modifier.weight(1f),
            )
            SsTransferCircleItem(
                label = "Check\nBalance",
                iconContent = { SsTransferBalanceCircle(58.dp) },
                tag = "home_check_balance",
                onClick = onCheckBalance,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun SsTransferCircleItem(
    label: String,
    iconContent: @Composable () -> Unit,
    badge: String? = null,
    tag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .bouncyPress()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 2.dp)
            .testTag(tag),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(contentAlignment = Alignment.Center) {
            iconContent()
            if (badge != null) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .offset(y = (-6).dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(Color(0xFF0A8A2A))
                        .padding(horizontal = 7.dp, vertical = 1.dp),
                ) {
                    Text(
                        text = badge,
                        color = Color.White,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(7.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = FontWeight.SemiBold,
                lineHeight = 15.sp,
                fontSize = 12.sp,
            ),
            color = Color(0xFF211F29),
            textAlign = TextAlign.Center,
            maxLines = 2,
        )
    }
}

/**
 * Horizontal scrolling white pills band matching Screenshot_20270102-124045.png & 122216:
 * 'Restart Daily Gold Savings', 'Daily Mutual Fund SIP', '10%* off on Travel Booking'.
 */
@Composable
internal fun SsHorizontalQuickStrip(
    onGoldClick: () -> Unit,
    onSipClick: () -> Unit,
    onTravelClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(StripBandBg)
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        SsQuickStripPill(
            text = "Restart Daily Gold Savings",
            iconContent = { SsGold24kCircleBadge(28.dp) },
            hasTintPanel = false,
            onClick = onGoldClick,
        )
        SsQuickStripPill(
            text = "Daily Mutual Fund SIP",
            iconContent = { SsPinkTenNotesIcon(28.dp) },
            hasTintPanel = true,
            panelColor = Color(0xFFD9F3ED),
            onClick = onSipClick,
        )
        SsQuickStripPill(
            text = "10%* off on Travel Booking",
            iconContent = { SsFlightPlaneIcon(26.dp) },
            hasTintPanel = true,
            panelColor = Color(0xFFECEFF4),
            onClick = onTravelClick,
        )
    }
}

@Composable
private fun SsQuickStripPill(
    text: String,
    iconContent: @Composable () -> Unit,
    hasTintPanel: Boolean,
    panelColor: Color = Color(0xFFF3F4F6),
    onClick: () -> Unit,
) {
    Surface(
        color = SurfaceWhite,
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 0.dp,
        shadowElevation = 0.5.dp,
        modifier = Modifier
            .height(50.dp)
            .bouncyPress()
            .border(0.8.dp, Color(0xFFE3E1EB), RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (hasTintPanel) {
                Box(
                    modifier = Modifier
                        .size(width = 48.dp, height = 50.dp)
                        .background(panelColor),
                    contentAlignment = Alignment.Center,
                ) {
                    iconContent()
                }
            } else {
                Box(
                    modifier = Modifier.padding(start = 12.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    iconContent()
                }
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                ),
                color = Color(0xFF1F1D26),
                modifier = Modifier.padding(horizontal = 12.dp),
                maxLines = 1,
            )
        }
    }
}

internal data class SsTileSpec(
    val title: String,
    val badge: String? = null,
    val badgeColor: Color = Color(0xFF0A8A2A),
    val bottomBadge: String? = null,
    val iconContent: @Composable () -> Unit,
    val tag: String = "",
    val onClick: () -> Unit,
)

/**
 * Exact white section layout matching Screenshots 1..4:
 * Bold black title, 4 gray-lavender bordered rounded square icon tiles (54dp icon box inside 76x54),
 * optional floating top/bottom badge pill, and bottom promo bar + 'More ->' pill button.
 */
@Composable
internal fun SsGridSection(
    title: String,
    tiles: List<SsTileSpec>,
    promoText: String,
    promoTrailingIcon: @Composable () -> Unit,
    onPromoClick: () -> Unit,
    onMoreClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceWhite),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(0.8.dp)
                .background(TileBorderColor),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 16.dp),
        ) {
            Text(
                text = title,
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
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top,
            ) {
                tiles.forEach { item ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .bouncyPress()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(onClick = item.onClick)
                            .padding(vertical = 2.dp)
                            .let { if (item.tag.isNotEmpty()) it.testTag(item.tag) else it },
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(TileGrayBg)
                                    .border(1.dp, TileBorderColor, RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center,
                            ) {
                                item.iconContent()
                            }
                            if (item.badge != null) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopCenter)
                                        .offset(y = (-8).dp)
                                        .clip(RoundedCornerShape(5.dp))
                                        .background(item.badgeColor)
                                        .padding(horizontal = 6.dp, vertical = 1.dp),
                                ) {
                                    Text(
                                        text = item.badge,
                                        color = Color.White,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                    )
                                }
                            }
                            if (item.bottomBadge != null) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomCenter)
                                        .offset(y = 2.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(Color(0xFFFACC15))
                                        .padding(horizontal = 6.dp, vertical = 0.5.dp),
                                ) {
                                    Text(
                                        text = item.bottomBadge,
                                        color = Color(0xFF1A1822),
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(7.dp))
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                lineHeight = 14.5.sp,
                                fontSize = 11.5.sp,
                            ),
                            color = Color(0xFF211F29),
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(TileGrayBg)
                        .border(1.dp, TileBorderColor, RoundedCornerShape(12.dp))
                        .clickable(onClick = onPromoClick)
                        .padding(start = 14.dp, end = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = promoText,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                        ),
                        color = Color(0xFF211F29),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier.align(Alignment.Bottom),
                        contentAlignment = Alignment.BottomCenter,
                    ) {
                        promoTrailingIcon()
                    }
                }

                Row(
                    modifier = Modifier
                        .height(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(TileGrayBg)
                        .border(1.dp, TileBorderColor, RoundedCornerShape(12.dp))
                        .clickable(onClick = onMoreClick)
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "More",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.5.sp,
                        ),
                        color = BrandPurple,
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = "More",
                        tint = BrandPurple,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(0.8.dp)
                .background(TileBorderColor),
        )
    }
}

internal data class SsAdBannerSlide(
    val eyebrow: String,
    val headline: String,
    val bgStart: Color,
    val bgEnd: Color,
    val action: String,
)

/**
 * Live running 4-slide financial ad banner ('Did you know?') with live animated
 * progress bars, auto-cycling every 4.2s, floating artwork, and slide transitions.
 */
@Composable
internal fun SsDidYouKnowSipBanner(
    onMutualFundsClick: () -> Unit,
    onGoldClick: () -> Unit,
    onLoansClick: () -> Unit,
    onInsuranceClick: () -> Unit,
) {
    val ads = remember {
        listOf(
            SsAdBannerSlide(
                eyebrow = "Did you know?",
                headline = "Daily Mutual Fund SIP starts at ₹10",
                bgStart = Color(0xFF0A215F),
                bgEnd = Color(0xFF0E2C7A),
                action = "SIP",
            ),
            SsAdBannerSlide(
                eyebrow = "Save Smart",
                headline = "Buy 24K Pure Digital Gold from ₹10",
                bgStart = Color(0xFF281259),
                bgEnd = Color(0xFF451996),
                action = "GOLD",
            ),
            SsAdBannerSlide(
                eyebrow = "Instant Credit",
                headline = "Get up to ₹10L Personal Loan in 5 mins",
                bgStart = Color(0xFF0F2E4D),
                bgEnd = Color(0xFF144B7D),
                action = "LOAN",
            ),
            SsAdBannerSlide(
                eyebrow = "Limited Offer",
                headline = "Health & Bike Insurance up to 25%* off",
                bgStart = Color(0xFF08332C),
                bgEnd = Color(0xFF0D5448),
                action = "INSURANCE",
            ),
        )
    }

    var slideIdx by remember { mutableIntStateOf(0) }
    val progressAnim = remember { Animatable(0f) }

    LaunchedEffect(slideIdx) {
        progressAnim.snapTo(0f)
        progressAnim.animateTo(1f, animationSpec = tween(durationMillis = 4200, easing = LinearEasing))
        slideIdx = (slideIdx + 1) % ads.size
    }

    val floatInf = rememberInfiniteTransition(label = "ad_art_float")
    val artFloat by floatInf.animateFloat(
        initialValue = -2.5f,
        targetValue = 2.5f,
        animationSpec = infiniteRepeatable(tween(1900), RepeatMode.Reverse),
        label = "art_y",
    )

    val current = ads[slideIdx]
    val handleClick: () -> Unit = {
        when (current.action) {
            "SIP" -> onMutualFundsClick()
            "GOLD" -> onGoldClick()
            "LOAN" -> onLoansClick()
            else -> onInsuranceClick()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Brush.horizontalGradient(listOf(current.bgStart, current.bgEnd)))
            .clickable(onClick = handleClick)
            .testTag("home_did_you_know_banner"),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            AnimatedContent(
                targetState = slideIdx,
                transitionSpec = {
                    (slideInHorizontally(tween(340)) { it / 5 } + fadeIn(tween(300))) togetherWith
                        (slideOutHorizontally(tween(260)) { -it / 5 } + fadeOut(tween(200)))
                },
                label = "did_you_know_ad",
            ) { idx ->
                val ad = ads[idx]
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 18.dp, end = 16.dp, top = 16.dp, bottom = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = ad.eyebrow,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Medium,
                                fontSize = 12.5.sp,
                            ),
                            color = Color.White.copy(alpha = 0.90f),
                        )
                        Spacer(modifier = Modifier.height(5.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = ad.headline,
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 14.5.sp,
                                ),
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(Color.White),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Explore offer",
                                    tint = ad.bgStart,
                                    modifier = Modifier.size(14.dp),
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Box(modifier = Modifier.offset(y = artFloat.dp)) {
                        when (ad.action) {
                            "SIP" -> SsSipJarIcon(52.dp)
                            "GOLD" -> SsGold24kBarIcon(48.dp)
                            "LOAN" -> SsPersonLoanIcon(48.dp)
                            else -> SsHealthKitIcon(46.dp)
                        }
                    }
                }
            }

            // Live filling 4-segment ad progress bar along bottom edge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                repeat(ads.size) { idx ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(2.8.dp)
                            .background(Color.White.copy(alpha = 0.24f)),
                    ) {
                        val fillFraction = when {
                            idx < slideIdx -> 1f
                            idx == slideIdx -> progressAnim.value
                            else -> 0f
                        }
                        if (fillFraction > 0f) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(fillFraction)
                                    .fillMaxHeight()
                                    .background(Color.White),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun SsSectionSeparator() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(8.dp)
            .background(StripBandBg),
    )
}

@Composable
internal fun SsStockCard(
    ticker: String,
    name: String,
    price: String,
    sparkPoints: List<Float>,
    sparkColor: Color,
    onClick: () -> Unit,
) {
    Surface(
        color = SurfaceWhite,
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 0.dp,
        shadowElevation = 3.dp,
        modifier = Modifier
            .width(196.dp)
            .bouncyPress()
            .border(1.dp, TileBorderColor, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
    ) {
        Column(modifier = Modifier.padding(top = 14.dp, bottom = 0.dp)) {
            Column(modifier = Modifier.padding(horizontal = 14.dp)) {
                SsStockShareLogo(ticker = ticker, size = 44.dp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                    ),
                    color = Color(0xFF1A1822),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = price,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                    ),
                    color = Color(0xFF1A1822),
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Previous closing price",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                    color = TextSecondary,
                    maxLines = 1,
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp)
                    .padding(bottom = 6.dp)
                    .clip(RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp, topStart = 6.dp, topEnd = 6.dp))
                    .border(
                        0.8.dp,
                        Color(0xFFECEBF2),
                        RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp, topStart = 6.dp, topEnd = 6.dp),
                    ),
            ) {
                SsStockSparkline(
                    points = sparkPoints,
                    color = sparkColor,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(38.dp),
                )
            }
        }
    }
}
