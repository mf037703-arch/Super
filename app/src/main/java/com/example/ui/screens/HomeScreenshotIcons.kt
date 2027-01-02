package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ---------------------------------------------------------------------------
// 1. LIVE ANIMATED HERO BANNER ARTWORK
// ---------------------------------------------------------------------------
@Composable
internal fun SsHeroArtwork(modifier: Modifier = Modifier) {
    val infinite = rememberInfiniteTransition(label = "hero_art")
    val floatY by infinite.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(tween(2400), RepeatMode.Reverse),
        label = "hero_float",
    )
    val boltGlow by infinite.animateFloat(
        initialValue = 0.55f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(tween(1300), RepeatMode.Reverse),
        label = "bolt_glow",
    )
    val sparklePulse by infinite.animateFloat(
        initialValue = 0.65f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(tween(1600), RepeatMode.Reverse),
        label = "sparkle",
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Dark blue-violet city skyline silhouette
        val skyColor = Color(0xFF0B0534).copy(alpha = 0.85f)
        val buildings = listOf(
            0.23f to 0.44f, 0.28f to 0.56f, 0.33f to 0.40f, 0.38f to 0.65f,
            0.44f to 0.48f, 0.50f to 0.62f, 0.56f to 0.42f, 0.61f to 0.58f,
            0.66f to 0.44f, 0.72f to 0.54f,
        )
        buildings.forEachIndexed { idx, (xf, hf) ->
            drawRoundRect(
                color = skyColor,
                topLeft = Offset(w * xf, h * (1f - hf)),
                size = Size(w * if (idx % 2 == 0) 0.052f else 0.044f, h * hf),
                cornerRadius = CornerRadius(3f, 3f),
            )
        }

        // Left: Bank building
        val bx = w * 0.01f
        val bw = w * 0.26f
        val bodyTop = h * 0.46f
        val roof = Path().apply {
            moveTo(bx - bw * 0.04f, bodyTop)
            lineTo(bx + bw * 0.5f, h * 0.14f)
            lineTo(bx + bw * 1.04f, bodyTop)
            close()
        }
        drawPath(roof, Brush.verticalGradient(listOf(Color(0xFFC7D2FE), Color(0xFF818CF8))))
        drawCircle(color = Color(0xFF4F46E5), radius = h * 0.055f, center = Offset(bx + bw * 0.5f, h * 0.34f))
        drawRect(color = Color(0xFFE0E7FF), topLeft = Offset(bx, bodyTop - h * 0.01f), size = Size(bw, h * 0.07f))
        drawRect(color = Color(0xFF2E1065), topLeft = Offset(bx + bw * 0.04f, bodyTop + h * 0.06f), size = Size(bw * 0.92f, h * 0.42f))
        listOf(0.11f, 0.33f, 0.56f, 0.78f).forEach { pf ->
            drawRoundRect(
                color = Color(0xFFA5B4FC),
                topLeft = Offset(bx + bw * pf, bodyTop + h * 0.06f),
                size = Size(bw * 0.11f, h * 0.42f),
                cornerRadius = CornerRadius(2f, 2f),
            )
        }
        drawRect(color = Color(0xFFC7D2FE), topLeft = Offset(bx - bw * 0.03f, h * 0.92f), size = Size(bw * 1.06f, h * 0.08f))

        // Stacked gold coins + gently bobbing rupee coin
        for (i in 0..2) {
            drawRoundRect(
                color = if (i % 2 == 0) Color(0xFFF59E0B) else Color(0xFFD97706),
                topLeft = Offset(bx + bw * 0.85f, h * (0.90f - i * 0.07f)),
                size = Size(h * 0.24f, h * 0.06f),
                cornerRadius = CornerRadius(4f, 4f),
            )
        }
        val coinCenter = Offset(bx + bw * 0.78f, h * 0.84f + floatY)
        drawCircle(color = Color(0xFFD97706), radius = h * 0.16f, center = coinCenter)
        drawCircle(color = Color(0xFFFBBF24), radius = h * 0.135f, center = coinCenter)

        // Subtle floating star sparkles
        val sp1 = Offset(w * 0.04f, h * 0.20f + floatY * 0.6f)
        drawCircle(color = Color(0xFF818CF8).copy(alpha = 0.6f * sparklePulse), radius = 3.5f * sparklePulse, center = sp1)
        val sp2 = Offset(w * 0.56f, h * 0.86f - floatY * 0.6f)
        drawCircle(color = Color(0xFF60A5FA).copy(alpha = 0.6f * sparklePulse), radius = 4f * sparklePulse, center = sp2)

        // Right side: tilted bill receipt
        rotate(-14f, pivot = Offset(w * 0.68f, h * 0.72f)) {
            drawRoundRect(
                brush = Brush.verticalGradient(listOf(Color(0xFFC7D2FE), Color(0xFF818CF8))),
                topLeft = Offset(w * 0.635f, h * 0.44f),
                size = Size(w * 0.092f, h * 0.46f),
                cornerRadius = CornerRadius(7f, 7f),
            )
            repeat(3) { idx ->
                drawLine(
                    color = Color(0xFF3730A3).copy(alpha = 0.6f),
                    start = Offset(w * 0.652f, h * (0.55f + idx * 0.09f)),
                    end = Offset(w * 0.708f, h * (0.55f + idx * 0.09f)),
                    strokeWidth = 3f,
                    cap = StrokeCap.Round,
                )
            }
        }
        drawCircle(color = Color(0xFFF59E0B), radius = h * 0.09f, center = Offset(w * 0.64f, h * 0.48f + floatY * 0.8f))

        // Smartphone tilted on right with purple circle & glowing animated lightning bolt
        rotate(13f, pivot = Offset(w * 0.81f, h * 0.56f)) {
            val px = w * 0.745f
            val py = h * 0.14f
            val pw = w * 0.135f
            val ph = h * 0.82f
            drawRoundRect(color = Color(0xFF4338CA), topLeft = Offset(px - 4f, py + 4f), size = Size(pw, ph), cornerRadius = CornerRadius(14f, 14f))
            drawRoundRect(color = Color(0xFFEEF2FF), topLeft = Offset(px, py), size = Size(pw, ph), cornerRadius = CornerRadius(14f, 14f))
            drawCircle(color = Color(0xFF5F259F), radius = pw * 0.27f, center = Offset(px + pw * 0.5f, py + ph * 0.46f))
            drawCircle(color = Color.White, radius = pw * 0.11f, center = Offset(px + pw * 0.5f, py + ph * 0.46f), style = Stroke(2.2f))
        }
        val bx2 = w * 0.865f
        val by2 = h * 0.08f + floatY * 0.5f
        drawCircle(
            color = Color(0xFFFACC15).copy(alpha = 0.18f * boltGlow),
            radius = h * 0.20f,
            center = Offset(bx2 + 2f, by2 + h * 0.18f),
        )
        val bolt = Path().apply {
            moveTo(bx2 + 5f, by2)
            lineTo(bx2 - 14f, by2 + h * 0.20f)
            lineTo(bx2 + 2f, by2 + h * 0.20f)
            lineTo(bx2 - 8f, by2 + h * 0.38f)
            lineTo(bx2 + 16f, by2 + h * 0.15f)
            lineTo(bx2 + 2f, by2 + h * 0.15f)
            close()
        }
        drawPath(bolt, Color(0xFFFACC15).copy(alpha = boltGlow))

        // Metro/Bus pass pink card bottom-right
        rotate(-6f, pivot = Offset(w * 0.77f, h * 0.84f)) {
            drawRoundRect(
                brush = Brush.horizontalGradient(listOf(Color(0xFFF0ABFC), Color(0xFFA855F7))),
                topLeft = Offset(w * 0.69f, h * 0.70f),
                size = Size(w * 0.155f, h * 0.28f),
                cornerRadius = CornerRadius(8f, 8f),
            )
            drawRoundRect(color = Color.White.copy(alpha = 0.7f), topLeft = Offset(w * 0.71f, h * 0.77f), size = Size(w * 0.06f, h * 0.10f), cornerRadius = CornerRadius(3f, 3f))
        }

        // First-aid medical kit on far right
        val kx = w * 0.895f
        val ky = h * 0.65f
        val kw = w * 0.098f
        val kh = h * 0.34f
        drawRoundRect(color = Color(0xFFFBBF24), topLeft = Offset(kx + kw * 0.28f, ky - h * 0.06f), size = Size(kw * 0.44f, h * 0.08f), cornerRadius = CornerRadius(4f, 4f), style = Stroke(3.5f))
        drawRoundRect(color = Color(0xFFFDBA74), topLeft = Offset(kx, ky), size = Size(kw, kh), cornerRadius = CornerRadius(9f, 9f))
        val cx = kx + kw / 2f
        val cy = ky + kh * 0.54f
        drawLine(Color(0xFFDC2626), Offset(cx - 7f, cy), Offset(cx + 7f, cy), 4.5f, StrokeCap.Round)
        drawLine(Color(0xFFDC2626), Offset(cx, cy - 7f), Offset(cx, cy + 7f), 4.5f, StrokeCap.Round)
    }
}

