package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.Icon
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

// ---------------------------------------------------------------------------
// 5. INSURANCE 3D REALISTIC ICONS (Screenshot_20270102-124049)
// ---------------------------------------------------------------------------
@Composable
internal fun SsBikeScooterIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Rear & Front wheels with metallic rims
        drawCircle(color = Color(0xFF0F172A), radius = w * 0.13f, center = Offset(w * 0.25f, h * 0.74f))
        drawCircle(color = Color(0xFFCBD5E1), radius = w * 0.055f, center = Offset(w * 0.25f, h * 0.74f))
        drawCircle(color = Color(0xFF0F172A), radius = w * 0.13f, center = Offset(w * 0.72f, h * 0.76f))
        drawCircle(color = Color(0xFFCBD5E1), radius = w * 0.055f, center = Offset(w * 0.72f, h * 0.76f))
        // Purple scooter body & curved front shield
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color(0xFFA78BFA), Color(0xFF7C3AED))),
            topLeft = Offset(w * 0.14f, h * 0.44f),
            size = Size(w * 0.36f, h * 0.24f),
            cornerRadius = CornerRadius(w * 0.10f),
        )
        drawRoundRect(color = Color(0xFF5B21B6), topLeft = Offset(w * 0.38f, h * 0.62f), size = Size(w * 0.26f, h * 0.10f), cornerRadius = CornerRadius(4f))
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color(0xFFA78BFA), Color(0xFF6D28D9))),
            topLeft = Offset(w * 0.56f, h * 0.32f),
            size = Size(w * 0.20f, h * 0.42f),
            cornerRadius = CornerRadius(w * 0.08f),
        )
        // Orange seat & orange handlebar trim + bright headlight
        drawRoundRect(color = Color(0xFFEA580C), topLeft = Offset(w * 0.18f, h * 0.38f), size = Size(w * 0.26f, h * 0.09f), cornerRadius = CornerRadius(w * 0.04f))
        drawRoundRect(color = Color(0xFFEA580C), topLeft = Offset(w * 0.52f, h * 0.20f), size = Size(w * 0.26f, h * 0.08f), cornerRadius = CornerRadius(w * 0.04f))
        drawCircle(color = Color(0xFFFDE047), radius = w * 0.06f, center = Offset(w * 0.74f, h * 0.40f))
    }
}

@Composable
internal fun SsCarIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Cabin roof & side windshield
        val roof = Path().apply {
            moveTo(w * 0.26f, h * 0.24f)
            lineTo(w * 0.66f, h * 0.24f)
            lineTo(w * 0.80f, h * 0.46f)
            lineTo(w * 0.18f, h * 0.46f)
            close()
        }
        drawPath(roof, Color(0xFF38BDF8))
        drawRoundRect(color = Color(0xFF1E293B), topLeft = Offset(w * 0.30f, h * 0.29f), size = Size(w * 0.38f, h * 0.15f), cornerRadius = CornerRadius(w * 0.04f))
        // Lower sky-blue car body + right royal blue fender
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(Color(0xFF38BDF8), Color(0xFF0284C7))),
            topLeft = Offset(w * 0.12f, h * 0.44f),
            size = Size(w * 0.76f, h * 0.30f),
            cornerRadius = CornerRadius(w * 0.08f),
        )
        // Bright glowing white/amber headlights
        drawCircle(color = Color(0xFFFEF08A), radius = w * 0.055f, center = Offset(w * 0.81f, h * 0.56f))
        drawCircle(color = Color(0xFFE0F2FE), radius = w * 0.045f, center = Offset(w * 0.58f, h * 0.58f))
        // Charcoal tires
        drawCircle(color = Color(0xFF0F172A), radius = w * 0.11f, center = Offset(w * 0.28f, h * 0.75f))
        drawCircle(color = Color(0xFFCBD5E1), radius = w * 0.045f, center = Offset(w * 0.28f, h * 0.75f))
        drawCircle(color = Color(0xFF0F172A), radius = w * 0.11f, center = Offset(w * 0.68f, h * 0.75f))
        drawCircle(color = Color(0xFFCBD5E1), radius = w * 0.045f, center = Offset(w * 0.68f, h * 0.75f))
    }
}

