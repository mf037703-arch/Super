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
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BrandPurple
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Crisp, zero-latency Compose vector bank logo badges modeled after major Indian banks.
 */
@Composable
fun BankLogoBadge(
    bankIdentifier: String,
    size: Dp = 40.dp,
    withWhiteRing: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val key = remember(bankIdentifier) { bankIdentifier.uppercase() }
    val innerSize = if (withWhiteRing) size * 0.68f else size

    Box(
        modifier = modifier
            .size(size)
            .then(
                if (withWhiteRing) {
                    Modifier
                        .clip(CircleShape)
                        .background(Color.White)
                        .border(1.dp, Color(0xFFEAEAF0), CircleShape)
                } else {
                    Modifier
                },
            ),
        contentAlignment = Alignment.Center,
    ) {
        when {
            key.contains("SBI") || key.contains("STATE BANK") -> SbiLogo(innerSize)
            key.contains("PNB") || key.contains("PUNJAB NATIONAL") -> PnbLogo(innerSize)
            key.contains("BOB") || key.contains("BARODA") -> BobLogo(innerSize)
            key.contains("APB") || key.contains("AIRTEL") -> AirtelBankLogo(innerSize)
            key.contains("IPPB") || key.contains("INDIA POST") -> IppbLogo(innerSize)
            key.contains("UBI") || key.contains("UNION BANK") -> UnionBankLogo(innerSize)
            key.contains("HDFC") -> HdfcLogo(innerSize)
            key.contains("CNRB") || key.contains("CANARA") -> CanaraLogo(innerSize)
            key.contains("KMB") || key.contains("KOTAK") -> KotakLogo(innerSize)
            key.contains("ICIC") -> IciciLogo(innerSize)
            key.contains("FINO") -> FinoLogo(innerSize)
            key.contains("AXIS") || key.contains("UTIB") -> AxisLogo(innerSize)
            key.contains("YES") -> YesBankLogo(innerSize)
            key.contains("PYTM") || key.contains("PAYTM") || key.contains("PPBL") -> PaytmBankLogo(innerSize)
            key.contains("BOI") || key.contains("BANK OF INDIA") -> BoiLogo(innerSize)
            key.contains("IDFC") -> IdfcLogo(innerSize)
            key.contains("INDUS") -> IndusIndLogo(innerSize)
            key.contains("FED") -> FederalLogo(innerSize)
            key.contains("UPI_LITE") || key.contains("UPI LITE") -> UpiLiteLogo(innerSize)
            key.contains("ADARSH") -> AdarshLogo(innerSize)
            key.contains("ABHYUDAYA") || key.contains("AHILYANAGAR") -> EmblemSealLogo(innerSize, Color(0xFF1E6FBF), Color(0xFFFFD54F))
            key.contains("AHMEDABAD") -> EmblemSealLogo(innerSize, Color(0xFFD32F2F), Color(0xFFFFFFFF), ringOnly = true)
            else -> GenericBankEmblem(innerSize)
        }
    }
}

@Composable
private fun SbiLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val r = this.size.minDimension / 2f
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        drawCircle(color = Color(0xFF0077D4), radius = r * 0.96f, center = c)
        // White keyhole circle
        drawCircle(color = Color.White, radius = r * 0.23f, center = Offset(c.x, c.y - r * 0.04f))
        // White vertical slot down to bottom
        drawRect(
            color = Color.White,
            topLeft = Offset(c.x - r * 0.095f, c.y + r * 0.10f),
            size = Size(r * 0.19f, r * 0.88f),
        )
    }
}

@Composable
private fun PnbLogo(size: Dp) {
    Box(
        modifier = Modifier.size(size),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            val gold = Color(0xFFF6B700)
            // Stylized Devanagari 'प' / PNB emblem
            val strokeW = w * 0.16f
            // Left curve
            val leftPath = Path().apply {
                moveTo(w * 0.22f, h * 0.24f)
                lineTo(w * 0.22f, h * 0.50f)
                quadraticTo(w * 0.22f, h * 0.68f, w * 0.44f, h * 0.68f)
                lineTo(w * 0.66f, h * 0.62f)
            }
            drawPath(leftPath, gold, style = Stroke(width = strokeW, cap = StrokeCap.Butt, join = StrokeJoin.Round))
            // Right vertical bar
            drawLine(
                color = gold,
                start = Offset(w * 0.66f, h * 0.22f),
                end = Offset(w * 0.66f, h * 0.84f),
                strokeWidth = strokeW,
                cap = StrokeCap.Butt,
            )
            // Small top accent bars for PNB motif
            drawRect(color = gold, topLeft = Offset(w * 0.18f, h * 0.20f), size = Size(w * 0.18f, h * 0.09f))
            drawRect(color = gold, topLeft = Offset(w * 0.54f, h * 0.20f), size = Size(w * 0.22f, h * 0.09f))
        }
    }
}

@Composable
private fun BobLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val orange = Color(0xFFF15A24)
        // Left radiating fan strokes
        for (i in 0..4) {
            val yStart = h * (0.28f + i * 0.11f)
            drawLine(
                color = orange,
                start = Offset(w * 0.12f, h * 0.80f),
                end = Offset(w * (0.42f - i * 0.02f), yStart),
                strokeWidth = w * 0.065f,
                cap = StrokeCap.Round,
            )
        }
        // Stylized double-loop B
        val bPath = Path().apply {
            moveTo(w * 0.36f, h * 0.24f)
            lineTo(w * 0.66f, h * 0.24f)
            cubicTo(w * 0.90f, h * 0.24f, w * 0.88f, h * 0.50f, w * 0.62f, h * 0.50f)
            cubicTo(w * 0.92f, h * 0.50f, w * 0.88f, h * 0.80f, w * 0.56f, h * 0.80f)
            lineTo(w * 0.26f, h * 0.80f)
        }
        drawPath(bPath, orange, style = Stroke(width = w * 0.09f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
private fun AirtelBankLogo(size: Dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Color(0xFFC40000)),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "k₹",
            color = Color.White,
            fontSize = (size.value * 0.36f).sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = (-2).sp,
        )
    }
}