// ---------------------------------------------------------------------------
// 2. MONEY TRANSFERS 4 PURPLE CIRCLES
// ---------------------------------------------------------------------------
@Composable
internal fun SsTransferMobileCircle(size: Dp = 56.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val c = Offset(w / 2f, h / 2f)
        drawCircle(Brush.verticalGradient(listOf(Color(0xFF7D00EC), Color(0xFF5D00C8))), radius = w * 0.49f, center = c)
        rotate(-8f, pivot = c) {
            drawRoundRect(color = Color(0xFFD9C6FA), topLeft = Offset(w * 0.29f, h * 0.20f), size = Size(w * 0.42f, h * 0.62f), cornerRadius = CornerRadius(w * 0.09f))
            drawRoundRect(color = Color(0xFF6B21A8), topLeft = Offset(w * 0.34f, h * 0.28f), size = Size(w * 0.32f, h * 0.43f), cornerRadius = CornerRadius(w * 0.05f), style = Stroke(w * 0.035f))
            val handset = Path().apply {
                moveTo(w * 0.43f, h * 0.38f)
                quadraticTo(w * 0.41f, h * 0.53f, w * 0.56f, h * 0.59f)
            }
            drawPath(handset, Color(0xFF6B21A8), style = Stroke(width = w * 0.065f, cap = StrokeCap.Round))
        }
    }
}