@Composable
internal fun SsHealthKitIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Dark slate top grip handle
        drawRoundRect(
            color = Color(0xFF1E293B),
            topLeft = Offset(w * 0.35f, h * 0.16f),
            size = Size(w * 0.30f, h * 0.14f),
            cornerRadius = CornerRadius(w * 0.05f),
            style = Stroke(width = w * 0.065f),
        )
        // Deep red side bevel + vibrant coral-red kit front
        drawRoundRect(color = Color(0xFF991B1B), topLeft = Offset(w * 0.14f, h * 0.28f), size = Size(w * 0.74f, h * 0.56f), cornerRadius = CornerRadius(w * 0.10f))
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color(0xFFF87171), Color(0xFFDC2626))),
            topLeft = Offset(w * 0.12f, h * 0.28f),
            size = Size(w * 0.68f, h * 0.56f),
            cornerRadius = CornerRadius(w * 0.10f),
        )
        // Bold crisp white '+' medical cross
        drawRoundRect(color = Color.White, topLeft = Offset(w * 0.40f, h * 0.41f), size = Size(w * 0.12f, h * 0.30f), cornerRadius = CornerRadius(w * 0.03f))
        drawRoundRect(color = Color.White, topLeft = Offset(w * 0.31f, h * 0.50f), size = Size(w * 0.30f, h * 0.12f), cornerRadius = CornerRadius(w * 0.03f))
    }
}

@Composable
internal fun SsLifeUmbrellaIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Top tip
        drawLine(Color(0xFF0F766E), Offset(w * 0.50f, h * 0.11f), Offset(w * 0.50f, h * 0.18f), strokeWidth = w * 0.05f, cap = StrokeCap.Round)
        // Teal scalloped umbrella canopy
        drawArc(
            brush = Brush.verticalGradient(listOf(Color(0xFF2DD4BF), Color(0xFF0D9488))),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(w * 0.10f, h * 0.17f),
            size = Size(w * 0.80f, h * 0.56f),
        )
        // Steel shaft & J-handle
        drawLine(Color(0xFF334155), Offset(w * 0.50f, h * 0.45f), Offset(w * 0.50f, h * 0.80f), strokeWidth = w * 0.055f, cap = StrokeCap.Round)
        drawArc(Color(0xFF334155), 0f, 180f, false, Offset(w * 0.36f, h * 0.72f), Size(w * 0.14f, h * 0.14f), style = Stroke(w * 0.055f, cap = StrokeCap.Round))
        // Purple shield with crisp white checkmark bottom right
        val shield = Path().apply {
            moveTo(w * 0.56f, h * 0.50f)
            lineTo(w * 0.86f, h * 0.50f)
            lineTo(w * 0.86f, h * 0.72f)
            lineTo(w * 0.71f, h * 0.87f)
            lineTo(w * 0.56f, h * 0.72f)
            close()
        }
        drawPath(shield, Color(0xFF8B5CF6))
        val check = Path().apply {
            moveTo(w * 0.64f, h * 0.67f)
            lineTo(w * 0.70f, h * 0.73f)
            lineTo(w * 0.79f, h * 0.61f)
        }
        drawPath(check, Color.White, style = Stroke(width = w * 0.05f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
internal fun SsDengueMosquitoIcon(size: Dp = 28.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        rotate(-22f, pivot = Offset(w * 0.36f, h * 0.34f)) {
            drawOval(color = Color(0xFFFED7AA), topLeft = Offset(w * 0.22f, h * 0.10f), size = Size(w * 0.22f, h * 0.42f))
        }
        rotate(22f, pivot = Offset(w * 0.64f, h * 0.34f)) {
            drawOval(color = Color(0xFFFDBA74), topLeft = Offset(w * 0.56f, h * 0.10f), size = Size(w * 0.22f, h * 0.42f))
        }
        drawOval(color = Color(0xFFB45309), topLeft = Offset(w * 0.43f, h * 0.34f), size = Size(w * 0.14f, h * 0.48f))
        drawCircle(color = Color(0xFF78350F), radius = w * 0.08f, center = Offset(w * 0.50f, h * 0.32f))
    }
}

// ---------------------------------------------------------------------------
// 6. MUTUAL FUNDS & DEPOSITS 3D ICONS (Screenshot_20270102-124053)
// ---------------------------------------------------------------------------
@Composable
internal fun SsSipJarIcon(size: Dp = 44.dp) {
    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            drawRoundRect(
                brush = Brush.verticalGradient(listOf(Color(0xFF818CF8), Color(0xFF6366F1))),
                topLeft = Offset(w * 0.18f, h * 0.22f),
                size = Size(w * 0.64f, h * 0.68f),
                cornerRadius = CornerRadius(w * 0.16f),
            )
            drawRoundRect(color = Color(0xFF4338CA), topLeft = Offset(w * 0.24f, h * 0.10f), size = Size(w * 0.52f, h * 0.14f), cornerRadius = CornerRadius(w * 0.06f))
            rotate(-10f, pivot = Offset(w * 0.5f, h * 0.52f)) {
                drawRoundRect(color = Color(0xFFF472B6), topLeft = Offset(w * 0.26f, h * 0.40f), size = Size(w * 0.48f, h * 0.22f), cornerRadius = CornerRadius(w * 0.04f))
            }
            rotate(8f, pivot = Offset(w * 0.5f, h * 0.68f)) {
                drawRoundRect(color = Color(0xFFEC4899), topLeft = Offset(w * 0.26f, h * 0.58f), size = Size(w * 0.48f, h * 0.22f), cornerRadius = CornerRadius(w * 0.04f))
            }
        }
        Text("₹10", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.offset(y = 6.dp))
    }
}