@Composable
private fun IppbLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val r = this.size.minDimension / 2f
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        drawCircle(color = Color(0xFF4A102C), radius = r * 0.96f, center = c)
        // Golden winged India Post arc
        val wing = Path().apply {
            moveTo(c.x - r * 0.68f, c.y - r * 0.08f)
            quadraticTo(c.x - r * 0.10f, c.y - r * 0.34f, c.x + r * 0.62f, c.y - r * 0.28f)
            quadraticTo(c.x + r * 0.10f, c.y - r * 0.02f, c.x - r * 0.52f, c.y + r * 0.24f)
            close()
        }
        drawPath(wing, Color(0xFFFFCA28))
        drawLine(
            color = Color(0xFFE53935),
            start = Offset(c.x - r * 0.58f, c.y + r * 0.05f),
            end = Offset(c.x + r * 0.50f, c.y - r * 0.14f),
            strokeWidth = r * 0.11f,
            cap = StrokeCap.Round,
        )
        drawRoundRect(
            color = Color.White.copy(alpha = 0.85f),
            topLeft = Offset(c.x - r * 0.22f, c.y + r * 0.26f),
            size = Size(r * 0.82f, r * 0.14f),
            cornerRadius = CornerRadius(r * 0.06f),
        )
    }
}

@Composable
private fun UnionBankLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val sw = w * 0.14f
        // Red left-bottom U curve
        val redPath = Path().apply {
            moveTo(w * 0.22f, h * 0.24f)
            lineTo(w * 0.22f, h * 0.62f)
            cubicTo(w * 0.22f, h * 0.88f, w * 0.52f, h * 0.88f, w * 0.52f, h * 0.62f)
            lineTo(w * 0.52f, h * 0.42f)
        }
        drawPath(redPath, Color(0xFFE51937), style = Stroke(width = sw, cap = StrokeCap.Round))
        // Blue right-top inverted U curve
        val bluePath = Path().apply {
            moveTo(w * 0.48f, h * 0.58f)
            lineTo(w * 0.48f, h * 0.36f)
            cubicTo(w * 0.48f, h * 0.12f, w * 0.78f, h * 0.12f, w * 0.78f, h * 0.38f)
            lineTo(w * 0.78f, h * 0.76f)
        }
        drawPath(bluePath, Color(0xFF0057B8), style = Stroke(width = sw, cap = StrokeCap.Round))
    }
}

@Composable
private fun HdfcLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val s = this.size.minDimension
        val pad = s * 0.08f
        val box = s - pad * 2f
        val bar = box * 0.21f
        val red = Color(0xFFED232A)
        // Outer red frame
        drawRect(red, topLeft = Offset(pad, pad), size = Size(box, box))
        // White cross gaps carving the 4 corner brackets
        val gap = box * 0.15f
        drawRect(Color.White, topLeft = Offset(pad + box / 2f - gap / 2f, pad - 1f), size = Size(gap, box + 2f))
        drawRect(Color.White, topLeft = Offset(pad - 1f, pad + box / 2f - gap / 2f), size = Size(box + 2f, gap))
        // Inner white square
        drawRect(Color.White, topLeft = Offset(pad + bar, pad + bar), size = Size(box - bar * 2f, box - bar * 2f))
        // Center navy blue square
        val blueSize = box * 0.34f
        drawRect(
            color = Color(0xFF004C8F),
            topLeft = Offset((s - blueSize) / 2f, (s - blueSize) / 2f),
            size = Size(blueSize, blueSize),
        )
    }
}

@Composable
private fun CanaraLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val sw = w * 0.10f
        // Cyan triangle ribbon
        val cyan = Path().apply {
            moveTo(w * 0.56f, h * 0.20f)
            lineTo(w * 0.84f, h * 0.72f)
            lineTo(w * 0.34f, h * 0.58f)
            close()
        }
        drawPath(cyan, Color(0xFF00A8E8), style = Stroke(width = sw, join = StrokeJoin.Round))
        // Golden yellow interlocking triangle
        val yellow = Path().apply {
            moveTo(w * 0.20f, h * 0.56f)
            lineTo(w * 0.62f, h * 0.32f)
            lineTo(w * 0.48f, h * 0.82f)
            close()
        }
        drawPath(yellow, Color(0xFFFFC107), style = Stroke(width = sw, join = StrokeJoin.Round))
    }
}

@Composable
private fun KotakLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val r = this.size.minDimension / 2f
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        drawCircle(color = Color(0xFF003B71), radius = r * 0.96f, center = c)
        // Red infinity band
        val inf = Path().apply {
            moveTo(c.x, c.y)
            cubicTo(c.x - r * 0.35f, c.y - r * 0.45f, c.x - r * 0.72f, c.y, c.x - r * 0.35f, c.y + r * 0.35f)
            cubicTo(c.x - r * 0.12f, c.y + r * 0.50f, c.x + r * 0.12f, c.y - r * 0.50f, c.x + r * 0.35f, c.y - r * 0.35f)
            cubicTo(c.x + r * 0.72f, c.y, c.x + r * 0.35f, c.y + r * 0.45f, c.x, c.y)
        }
        drawPath(inf, Color(0xFFFFFFFF), style = Stroke(width = r * 0.20f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        drawLine(
            color = Color(0xFFED1C24),
            start = Offset(c.x - r * 0.16f, c.y - r * 0.22f),
            end = Offset(c.x + r * 0.16f, c.y + r * 0.22f),
            strokeWidth = r * 0.20f,
            cap = StrokeCap.Round,
        )
    }
}

@Composable
private fun IciciLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val r = this.size.minDimension / 2f
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        drawCircle(
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFFF7941D), Color(0xFFCC2027), Color(0xFF8C1B1B)),
                start = Offset(0f, 0f),
                end = Offset(this.size.width, this.size.height),
            ),
            radius = r * 0.96f,
            center = c,
        )
        // White italicized stylized 'i'
        drawCircle(color = Color.White, radius = r * 0.16f, center = Offset(c.x + r * 0.14f, c.y - r * 0.42f))
        val stem = Path().apply {
            moveTo(c.x - r * 0.08f, c.y - r * 0.14f)
            quadraticTo(c.x + r * 0.12f, c.y - r * 0.10f, c.x + r * 0.02f, c.y + r * 0.14f)
            lineTo(c.x - r * 0.16f, c.y + r * 0.48f)
            quadraticTo(c.x + r * 0.14f, c.y + r * 0.56f, c.x + r * 0.30f, c.y + r * 0.34f)
        }
        drawPath(stem, Color.White, style = Stroke(width = r * 0.20f, cap = StrokeCap.Round))
    }
}