@Composable
internal fun SsTransferBankCircle(size: Dp = 56.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val c = Offset(w / 2f, h / 2f)
        drawCircle(Brush.verticalGradient(listOf(Color(0xFF7D00EC), Color(0xFF5D00C8))), radius = w * 0.49f, center = c)
        val lil = Color(0xFFE9D5FF)
        val roof = Path().apply {
            moveTo(w * 0.50f, h * 0.20f)
            lineTo(w * 0.18f, h * 0.42f)
            lineTo(w * 0.82f, h * 0.42f)
            close()
        }
        drawPath(roof, lil)
        listOf(0.24f, 0.40f, 0.56f, 0.70f).forEach { pf ->
            drawRoundRect(color = lil, topLeft = Offset(w * pf, h * 0.46f), size = Size(w * 0.08f, h * 0.26f), cornerRadius = CornerRadius(2f))
        }
        drawRoundRect(color = Color(0xFFC4B5FD), topLeft = Offset(w * 0.18f, h * 0.74f), size = Size(w * 0.64f, h * 0.09f), cornerRadius = CornerRadius(4f))
    }
}

@Composable
internal fun SsTransferWalletCircle(size: Dp = 56.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val c = Offset(w / 2f, h / 2f)
        drawCircle(Brush.verticalGradient(listOf(Color(0xFF7D00EC), Color(0xFF5D00C8))), radius = w * 0.49f, center = c)
        rotate(-14f, pivot = Offset(w * 0.45f, h * 0.34f)) {
            drawRoundRect(color = Color(0xFFC4B5FD), topLeft = Offset(w * 0.26f, h * 0.18f), size = Size(w * 0.40f, h * 0.26f), cornerRadius = CornerRadius(w * 0.05f))
        }
        drawRoundRect(color = Color(0xFFEDE9FE), topLeft = Offset(w * 0.20f, h * 0.34f), size = Size(w * 0.58f, h * 0.44f), cornerRadius = CornerRadius(w * 0.11f))
        drawRoundRect(color = Color(0xFFC4B5FD), topLeft = Offset(w * 0.56f, h * 0.48f), size = Size(w * 0.26f, h * 0.17f), cornerRadius = CornerRadius(w * 0.08f))
        drawCircle(color = Color(0xFF5D00C8), radius = w * 0.038f, center = Offset(w * 0.67f, h * 0.565f))
    }
}