@Composable
internal fun SsBestSipCalendarIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        rotate(-10f, pivot = Offset(w * 0.44f, h * 0.50f)) {
            drawRoundRect(color = Color(0xFF1D4ED8), topLeft = Offset(w * 0.15f, h * 0.22f), size = Size(w * 0.54f, h * 0.60f), cornerRadius = CornerRadius(w * 0.10f))
            drawRoundRect(color = Color(0xFFDBEAFE), topLeft = Offset(w * 0.21f, h * 0.22f), size = Size(w * 0.50f, h * 0.58f), cornerRadius = CornerRadius(w * 0.10f))
            drawRoundRect(color = Color(0xFF3B82F6), topLeft = Offset(w * 0.21f, h * 0.22f), size = Size(w * 0.50f, h * 0.14f), cornerRadius = CornerRadius(w * 0.06f))
        }
        // Spiral rings + orange award ribbon bottom-right
        listOf(0.28f, 0.42f, 0.56f).forEach { rx ->
            drawCircle(color = Color(0xFF1E293B), radius = w * 0.038f, center = Offset(w * rx, h * 0.19f))
        }
        drawCircle(color = Color(0xFFDC2626), radius = w * 0.11f, center = Offset(w * 0.72f, h * 0.78f))
        drawCircle(color = Color(0xFFEA580C), radius = w * 0.165f, center = Offset(w * 0.70f, h * 0.62f))
        drawCircle(color = Color(0xFFFDE047), radius = w * 0.095f, center = Offset(w * 0.70f, h * 0.62f))
    }
}

