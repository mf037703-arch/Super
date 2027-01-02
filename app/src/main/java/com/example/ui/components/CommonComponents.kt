package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.UpiUtils
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleBright
import com.example.ui.theme.BrandPurpleDeep
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.OfferOrange
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.WarningAmber

enum class BottomTab(val label: String, val tag: String) {
    HOME("Home", "tab_home"),
    SEARCH("Search", "tab_search"),
    ALERTS("Alerts", "tab_alerts"),
    HISTORY("History", "tab_history"),
}

@Composable
fun PhonePayyBottomBar(
    activeTab: BottomTab,
    unreadAlerts: Int,
    onSelectTab: (BottomTab) -> Unit,
    onScanQr: () -> Unit,
) {
    Surface(
        color = SurfaceWhite,
        shadowElevation = 12.dp,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)) {
            HorizontalDivider(color = DividerSubtle.copy(alpha = 0.9f), thickness = 0.7.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(68.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceAround,
                ) {
                    BottomNavItem(
                        label = BottomTab.HOME.label,
                        icon = if (activeTab == BottomTab.HOME) Icons.Filled.Home else Icons.Outlined.Home,
                        selected = activeTab == BottomTab.HOME,
                        testTag = BottomTab.HOME.tag,
                        onClick = { onSelectTab(BottomTab.HOME) },
                    )
                    BottomNavItem(
                        label = BottomTab.SEARCH.label,
                        icon = if (activeTab == BottomTab.SEARCH) Icons.Filled.Search else Icons.Outlined.Search,
                        selected = activeTab == BottomTab.SEARCH,
                        testTag = BottomTab.SEARCH.tag,
                        onClick = { onSelectTab(BottomTab.SEARCH) },
                    )
                    Spacer(modifier = Modifier.width(68.dp))
                    BottomNavItem(
                        label = BottomTab.ALERTS.label,
                        icon = if (activeTab == BottomTab.ALERTS) Icons.Filled.Notifications else Icons.Outlined.Notifications,
                        selected = activeTab == BottomTab.ALERTS,
                        badgeCount = unreadAlerts,
                        testTag = BottomTab.ALERTS.tag,
                        onClick = { onSelectTab(BottomTab.ALERTS) },
                    )
                    BottomNavItem(
                        label = BottomTab.HISTORY.label,
                        icon = if (activeTab == BottomTab.HISTORY) Icons.Filled.Schedule else Icons.Outlined.Schedule,
                        selected = activeTab == BottomTab.HISTORY,
                        testTag = BottomTab.HISTORY.tag,
                        onClick = { onSelectTab(BottomTab.HISTORY) },
                    )
                }

                // Prominent centered purple circular QR Scanner button matching reference screenshot
                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .offset(y = (-6).dp)
                        .size(60.dp)
                        .shadow(
                            elevation = 8.dp,
                            shape = CircleShape,
                            ambientColor = BrandPurple.copy(alpha = 0.4f),
                            spotColor = BrandPurple.copy(alpha = 0.45f),
                        )
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF5F18C8), Color(0xFF7B2FE0)),
                            ),
                        )
                        .border(2.5.dp, SurfaceWhite, CircleShape)
                        .clickable(onClick = onScanQr)
                        .testTag("fab_scan_qr"),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Filled.QrCodeScanner,
                        contentDescription = stringResource(R.string.cd_scan_qr),
                        tint = Color.White,
                        modifier = Modifier.size(28.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun BottomNavItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    testTag: String,
    badgeCount: Int = 0,
    onClick: () -> Unit,
) {
    val contentColor = if (selected) TextPrimary else TextSecondary
    Column(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .testTag(testTag),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = contentColor,
                modifier = Modifier.size(24.dp),
            )
            if (badgeCount > 0) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 6.dp, y = (-4).dp)
                        .size(16.dp)
                        .clip(CircleShape)
                        .background(SuccessGreen)
                        .border(1.dp, SurfaceWhite, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = if (badgeCount > 9) "9+" else badgeCount.toString(),
                        color = Color.White,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            ),
            color = contentColor,
            maxLines = 1,
        )
    }
}