@Composable
internal fun SsTransferBalanceCircle(size: Dp = 56.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Brush.verticalGradient(listOf(Color(0xFF7D00EC), Color(0xFF5D00C8)))),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            drawRoundRect(color = Color(0xFFC4B5FD), topLeft = Offset(w * 0.25f, h * 0.20f), size = Size(w * 0.50f, h * 0.62f), cornerRadius = CornerRadius(w * 0.10f))
            drawRoundRect(color = Color(0xFFEDE9FE), topLeft = Offset(w * 0.28f, h * 0.32f), size = Size(w * 0.44f, h * 0.42f), cornerRadius = CornerRadius(w * 0.06f))
        }
        Text(
            text = "₹",
            color = Color(0xFF5D00C8),
            fontSize = (size.value * 0.34f).sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.offset(y = 2.dp),
        )
    }
}

// ---------------------------------------------------------------------------
// 3. PROMO STRIP, CYLINDER, LOANS & PRECIOUS METALS (3D REALISTIC)
// ---------------------------------------------------------------------------
@Composable
internal fun SsGold24kCircleBadge(size: Dp = 30.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .border(2.5.dp, Color(0xFFDC2626), CircleShape)
            .background(Brush.radialGradient(listOf(Color(0xFFFEF08A), Color(0xFFFACC15)))),
        contentAlignment = Alignment.Center,
    ) {
        Text("24k", color = Color(0xFF7C2D12), fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
internal fun SsCylinderIcon(size: Dp = 30.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        drawArc(
            color = Color(0xFF991B1B),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.28f, h * 0.08f),
            size = Size(w * 0.44f, h * 0.22f),
            style = Stroke(width = w * 0.08f, cap = StrokeCap.Round),
        )
        drawRect(color = Color(0xFF475569), topLeft = Offset(w * 0.44f, h * 0.18f), size = Size(w * 0.12f, h * 0.10f))
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(Color(0xFFEF4444), Color(0xFFDC2626), Color(0xFF991B1B))),
            topLeft = Offset(w * 0.20f, h * 0.28f),
            size = Size(w * 0.60f, h * 0.58f),
            cornerRadius = CornerRadius(w * 0.17f),
        )
        drawRoundRect(
            color = Color.White.copy(alpha = 0.24f),
            topLeft = Offset(w * 0.27f, h * 0.36f),
            size = Size(w * 0.09f, h * 0.40f),
            cornerRadius = CornerRadius(w * 0.04f),
        )
        drawLine(Color(0xFF7F1D1D).copy(alpha = 0.5f), Offset(w * 0.21f, h * 0.58f), Offset(w * 0.79f, h * 0.58f), strokeWidth = 1.2.dp.toPx())
        drawRoundRect(color = Color(0xFF7F1D1D), topLeft = Offset(w * 0.25f, h * 0.84f), size = Size(w * 0.50f, h * 0.09f), cornerRadius = CornerRadius(2.dp.toPx()))
    }
}