@Composable
internal fun SsHighGrowthArrowIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val arrow = Path().apply {
            moveTo(w * 0.46f, h * 0.12f)
            lineTo(w * 0.16f, h * 0.44f)
            lineTo(w * 0.32f, h * 0.44f)
            lineTo(w * 0.32f, h * 0.84f)
            lineTo(w * 0.60f, h * 0.84f)
            lineTo(w * 0.60f, h * 0.44f)
            lineTo(w * 0.76f, h * 0.44f)
            close()
        }
        drawPath(arrow, Brush.verticalGradient(listOf(Color(0xFF2DD4BF), Color(0xFF0D9488))))
        drawCircle(color = Color(0xFFD97706), radius = w * 0.165f, center = Offset(w * 0.70f, h * 0.73f))
        drawCircle(color = Color(0xFFFBBF24), radius = w * 0.135f, center = Offset(w * 0.70f, h * 0.73f))
    }
}

@Composable
internal fun SsPodiumBagIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        drawRoundRect(color = Color(0xFF4ADE80), topLeft = Offset(w * 0.12f, h * 0.64f), size = Size(w * 0.76f, h * 0.22f), cornerRadius = CornerRadius(3f))
        drawRoundRect(color = Color(0xFF16A34A), topLeft = Offset(w * 0.28f, h * 0.50f), size = Size(w * 0.44f, h * 0.16f), cornerRadius = CornerRadius(3f))
        drawOval(brush = Brush.radialGradient(listOf(Color(0xFFD97706), Color(0xFF92400E))), topLeft = Offset(w * 0.34f, h * 0.22f), size = Size(w * 0.32f, h * 0.32f))
        drawRoundRect(color = Color(0xFFB45309), topLeft = Offset(w * 0.43f, h * 0.15f), size = Size(w * 0.14f, h * 0.09f), cornerRadius = CornerRadius(2f))
    }
}

@Composable
internal fun SsPinkTenNotesIcon(size: Dp = 36.dp) {
    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            rotate(8f, pivot = Offset(w * 0.52f, h * 0.54f)) {
                drawRoundRect(color = Color(0xFFBE185D), topLeft = Offset(w * 0.14f, h * 0.30f), size = Size(w * 0.74f, h * 0.46f), cornerRadius = CornerRadius(w * 0.08f))
            }
            rotate(-10f, pivot = Offset(w * 0.48f, h * 0.48f)) {
                drawRoundRect(
                    brush = Brush.horizontalGradient(listOf(Color(0xFFF472B6), Color(0xFFEC4899))),
                    topLeft = Offset(w * 0.12f, h * 0.24f),
                    size = Size(w * 0.76f, h * 0.46f),
                    cornerRadius = CornerRadius(w * 0.08f),
                )
            }
        }
        Text("₹10", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
internal fun SsSipCalculatorIcon(size: Dp = 28.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        rotate(-8f, pivot = Offset(w * 0.45f, h * 0.50f)) {
            drawRoundRect(color = Color(0xFF64748B), topLeft = Offset(w * 0.14f, h * 0.12f), size = Size(w * 0.58f, h * 0.76f), cornerRadius = CornerRadius(w * 0.09f))
            drawRoundRect(color = Color(0xFF0F172A), topLeft = Offset(w * 0.21f, h * 0.20f), size = Size(w * 0.44f, h * 0.18f), cornerRadius = CornerRadius(w * 0.04f))
            for (r in 0..2) {
                for (c in 0..2) {
                    drawRoundRect(
                        color = Color(0xFFE2E8F0),
                        topLeft = Offset(w * (0.22f + c * 0.15f), h * (0.45f + r * 0.13f)),
                        size = Size(w * 0.11f, h * 0.09f),
                        cornerRadius = CornerRadius(2f),
                    )
                }
            }
        }
        drawCircle(color = Color(0xFFF59E0B), radius = w * 0.16f, center = Offset(w * 0.72f, h * 0.76f))
        drawCircle(color = Color(0xFFFDE047), radius = w * 0.12f, center = Offset(w * 0.72f, h * 0.76f))
    }
}