@Composable
private fun FinoLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val r = this.size.minDimension / 2f
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        drawCircle(color = Color(0xFF28288F), radius = r * 0.96f, center = c)
        // Red 5-point star
        val star = Path().apply {
            val outer = r * 0.72f
            val inner = r * 0.32f
            for (i in 0 until 10) {
                val angle = (-90.0 + i * 36.0) * PI / 180.0
                val rad = if (i % 2 == 0) outer else inner
                val x = c.x + (rad * cos(angle)).toFloat()
                val y = c.y + (rad * sin(angle)).toFloat()
                if (i == 0) moveTo(x, y) else lineTo(x, y)
            }
            close()
        }
        drawPath(star, Color(0xFFE51937))
        // White upward arrow inside star
        val arrow = Path().apply {
            moveTo(c.x, c.y + r * 0.08f)
            lineTo(c.x - r * 0.24f, c.y + r * 0.36f)
            lineTo(c.x - r * 0.09f, c.y + r * 0.36f)
            lineTo(c.x - r * 0.09f, c.y + r * 0.62f)
            lineTo(c.x + r * 0.09f, c.y + r * 0.62f)
            lineTo(c.x + r * 0.09f, c.y + r * 0.36f)
            lineTo(c.x + r * 0.24f, c.y + r * 0.36f)
            close()
        }
        drawPath(arrow, Color.White)
    }
}

@Composable
private fun AxisLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val maroon = Color(0xFF97144D)
        val left = Path().apply {
            moveTo(w * 0.50f, h * 0.14f)
            lineTo(w * 0.16f, h * 0.82f)
            lineTo(w * 0.38f, h * 0.82f)
            lineTo(w * 0.60f, h * 0.36f)
            close()
        }
        drawPath(left, maroon)
        val right = Path().apply {
            moveTo(w * 0.54f, h * 0.52f)
            lineTo(w * 0.66f, h * 0.52f)
            lineTo(w * 0.84f, h * 0.82f)
            lineTo(w * 0.64f, h * 0.82f)
            close()
        }
        drawPath(right, maroon)
    }
}

@Composable
private fun YesBankLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val r = this.size.minDimension / 2f
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        drawCircle(color = Color(0xFF0052A5), radius = r * 0.94f, center = c)
        val check = Path().apply {
            moveTo(c.x - r * 0.42f, c.y + r * 0.06f)
            lineTo(c.x - r * 0.10f, c.y + r * 0.36f)
            lineTo(c.x + r * 0.48f, c.y - r * 0.28f)
        }
        drawPath(check, Color(0xFFE31837), style = Stroke(width = r * 0.24f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
private fun PaytmBankLogo(size: Dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Color(0xFF00BAF2)),
        contentAlignment = Alignment.Center,
    ) {
        Text("P", color = Color(0xFF002970), fontSize = (size.value * 0.48f).sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
private fun BoiLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        val r = this.size.minDimension / 2f
        drawCircle(color = Color(0xFF0B5AA2), radius = r * 0.94f, center = c)
        val star = Path().apply {
            val outer = r * 0.62f
            val inner = r * 0.22f
            for (i in 0 until 10) {
                val angle = (-90.0 + i * 36.0) * PI / 180.0
                val rad = if (i % 2 == 0) outer else inner
                val x = c.x + (rad * cos(angle)).toFloat()
                val y = c.y + (rad * sin(angle)).toFloat()
                if (i == 0) moveTo(x, y) else lineTo(x, y)
            }
            close()
        }
        drawPath(star, Color(0xFFF58220))
    }
}

@Composable
private fun IdfcLogo(size: Dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF9D1D27)),
        contentAlignment = Alignment.Center,
    ) {
        Text("ID", color = Color.White, fontSize = (size.value * 0.36f).sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
private fun IndusIndLogo(size: Dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Color(0xFF832625)),
        contentAlignment = Alignment.Center,
    ) {
        Text("IB", color = Color(0xFFFFD54F), fontSize = (size.value * 0.34f).sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
private fun FederalLogo(size: Dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF004C97)),
        contentAlignment = Alignment.Center,
    ) {
        Text("FB", color = Color(0xFFFDB913), fontSize = (size.value * 0.36f).sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
private fun AdarshLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        val r = this.size.minDimension / 2f
        drawOval(
            color = Color(0xFFF15A24),
            topLeft = Offset(c.x - r * 0.85f, c.y - r * 0.56f),
            size = Size(r * 1.7f, r * 1.12f),
        )
        drawLine(Color.White, Offset(c.x - r * 0.45f, c.y + r * 0.34f), Offset(c.x + r * 0.05f, c.y - r * 0.40f), strokeWidth = r * 0.16f)
        drawLine(Color.White, Offset(c.x + r * 0.05f, c.y - r * 0.40f), Offset(c.x + r * 0.35f, c.y + r * 0.34f), strokeWidth = r * 0.16f)
    }
}

@Composable
private fun EmblemSealLogo(size: Dp, ringColor: Color, centerColor: Color, ringOnly: Boolean = false) {
    Canvas(modifier = Modifier.size(size)) {
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        val r = this.size.minDimension / 2f
        if (ringOnly) {
            drawCircle(color = ringColor, radius = r * 0.90f, center = c, style = Stroke(width = r * 0.18f))
            drawCircle(color = ringColor, radius = r * 0.40f, center = c, style = Stroke(width = r * 0.10f))
        } else {
            drawCircle(color = ringColor, radius = r * 0.94f, center = c)
            drawCircle(color = centerColor, radius = r * 0.62f, center = c)
            drawCircle(color = Color(0xFF2E7D32), radius = r * 0.28f, center = c)
        }
    }
}

@Composable
private fun UpiLiteLogo(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Soft rounded white/tint badge with signature UPI Lite orange-green-purple lightning chevron mark
        drawRoundRect(
            color = Color(0xFFF3F4F8),
            topLeft = Offset.Zero,
            size = Size(w, h),
            cornerRadius = CornerRadius(w * 0.28f),
        )
        // Left orange UPI chevron
        val orangeArrow = Path().apply {
            moveTo(w * 0.20f, h * 0.22f)
            lineTo(w * 0.50f, h * 0.50f)
            lineTo(w * 0.20f, h * 0.78f)
            lineTo(w * 0.34f, h * 0.50f)
            close()
        }
        drawPath(orangeArrow, Color(0xFFF37021))
        // Right green UPI chevron
        val greenArrow = Path().apply {
            moveTo(w * 0.44f, h * 0.22f)
            lineTo(w * 0.74f, h * 0.50f)
            lineTo(w * 0.44f, h * 0.78f)
            lineTo(w * 0.58f, h * 0.50f)
            close()
        }
        drawPath(greenArrow, Color(0xFF008C45))
        // Electric purple lightning bolt accent on right for "LITE"
        val bolt = Path().apply {
            moveTo(w * 0.80f, h * 0.14f)
            lineTo(w * 0.66f, h * 0.48f)
            lineTo(w * 0.76f, h * 0.48f)
            lineTo(w * 0.68f, h * 0.86f)
            lineTo(w * 0.90f, h * 0.42f)
            lineTo(w * 0.79f, h * 0.42f)
            close()
        }
        drawPath(bolt, Color(0xFF5F259F))
    }
}