@Composable
fun PhonePayyTopBar(
    title: String = "",
    onBack: () -> Unit,
    onHelp: (() -> Unit)? = null,
    backgroundColor: Color = SurfaceWhite,
    contentColor: Color = TextPrimary,
    actions: @Composable (() -> Unit)? = null,
) {
    Surface(color = backgroundColor, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .height(56.dp)
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("top_back_button"),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                    tint = contentColor,
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            actions?.invoke()
            if (onHelp != null) {
                IconButton(
                    onClick = onHelp,
                    modifier = Modifier.testTag("top_help_button"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.HelpOutline,
                        contentDescription = stringResource(R.string.cd_help),
                        tint = contentColor,
                    )
                }
            }
        }
    }
}

@Composable
fun UserAvatar(
    name: String,
    photoUri: String?,
    size: Dp = 44.dp,
    backgroundColor: Color = WarningAmber,
    showUpiBadge: Boolean = false,
    useStarWhenEmpty: Boolean = false,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.size(size)) {
        if (!photoUri.isNullOrBlank()) {
            AsyncImage(
                model = photoUri,
                contentDescription = name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .border(1.5.dp, SurfaceWhite, CircleShape),
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(backgroundColor),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = if (useStarWhenEmpty) "✳" else UpiUtils.firstLetter(name),
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = (size.value * 0.42f).sp,
                )
            }
        }
        if (showUpiBadge) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 2.dp, y = 2.dp)
                    .size((size.value * 0.38f).dp)
                    .clip(CircleShape)
                    .background(BrandPurple)
                    .border(1.5.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "पे",
                    color = Color.White,
                    fontSize = (size.value * 0.2f).sp,
                    fontWeight = FontWeight.ExtraBold,
                )
            }
        }
    }
}

@Composable
fun VerifiedBadgeRow(verifiedName: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = Icons.Rounded.Verified,
            contentDescription = stringResource(R.string.cd_verified_badge),
            tint = SuccessGreen,
            modifier = Modifier.size(16.dp),
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = "Bank name: $verifiedName",
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = SuccessGreen,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun UpiAppBadge(
    appInfo: com.example.data.UpiAppInfo,
    compact: Boolean = false,
) {
    val badgeColor = Color(appInfo.badgeColorHex)
    Surface(
        color = badgeColor.copy(alpha = 0.13f),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.border(0.8.dp, badgeColor.copy(alpha = 0.35f), RoundedCornerShape(8.dp)),
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = if (compact) 6.dp else 8.dp,
                vertical = if (compact) 2.dp else 3.dp,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(if (compact) 6.dp else 7.dp)
                    .clip(CircleShape)
                    .background(badgeColor),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = appInfo.name,
                color = badgeColor,
                fontSize = if (compact) 10.sp else 11.sp,
                fontWeight = FontWeight.ExtraBold,
                maxLines = 1,
            )
        }
    }
}

data class ServiceTileSpec(
    val title: String,
    val icon: ImageVector,
    val tint: Color = BrandPurple,
    val badge: String? = null,
    val badgeColor: Color = OfferOrange,
    val bgTint: Color = SurfaceMuted,
    val customIcon: (@Composable () -> Unit)? = null,
    val onClick: () -> Unit,
)