@Composable
internal fun SsPersonLoanIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Person head & shaded dark hair
        drawCircle(color = Color(0xFF451A03), radius = w * 0.15f, center = Offset(w * 0.36f, h * 0.22f))
        drawCircle(color = Color(0xFFFED7AA), radius = w * 0.135f, center = Offset(w * 0.38f, h * 0.25f))
        drawArc(color = Color(0xFF451A03), startAngle = 185f, sweepAngle = 175f, useCenter = true, topLeft = Offset(w * 0.23f, h * 0.09f), size = Size(w * 0.30f, h * 0.20f))
        // Purple collared shirt with V-neck & sleeve shadow
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color(0xFFA78BFA), Color(0xFF7C3AED))),
            topLeft = Offset(w * 0.14f, h * 0.42f),
            size = Size(w * 0.46f, h * 0.46f),
            cornerRadius = CornerRadius(w * 0.14f),
        )
        val collar = Path().apply {
            moveTo(w * 0.31f, h * 0.42f)
            lineTo(w * 0.38f, h * 0.54f)
            lineTo(w * 0.45f, h * 0.42f)
            close()
        }
        drawPath(collar, Color(0xFFEDE9FE))
        // Golden-brown money sack beside person
        drawOval(
            brush = Brush.radialGradient(listOf(Color(0xFFD97706), Color(0xFF92400E)), center = Offset(w * 0.62f, h * 0.62f), radius = w * 0.30f),
            topLeft = Offset(w * 0.44f, h * 0.45f),
            size = Size(w * 0.42f, h * 0.43f),
        )
        drawRoundRect(color = Color(0xFFB45309), topLeft = Offset(w * 0.54f, h * 0.36f), size = Size(w * 0.22f, h * 0.11f), cornerRadius = CornerRadius(3f))
    }
}

@Composable
internal fun SsMutualFundLoanIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // 3D emerald/teal ascending bars with bright top highlights
        drawRoundRect(brush = Brush.verticalGradient(listOf(Color(0xFF5EEAD4), Color(0xFF14B8A6))), topLeft = Offset(w * 0.14f, h * 0.52f), size = Size(w * 0.17f, h * 0.34f), cornerRadius = CornerRadius(3f))
        drawRoundRect(brush = Brush.verticalGradient(listOf(Color(0xFF2DD4BF), Color(0xFF0D9488))), topLeft = Offset(w * 0.32f, h * 0.34f), size = Size(w * 0.17f, h * 0.52f), cornerRadius = CornerRadius(3f))
        drawRoundRect(brush = Brush.verticalGradient(listOf(Color(0xFF14B8A6), Color(0xFF0F766E))), topLeft = Offset(w * 0.50f, h * 0.16f), size = Size(w * 0.17f, h * 0.70f), cornerRadius = CornerRadius(3f))
        // Foreground shaded money bag
        drawOval(
            brush = Brush.radialGradient(listOf(Color(0xFFB45309), Color(0xFF78350F)), center = Offset(w * 0.65f, h * 0.65f), radius = w * 0.30f),
            topLeft = Offset(w * 0.46f, h * 0.48f),
            size = Size(w * 0.42f, h * 0.40f),
        )
        drawRoundRect(color = Color(0xFF92400E), topLeft = Offset(w * 0.58f, h * 0.40f), size = Size(w * 0.18f, h * 0.10f), cornerRadius = CornerRadius(2f))
    }
}

