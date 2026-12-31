package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.DirectionsSubway
import androidx.compose.material.icons.filled.ElectricCar
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalTaxi
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SimCard
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Train
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.JioSimCardIcon
import com.example.ui.components.PhonePayyTopBar
import com.example.ui.components.TrustedFooterBadge
import com.example.ui.theme.BackgroundSoft
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private data class BharatProvider(
    val name: String,
    val monogram: String,
    val color: Color,
    val category: String,
    val defaultAmount: Double,
)

@Composable
fun SelectProviderScreen(
    initialQuery: String = "",
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onSelectProvider: (title: String, category: String, amount: Double) -> Unit,
) {
    var query by remember { mutableStateOf(initialQuery) }
    val providers = remember {
        listOf(
            BharatProvider("ZEE5", "Z5", Color(0xFF4C1D95), "SUBSCRIPTION", 299.0),
            BharatProvider("SonyLIV", "SL", Color(0xFF0F172A), "SUBSCRIPTION", 399.0),
            BharatProvider("Amazon Prime", "AP", Color(0xFF0284C7), "SUBSCRIPTION", 299.0),
            BharatProvider("JioHotstar", "JH", Color(0xFF1D4ED8), "SUBSCRIPTION", 149.0),
            BharatProvider("APOLLO 24|7", "A24", Color(0xFF0F766E), "HEALTH", 199.0),
            BharatProvider("Acemoney", "AM", Color(0xFF0369A1), "FINANCE", 500.0),
            BharatProvider("Airtel Xstream Play", "AX", Color(0xFFDC2626), "SUBSCRIPTION", 149.0),
            BharatProvider("Netflix", "N", Color(0xFFB91C1C), "SUBSCRIPTION", 199.0),
            BharatProvider("Spotify Premium", "SP", Color(0xFF15803D), "SUBSCRIPTION", 119.0),
            BharatProvider("Sun NXT", "SN", Color(0xFFEA580C), "SUBSCRIPTION", 149.0),
            BharatProvider("Hoichoi", "HC", Color(0xFFE11D48), "SUBSCRIPTION", 199.0),
            BharatProvider("Tata Play Binge", "TP", Color(0xFF7E22CE), "DTH", 299.0),
            BharatProvider("Times Prime", "T", Color(0xFF111827), "SUBSCRIPTION", 499.0),
            BharatProvider("ShemarooMe", "SM", Color(0xFFD97706), "SUBSCRIPTION", 99.0),
        )
    }
    val filtered = remember(query) {
        if (query.isBlank()) providers else providers.filter {
            it.name.contains(query, ignoreCase = true) || it.category.contains(query, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(title = "Select Provider", onBack = onBack, onHelp = onHelp)

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .background(Color(0xFFF3EFFB))
                    .padding(horizontal = 16.dp, vertical = 13.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Filled.Search, contentDescription = null, tint = TextPrimary)
                Spacer(modifier = Modifier.width(10.dp))
                BasicTextField(
                    value = query,
                    onValueChange = { query = it },
                    singleLine = true,
                    textStyle = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary),
                    decorationBox = { inner ->
                        if (query.isEmpty()) Text("Search by Provider Name", color = TextSecondary, fontSize = 15.sp)
                        inner()
                    },
                    modifier = Modifier.fillMaxWidth().testTag("provider_search_input"),
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Powered by ", fontSize = 11.sp, color = TextSecondary, fontWeight = FontWeight.Medium)
                Text("Bharat Connect", fontSize = 11.sp, color = Color(0xFF1E40AF), fontWeight = FontWeight.ExtraBold)
            }
        }

        LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(vertical = 8.dp)) {
            item {
                Text(
                    text = "All Billers (${filtered.size})",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = TextSecondary,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                )
            }
            items(filtered, key = { it.name }) { p ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectProvider(p.name, p.category, p.defaultAmount) }
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(p.color),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(p.monogram, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(p.name, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
                        Text(p.category.lowercase().replaceFirstChar { it.uppercase() }, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = TextSecondary)
                }
                HorizontalDivider(color = DividerSubtle)
            }
        }
    }
}

