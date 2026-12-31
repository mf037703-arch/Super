package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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

/**
 * Crisp blue rupee-note + bright yellow lightning bolt icon for UPI Lite (matching PhonePe UI).
 */
@Composable
fun UpiLiteNoteBoltIcon(size: Dp = 44.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Tilted teal/blue banknote card
        rotate(degrees = -12f, pivot = Offset(w * 0.44f, h * 0.54f)) {
            drawRoundRect(
                brush = Brush.linearGradient(
                    listOf(Color(0xFF06B6D4), Color(0xFF0284C7), Color(0xFF0369A1)),
                    start = Offset(0f, 0f),
                    end = Offset(w, h),
                ),
                topLeft = Offset(w * 0.08f, h * 0.28f),
                size = Size(w * 0.78f, h * 0.48f),
                cornerRadius = CornerRadius(w * 0.10f),
            )
            // Inner green-cyan mint sheen border
            drawRoundRect(
                color = Color(0xFF67E8F9).copy(alpha = 0.55f),
                topLeft = Offset(w * 0.14f, h * 0.34f),
                size = Size(w * 0.66f, h * 0.36f),
                cornerRadius = CornerRadius(w * 0.07f),
                style = Stroke(width = w * 0.025f),
            )
            // Light ₹ mark on left side of note
            val ink = Color.White
            drawLine(ink, Offset(w * 0.22f, h * 0.43f), Offset(w * 0.37f, h * 0.43f), strokeWidth = w * 0.042f, cap = StrokeCap.Round)
            drawLine(ink, Offset(w * 0.22f, h * 0.50f), Offset(w * 0.37f, h * 0.50f), strokeWidth = w * 0.042f, cap = StrokeCap.Round)
            val rPath = Path().apply {
                moveTo(w * 0.27f, h * 0.43f)
                quadraticTo(w * 0.36f, h * 0.47f, w * 0.32f, h * 0.54f)
                quadraticTo(w * 0.29f, h * 0.58f, w * 0.22f, h * 0.57f)
                lineTo(w * 0.34f, h * 0.66f)
            }
            drawPath(rPath, ink, style = Stroke(width = w * 0.042f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        // Bright yellow-amber electric lightning bolt overlapping right side
        val bolt = Path().apply {
            moveTo(w * 0.66f, h * 0.12f)
            lineTo(w * 0.44f, h * 0.52f)
            lineTo(w * 0.60f, h * 0.52f)
            lineTo(w * 0.48f, h * 0.90f)
            lineTo(w * 0.84f, h * 0.42f)
            lineTo(w * 0.66f, h * 0.42f)
            close()
        }
        drawPath(bolt, Color(0xFFFFFFFF), style = Stroke(width = w * 0.08f, join = StrokeJoin.Round))
        drawPath(
            bolt,
            brush = Brush.verticalGradient(listOf(Color(0xFFFDE047), Color(0xFFF59E0B))),
        )
    }
}

/**
 * Crisp Credit Line on UPI icon matching the Add new payment method bottom sheet.
 */
@Composable
fun CreditLineUpiIcon(size: Dp = 44.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Soft pale card tilt
        drawRoundRect(
            color = Color(0xFF1F2937),
            topLeft = Offset(w * 0.22f, h * 0.16f),
            size = Size(w * 0.44f, h * 0.66f),
            cornerRadius = CornerRadius(w * 0.08f),
        )
        drawRoundRect(
            color = Color(0xFFE0E7FF),
            topLeft = Offset(w * 0.26f, h * 0.22f),
            size = Size(w * 0.36f, h * 0.52f),
            cornerRadius = CornerRadius(w * 0.04f),
        )
        // Small yellow rupee coin mark inside
        val ink = Color(0xFF1E3A8A)
        drawLine(ink, Offset(w * 0.33f, h * 0.36f), Offset(w * 0.49f, h * 0.36f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
        drawLine(ink, Offset(w * 0.33f, h * 0.43f), Offset(w * 0.49f, h * 0.43f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
        val rPath = Path().apply {
            moveTo(w * 0.38f, h * 0.36f)
            quadraticTo(w * 0.48f, h * 0.40f, w * 0.44f, h * 0.48f)
            lineTo(w * 0.34f, h * 0.49f)
            lineTo(w * 0.46f, h * 0.59f)
        }
        drawPath(rPath, ink, style = Stroke(width = w * 0.04f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        // Orange + green UPI arrows overlapping bottom right
        val orangeArrow = Path().apply {
            moveTo(w * 0.56f, h * 0.44f)
            lineTo(w * 0.78f, h * 0.64f)
            lineTo(w * 0.56f, h * 0.84f)
            lineTo(w * 0.64f, h * 0.64f)
            close()
        }
        drawPath(orangeArrow, Color(0xFFF97316))
        val greenArrow = Path().apply {
            moveTo(w * 0.68f, h * 0.44f)
            lineTo(w * 0.90f, h * 0.64f)
            lineTo(w * 0.68f, h * 0.84f)
            lineTo(w * 0.76f, h * 0.64f)
            close()
        }
        drawPath(greenArrow, Color(0xFF16A34A))
    }
}

/**
 * Home Recharge & Bills colored icons matching Screenshot_20261231-124211.
 */
@Composable
fun RechargeMobileBoltIcon(size: Dp = 32.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        drawRoundRect(
            color = Color(0xFF1E293B),
            topLeft = Offset(w * 0.24f, h * 0.08f),
            size = Size(w * 0.52f, h * 0.84f),
            cornerRadius = CornerRadius(w * 0.10f),
        )
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color(0xFFBAE6FD), Color(0xFF60A5FA))),
            topLeft = Offset(w * 0.30f, h * 0.16f),
            size = Size(w * 0.40f, h * 0.66f),
            cornerRadius = CornerRadius(w * 0.04f),
        )
        val bolt = Path().apply {
            moveTo(w * 0.54f, h * 0.26f)
            lineTo(w * 0.38f, h * 0.52f)
            lineTo(w * 0.50f, h * 0.52f)
            lineTo(w * 0.44f, h * 0.72f)
            lineTo(w * 0.62f, h * 0.45f)
            lineTo(w * 0.50f, h * 0.45f)
            close()
        }
        drawPath(bolt, Color(0xFFEA580C))
    }
}

@Composable
fun RentHouseIcon(size: Dp = 32.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Blue walls
        drawRoundRect(
            color = Color(0xFF60A5FA),
            topLeft = Offset(w * 0.20f, h * 0.44f),
            size = Size(w * 0.60f, h * 0.44f),
            cornerRadius = CornerRadius(w * 0.05f),
        )
        // Coral red roof triangle
        val roof = Path().apply {
            moveTo(w * 0.50f, h * 0.12f)
            lineTo(w * 0.10f, h * 0.50f)
            lineTo(w * 0.90f, h * 0.50f)
            close()
        }
        drawPath(roof, Color(0xFFEF4444))
        // Door
        drawRoundRect(
            color = Color(0xFF1E3A8A),
            topLeft = Offset(w * 0.42f, h * 0.62f),
            size = Size(w * 0.16f, h * 0.26f),
            cornerRadius = CornerRadius(w * 0.03f),
        )
        // Side sunlit wall
        drawRect(
            color = Color(0xFF2563EB),
            topLeft = Offset(w * 0.62f, h * 0.48f),
            size = Size(w * 0.18f, h * 0.40f),
        )
    }
}

@Composable
fun ElectricityBulbIcon(size: Dp = 32.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Screw base
        drawRoundRect(
            color = Color(0xFF475569),
            topLeft = Offset(w * 0.36f, h * 0.72f),
            size = Size(w * 0.28f, h * 0.18f),
            cornerRadius = CornerRadius(w * 0.06f),
        )
        // Main glass globe
        drawCircle(
            brush = Brush.radialGradient(
                listOf(Color(0xFFFEF08A), Color(0xFFF59E0B), Color(0xFFEA580C)),
                center = Offset(w * 0.44f, h * 0.34f),
                radius = w * 0.38f,
            ),
            radius = w * 0.30f,
            center = Offset(w * 0.50f, h * 0.40f),
        )
        // Neck
        drawRoundRect(
            color = Color(0xFFF97316),
            topLeft = Offset(w * 0.35f, h * 0.60f),
            size = Size(w * 0.30f, h * 0.14f),
            cornerRadius = CornerRadius(w * 0.04f),
        )
        // Tiny blue base reflection
        drawCircle(
            color = Color(0xFFBAE6FD).copy(alpha = 0.65f),
            radius = w * 0.12f,
            center = Offset(w * 0.56f, h * 0.50f),
        )
    }
}

@Composable
fun LoanRepaymentBagIcon(size: Dp = 32.dp) {
    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            // Money sack top tie
            val tie = Path().apply {
                moveTo(w * 0.28f, h * 0.18f)
                lineTo(w * 0.56f, h * 0.18f)
                lineTo(w * 0.48f, h * 0.34f)
                lineTo(w * 0.36f, h * 0.34f)
                close()
            }
            drawPath(tie, Color(0xFFB45309))
            // Sack body
            drawOval(
                color = Color(0xFF92400E),
                topLeft = Offset(w * 0.12f, h * 0.30f),
                size = Size(w * 0.58f, h * 0.58f),
            )
            // Small blue tilted calendar badge "31"
            drawRoundRect(
                color = Color(0xFF0284C7),
                topLeft = Offset(w * 0.48f, h * 0.44f),
                size = Size(w * 0.44f, h * 0.42f),
                cornerRadius = CornerRadius(w * 0.08f),
            )
            drawRect(
                color = Color(0xFFEF4444),
                topLeft = Offset(w * 0.48f, h * 0.44f),
                size = Size(w * 0.44f, h * 0.12f),
            )
        }
        Text(
            text = "31",
            color = Color.White,
            fontSize = 8.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 3.dp, bottom = 3.dp),
        )
    }
}