@Composable
internal fun SsFdSafeBoxIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        drawRoundRect(color = Color(0xFF475569), topLeft = Offset(w * 0.18f, h * 0.34f), size = Size(w * 0.64f, h * 0.50f), cornerRadius = CornerRadius(w * 0.08f))
        drawRoundRect(color = Color(0xFF34D399), topLeft = Offset(w * 0.26f, h * 0.40f), size = Size(w * 0.48f, h * 0.28f), cornerRadius = CornerRadius(w * 0.04f))
        rotate(-14f, pivot = Offset(w * 0.48f, h * 0.24f)) {
            drawRoundRect(color = Color(0xFF94A3B8), topLeft = Offset(w * 0.20f, h * 0.14f), size = Size(w * 0.56f, h * 0.20f), cornerRadius = CornerRadius(w * 0.06f))
        }
    }
}

@Composable
internal fun SsMonthlyRdIcon(size: Dp = 36.dp) {
    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            drawRoundRect(color = Color(0xFF10B981), topLeft = Offset(w * 0.14f, h * 0.16f), size = Size(w * 0.38f, h * 0.66f), cornerRadius = CornerRadius(w * 0.06f))
            drawRect(color = Color(0xFF7C3AED), topLeft = Offset(w * 0.14f, h * 0.46f), size = Size(w * 0.38f, h * 0.10f))
            drawRoundRect(color = Color(0xFFE0F2FE), topLeft = Offset(w * 0.46f, h * 0.40f), size = Size(w * 0.42f, h * 0.44f), cornerRadius = CornerRadius(w * 0.06f))
            drawRect(color = Color(0xFF0284C7), topLeft = Offset(w * 0.46f, h * 0.40f), size = Size(w * 0.42f, h * 0.11f))
        }
        Text("31", color = Color(0xFF0F172A), fontSize = 8.5.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.align(Alignment.BottomEnd).padding(end = 4.dp, bottom = 4.dp))
    }
}

@Composable
internal fun SsTatkalNpsIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Senior hair bun + silver hair + face
        drawCircle(color = Color(0xFF94A3B8), radius = w * 0.09f, center = Offset(w * 0.48f, h * 0.13f))
        drawCircle(color = Color(0xFFFED7AA), radius = w * 0.13f, center = Offset(w * 0.42f, h * 0.28f))
        drawArc(color = Color(0xFFCBD5E1), startAngle = 175f, sweepAngle = 190f, useCenter = true, topLeft = Offset(w * 0.28f, h * 0.14f), size = Size(w * 0.28f, h * 0.18f))
        // Blue cardigan sweater
        drawRoundRect(color = Color(0xFF2563EB), topLeft = Offset(w * 0.18f, h * 0.44f), size = Size(w * 0.48f, h * 0.42f), cornerRadius = CornerRadius(w * 0.14f))
        // Mint teal NPS ID card front-right
        drawRoundRect(color = Color(0xFF5EEAD4), topLeft = Offset(w * 0.44f, h * 0.50f), size = Size(w * 0.42f, h * 0.30f), cornerRadius = CornerRadius(w * 0.05f))
        drawCircle(color = Color(0xFF0F766E), radius = w * 0.045f, center = Offset(w * 0.72f, h * 0.65f))
    }
}

@Composable
internal fun SsFdNotesBundleIcon(size: Dp = 30.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        for (i in 0..2) {
            val y = h * (0.58f - i * 0.18f)
            drawRoundRect(color = Color(0xFF059669), topLeft = Offset(w * 0.12f, y), size = Size(w * 0.76f, h * 0.24f), cornerRadius = CornerRadius(w * 0.05f))
            drawRoundRect(color = Color(0xFF34D399), topLeft = Offset(w * 0.14f, y + h * 0.02f), size = Size(w * 0.72f, h * 0.14f), cornerRadius = CornerRadius(w * 0.03f))
            drawRect(color = Color(0xFF7C3AED), topLeft = Offset(w * 0.42f, y), size = Size(w * 0.16f, h * 0.24f))
        }
    }
}