@Composable
fun TravelHubScreen(
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onTravelMode: (String) -> Unit,
    onGenericService: (String, String, Double) -> Unit,
    onShowMessage: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundSoft)
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(title = "Travel & Transit", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                Surface(color = SurfaceWhite, shape = RoundedCornerShape(18.dp), shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("Book tickets", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                        Row(modifier = Modifier.fillMaxWidth()) {
                            HubActionIcon("Flight", Icons.Filled.Flight, Color(0xFF0284C7), Modifier.weight(1f)) { onTravelMode("FLIGHTS") }
                            HubActionIcon("Bus", Icons.Filled.DirectionsBus, Color(0xFFDC2626), Modifier.weight(1f)) { onTravelMode("BUS") }
                            HubActionIcon("Train", Icons.Filled.Train, Color(0xFF1D4ED8), Modifier.weight(1f)) { onTravelMode("TRAIN") }
                            HubActionIcon("Hotel", Icons.Filled.Hotel, Color(0xFFEA580C), Modifier.weight(1f)) { onTravelMode("HOTEL") }
                        }
                        Row(modifier = Modifier.fillMaxWidth()) {
                            HubActionIcon("FASTag", Icons.Filled.DirectionsCar, BrandPurple, Modifier.weight(1f)) { onGenericService("FASTag Recharge", "BILL", 500.0) }
                            HubActionIcon("Metro", Icons.Filled.DirectionsSubway, Color(0xFF0F766E), Modifier.weight(1f)) { onGenericService("Metro Ticket", "BILL", 60.0) }
                            HubActionIcon("Cabs", Icons.Filled.LocalTaxi, Color(0xFFD97706), Modifier.weight(1f)) { onGenericService("Airport Cabs", "TRAVEL", 699.0) }
                            HubActionIcon("Visa", Icons.Filled.Work, Color(0xFF4F46E5), Modifier.weight(1f)) { onShowMessage("Visa assistance partners available in select cities") }
                        }
                    }
                }
            }

            // Jio SIM promo banner
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    shadowElevation = 2.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onGenericService("Jio SIM Doorstep Delivery", "RECHARGE", 349.0) },
                ) {
                    Row(
                        modifier = Modifier
                            .background(Brush.horizontalGradient(listOf(Color(0xFF0A2885), Color(0xFF1D4ED8))))
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        JioSimCardIcon(size = 44.dp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Get Jio SIM now for Rs.349", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                            Text("Free home delivery • Unlimited 5G starter pack", color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp)
                        }
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color.White)
                    }
                }
            }

            item {
                Surface(color = SurfaceWhite, shape = RoundedCornerShape(18.dp), shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Popular services", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            PopularPillCard("Visa\nServices", Icons.Filled.Work, Color(0xFF4F46E5), Modifier.weight(1f)) { onShowMessage("Visa services guide opened (demo)") }
                            PopularPillCard("Inter-\nnational", Icons.Filled.Language, Color(0xFF0284C7), Modifier.weight(1f)) { onTravelMode("FLIGHTS") }
                            PopularPillCard("Travel\nInsurance", Icons.Filled.Shield, SuccessGreen, Modifier.weight(1f)) { onGenericService("Travel Insurance", "BILL", 299.0) }
                            PopularPillCard("eChallan", Icons.Filled.Gavel, Color(0xFFDC2626), Modifier.weight(1f)) { onGenericService("Traffic eChallan", "BILL", 1000.0) }
                        }
                    }
                }
            }

            item {
                Surface(color = SurfaceWhite, shape = RoundedCornerShape(18.dp), shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("More Services", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            PopularPillCard("Airport\nCabs", Icons.Filled.LocalTaxi, Color(0xFFD97706), Modifier.weight(1f)) { onGenericService("Airport Cabs", "TRAVEL", 699.0) }
                            PopularPillCard("EV\nRecharge", Icons.Filled.ElectricCar, Color(0xFF15803D), Modifier.weight(1f)) { onGenericService("EV Charging", "BILL", 250.0) }
                            PopularPillCard("Fleet\nCard", Icons.Filled.CreditCard, BrandPurple, Modifier.weight(1f)) { onGenericService("Fleet Fuel Card", "BILL", 1000.0) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InsuranceHubScreen(
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onOpenInsuranceType: (String) -> Unit,
    onGenericService: (String, String, Double) -> Unit,
    onShowMessage: (String) -> Unit,
) {
    val gridItems = remember {
        listOf(
            Triple("Bike", "From ₹538/yr", Icons.Filled.TwoWheeler to Color(0xFF7C3AED)),
            Triple("Car", "Up to 20% off", Icons.Filled.DirectionsCar to Color(0xFF0284C7)),
            Triple("Health", "25% off plans*", Icons.Filled.MedicalServices to Color(0xFFE11D48)),
            Triple("Life", "Term ₹1 Cr cover", Icons.Filled.HealthAndSafety to SuccessGreen),
            Triple("Personal Accident", "₹10L cover @ ₹299", Icons.Filled.Shield to Color(0xFFEA580C)),
            Triple("Travel", "Trips from ₹99", Icons.Filled.FlightTakeoff to Color(0xFF4F46E5)),
            Triple("Savings / ULIP", "Wealth + cover", Icons.Filled.Savings to Color(0xFF00897B)),
            Triple("Pension", "Retire stress-free", Icons.Filled.AccountBalanceWallet to Color(0xFF334155)),
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundSoft)
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(
            title = "Insurance",
            onBack = onBack,
            onHelp = onHelp,
            actions = {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .border(1.dp, DividerSubtle, RoundedCornerShape(20.dp))
                        .clickable { onShowMessage("No active policies linked yet") },
                ) {
                    Row(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.ReceiptLong, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("My Policies", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    }
                }
            },
        )

        LazyColumn(
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    shadowElevation = 3.dp,
                    modifier = Modifier.fillMaxWidth().clickable { onOpenInsuranceType("CAR") },
                ) {
                    Row(
                        modifier = Modifier
                            .background(Brush.linearGradient(listOf(Color(0xFF1E1B4B), Color(0xFF4C1D95))))
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(color = Color(0xFF22C55E).copy(alpha = 0.22f), shape = RoundedCornerShape(8.dp)) {
                                Text("SEASON OFFER", color = Color(0xFF86EFAC), fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Insure new car &\nsave up to ₹40,000",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold, lineHeight = 26.sp),
                                color = Color.White,
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text("Get Instant Quote →", color = Color(0xFFE0E7FF), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Box(
                            modifier = Modifier.size(64.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Filled.DirectionsCar, contentDescription = null, tint = Color.White, modifier = Modifier.size(34.dp))
                        }
                    }
                }
            }

            item {
                Text("Protect what matters", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                Spacer(modifier = Modifier.height(10.dp))
                gridItems.chunked(2).forEach { row ->
                    Row(modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        row.forEach { (title, sub, iconTint) ->
                            Surface(
                                color = SurfaceWhite,
                                shape = RoundedCornerShape(16.dp),
                                shadowElevation = 1.dp,
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable {
                                        when (title) {
                                            "Bike" -> onOpenInsuranceType("BIKE")
                                            "Car" -> onOpenInsuranceType("CAR")
                                            "Health" -> onOpenInsuranceType("HEALTH")
                                            "Life" -> onOpenInsuranceType("LIFE")
                                            else -> onGenericService("$title Insurance", "BILL", 499.0)
                                        }
                                    },
                            ) {
                                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier.size(42.dp).clip(RoundedCornerShape(12.dp)).background(iconTint.second.copy(alpha = 0.12f)),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Icon(iconTint.first, contentDescription = title, tint = iconTint.second, modifier = Modifier.size(22.dp))
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(title, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp, color = TextPrimary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        Text(sub, fontSize = 11.sp, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                Surface(color = SurfaceWhite, shape = RoundedCornerShape(18.dp), shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("30+ TRUSTED INSURERS", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = BrandPurple, letterSpacing = 1.2.sp)
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("ICICI\nLombard", "HDFC\nERGO", "Star\nHealth", "Bajaj\nAllianz").forEach { name ->
                                Surface(color = Color(0xFFF6F5FA), shape = RoundedCornerShape(10.dp), modifier = Modifier.weight(1f)) {
                                    Text(name, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextPrimary, textAlign = TextAlign.Center, modifier = Modifier.padding(vertical = 10.dp))
                                }
                            }
                        }
                    }
                }
            }

            item {
                Surface(color = SurfaceWhite, shape = RoundedCornerShape(18.dp), shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            repeat(5) {
                                Icon(Icons.Filled.Star, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(16.dp))
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Trusted by 1.2 Cr+ policyholders", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = TextPrimary)
                        }
                        Text(
                            text = "\"Renewed my bike policy in under 2 minutes with zero paperwork and instant PDF copy.\"",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                        )
                        Text("— Arjun M., Verified Customer (Sample Review)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    }
                }
            }

            item {
                TrustedFooterBadge(
                    title = "IRDAI Insurance Notice",
                    subtitle = "Quotes & plans shown are illustrative previews only. Not a licensed solicitation.",
                )
            }
        }
    }
}

@Composable
private fun HubActionIcon(label: String, icon: ImageVector, tint: Color, modifier: Modifier, onClick: () -> Unit) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier.size(50.dp).clip(RoundedCornerShape(14.dp)).background(tint.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(25.dp))
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(label, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), textAlign = TextAlign.Center, maxLines = 1)
    }
}

@Composable
private fun PopularPillCard(label: String, icon: ImageVector, tint: Color, modifier: Modifier, onClick: () -> Unit) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFF6F5FA))
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.height(6.dp))
        Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, maxLines = 2, lineHeight = 13.sp, color = TextPrimary)
    }
}