@Composable
private fun GenericBankEmblem(size: Dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Color(0xFFE5E7EB)),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Filled.AccountBalance,
            contentDescription = null,
            tint = Color(0xFF9CA3AF),
            modifier = Modifier.size(size * 0.56f),
        )
    }
}

/**
 * Compact crisp UPI mark with the signature orange + green arrows matching the payment screenshots.
 */
@Composable
fun UpiLogoMark(
    modifier: Modifier = Modifier,
    fontSizeSp: Float = 15f,
    showTagline: Boolean = false,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        androidx.compose.foundation.layout.Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "UPI",
                    color = Color(0xFF5F6368),
                    fontSize = fontSizeSp.sp,
                    fontWeight = FontWeight.ExtraBold,
                    fontStyle = FontStyle.Italic,
                    letterSpacing = 0.5.sp,
                )
                Spacer(modifier = Modifier.width(2.dp))
                Canvas(modifier = Modifier.size(width = (fontSizeSp * 0.65f).dp, height = (fontSizeSp * 0.85f).dp)) {
                    val w = size.width
                    val h = size.height
                    val orange = Path().apply {
                        moveTo(0f, 0f)
                        lineTo(w * 0.68f, h * 0.5f)
                        lineTo(0f, h)
                        close()
                    }
                    val green = Path().apply {
                        moveTo(w * 0.36f, 0f)
                        lineTo(w, h * 0.5f)
                        lineTo(w * 0.36f, h)
                        lineTo(w * 0.62f, h * 0.5f)
                        close()
                    }
                    drawPath(orange, Color(0xFFF37021))
                    drawPath(green, Color(0xFF008C45))
                }
            }
            if (showTagline) {
                Text(
                    text = "UNIFIED PAYMENTS INTERFACE",
                    color = Color(0xFF6B7280),
                    fontSize = (fontSizeSp * 0.31f).sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.1.sp,
                )
            }
        }
    }
}

/**
 * Horizontal rounded capsule with a sliding warm orange/peach cylinder animation matching the Processing screenshot.
 */
@Composable
fun OrangePillProcessingLoader(
    modifier: Modifier = Modifier,
    width: Dp = 128.dp,
    height: Dp = 44.dp,
) {
    val infinite = rememberInfiniteTransition(label = "orange_pill")
    val progress by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(950, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "pill_slide",
    )

    Canvas(modifier = modifier.size(width = width, height = height)) {
        val w = size.width
        val h = size.height
        val rad = h / 2f

        // Base deep amber-orange track
        drawRoundRect(
            color = Color(0xFFEA8415),
            topLeft = Offset.Zero,
            size = Size(w, h),
            cornerRadius = CornerRadius(rad, rad),
        )

        // Sliding warm peach cylinder
        val segWidth = w * 0.72f
        val leftX = (w - segWidth) * progress
        drawRoundRect(
            color = Color(0xFFFBC987),
            topLeft = Offset(leftX, 0f),
            size = Size(segWidth, h),
            cornerRadius = CornerRadius(rad, rad),
        )

        // Soft glowing cream highlight circle moving inside left edge
        val glowX = leftX + h * 0.25f
        drawCircle(
            color = Color(0xFFFFF5EB),
            radius = h * 0.44f,
            center = Offset(glowX.coerceIn(rad * 0.4f, w - rad * 0.4f), h / 2f),
        )

        // Re-clip rounded outer frame edge
        drawRoundRect(
            color = Color(0xFFEA8415).copy(alpha = 0.22f),
            topLeft = Offset.Zero,
            size = Size(w, h),
            cornerRadius = CornerRadius(rad, rad),
            style = Stroke(width = 1.5.dp.toPx()),
        )
    }
}

/**
 * Full-green celebration white circle checkmark + radiating colorful confetti arcs/dots.
 */