// ---------------------------------------------------------------------------
// 7. TRAVEL & TRANSIT 3D ICONS (Screenshot_20270102-124053)
// ---------------------------------------------------------------------------
@Composable
internal fun SsFlightPlaneIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        rotate(-30f, pivot = Offset(w * 0.50f, h * 0.50f)) {
            // Swept wings
            val wings = Path().apply {
                moveTo(w * 0.52f, h * 0.36f)
                lineTo(w * 0.30f, h * 0.12f)
                lineTo(w * 0.44f, h * 0.12f)
                lineTo(w * 0.64f, h * 0.44f)
                lineTo(w * 0.64f, h * 0.56f)
                lineTo(w * 0.44f, h * 0.88f)
                lineTo(w * 0.30f, h * 0.88f)
                lineTo(w * 0.52f, h * 0.64f)
                close()
            }
            drawPath(wings, Color(0xFF60A5FA))
            // Sleek passenger fuselage
            drawOval(
                brush = Brush.horizontalGradient(listOf(Color(0xFF2563EB), Color(0xFF93C5FD))),
                topLeft = Offset(w * 0.14f, h * 0.42f),
                size = Size(w * 0.76f, h * 0.16f),
            )
            // Tail fin
            val tail = Path().apply {
                moveTo(w * 0.16f, h * 0.48f)
                lineTo(w * 0.08f, h * 0.28f)
                lineTo(w * 0.22f, h * 0.28f)
                lineTo(w * 0.26f, h * 0.48f)
                close()
            }
            drawPath(tail, Color(0xFF3B82F6))
        }
    }
}

@Composable
internal fun SsVolvoBusIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Isometric red coach bus body + darker front shading
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(Color(0xFFEF4444), Color(0xFFDC2626), Color(0xFF991B1B))),
            topLeft = Offset(w * 0.14f, h * 0.22f),
            size = Size(w * 0.72f, h * 0.52f),
            cornerRadius = CornerRadius(w * 0.10f),
        )
        // Dark panoramic windshield + side passenger windows
        drawRoundRect(color = Color(0xFF0F172A), topLeft = Offset(w * 0.20f, h * 0.29f), size = Size(w * 0.26f, h * 0.22f), cornerRadius = CornerRadius(w * 0.04f))
        drawRoundRect(color = Color(0xFF1E293B), topLeft = Offset(w * 0.52f, h * 0.31f), size = Size(w * 0.28f, h * 0.16f), cornerRadius = CornerRadius(w * 0.03f))
        // Headlights + dark wheels
        drawCircle(color = Color(0xFFFEF08A), radius = w * 0.04f, center = Offset(w * 0.22f, h * 0.62f))
        drawCircle(color = Color(0xFF0F172A), radius = w * 0.09f, center = Offset(w * 0.30f, h * 0.76f))
        drawCircle(color = Color(0xFF0F172A), radius = w * 0.09f, center = Offset(w * 0.68f, h * 0.76f))
    }
}

@Composable
internal fun SsVandeBharatTrainIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Blue-white streamlined locomotive body
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color(0xFF60A5FA), Color(0xFF1D4ED8))),
            topLeft = Offset(w * 0.14f, h * 0.18f),
            size = Size(w * 0.72f, h * 0.58f),
            cornerRadius = CornerRadius(w * 0.14f),
        )
        // Dark front windshield + bright amber stripe
        drawRoundRect(color = Color(0xFF0F172A), topLeft = Offset(w * 0.22f, h * 0.26f), size = Size(w * 0.30f, h * 0.22f), cornerRadius = CornerRadius(w * 0.05f))
        drawRect(color = Color(0xFFFACC15), topLeft = Offset(w * 0.15f, h * 0.56f), size = Size(w * 0.70f, h * 0.07f))
        // Tracks & undercarriage
        drawRoundRect(color = Color(0xFF1E293B), topLeft = Offset(w * 0.18f, h * 0.72f), size = Size(w * 0.64f, h * 0.10f), cornerRadius = CornerRadius(3f))
    }
}