@Composable
internal fun SsGoldLoanIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Two tilted 3D gold bangles with coral inner rim + sparkle
        rotate(-8f, pivot = Offset(w * 0.36f, h * 0.40f)) {
            drawOval(color = Color(0xFFDC2626), topLeft = Offset(w * 0.10f, h * 0.38f), size = Size(w * 0.50f, h * 0.25f), style = Stroke(w * 0.08f))
            drawOval(color = Color(0xFFFBBF24), topLeft = Offset(w * 0.10f, h * 0.18f), size = Size(w * 0.50f, h * 0.25f), style = Stroke(w * 0.08f))
            drawOval(color = Color(0xFFFEF08A), topLeft = Offset(w * 0.12f, h * 0.19f), size = Size(w * 0.46f, h * 0.22f), style = Stroke(w * 0.025f))
        }
        // 4-point gold sparkle top right
        drawLine(Color(0xFFFACC15), Offset(w * 0.68f, h * 0.14f), Offset(w * 0.68f, h * 0.28f), strokeWidth = w * 0.045f, cap = StrokeCap.Round)
        drawLine(Color(0xFFFACC15), Offset(w * 0.61f, h * 0.21f), Offset(w * 0.75f, h * 0.21f), strokeWidth = w * 0.045f, cap = StrokeCap.Round)
        // Shaded money sack
        drawOval(brush = Brush.radialGradient(listOf(Color(0xFFD97706), Color(0xFF78350F))), topLeft = Offset(w * 0.44f, h * 0.42f), size = Size(w * 0.42f, h * 0.46f))
        drawRoundRect(color = Color(0xFFB45309), topLeft = Offset(w * 0.56f, h * 0.32f), size = Size(w * 0.18f, h * 0.12f), cornerRadius = CornerRadius(3f))
    }
}

@Composable
internal fun SsCreditScoreGaugeIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val pad = w * 0.14f
        val arcSize = Size(w - pad * 2, h - pad * 2)
        // Sky blue semi-circle gauge backing
        drawArc(Color(0xFFBAE6FD), 180f, 180f, true, Offset(pad + 2f, pad + 2f), Size(arcSize.width - 4f, arcSize.height - 4f))
        val stroke = Stroke(width = w * 0.15f, cap = StrokeCap.Round)
        drawArc(Color(0xFFEF4444), 180f, 44f, false, Offset(pad, pad), arcSize, style = stroke)
        drawArc(Color(0xFFF59E0B), 228f, 44f, false, Offset(pad, pad), arcSize, style = stroke)
        drawArc(Color(0xFF3B82F6), 276f, 44f, false, Offset(pad, pad), arcSize, style = stroke)
        drawArc(Color(0xFF10B981), 324f, 36f, false, Offset(pad, pad), arcSize, style = stroke)
        drawLine(Color(0xFF0F172A), Offset(w * 0.5f, h * 0.56f), Offset(w * 0.72f, h * 0.28f), strokeWidth = w * 0.08f, cap = StrokeCap.Round)
        drawCircle(Color(0xFF0F172A), radius = w * 0.085f, center = Offset(w * 0.5f, h * 0.56f))
    }
}

@Composable
internal fun SsSavingsJarIcon(isGold: Boolean, size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Shaded glass jar
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color(0xFF93C5FD), Color(0xFF3B82F6))),
            topLeft = Offset(w * 0.21f, h * 0.24f),
            size = Size(w * 0.58f, h * 0.64f),
            cornerRadius = CornerRadius(w * 0.15f),
        )
        // Red screw cap with highlight
        drawRoundRect(color = Color(0xFFDC2626), topLeft = Offset(w * 0.25f, h * 0.12f), size = Size(w * 0.50f, h * 0.14f), cornerRadius = CornerRadius(w * 0.06f))
        drawRoundRect(color = Color(0xFFFCA5A5).copy(alpha = 0.5f), topLeft = Offset(w * 0.30f, h * 0.14f), size = Size(w * 0.24f, h * 0.04f), cornerRadius = CornerRadius(2f))
        // Dark inside well
        drawOval(color = Color(0xFF0F172A), topLeft = Offset(w * 0.27f, h * 0.41f), size = Size(w * 0.46f, h * 0.40f))
        // Coins inside
        val c1 = if (isGold) Color(0xFFF59E0B) else Color(0xFF64748B)
        val c2 = if (isGold) Color(0xFFFDE047) else Color(0xFFE2E8F0)
        drawCircle(c1, radius = w * 0.135f, center = Offset(w * 0.42f, h * 0.64f))
        drawCircle(c2, radius = w * 0.125f, center = Offset(w * 0.58f, h * 0.57f))
        drawCircle(Color.White.copy(alpha = 0.35f), radius = w * 0.04f, center = Offset(w * 0.55f, h * 0.53f))
        // Vertical glass shine strip
        drawRoundRect(color = Color.White.copy(alpha = 0.30f), topLeft = Offset(w * 0.26f, h * 0.30f), size = Size(w * 0.06f, h * 0.46f), cornerRadius = CornerRadius(w * 0.03f))
    }
}