@Composable
fun ConfettiSuccessBadge(
    modifier: Modifier = Modifier,
    size: Dp = 156.dp,
    animateBurst: Boolean = true,
) {
    val scale = remember { Animatable(0.25f) }
    val checkProgress = remember { Animatable(0f) }
    val burst = remember { Animatable(if (animateBurst) 0f else 1f) }

    LaunchedEffect(Unit) {
        scale.animateTo(1f, spring(dampingRatio = 0.56f, stiffness = 280f))
        checkProgress.animateTo(1f, tween(380, easing = FastOutSlowInEasing))
    }
    LaunchedEffect(animateBurst) {
        if (animateBurst) {
            burst.animateTo(1f, tween(850, easing = FastOutSlowInEasing))
        }
    }

    val particles = remember {
        listOf(
            ConfettiSpec(-145f, 0.72f, Color(0xFF5EEAD4), 18f, true),
            ConfettiSpec(-118f, 0.85f, Color(0xFF93C5FD), 9f, false),
            ConfettiSpec(-86f, 0.78f, Color(0xFFFDE047), 13f, true),
            ConfettiSpec(-52f, 0.82f, Color(0xFFFDA4AF), 10f, false),
            ConfettiSpec(-22f, 0.74f, Color(0xFFF59E0B), 14f, true),
            ConfettiSpec(14f, 0.86f, Color(0xFF38BDF8), 16f, true),
            ConfettiSpec(45f, 0.74f, Color(0xFF86EFAC), 11f, false),
            ConfettiSpec(132f, 0.78f, Color(0xFFFB7185), 14f, true),
            ConfettiSpec(165f, 0.84f, Color(0xFF60A5FA), 19f, true),
            ConfettiSpec(-168f, 0.68f, Color(0xFFFBBF24), 8f, false),
            ConfettiSpec(92f, 0.70f, Color(0xFFFDE047), 9f, false),
            ConfettiSpec(188f, 0.66f, Color(0xFFA7F3D0), 10f, false),
        )
    }

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(this.size.width / 2f, this.size.height / 2f)
            val maxR = this.size.minDimension / 2f

            // Subtle translucent green concentric halo
            drawCircle(
                color = Color.White.copy(alpha = 0.08f),
                radius = maxR * 0.68f * scale.value,
                center = center,
            )

            // Confetti pieces
            val b = burst.value
            val alpha = (1f - (b - 0.75f).coerceAtLeast(0f) * 1.4f).coerceIn(0f, 1f)
            particles.forEach { p ->
                val rad = p.angleDeg * PI / 180.0
                val dist = maxR * (0.48f + (p.radiusFactor - 0.48f) * b)
                val px = center.x + (dist * cos(rad)).toFloat()
                val py = center.y + (dist * sin(rad)).toFloat()
                if (p.isRibbon) {
                    rotate(degrees = p.angleDeg + 45f * b, pivot = Offset(px, py)) {
                        drawRoundRect(
                            color = p.color.copy(alpha = alpha),
                            topLeft = Offset(px - p.sizePx * 0.55f, py - 2.5.dp.toPx()),
                            size = Size(p.sizePx * 1.1f, 3.8.dp.toPx()),
                            cornerRadius = CornerRadius(2.dp.toPx()),
                        )
                    }
                } else {
                    drawCircle(
                        color = p.color.copy(alpha = alpha),
                        radius = (p.sizePx * 0.35f).dp.toPx() * 0.45f,
                        center = Offset(px, py),
                    )
                }
            }

            // Solid white circle
            val innerR = maxR * 0.42f * scale.value
            drawCircle(color = Color.White, radius = innerR, center = center)

            // Green checkmark drawn smoothly
            if (checkProgress.value > 0f) {
                val path = Path().apply {
                    moveTo(center.x - innerR * 0.40f, center.y + innerR * 0.02f)
                    lineTo(center.x - innerR * 0.12f, center.y + innerR * 0.32f)
                    lineTo(center.x + innerR * 0.44f, center.y - innerR * 0.28f)
                }
                val pm = PathMeasure()
                pm.setPath(path, false)
                val seg = Path()
                pm.getSegment(0f, pm.length * checkProgress.value, seg, true)
                drawPath(
                    path = seg,
                    color = Color(0xFF288B2E),
                    style = Stroke(width = innerR * 0.20f, cap = StrokeCap.Round, join = StrokeJoin.Round),
                )
            }
        }
    }
}

private data class ConfettiSpec(
    val angleDeg: Float,
    val radiusFactor: Float,
    val color: Color,
    val sizePx: Float,
    val isRibbon: Boolean,
)

/**
 * Small crisp 4-color Google Play triangle mark.
 */
@Composable
fun GooglePlayTriangleIcon(size: Dp = 28.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val pad = w * 0.12f
        val leftX = pad
        val rightX = w - pad * 0.6f
        val midY = h / 2f
        val topY = pad * 0.7f
        val botY = h - pad * 0.7f
        val crossX = w * 0.60f

        drawPath(
            Path().apply { moveTo(leftX, topY); lineTo(crossX, midY); lineTo(leftX, botY); close() },
            Color(0xFF00C2FF),
        )
        drawPath(
            Path().apply { moveTo(leftX, topY); lineTo(rightX, midY - h * 0.14f); lineTo(crossX, midY); close() },
            Color(0xFF00E676),
        )
        drawPath(
            Path().apply { moveTo(leftX, botY); lineTo(crossX, midY); lineTo(rightX, midY + h * 0.14f); close() },
            Color(0xFFFF3D00),
        )
        drawPath(
            Path().apply { moveTo(crossX, midY); lineTo(rightX, midY - h * 0.14f); lineTo(rightX, midY + h * 0.14f); close() },
            Color(0xFFFFC107),
        )
    }
}

/**
 * Small PhonePayy 'पे' mark for Transaction Details & Invest banner.
 */
@Composable
fun PhonePayyMark(size: Dp = 32.dp, inverted: Boolean = false) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(if (inverted) Color.White else BrandPurple),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "पे",
            color = if (inverted) Color(0xFF0D2B80) else Color.White,
            fontSize = (size.value * 0.52f).sp,
            fontWeight = FontWeight.ExtraBold,
        )
    }
}

/**
 * Simple inline sparkline for stock preview cards.
 */