@Composable
internal fun SsOrangeHotelIcon(size: Dp = 34.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        // Warm orange-peach 2-story hotel building
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(Color(0xFFFDBA74), Color(0xFFFB923C), Color(0xFFEA580C))),
            topLeft = Offset(w * 0.16f, h * 0.16f),
            size = Size(w * 0.68f, h * 0.70f),
            cornerRadius = CornerRadius(w * 0.06f),
        )
        // Upper white-framed windows (3 columns)
        for (c in 0..2) {
            drawRoundRect(color = Color(0xFFFFFBEB), topLeft = Offset(w * (0.24f + c * 0.19f), h * 0.26f), size = Size(w * 0.12f, h * 0.16f), cornerRadius = CornerRadius(2f))
        }
        // Red entrance canopy awning & dark doorway
        drawRoundRect(color = Color(0xFFDC2626), topLeft = Offset(w * 0.32f, h * 0.54f), size = Size(w * 0.36f, h * 0.10f), cornerRadius = CornerRadius(3f))
        drawRoundRect(color = Color(0xFF1E293B), topLeft = Offset(w * 0.38f, h * 0.64f), size = Size(w * 0.24f, h * 0.22f), cornerRadius = CornerRadius(2f))
    }
}

// ---------------------------------------------------------------------------
// 8. OFFERS & REWARDS + ADD BANK QR ARTWORK (Screenshots 4 & 5)
// ---------------------------------------------------------------------------
@Composable
internal fun SsOfferGiftIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        drawRoundRect(brush = Brush.verticalGradient(listOf(Color(0xFF8B5CF6), Color(0xFF6D28D9))), topLeft = Offset(w * 0.20f, h * 0.36f), size = Size(w * 0.60f, h * 0.48f), cornerRadius = CornerRadius(w * 0.06f))
        drawRoundRect(color = Color(0xFF5B21B6), topLeft = Offset(w * 0.14f, h * 0.24f), size = Size(w * 0.72f, h * 0.15f), cornerRadius = CornerRadius(w * 0.05f))
        drawRect(color = Color(0xFFFACC15), topLeft = Offset(w * 0.44f, h * 0.24f), size = Size(w * 0.12f, h * 0.60f))
        drawOval(color = Color(0xFFFACC15), topLeft = Offset(w * 0.30f, h * 0.12f), size = Size(w * 0.20f, h * 0.14f), style = Stroke(w * 0.055f))
        drawOval(color = Color(0xFFFACC15), topLeft = Offset(w * 0.50f, h * 0.12f), size = Size(w * 0.20f, h * 0.14f), style = Stroke(w * 0.055f))
    }
}

@Composable
internal fun SsBrandVouchersIcon(size: Dp = 36.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        rotate(-10f, pivot = Offset(w * 0.42f, h * 0.5f)) {
            drawRoundRect(color = Color(0xFFC084FC), topLeft = Offset(w * 0.16f, h * 0.24f), size = Size(w * 0.38f, h * 0.54f), cornerRadius = CornerRadius(w * 0.06f))
        }
        rotate(10f, pivot = Offset(w * 0.60f, h * 0.5f)) {
            drawRoundRect(color = Color(0xFF9333EA), topLeft = Offset(w * 0.44f, h * 0.24f), size = Size(w * 0.38f, h * 0.54f), cornerRadius = CornerRadius(w * 0.06f))
            drawLine(Color.White.copy(alpha = 0.6f), Offset(w * 0.52f, h * 0.42f), Offset(w * 0.74f, h * 0.42f), strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
            drawLine(Color.White.copy(alpha = 0.6f), Offset(w * 0.52f, h * 0.54f), Offset(w * 0.68f, h * 0.54f), strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
        }
    }
}

@Composable
internal fun SsSubscriptionsIcon(size: Dp = 36.dp) {
    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            drawRoundRect(
                brush = Brush.verticalGradient(listOf(Color(0xFF3B82F6), Color(0xFF1D4ED8))),
                topLeft = Offset(w * 0.12f, h * 0.22f),
                size = Size(w * 0.66f, h * 0.48f),
                cornerRadius = CornerRadius(w * 0.09f),
            )
            val play = Path().apply {
                moveTo(w * 0.38f, h * 0.36f)
                lineTo(w * 0.54f, h * 0.46f)
                lineTo(w * 0.38f, h * 0.56f)
                close()
            }
            drawPath(play, Color.White)
            drawRoundRect(color = Color(0xFF34D399), topLeft = Offset(w * 0.50f, h * 0.50f), size = Size(w * 0.38f, h * 0.36f), cornerRadius = CornerRadius(w * 0.09f))
        }
        Text("♪", color = Color(0xFF0F172A), fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.align(Alignment.BottomEnd).padding(end = 4.dp, bottom = 3.dp))
    }
}