@Composable
internal fun SsGold24kBarIcon(size: Dp = 36.dp) {
    val inf = rememberInfiniteTransition(label = "gold_sheen")
    val sheen by inf.animateFloat(
        initialValue = -0.3f,
        targetValue = 1.4f,
        animationSpec = infiniteRepeatable(tween(2600, easing = LinearEasing)),
        label = "sheen",
    )
    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            drawRoundRect(
                brush = Brush.verticalGradient(listOf(Color(0xFFFCD34D), Color(0xFFF59E0B), Color(0xFFD97706))),
                topLeft = Offset(w * 0.17f, h * 0.15f),
                size = Size(w * 0.66f, h * 0.72f),
                cornerRadius = CornerRadius(w * 0.14f),
            )
            // Subtle moving metallic sheen
            val sx = w * (0.20f + sheen * 0.55f)
            if (sx in w * 0.18f..w * 0.80f) {
                drawLine(
                    color = Color.White.copy(alpha = 0.38f),
                    start = Offset(sx, h * 0.18f),
                    end = Offset((sx - w * 0.12f).coerceAtLeast(w * 0.18f), h * 0.82f),
                    strokeWidth = w * 0.10f,
                )
            }
            drawRoundRect(
                color = Color(0xFFFEF08A),
                topLeft = Offset(w * 0.23f, h * 0.21f),
                size = Size(w * 0.54f, h * 0.60f),
                cornerRadius = CornerRadius(w * 0.10f),
                style = Stroke(w * 0.045f),
            )
        }
        Text("24k", color = Color(0xFF92400E), fontSize = 9.5.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
internal fun SsSilverCoinIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val c = Offset(w / 2f, h / 2f)
        drawCircle(color = Color(0xFF94A3B8), radius = w * 0.42f, center = c)
        drawCircle(brush = Brush.radialGradient(listOf(Color(0xFFF8FAFC), Color(0xFFDBEAFE), Color(0xFF94A3B8))), radius = w * 0.36f, center = c)
        drawCircle(color = Color(0xFF64748B), radius = w * 0.26f, center = c, style = Stroke(w * 0.04f))
        // Stylized lotus crest inside silver coin
        drawOval(color = Color(0xFF475569), topLeft = Offset(w * 0.42f, h * 0.34f), size = Size(w * 0.16f, h * 0.30f), style = Stroke(w * 0.045f))
        drawOval(color = Color(0xFF475569), topLeft = Offset(w * 0.33f, h * 0.44f), size = Size(w * 0.34f, h * 0.16f), style = Stroke(w * 0.045f))
    }
}

@Composable
internal fun SsPlatinumRingIcon(size: Dp = 30.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        drawOval(
            color = Color(0xFF475569),
            topLeft = Offset(w * 0.12f, h * 0.18f),
            size = Size(w * 0.76f, h * 0.64f),
            style = Stroke(width = w * 0.18f),
        )
        drawOval(
            brush = Brush.horizontalGradient(listOf(Color(0xFFE2E8F0), Color(0xFFFFFFFF), Color(0xFF94A3B8))),
            topLeft = Offset(w * 0.12f, h * 0.14f),
            size = Size(w * 0.76f, h * 0.64f),
            style = Stroke(width = w * 0.11f),
        )
    }
}