@Composable
fun MiniSparkline(
    points: List<Float>,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        if (points.size < 2) return@Canvas
        val maxV = points.maxOrNull() ?: 1f
        val minV = points.minOrNull() ?: 0f
        val span = (maxV - minV).coerceAtLeast(0.01f)
        val step = size.width / (points.size - 1)
        val path = Path()
        points.forEachIndexed { idx, value ->
            val x = idx * step
            val y = size.height - ((value - minV) / span) * (size.height * 0.85f) - size.height * 0.08f
            if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(path, color, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

/**
 * Crisp orange leather wallet icon with peeking coin & purple clasp (Check Balance screen).
 */
@Composable
fun WalletRealIcon(size: Dp = 44.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Back flap
        drawRoundRect(
            color = Color(0xFFD96B16),
            topLeft = Offset(w * 0.14f, h * 0.20f),
            size = Size(w * 0.68f, h * 0.36f),
            cornerRadius = CornerRadius(w * 0.12f),
        )
        // Silver-blue peeking coin
        drawCircle(
            color = Color(0xFFBFD4EC),
            radius = w * 0.19f,
            center = Offset(w * 0.52f, h * 0.29f),
        )
        drawCircle(
            color = Color(0xFF7AA7DB),
            radius = w * 0.13f,
            center = Offset(w * 0.52f, h * 0.29f),
            style = Stroke(width = w * 0.04f),
        )
        // Main orange wallet body
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color(0xFFFB923C), Color(0xFFEA580C))),
            topLeft = Offset(w * 0.10f, h * 0.31f),
            size = Size(w * 0.74f, h * 0.56f),
            cornerRadius = CornerRadius(w * 0.14f),
        )
        // Subtle stitched fold shadow
        drawLine(
            color = Color(0xFFC2410C).copy(alpha = 0.5f),
            start = Offset(w * 0.14f, h * 0.42f),
            end = Offset(w * 0.80f, h * 0.42f),
            strokeWidth = w * 0.03f,
        )
        // Purple magnetic strap clasp
        drawRoundRect(
            color = Color(0xFF7C3AED),
            topLeft = Offset(w * 0.54f, h * 0.47f),
            size = Size(w * 0.36f, h * 0.24f),
            cornerRadius = CornerRadius(w * 0.12f),
        )
        drawCircle(
            color = Color(0xFFFEF08A),
            radius = w * 0.06f,
            center = Offset(w * 0.68f, h * 0.59f),
        )
    }
}

/**
 * Small solid green circle with crisp white '%' sign for cashback subtitle.
 */
@Composable
fun PercentGreenBadge(size: Dp = 17.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Color(0xFF15803D)),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "%",
            color = Color.White,
            fontSize = (size.value * 0.64f).sp,
            fontWeight = FontWeight.ExtraBold,
        )
    }
}

/**
 * Tilted realistic dark PhonePayy SBI card graphic for the Check Balance rewards banner.
 */
@Composable
fun SbiCardTiltedArt(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.size(width = 104.dp, height = 74.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            rotate(degrees = -22f, pivot = Offset(w * 0.52f, h * 0.55f)) {
                // Soft shadow card underneath
                drawRoundRect(
                    color = Color.Black.copy(alpha = 0.22f),
                    topLeft = Offset(w * 0.12f, h * 0.18f),
                    size = Size(w * 0.80f, h * 0.68f),
                    cornerRadius = CornerRadius(8.dp.toPx()),
                )
                // Black matte body with subtle blue/violet sheen
                drawRoundRect(
                    brush = Brush.linearGradient(
                        listOf(Color(0xFF0A0A10), Color(0xFF1A1B2E), Color(0xFF090D16)),
                        start = Offset(0f, 0f),
                        end = Offset(w, h),
                    ),
                    topLeft = Offset(w * 0.10f, h * 0.12f),
                    size = Size(w * 0.80f, h * 0.68f),
                    cornerRadius = CornerRadius(8.dp.toPx()),
                )
                // Gold EMV chip
                drawRoundRect(
                    brush = Brush.linearGradient(listOf(Color(0xFFFDE047), Color(0xFFD97706))),
                    topLeft = Offset(w * 0.20f, h * 0.25f),
                    size = Size(w * 0.16f, h * 0.18f),
                    cornerRadius = CornerRadius(2.5.dp.toPx()),
                )
                // Big stylized cyan/purple 'पे' outline swoosh
                val strokePaint = Brush.linearGradient(listOf(Color(0xFF00E5FF), Color(0xFF7C3AED), Color(0xFFEC4899)))
                drawLine(
                    brush = strokePaint,
                    start = Offset(w * 0.44f, h * 0.36f),
                    end = Offset(w * 0.80f, h * 0.36f),
                    strokeWidth = 3.2.dp.toPx(),
                    cap = StrokeCap.Round,
                )
                val devPath = Path().apply {
                    moveTo(w * 0.50f, h * 0.36f)
                    lineTo(w * 0.50f, h * 0.53f)
                    quadraticTo(w * 0.52f, h * 0.63f, w * 0.68f, h * 0.57f)
                    lineTo(w * 0.68f, h * 0.72f)
                }
                drawPath(devPath, brush = strokePaint, style = Stroke(width = 3.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
                // Bottom blue SBI dot
                drawCircle(color = Color(0xFF00B4D8), radius = 3.2.dp.toPx(), center = Offset(w * 0.70f, h * 0.72f))
                // Contactless wave arcs
                drawArc(
                    color = Color.White.copy(alpha = 0.7f),
                    startAngle = -55f,
                    sweepAngle = 110f,
                    useCenter = false,
                    topLeft = Offset(w * 0.39f, h * 0.22f),
                    size = Size(w * 0.08f, h * 0.14f),
                    style = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round),
                )
            }
        }
    }
}

/**
 * Blue RuPay Credit Card on UPI icon with gold chip and signature orange+green RuPay chevrons.
 */
@Composable
fun RuPayCardIcon(size: Dp = 44.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        rotate(degrees = -10f, pivot = Offset(w / 2f, h / 2f)) {
            drawRoundRect(
                brush = Brush.linearGradient(
                    listOf(Color(0xFF60A5FA), Color(0xFF2563EB), Color(0xFF1D4ED8)),
                    start = Offset(0f, 0f),
                    end = Offset(w, h),
                ),
                topLeft = Offset(w * 0.08f, h * 0.20f),
                size = Size(w * 0.84f, h * 0.60f),
                cornerRadius = CornerRadius(w * 0.14f),
            )
            // Gold chip
            drawRoundRect(
                color = Color(0xFFFBBF24),
                topLeft = Offset(w * 0.20f, h * 0.38f),
                size = Size(w * 0.22f, h * 0.19f),
                cornerRadius = CornerRadius(w * 0.04f),
            )
            drawLine(Color(0xFFB45309), Offset(w * 0.20f, h * 0.475f), Offset(w * 0.42f, h * 0.475f), strokeWidth = w * 0.025f)
            drawLine(Color(0xFFB45309), Offset(w * 0.31f, h * 0.38f), Offset(w * 0.31f, h * 0.57f), strokeWidth = w * 0.025f)
            // Orange RuPay arrow
            val orangeArrow = Path().apply {
                moveTo(w * 0.54f, h * 0.34f)
                lineTo(w * 0.72f, h * 0.50f)
                lineTo(w * 0.54f, h * 0.66f)
                lineTo(w * 0.60f, h * 0.50f)
                close()
            }
            drawPath(orangeArrow, Color(0xFFF97316))
            // Green RuPay arrow
            val greenArrow = Path().apply {
                moveTo(w * 0.66f, h * 0.34f)
                lineTo(w * 0.84f, h * 0.50f)
                lineTo(w * 0.66f, h * 0.66f)
                lineTo(w * 0.72f, h * 0.50f)
                close()
            }
            drawPath(greenArrow, Color(0xFF16A34A))
        }
    }
}