@Composable
internal fun SsPercentSealIcon(size: Dp = 28.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Brush.radialGradient(listOf(Color(0xFF10B981), Color(0xFF047857))))
            .border(1.5.dp, Color(0xFF6EE7B7), CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text("%", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
internal fun SsAddBankQrArtwork(size: Dp = 104.dp) {
    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            val bg = Color(0xFFF0F1F4)
            drawRoundRect(bg, topLeft = Offset(w * 0.04f, h * 0.06f), size = Size(w * 0.34f, h * 0.34f), cornerRadius = CornerRadius(4f))
            drawRoundRect(Color.White, topLeft = Offset(w * 0.12f, h * 0.14f), size = Size(w * 0.18f, h * 0.18f), cornerRadius = CornerRadius(2f))
            drawRoundRect(bg, topLeft = Offset(w * 0.62f, h * 0.06f), size = Size(w * 0.34f, h * 0.34f), cornerRadius = CornerRadius(4f))
            drawRoundRect(Color.White, topLeft = Offset(w * 0.70f, h * 0.14f), size = Size(w * 0.18f, h * 0.18f), cornerRadius = CornerRadius(2f))
            drawRoundRect(bg, topLeft = Offset(w * 0.04f, h * 0.62f), size = Size(w * 0.34f, h * 0.34f), cornerRadius = CornerRadius(4f))
            drawRoundRect(bg, topLeft = Offset(w * 0.56f, h * 0.56f), size = Size(w * 0.32f, h * 0.32f), cornerRadius = CornerRadius(4f))

            val roof = Path().apply {
                moveTo(w * 0.50f, h * 0.14f)
                lineTo(w * 0.21f, h * 0.34f)
                lineTo(w * 0.79f, h * 0.34f)
                close()
            }
            drawPath(roof, Color(0xFFA5B4FC))
            drawRoundRect(color = Color(0xFF4F46E5), topLeft = Offset(w * 0.36f, h * 0.29f), size = Size(w * 0.28f, h * 0.08f), cornerRadius = CornerRadius(3f))
            drawRect(color = Color(0xFFC7D2FE), topLeft = Offset(w * 0.25f, h * 0.37f), size = Size(w * 0.50f, h * 0.40f))
            listOf(0.30f, 0.46f, 0.62f).forEach { pf ->
                drawRoundRect(color = Color(0xFF818CF8), topLeft = Offset(w * pf, h * 0.41f), size = Size(w * 0.08f, h * 0.32f), cornerRadius = CornerRadius(2f))
            }
            drawRoundRect(color = Color(0xFF818CF8), topLeft = Offset(w * 0.21f, h * 0.76f), size = Size(w * 0.58f, h * 0.07f), cornerRadius = CornerRadius(3f))
        }
        Text(
            text = "BANK",
            color = Color.White,
            fontSize = 6.5.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.offset(y = (-17).dp),
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = (-10).dp, y = (-12).dp)
                .size(size * 0.32f)
                .clip(CircleShape)
                .background(Color(0xFF1B5E20))
                .border(2.dp, Color.White, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Rounded.Add,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(size * 0.19f),
            )
        }
    }
}