@Composable
fun JioSimCardIcon(size: Dp = 28.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        rotate(degrees = 10f, pivot = Offset(w / 2f, h / 2f)) {
            val card = Path().apply {
                moveTo(w * 0.28f, h * 0.08f)
                lineTo(w * 0.80f, h * 0.08f)
                lineTo(w * 0.80f, h * 0.92f)
                lineTo(w * 0.16f, h * 0.92f)
                lineTo(w * 0.16f, h * 0.24f)
                close()
            }
            drawPath(card, Color(0xFFDC2626))
            drawPath(card, Color(0xFF7F1D1D), style = Stroke(width = 1.2.dp.toPx()))
            // Gold chip grid
            drawRoundRect(
                color = Color(0xFFFDE047),
                topLeft = Offset(w * 0.26f, h * 0.40f),
                size = Size(w * 0.44f, h * 0.36f),
                cornerRadius = CornerRadius(2.dp.toPx()),
                style = Stroke(width = 1.2.dp.toPx()),
            )
            drawLine(Color(0xFFFDE047), Offset(w * 0.48f, h * 0.40f), Offset(w * 0.48f, h * 0.76f), strokeWidth = 1.dp.toPx())
            drawLine(Color(0xFFFDE047), Offset(w * 0.26f, h * 0.58f), Offset(w * 0.70f, h * 0.58f), strokeWidth = 1.dp.toPx())
        }
    }
}