/**
 * Crisp custom PhonePe-style layered logos for the first 4 Home Money Transfer buttons.
 */
@Composable
fun MoneyTransferMobileIcon(size: Dp = 56.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val c = Offset(w / 2f, h / 2f)
        drawCircle(
            brush = Brush.verticalGradient(listOf(Color(0xFF7C3AED), Color(0xFF50228F))),
            radius = w * 0.49f,
            center = c,
        )
        // Smartphone body
        drawRoundRect(
            color = Color.White,
            topLeft = Offset(w * 0.31f, h * 0.21f),
            size = Size(w * 0.38f, h * 0.58f),
            cornerRadius = CornerRadius(w * 0.08f),
        )
        // Purple screen inset
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color(0xFF5B21B6), Color(0xFF3B0764))),
            topLeft = Offset(w * 0.355f, h * 0.27f),
            size = Size(w * 0.29f, h * 0.41f),
            cornerRadius = CornerRadius(w * 0.04f),
        )
        // Small ₹ green send badge dot at top-right of screen
        drawCircle(color = Color(0xFF22C55E), radius = w * 0.11f, center = Offset(w * 0.66f, h * 0.29f))
        drawLine(Color.White, Offset(w * 0.62f, h * 0.29f), Offset(w * 0.70f, h * 0.29f), strokeWidth = w * 0.032f, cap = StrokeCap.Round)
        drawLine(Color.White, Offset(w * 0.66f, h * 0.25f), Offset(w * 0.70f, h * 0.29f), strokeWidth = w * 0.032f, cap = StrokeCap.Round)
        drawLine(Color.White, Offset(w * 0.66f, h * 0.33f), Offset(w * 0.70f, h * 0.29f), strokeWidth = w * 0.032f, cap = StrokeCap.Round)
        // Home indicator dot
        drawCircle(color = Color(0xFF5B21B6), radius = w * 0.028f, center = Offset(w * 0.50f, h * 0.73f))
    }
}

@Composable
fun MoneyTransferBankIcon(size: Dp = 56.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val c = Offset(w / 2f, h / 2f)
        drawCircle(
            brush = Brush.verticalGradient(listOf(Color(0xFF7C3AED), Color(0xFF50228F))),
            radius = w * 0.49f,
            center = c,
        )
        // Roof pediment
        val roof = Path().apply {
            moveTo(w * 0.50f, h * 0.22f)
            lineTo(w * 0.22f, h * 0.41f)
            lineTo(w * 0.78f, h * 0.41f)
            close()
        }
        drawPath(roof, Color.White)
        // Gold center coin on roof
        drawCircle(color = Color(0xFFFBBF24), radius = w * 0.048f, center = Offset(w * 0.50f, h * 0.34f))
        // 3 Pillars
        val pillarXs = listOf(0.28f, 0.46f, 0.64f)
        pillarXs.forEach { px ->
            drawRoundRect(
                color = Color.White,
                topLeft = Offset(w * px, h * 0.45f),
                size = Size(w * 0.085f, h * 0.22f),
                cornerRadius = CornerRadius(w * 0.02f),
            )
        }
        // Foundation plinths
        drawRoundRect(
            color = Color.White,
            topLeft = Offset(w * 0.21f, h * 0.69f),
            size = Size(w * 0.58f, h * 0.075f),
            cornerRadius = CornerRadius(w * 0.03f),
        )
    }
}

@Composable
fun MoneyTransferWalletIcon(size: Dp = 56.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Brush.verticalGradient(listOf(Color(0xFF7C3AED), Color(0xFF50228F)))),
        contentAlignment = Alignment.Center,
    ) {
        WalletRealIcon(size = size * 0.68f)
    }
}