// ---------------------------------------------------------------------------
// 4. SHARE / STOCK ICONS & SHARP SPARKLINE
// ---------------------------------------------------------------------------
@Composable
internal fun SsStockShareLogo(
    ticker: String,
    size: Dp = 44.dp,
) {
    when (ticker) {
        "SBI" -> {
            Box(
                modifier = Modifier
                    .size(size)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(listOf(Color(0xFF2E2A8E), Color(0xFF1D1A6B)))),
                contentAlignment = Alignment.Center,
            ) {
                Canvas(modifier = Modifier.size(size * 0.58f)) {
                    val w = this.size.width
                    val h = this.size.height
                    drawCircle(color = Color.White, radius = w * 0.44f, center = Offset(w * 0.5f, h * 0.5f), style = Stroke(width = w * 0.24f))
                    drawRect(color = Color(0xFF231F78), topLeft = Offset(w * 0.43f, h * 0.52f), size = Size(w * 0.14f, h * 0.48f))
                    drawCircle(color = Color.White, radius = w * 0.12f, center = Offset(w * 0.5f, h * 0.5f))
                }
            }
        }
        "TCS" -> {
            Box(
                modifier = Modifier
                    .size(size)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(listOf(Color(0xFFB83384), Color(0xFF881E5E))))
                    .border(1.dp, Color(0xFFD972AF).copy(alpha = 0.45f), CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text("T", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = (size.value * 0.44f).sp)
            }
        }
        "ETERNAL" -> {
            Box(
                modifier = Modifier
                    .size(size)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(listOf(Color(0xFF1F2937), Color(0xFF090D16))))
                    .border(1.dp, Color(0xFF374151), CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text("e", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = (size.value * 0.46f).sp)
            }
        }
        else -> {
            Box(
                modifier = Modifier
                    .size(size)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(listOf(Color(0xFF0055A2), Color(0xFF003266)))),
                contentAlignment = Alignment.Center,
            ) {
                Canvas(modifier = Modifier.size(size * 0.54f)) {
                    val w = this.size.width
                    val h = this.size.height
                    drawRect(color = Color.White, topLeft = Offset(w * 0.06f, h * 0.06f), size = Size(w * 0.88f, h * 0.88f))
                    drawRect(color = Color(0xFFDC2626), topLeft = Offset(w * 0.14f, h * 0.14f), size = Size(w * 0.72f, h * 0.72f))
                    drawRect(color = Color.White, topLeft = Offset(w * 0.28f, h * 0.28f), size = Size(w * 0.44f, h * 0.44f))
                    drawRect(color = Color(0xFF004C8F), topLeft = Offset(w * 0.37f, h * 0.37f), size = Size(w * 0.26f, h * 0.26f))
                }
            }
        }
    }
}

@Composable
internal fun SsStockSparkline(
    points: List<Float>,
    color: Color,
    modifier: Modifier = Modifier,
) {
    val min = points.minOrNull() ?: 0f
    val max = (points.maxOrNull() ?: 1f).let { if (it <= min) min + 1f else it }
    Canvas(modifier = modifier) {
        if (points.size < 2) return@Canvas
        val w = this.size.width
        val h = this.size.height
        val step = w / (points.size - 1)
        val linePath = Path()
        val fillPath = Path()
        points.forEachIndexed { i, v ->
            val x = i * step
            val y = h - ((v - min) / (max - min)) * (h * 0.82f) - h * 0.06f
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
                listOf(color.copy(alpha = 0.22f), color.copy(alpha = 0.03f), Color.Transparent),
            ),
        )
        drawPath(
            path = linePath,
            color = color,
            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round),
        )
    }
}