@Composable
fun SectionGridCard(
    title: String,
    items: List<ServiceTileSpec>,
    promoText: String? = null,
    promoIcon: ImageVector? = null,
    promoCustomIcon: (@Composable () -> Unit)? = null,
    onMoreClick: (() -> Unit)? = null,
    headerAction: @Composable (() -> Unit)? = null,
) {
    Surface(
        color = SurfaceWhite,
        shape = RoundedCornerShape(20.dp),
        shadowElevation = 2.dp,
        tonalElevation = 0.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .border(0.6.dp, DividerSubtle.copy(alpha = 0.6f), RoundedCornerShape(20.dp)),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary,
                )
                headerAction?.invoke()
            }
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                items.forEach { item ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(onClick = item.onClick)
                            .padding(vertical = 4.dp, horizontal = 2.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(item.bgTint),
                                contentAlignment = Alignment.Center,
                            ) {
                                if (item.customIcon != null) {
                                    item.customIcon.invoke()
                                } else {
                                    Icon(
                                        imageVector = item.icon,
                                        contentDescription = item.title,
                                        tint = item.tint,
                                        modifier = Modifier.size(26.dp),
                                    )
                                }
                            }
                            if (item.badge != null) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopCenter)
                                        .offset(y = (-8).dp)
                                        .clip(RoundedCornerShape(6.dp))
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
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                lineHeight = 14.sp,
                            ),
                            color = TextPrimary,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
            if (promoText != null || onMoreClick != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (promoText != null) {
                        Surface(
                            color = SurfaceMuted,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .clickable { onMoreClick?.invoke() },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    text = promoText,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f),
                                )
                                if (promoCustomIcon != null) {
                                    promoCustomIcon.invoke()
                                } else if (promoIcon != null) {
                                    Icon(
                                        imageVector = promoIcon,
                                        contentDescription = null,
                                        tint = BrandPurple,
                                        modifier = Modifier.size(22.dp),
                                    )
                                }
                            }
                        }
                    }
                    if (onMoreClick != null) {
                        Surface(
                            color = SurfaceMuted,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .clickable(onClick = onMoreClick),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "More",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = BrandPurple,
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = "See more",
                                    tint = BrandPurple,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AnimatedSuccessCheck(
    modifier: Modifier = Modifier,
    size: Dp = 96.dp,
) {
    val scale = remember { Animatable(0.3f) }
    val checkProgress = remember { Animatable(0f) }
    val infiniteTransition = rememberInfiniteTransition(label = "ripple")
    val rippleRadius by infiniteTransition.animateFloat(
        initialValue = 0.55f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1300, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "ripple_r",
    )
    val rippleAlpha by infiniteTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1300, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "ripple_a",
    )

    LaunchedEffect(Unit) {
        scale.animateTo(1f, spring(dampingRatio = 0.55f, stiffness = 260f))
        checkProgress.animateTo(1f, tween(450, easing = FastOutSlowInEasing))
    }

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(this.size.width / 2f, this.size.height / 2f)
            val maxR = this.size.minDimension / 2f
            // Sound wave ripple ring
            drawCircle(
                color = SuccessGreen.copy(alpha = rippleAlpha),
                radius = maxR * rippleRadius,
                center = center,
            )
            // Main solid green circle
            val innerR = maxR * 0.62f * scale.value
            drawCircle(color = SuccessGreen, radius = innerR, center = center)

            // Animated checkmark stroke
            if (checkProgress.value > 0f) {
                val p = Path().apply {
                    moveTo(center.x - innerR * 0.42f, center.y + innerR * 0.02f)
                    lineTo(center.x - innerR * 0.12f, center.y + innerR * 0.34f)
                    lineTo(center.x + innerR * 0.45f, center.y - innerR * 0.30f)
                }
                val pm = PathMeasure()
                pm.setPath(p, false)
                val segment = Path()
                pm.getSegment(0f, pm.length * checkProgress.value, segment, true)
                drawPath(
                    path = segment,
                    color = Color.White,
                    style = Stroke(width = innerR * 0.2f, cap = StrokeCap.Round, join = StrokeJoin.Round),
                )
            }
        }
    }
}

@Composable
fun AnimatedProcessingRing(
    modifier: Modifier = Modifier,
    size: Dp = 84.dp,
) {
    val transition = rememberInfiniteTransition(label = "proc")
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(900, easing = LinearEasing)),
        label = "angle",
    )
    Canvas(modifier = modifier.size(size)) {
        val stroke = 7.dp.toPx()
        drawCircle(
            color = BrandPurpleLight,
            style = Stroke(width = stroke),
        )
        drawArc(
            color = BrandPurple,
            startAngle = angle,
            sweepAngle = 110f,
            useCenter = false,
            style = Stroke(width = stroke, cap = StrokeCap.Round),
        )
    }
}

@Composable
fun RealQrCodeCard(
    upiUri: String,
    displayName: String,
    upiId: String,
    modifier: Modifier = Modifier,
) {
    val qrBitmap = remember(upiUri) { UpiUtils.generateQrBitmap(upiUri, 520) }
    Surface(
        color = SurfaceWhite,
        shape = RoundedCornerShape(20.dp),
        tonalElevation = 2.dp,
        shadowElevation = 2.dp,
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(BrandPurple),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("पे", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "PhonePayy",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = BrandPurple,
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = displayName,
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary,
            )
            Spacer(modifier = Modifier.height(14.dp))
            if (qrBitmap != null) {
                Image(
                    bitmap = qrBitmap.asImageBitmap(),
                    contentDescription = "UPI QR code for $displayName",
                    modifier = Modifier
                        .size(210.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, DividerSubtle, RoundedCornerShape(12.dp))
                        .padding(8.dp),
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = upiId,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontFamily = com.example.ui.theme.JetBrainsMono,
                ),
                color = BrandPurple,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Scan with PhonePe • GPay • Paytm • BHIM",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
            )
        }
    }
}