/**
 * Compact brand header logos for SafeGold, Confirmtkt, goibibo, redBus.
 */
@Composable
fun SafeGoldBadge(modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(Color(0xFFFFF8E1))
                .border(1.5.dp, Color(0xFFD97706), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Text("G", color = Color(0xFFB45309), fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text("SafeGold", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = Color(0xFF1F2937))
    }
}

@Composable
fun ConfirmtktLogoMark(modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Canvas(modifier = Modifier.size(26.dp)) {
            drawArc(
                color = Color(0xFF00C853),
                startAngle = 35f,
                sweepAngle = 290f,
                useCenter = false,
                style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round),
            )
            val tick = Path().apply {
                moveTo(size.width * 0.48f, size.height * 0.46f)
                lineTo(size.width * 0.86f, size.height * 0.16f)
            }
            drawPath(tick, Color(0xFF00C853), style = Stroke(width = 3.6.dp.toPx(), cap = StrokeCap.Round))
        }
        Spacer(modifier = Modifier.width(6.dp))
        Text("Confirm", fontWeight = FontWeight.ExtraBold, fontSize = 19.sp, color = Color(0xFF111827))
        Text("tkt", fontWeight = FontWeight.ExtraBold, fontSize = 19.sp, color = Color(0xFF00C853))
    }
}

@Composable
fun GoibiboPhonePayyMark(modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Text("Powered By ", fontSize = 12.sp, color = Color(0xFF4B5563), fontWeight = FontWeight.Medium)
        Text("go", fontSize = 14.sp, color = Color(0xFFEF6C00), fontWeight = FontWeight.ExtraBold)
        Text("ibibo", fontSize = 14.sp, color = Color(0xFF1E40AF), fontWeight = FontWeight.ExtraBold)
        Text(" + ", fontSize = 12.sp, color = Color(0xFF4B5563), fontWeight = FontWeight.Bold)
        PhonePayyMark(size = 20.dp)
        Spacer(modifier = Modifier.width(4.dp))
        Text("PhonePayy", fontSize = 13.sp, color = Color(0xFF5F259F), fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
fun RedBusPhonePayyMark(modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .border(1.5.dp, Color(0xFFD84E55), RoundedCornerShape(6.dp))
                .padding(horizontal = 7.dp, vertical = 2.dp),
        ) {
            Text("redBus", color = Color(0xFFD84E55), fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
        }
        Text("  on  ", fontSize = 13.sp, color = Color(0xFF1F2937), fontWeight = FontWeight.Bold)
        PhonePayyMark(size = 22.dp)
        Spacer(modifier = Modifier.width(4.dp))
        Text("PhonePayy", fontSize = 14.sp, color = Color(0xFF5F259F), fontWeight = FontWeight.ExtraBold)
    }
}
