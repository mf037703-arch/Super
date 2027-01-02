package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleBright
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

/**
 * Reusable smooth horizontal shimmer skeleton box for realistic loading states.
 */
@Composable
fun ShimmerBox(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 14.dp,
) {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val translate by transition.animateFloat(
        initialValue = -300f,
        targetValue = 900f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1150, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "shimmer_x",
    )
    val brush = Brush.linearGradient(
        colors = listOf(
            Color(0xFFEDEAF3),
            Color(0xFFF7F5FB),
            Color(0xFFE3DDEC),
        ),
        start = Offset(translate, 0f),
        end = Offset(translate + 260f, 180f),
    )
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(brush),
    )
}

/**
 * Sleek horizontal purple sliding-pill loader inspired by high-trust fintech screens.
 */
@Composable
fun PurplePillLoader(
    title: String,
    subtitle: String = "Please do not press back or close the app",
    pillColor: Color = BrandPurpleBright,
    modifier: Modifier = Modifier,
) {
    val transition = rememberInfiniteTransition(label = "pill_loader")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 980, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "pill_phase",
    )
    val shimmer by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "pill_shimmer",
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Canvas(modifier = Modifier.size(width = 112.dp, height = 38.dp)) {
            val w = size.width
            val h = size.height
            drawRoundRect(
                color = pillColor.copy(alpha = 0.22f),
                topLeft = Offset.Zero,
                size = Size(w, h),
                cornerRadius = CornerRadius(h / 2f, h / 2f),
            )
            val innerW = w * 0.48f
            val innerX = (w - innerW) * phase
            drawRoundRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(pillColor, pillColor.copy(alpha = 0.8f), BrandPurple),
                    startX = innerX,
                    endX = innerX + innerW,
                ),
                topLeft = Offset(innerX + 2.dp.toPx(), 2.dp.toPx()),
                size = Size(innerW - 4.dp.toPx(), h - 4.dp.toPx()),
                cornerRadius = CornerRadius(h / 2f, h / 2f),
            )
            // Tiny travelling highlight sheen
            val sheenX = w * shimmer
            drawCircle(
                color = Color.White.copy(alpha = 0.38f),
                radius = h * 0.22f,
                center = Offset(sheenX, h * 0.35f),
            )
        }
        Spacer(modifier = Modifier.height(22.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = TextPrimary,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
            color = TextSecondary,
            textAlign = TextAlign.Center,
        )
    }
}

/**
 * Subtle glowing animated rainbow-purple border for "Ask PhonePayy AI" search bar.
 */
@Composable
fun animatedAiGlowBrush(): Brush {
    val transition = rememberInfiniteTransition(label = "ai_glow")
    val shift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 600f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "ai_shift",
    )
    return Brush.linearGradient(
        colors = listOf(
            Color(0xFF7C3AED),
            Color(0xFFEC4899),
            Color(0xFF3B82F6),
            Color(0xFF8B5CF6),
        ),
        start = Offset(shift - 300f, 0f),
        end = Offset(shift + 300f, 80f),
    )
}

/**
 * Smooth metallic sheen sweep overlay for realistic credit card mockups.
 */
@Composable
fun CardMetallicSheen(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "card_sheen")
    val x by transition.animateFloat(
        initialValue = -250f,
        targetValue = 850f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "sheen_x",
    )
    Box(
        modifier = modifier.background(
            Brush.linearGradient(
                colors = listOf(
                    Color.Transparent,
                    Color.White.copy(alpha = 0.08f),
                    Color.White.copy(alpha = 0.16f),
                    Color.Transparent,
                ),
                start = Offset(x, 0f),
                end = Offset(x + 190f, 240f),
            ),
        ),
    )
}

/**
 * Shimmer skeleton placeholder for Offer Zone loading state.
 */
@Composable
fun OfferZoneShimmerSkeleton(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        ShimmerBox(modifier = Modifier.fillMaxWidth(0.5f).height(22.dp), cornerRadius = 8.dp)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(2) {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1f).height(172.dp),
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        ShimmerBox(modifier = Modifier.fillMaxWidth().height(92.dp), cornerRadius = 12.dp)
                        ShimmerBox(modifier = Modifier.fillMaxWidth(0.75f).height(14.dp), cornerRadius = 6.dp)
                        ShimmerBox(modifier = Modifier.fillMaxWidth(0.55f).height(12.dp), cornerRadius = 6.dp)
                    }
                }
            }
        }
        ShimmerBox(modifier = Modifier.fillMaxWidth(0.6f).height(22.dp), cornerRadius = 8.dp)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(3) {
                ShimmerBox(modifier = Modifier.weight(1f).height(104.dp), cornerRadius = 16.dp)
            }
        }
    }
}

/**
 * Smooth animated gradient sparkline used in PhonePayy Invest stock cards.
 */
@Composable
fun AnimatedSparklineChart(
    points: List<Float>,
    color: Color = Color(0xFF0E9F6E),
    modifier: Modifier = Modifier,
) {
    val min = points.minOrNull() ?: 0f
    val max = (points.maxOrNull() ?: 1f).let { if (it <= min) min + 1f else it }
    val pulse by rememberInfiniteTransition(label = "spark_dot").animateFloat(
        initialValue = 0.65f,
        targetValue = 1.25f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "dot_r",
    )
    Canvas(modifier = modifier) {
        if (points.size < 2) return@Canvas
        val w = size.width
        val h = size.height
        val step = w / (points.size - 1)
        val linePath = Path()
        val fillPath = Path()
        points.forEachIndexed { i, v ->
            val x = i * step
            val y = h - ((v - min) / (max - min)) * (h * 0.78f) - h * 0.1f
            if (i == 0) {
                linePath.moveTo(x, y)
                fillPath.moveTo(x, h)
                fillPath.lineTo(x, y)
            } else {
                linePath.lineTo(x, y)
                fillPath.lineTo(x, y)
            }
        }
        fillPath.lineTo(w, h)
        fillPath.close()
        drawPath(
            path = fillPath,
            brush = Brush.verticalGradient(
                listOf(color.copy(alpha = 0.24f), Color.Transparent),
            ),
        )
        drawPath(
            path = linePath,
            color = color,
            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
        )
        val lastY = h - ((points.last() - min) / (max - min)) * (h * 0.78f) - h * 0.1f
        drawCircle(color = color.copy(alpha = 0.35f), radius = 4.5.dp.toPx() * pulse, center = Offset(w, lastY))
        drawCircle(color = color, radius = 2.5.dp.toPx(), center = Offset(w, lastY))
    }
}

/**
 * Tactile spring press scale modifier for crisp, realistic button/card feel.
 */
fun Modifier.bouncyPress(): Modifier = composed {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.965f else 1f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = 420f),
        label = "bouncy_scale",
    )
    this
        .scale(scale)
        .pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    val event = awaitPointerEvent(PointerEventPass.Initial)
                    pressed = event.changes.any { it.pressed }
                }
            }
        }
}

/**
 * Compact dark metallic pill badge used across hubs (e.g., 30+ Trusted Insurers, Powered by Bharat Connect).
 */
@Composable
fun TrustedFooterBadge(
    title: String,
    subtitle: String,
    accent: Color = BrandPurple,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(22.dp)
                .clip(CircleShape)
                .background(accent.copy(alpha = 0.14f)),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "✓",
                color = accent,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = TextPrimary,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
            )
        }
    }
}