@Composable
fun MoneyTransferBalanceIcon(size: Dp = 56.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val c = Offset(w / 2f, h / 2f)
        drawCircle(
            brush = Brush.verticalGradient(listOf(Color(0xFF7C3AED), Color(0xFF50228F))),
            radius = w * 0.49f,
            center = c,
        )
        // Outer white ring
        drawCircle(
            color = Color.White,
            radius = w * 0.29f,
            center = c,
            style = Stroke(width = w * 0.055f),
        )
        // Solid glowing gold inner rupee disc
        drawCircle(color = Color(0xFFFEF08A), radius = w * 0.20f, center = c)
        // Clean geometric Rupee glyph inside
        val dark = Color(0xFF50228F)
        drawLine(dark, Offset(w * 0.41f, h * 0.39f), Offset(w * 0.59f, h * 0.39f), strokeWidth = w * 0.042f, cap = StrokeCap.Round)
        drawLine(dark, Offset(w * 0.41f, h * 0.46f), Offset(w * 0.59f, h * 0.46f), strokeWidth = w * 0.042f, cap = StrokeCap.Round)
        val rCurve = Path().apply {
            moveTo(w * 0.47f, h * 0.39f)
            quadraticTo(w * 0.58f, h * 0.42f, w * 0.54f, h * 0.51f)
            quadraticTo(w * 0.50f, h * 0.55f, w * 0.42f, h * 0.53f)
            lineTo(w * 0.56f, h * 0.63f)
        }
        drawPath(rCurve, dark, style = Stroke(width = w * 0.042f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

/**
 * Multi-color Google One-style '1' badge icon for Google Play add-on list.
 */
@Composable
fun GoogleOneLogoIcon(size: Dp = 48.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(14.dp))
            .background(SurfaceWhiteCompat)
            .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(14.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.size(size * 0.68f)) {
            val w = this.size.width
            val h = this.size.height
            val sw = w * 0.24f
            // Red diagonal top arm
            drawLine(
                color = Color(0xFFEA4335),
                start = Offset(w * 0.26f, h * 0.38f),
                end = Offset(w * 0.56f, h * 0.16f),
                strokeWidth = sw,
                cap = StrokeCap.Round,
            )
            // Blue vertical stem (lower half)
            drawLine(
                color = Color(0xFF4285F4),
                start = Offset(w * 0.56f, h * 0.44f),
                end = Offset(w * 0.56f, h * 0.86f),
                strokeWidth = sw,
                cap = StrokeCap.Round,
            )
            // Green upper-mid dot/segment
            drawLine(
                color = Color(0xFF34A853),
                start = Offset(w * 0.56f, h * 0.18f),
                end = Offset(w * 0.56f, h * 0.46f),
                strokeWidth = sw,
                cap = StrokeCap.Round,
            )
            // Yellow cap accent
            drawCircle(
                color = Color(0xFFFBBC05),
                radius = sw * 0.48f,
                center = Offset(w * 0.26f, h * 0.38f),
            )
        }
    }
}

private val SurfaceWhiteCompat = Color.White

/**
 * Clean Pokeball-style emblem for Pokemon Go add-on row.
 */
@Composable
fun PokeBallIcon(size: Dp = 48.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val r = this.size.minDimension / 2f
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        // Top red hemisphere
        drawArc(
            color = Color(0xFFEF4444),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(c.x - r * 0.92f, c.y - r * 0.92f),
            size = Size(r * 1.84f, r * 1.84f),
        )
        // Bottom white hemisphere
        drawArc(
            color = Color.White,
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(c.x - r * 0.92f, c.y - r * 0.92f),
            size = Size(r * 1.84f, r * 1.84f),
        )
        // Outer dark ring
        drawCircle(color = Color(0xFF1F2937), radius = r * 0.92f, center = c, style = Stroke(width = r * 0.12f))
        // Center belt
        drawLine(Color(0xFF1F2937), Offset(c.x - r * 0.90f, c.y), Offset(c.x + r * 0.90f, c.y), strokeWidth = r * 0.16f)
        // Center button
        drawCircle(color = Color(0xFF1F2937), radius = r * 0.30f, center = c)
        drawCircle(color = Color.White, radius = r * 0.18f, center = c)
        drawCircle(color = Color(0xFFE5E7EB), radius = r * 0.09f, center = c)
    }
}

/**
 * Crisp BGMI-style tactical helmet emblem badge.
 */
@Composable
fun BgmiEmblemIcon(size: Dp = 48.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Brush.verticalGradient(listOf(Color(0xFF38BDF8), Color(0xFF0369A1), Color(0xFF1E3A5F)))),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            // Helmet dome silhouette
            drawCircle(color = Color(0xFF1F2937), radius = w * 0.25f, center = Offset(w * 0.50f, h * 0.42f))
            // Visor sheen
            drawRoundRect(
                color = Color(0xFFFDE047),
                topLeft = Offset(w * 0.33f, h * 0.38f),
                size = Size(w * 0.34f, h * 0.08f),
                cornerRadius = CornerRadius(4.dp.toPx()),
            )
            // Shoulders
            drawArc(
                color = Color(0xFF111827),
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = true,
                topLeft = Offset(w * 0.18f, h * 0.62f),
                size = Size(w * 0.64f, h * 0.56f),
            )
            // Gold badge bar
            drawRoundRect(
                color = Color(0xFFF59E0B),
                topLeft = Offset(w * 0.16f, h * 0.66f),
                size = Size(w * 0.68f, h * 0.19f),
                cornerRadius = CornerRadius(3.dp.toPx()),
            )
        }
        Text(
            text = "BGMI",
            color = Color(0xFF111827),
            fontSize = 8.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.align(Alignment.BottomCenter),
            letterSpacing = 0.2.sp,
        )
    }
}

/**
 * Crisp gold shield emblem for Clash of Clans row.
 */
@Composable
fun ClashEmblemIcon(size: Dp = 48.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Brush.radialGradient(listOf(Color(0xFFFDE68A), Color(0xFFD97706), Color(0xFF78350F)))),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.size(size * 0.68f)) {
            val w = this.size.width
            val h = this.size.height
            val shield = Path().apply {
                moveTo(w * 0.50f, h * 0.08f)
                lineTo(w * 0.88f, h * 0.24f)
                lineTo(w * 0.80f, h * 0.72f)
                lineTo(w * 0.50f, h * 0.94f)
                lineTo(w * 0.20f, h * 0.72f)
                lineTo(w * 0.12f, h * 0.24f)
                close()
            }
            drawPath(shield, Color(0xFF1F2937))
            drawPath(shield, Color(0xFFFDE047), style = Stroke(width = w * 0.08f, join = StrokeJoin.Round))
            // Crossed golden swords accent
            drawLine(Color(0xFFFBBF24), Offset(w * 0.30f, h * 0.32f), Offset(w * 0.70f, h * 0.70f), strokeWidth = w * 0.09f, cap = StrokeCap.Round)
            drawLine(Color(0xFFFBBF24), Offset(w * 0.70f, h * 0.32f), Offset(w * 0.30f, h * 0.70f), strokeWidth = w * 0.09f, cap = StrokeCap.Round)
        }
    }
}

/**
 * Gemini sparkle 4-point star emblem for the Google Gemini Play add-on row.
 */
@Composable
fun GeminiStarBadgeIcon(size: Dp = 48.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFF5F3FF))
            .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(14.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.size(size * 0.60f)) {
            val w = this.size.width
            val h = this.size.height
            val cx = w / 2f
            val cy = h / 2f
            val star = Path().apply {
                moveTo(cx, 0f)
                quadraticTo(cx, cy, w, cy)
                quadraticTo(cx, cy, cx, h)
                quadraticTo(cx, cy, 0f, cy)
                quadraticTo(cx, cy, cx, 0f)
                close()
            }
            drawPath(
                star,
                brush = Brush.linearGradient(listOf(Color(0xFF4285F4), Color(0xFF8B5CF6), Color(0xFFEC4899))),
            )
        }
    }
}

