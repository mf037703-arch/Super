package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBasket
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.PaymentRequest
import com.example.ui.components.AnimatedProcessingRing
import com.example.ui.components.AnimatedSuccessCheck
import com.example.ui.components.PhonePayyTopBar
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.delay

// =====================================================================
// INSURANCE SCREEN (Health, Bike, Car, Life)
// =====================================================================
@Composable
fun InsuranceScreen(
    initialType: String,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
    onShowMessage: (String) -> Unit,
) {
    var type by remember { mutableStateOf(initialType.uppercase()) }
    if (type == "HEALTH" || type == "LIFE") {
        HealthInsuranceScreen(
            isLife = type == "LIFE",
            onBack = onBack,
            onHelp = onHelp,
            onStartPayment = onStartPayment,
            onShowMessage = onShowMessage,
        )
    } else {
        VehicleInsuranceScreen(
            isCar = type == "CAR",
            onBack = onBack,
            onHelp = onHelp,
            onStartPayment = onStartPayment,
            onShowMessage = onShowMessage,
        )
    }
}

@Composable
private fun HealthInsuranceScreen(
    isLife: Boolean,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
    onShowMessage: (String) -> Unit,
) {
    val selectedMembers = remember { mutableStateListOf("Myself") }
    val members = listOf(
        Triple("Myself", "👤", Color(0xFFEDE9FE)),
        Triple("Spouse", "💑", Color(0xFFFCE7F3)),
        Triple("Children", "👶", Color(0xFFE0F2FE)),
        Triple("Parents/\nIn-laws", "👵", Color(0xFFFEF3C7)),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column {
                        Text(
                            text = if (isLife) "Term Life Insurance" else "Health Insurance",
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = TextPrimary,
                        )
                        Text(
                            text = "Insure your loved ones",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = TextSecondary,
                        )
                    }
                    Surface(
                        color = SurfaceWhite,
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .border(1.dp, Color(0xFFD1D5DB), RoundedCornerShape(24.dp))
                            .clickable { onShowMessage("No active policies yet") },
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(Icons.Filled.ReceiptLong, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("My policies", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        }
                    }
                }
            }

            // Blue wavy 25% OFF banner matching Screenshot_20261231-124239
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Brush.horizontalGradient(listOf(Color(0xFF3B82F6), Color(0xFF2563EB))))
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("25% OFF", fontSize = 30.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                            Text("ON SELECTED PLANS", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.92f), letterSpacing = 1.sp)
                        }
                        Box(
                            modifier = Modifier
                                .size(58.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color.White.copy(alpha = 0.22f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Filled.MedicalServices, contentDescription = null, tint = Color.White, modifier = Modifier.size(34.dp))
                        }
                    }
                }
            }

            item {
                Text("Insurance made simple!", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                Text("Pick the family members you want to insure", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    members.forEach { (label, emoji, tint) ->
                        val isSelected = selectedMembers.contains(label)
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable {
                                    if (isSelected) selectedMembers.remove(label) else selectedMembers.add(label)
                                }
                                .padding(vertical = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(62.dp)
                                    .clip(CircleShape)
                                    .background(tint)
                                    .border(if (isSelected) 2.dp else 0.dp, if (isSelected) Color(0xFF15803D) else Color.Transparent, CircleShape),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(emoji, fontSize = 28.sp)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Box(
                                modifier = Modifier
                                    .size(22.dp)
                                    .clip(RoundedCornerShape(5.dp))
                                    .background(if (isSelected) Color(0xFF0B8F38) else SurfaceWhite)
                                    .border(1.8.dp, if (isSelected) Color(0xFF0B8F38) else TextPrimary, RoundedCornerShape(5.dp)),
                                contentAlignment = Alignment.Center,
                            ) {
                                if (isSelected) Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(15.dp))
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary, textAlign = TextAlign.Center, lineHeight = 14.sp)
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        val count = selectedMembers.size.coerceAtLeast(1)
                        onStartPayment(
                            PaymentRequest(
                                title = if (isLife) "Term Life Policy" else "Health Insurance Plan",
                                subtitle = "$count member(s) covered • 25% discount applied",
                                category = "BILL",
                                recipientName = "PhonePayy Insurance",
                                recipientUpi = "insurance@phonepayy",
                                initialAmount = count * 1499.0,
                                amountEditable = false,
                            ),
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B00D6)),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().height(54.dp).testTag("health_find_plans_btn"),
                ) {
                    Text("Find Plans", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                }
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onShowMessage("Enter existing insurer name to port seamlessly") }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column {
                        Text("Port your existing plan", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                        Text("Upgrade without starting over", fontSize = 13.sp, color = TextSecondary)
                    }
                    Box(
                        modifier = Modifier.size(44.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFFF3E8FF)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = BrandPurple)
                    }
                }
                HorizontalDivider(color = DividerSubtle)
            }

            item {
                Text("Explore by needs", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                Text("Find plans based on your specific needs", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                Spacer(modifier = Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf("₹50K Dengue Cover", "Zero Waiting", "Tax Saver 80D").forEach { tag ->
                        Surface(
                            color = Color(0xFFF6F6F9),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f).clickable { onShowMessage("Showing $tag plans") },
                        ) {
                            Text(tag, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary, textAlign = TextAlign.Center, modifier = Modifier.padding(12.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VehicleInsuranceScreen(
    isCar: Boolean,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
    onShowMessage: (String) -> Unit,
) {
    var regNumber by remember { mutableStateOf("") }
    val heroRes = if (isCar) R.drawable.img_car_insurance_hero else R.drawable.img_bike_insurance_hero
    val previewPainter = if (LocalInspectionMode.current) painterResource(heroRes) else null

    val proceedWithQuote: () -> Unit = {
        val number = regNumber.trim().uppercase().ifBlank { "KA01BD2525" }
        onStartPayment(
            PaymentRequest(
                title = if (isCar) "Car Insurance ($number)" else "Bike Insurance ($number)",
                subtitle = "Zero-dep comprehensive 1 yr cover",
                category = "BILL",
                recipientName = "PhonePayy General Insurance",
                recipientUpi = "vehicleins@phonepayy",
                initialAmount = if (isCar) 3499.0 else 699.0,
                amountEditable = false,
            ),
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .navigationBarsPadding(),
    ) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp)

        LazyColumn(modifier = Modifier.weight(1f)) {
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = if (isCar) "CAR INSURANCE" else "BIKE INSURANCE",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextSecondary,
                        letterSpacing = 1.6.sp,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isCar) "Season Sale: Up to 20% off" else "Compare & save up to 95%*",
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = TextPrimary,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Star, contentDescription = null, tint = Color(0xFFEA580C), modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Choose from 20+ Insurers!", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextSecondary)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Star, contentDescription = null, tint = Color(0xFFEA580C), modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Get Expert Help with Claims", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextSecondary)
                            }
                        }
                        AsyncImage(
                            model = heroRes,
                            contentDescription = if (isCar) "Car Insurance" else "Bike Insurance",
                            placeholder = previewPainter,
                            error = previewPainter,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(width = 148.dp, height = 104.dp)
                                .clip(RoundedCornerShape(14.dp)),
                        )
                    }
                }
            }

            // Dark teal trusted strip matching screenshots
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF002424))
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Verified, contentDescription = null, tint = Color(0xFF99F6E4), modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("1.2 Cr+ vehicles insured on PhonePayy", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            item {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text(
                        text = if (isCar) "Enter car number" else "Enter bike/scooter number",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = TextPrimary,
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .border(1.2.dp, Color(0xFFD1D5DB), RoundedCornerShape(14.dp))
                            .padding(start = 16.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        BasicTextField(
                            value = regNumber,
                            onValueChange = { regNumber = it.uppercase().take(12) },
                            singleLine = true,
                            textStyle = TextStyle(fontSize = 19.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary),
                            decorationBox = { inner ->
                                if (regNumber.isEmpty()) Text("Eg : KA01BD2525", color = Color(0xFF9CA3AF), fontSize = 19.sp, fontWeight = FontWeight.Bold)
                                inner()
                            },
                            modifier = Modifier.weight(1f).testTag("vehicle_number_input"),
                        )
                        Box(
                            modifier = Modifier
                                .size(width = 64.dp, height = 46.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFF6B00D6))
                                .clickable(onClick = proceedWithQuote)
                                .testTag("vehicle_proceed_btn"),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Get quotes", tint = Color.White)
                        }
                    }

                    Text(
                        "By proceeding, you allow us to call you to provide insurance assistance",
                        fontSize = 12.sp,
                        color = TextSecondary,
                    )

                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        HorizontalDivider(modifier = Modifier.weight(1f), color = DividerSubtle)
                        Text("  or  ", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                        HorizontalDivider(modifier = Modifier.weight(1f), color = DividerSubtle)
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onShowMessage("Select previous policy PDF/image to auto-fill") },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column {
                            Text("Upload policy document", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            Text("Pre-fill details instantly", fontSize = 13.sp, color = TextSecondary)
                        }
                        Box(
                            modifier = Modifier.size(48.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFFF3E8FF)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = BrandPurple)
                        }
                    }

                    // Beige brand new vehicle card
                    Surface(
                        color = Color(0xFFF6F2EF),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth().clickable(onClick = proceedWithQuote),
                    ) {
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    if (isCar) "Buying a brand new car?" else "Buying a brand new bike?",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TextPrimary,
                                )
                                Text(
                                    if (isCar) "Save up to ₹40,000" else "Save up to 95%",
                                    fontSize = 14.sp,
                                    color = TextSecondary,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Text("Insure Now", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = BrandPurple)
                            }
                            Box(
                                modifier = Modifier.size(56.dp).clip(CircleShape).background(if (isCar) Color(0xFFDBEAFE) else Color(0xFFDCFCE7)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = if (isCar) Icons.Filled.DirectionsCar else Icons.Filled.DirectionsBike,
                                    contentDescription = null,
                                    tint = if (isCar) Color(0xFF1D4ED8) else Color(0xFF15803D),
                                    modifier = Modifier.size(32.dp),
                                )
                            }
                        }
                    }

                    Text("1 Cr+ Indians chose us", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                }
            }
        }
    }
}

// =====================================================================
// BRAND VOUCHERS SCREEN (matching Screenshot_20261231-124315)
// =====================================================================
private data class VoucherSpec(
    val brand: String,
    val title: String,
    val minAmount: Double,
    val cashback: String?,
    val badgeBg: Color,
    val badgeText: String,
    val tab: String,
)

@Composable
fun BrandVouchersScreen(
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    var query by remember { mutableStateOf("") }
    var activeTab by remember { mutableStateOf("Bestsellers") }
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    val categories = remember {
        listOf(
            "Shopping" to Icons.Filled.LocalMall,
            "Grocery" to Icons.Filled.ShoppingBasket,
            "Jewellery" to Icons.Filled.Diamond,
            "Travel" to Icons.Filled.Luggage,
            "Beauty" to Icons.Filled.Spa,
            "Dining" to Icons.Filled.Restaurant,
            "Gaming" to Icons.Filled.Star,
            "OTT & Music" to Icons.Filled.Movie,
        )
    }

    val allVouchers = remember {
        listOf(
            VoucherSpec("PE", "Peter England E-Voucher", 500.0, null, Color(0xFF065F46), "PETER ENGLAND", "Bestsellers"),
            VoucherSpec("RT", "Reliance Trends E-Gift Voucher", 100.0, "Get upto 5% Cashback*", Color(0xFF4B5563), "TRENDS", "Bestsellers"),
            VoucherSpec("AS", "Allen Solly E-Voucher", 500.0, null, Color(0xFF1E3A8A), "ALLEN SOLLY", "Bestsellers"),
            VoucherSpec("MY", "Myntra Instant Voucher", 250.0, "Flat 4% Instant Off", Color(0xFFBE185D), "MYNTRA", "Special Deals"),
            VoucherSpec("AZ", "Amazon Pay Gift Card", 500.0, "Get upto 2% Cashback*", Color(0xFFD97706), "AMAZON", "Special Deals"),
            VoucherSpec("NY", "Nykaa Luxe E-Voucher", 250.0, "Flat 6% Cashback*", Color(0xFFEC4899), "NYKAA", "New Launches"),
            VoucherSpec("SW", "Swiggy Money Voucher", 150.0, "Get 3% Cashback*", Color(0xFFEA580C), "SWIGGY", "New Launches"),
        )
    }

    val visibleVouchers = remember(query, activeTab, selectedCategory) {
        allVouchers.filter { v ->
            val matchQuery = query.isBlank() || v.title.contains(query, ignoreCase = true)
            val matchTab = query.isNotBlank() || v.tab == activeTab
            matchQuery && matchTab
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF6F6F9)).navigationBarsPadding()) {
        PhonePayyTopBar(title = "Brand Vouchers", onBack = onBack, onHelp = onHelp)

        LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(28.dp))
                        .background(SurfaceWhite)
                        .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(28.dp))
                        .padding(horizontal = 16.dp, vertical = 14.dp),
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
                            if (query.isEmpty()) Text("Search by Brand Name", color = TextSecondary, fontSize = 15.sp)
                            inner()
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }

            // Realistic Gaming / PlayStation Voucher Hero Banner
            item {
                val psPreview = if (LocalInspectionMode.current) painterResource(R.drawable.img_ps_voucher_banner) else null
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable {
                            onStartPayment(
                                PaymentRequest(
                                    title = "PlayStation Store Voucher",
                                    subtitle = "Instant Digital Code • Flat 5% Cashback*",
                                    category = "OFFER",
                                    recipientName = "PlayStation Store",
                                    recipientUpi = "psn@phonepayy",
                                    initialAmount = 1000.0,
                                    amountEditable = true,
                                ),
                            )
                        },
                ) {
                    AsyncImage(
                        model = R.drawable.img_ps_voucher_banner,
                        contentDescription = "Gaming voucher banner",
                        placeholder = psPreview,
                        error = psPreview,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(Color(0xFF0B1120).copy(alpha = 0.85f), Color.Transparent),
                                ),
                            )
                            .padding(18.dp),
                    ) {
                        Column(modifier = Modifier.align(Alignment.CenterStart)) {
                            Surface(color = Color(0xFF7C3AED), shape = RoundedCornerShape(8.dp)) {
                                Text("FEATURED DROP", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("PlayStation &\nGaming Vouchers", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 22.sp)
                            Text("Up to 5% Cashback*", color = Color(0xFF93C5FD), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            item {
                Surface(color = SurfaceWhite, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Categories", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                        Spacer(modifier = Modifier.height(14.dp))
                        categories.chunked(4).forEach { row ->
                            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                row.forEach { (name, icon) ->
                                    val sel = selectedCategory == name
                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(if (sel) Color(0xFFF3E8FF) else Color.Transparent)
                                            .clickable { selectedCategory = if (sel) null else name }
                                            .padding(vertical = 8.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                    ) {
                                        Icon(icon, contentDescription = name, tint = Color(0xFF6B00D6), modifier = Modifier.size(30.dp))
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(name, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary, textAlign = TextAlign.Center, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Green ₹21 lakh saved strip
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Brush.horizontalGradient(listOf(Color(0xFFECFDF5), Color(0xFFD1FAE5))))
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("₹21 lakh saved", fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF15803D))
                            Text("By 2 lakh customers", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy((-6).dp)) {
                            listOf(Color(0xFFEA580C) to "S", Color(0xFFEC4899) to "N", Color(0xFFBE185D) to "M", Color(0xFFDC2626) to "my").forEach { (bg, lbl) ->
                                Box(
                                    modifier = Modifier.size(34.dp).clip(RoundedCornerShape(10.dp)).background(bg).border(1.5.dp, Color.White, RoundedCornerShape(10.dp)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(lbl, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }
            }

            item {
                Surface(color = SurfaceWhite, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                    Column {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            listOf("Bestsellers", "Special Deals", "New Launches").forEach { tab ->
                                val active = activeTab == tab
                                Column(
                                    modifier = Modifier.weight(1f).clickable { activeTab = tab },
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    Text(
                                        text = tab,
                                        fontWeight = if (active) FontWeight.ExtraBold else FontWeight.SemiBold,
                                        fontSize = 13.sp,
                                        color = if (active) BrandPurple else TextSecondary,
                                        modifier = Modifier.padding(vertical = 14.dp),
                                    )
                                    Box(modifier = Modifier.fillMaxWidth().height(3.dp).background(if (active) BrandPurple else Color.Transparent))
                                }
                            }
                        }
                        HorizontalDivider(color = DividerSubtle)
                        visibleVouchers.forEachIndexed { idx, v ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onStartPayment(
                                            PaymentRequest(
                                                title = v.title,
                                                subtitle = v.cashback ?: "Instant E-Voucher Code",
                                                category = "OFFER",
                                                recipientName = v.title,
                                                recipientUpi = "vouchers@phonepayy",
                                                initialAmount = v.minAmount,
                                                amountEditable = true,
                                            ),
                                        )
                                    }
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Box(
                                    modifier = Modifier.size(54.dp).clip(RoundedCornerShape(12.dp)).background(SurfaceWhite).border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Box(modifier = Modifier.size(44.dp, 26.dp).clip(RoundedCornerShape(4.dp)).background(v.badgeBg), contentAlignment = Alignment.Center) {
                                        Text(v.brand, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                                    }
                                }
                                Spacer(modifier = Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(v.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                                    Text("From: ₹${v.minAmount.toInt()}", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextSecondary)
                                    if (v.cashback != null) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text("● ${v.cashback}", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF15803D))
                                    }
                                }
                            }
                            if (idx != visibleVouchers.lastIndex) HorizontalDivider(color = DividerSubtle)
                        }
                    }
                }
            }
        }
    }
}

// =====================================================================
// OFFER ZONE SCREEN (matching Screenshot_20261231-124310)
// =====================================================================
private data class OfferCardSpec(
    val id: String,
    val brand: String,
    val tagline: String,
    val saves: String?,
    val timer: String?,
    val gradientStart: Color,
    val gradientEnd: Color,
    val category: String,
)

@Composable
fun OfferZoneScreen(
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onShowMessage: (String) -> Unit,
) {
    var activeTab by remember { mutableStateOf("All") }
    var isLoadingOffers by remember { mutableStateOf(true) }
    val savedIds = remember { mutableStateListOf<String>() }

    LaunchedEffect(Unit) {
        delay(650L)
        isLoadingOffers = false
    }

    val topDeals = remember {
        listOf(
            OfferCardSpec("story", "Story TV", "Watch All Your Favourite Shows Free", null, null, Color(0xFF831843), Color(0xFFDB2777), "All"),
            OfferCardSpec("organic", "Organic India", "Get Flat 25% Off*", null, "4d", Color(0xFFD9F99D), Color(0xFF65A30D), "Health"),
            OfferCardSpec("two", "Two Brothers", "Flat 20% Off Orders", null, null, Color(0xFFFDE68A), Color(0xFFD97706), "Health"),
        )
    }
    val popularDeals = remember {
        listOf(
            OfferCardSpec("puma", "PUMA", "Upto 50% + Extra 32% Off*", "86K+ saves", "5d", Color(0xFF374151), Color(0xFF111827), "Payments"),
            OfferCardSpec("vaku", "Vaku Luxos", "Get SONAIR Earbuds @ ₹499*", "52K+ saves", "11h", Color(0xFFEA580C), Color(0xFF1F2937), "Payments"),
            OfferCardSpec("lens", "Lenskart", "Get Free Gold Membership", "40K+ saves", "2d", Color(0xFF1E3A8A), Color(0xFF3B82F6), "Beauty"),
        )
    }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFFAF7FD)).navigationBarsPadding()) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 6.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary) }
            Spacer(modifier = Modifier.weight(1f))
            IconButton(onClick = { onShowMessage("Search deals coming soon") }) { Icon(Icons.Filled.Search, contentDescription = "Search", tint = TextPrimary) }
            IconButton(onClick = { onShowMessage("${savedIds.size} saved offers") }) { Icon(Icons.Filled.FavoriteBorder, contentDescription = "Saved", tint = TextPrimary) }
            IconButton(onClick = onHelp) { Icon(Icons.AutoMirrored.Filled.HelpOutline, contentDescription = "Help", tint = TextPrimary) }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text("Offer Zone", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
            Surface(color = SurfaceWhite, shape = RoundedCornerShape(24.dp), modifier = Modifier.border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(24.dp)).clickable { onShowMessage("Total cashback saved: ₹420") }) {
                Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.CurrencyRupee, contentDescription = null, tint = Color(0xFFD97706), modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Savings", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp, color = TextPrimary)
                }
            }
        }

        // Category icon tabs
        Row(modifier = Modifier.fillMaxWidth().padding(top = 10.dp)) {
            listOf("All" to Icons.Filled.Apps, "Payments" to Icons.Filled.CurrencyRupee, "Beauty" to Icons.Filled.Spa, "Health" to Icons.Filled.FitnessCenter).forEach { (label, icon) ->
                val active = activeTab == label
                Column(
                    modifier = Modifier.weight(1f).clickable { activeTab = label },
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(icon, contentDescription = label, tint = if (active) TextPrimary else TextSecondary, modifier = Modifier.size(22.dp))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(label, fontSize = 12.sp, fontWeight = if (active) FontWeight.ExtraBold else FontWeight.SemiBold, color = if (active) TextPrimary else TextSecondary)
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(modifier = Modifier.fillMaxWidth().height(2.5.dp).background(if (active) TextPrimary else Color.Transparent))
                }
            }
        }

        if (isLoadingOffers) {
            com.example.ui.components.OfferZoneShimmerSkeleton(modifier = Modifier.fillMaxSize())
        } else {
        LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            item {
                Text("You Might Like This", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    topDeals.forEach { deal ->
                        OfferPromoCard(deal, isSaved = savedIds.contains(deal.id), onToggleSave = {
                            if (savedIds.contains(deal.id)) savedIds.remove(deal.id) else savedIds.add(deal.id)
                        }) { onShowMessage("Unlocked offer: ${deal.brand} — ${deal.tagline}") }
                    }
                }
            }

            item {
                Text("551k people saved these", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    popularDeals.forEach { deal ->
                        OfferPromoCard(deal, isSaved = savedIds.contains(deal.id), onToggleSave = {
                            if (savedIds.contains(deal.id)) savedIds.remove(deal.id) else savedIds.add(deal.id)
                        }) { onShowMessage("Offer copied for ${deal.brand}!") }
                    }
                }
            }

            item {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(18.dp)).clickable { onShowMessage("Preferences updated for Offer Zone!") },
                ) {
                    Row(modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Tell us what you like", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            Text("We'll give you offers you'll love!", fontSize = 13.sp, color = TextSecondary)
                        }
                        Box(modifier = Modifier.size(52.dp).clip(RoundedCornerShape(14.dp)).background(Color(0xFFDCFCE7)), contentAlignment = Alignment.Center) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = Color(0xFF15803D), modifier = Modifier.size(30.dp))
                        }
                    }
                }
            }
        }
        }
    }
}

@Composable
private fun OfferPromoCard(
    deal: OfferCardSpec,
    isSaved: Boolean,
    onToggleSave: () -> Unit,
    onClick: () -> Unit,
) {
    Surface(
        color = SurfaceWhite,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.width(172.dp).border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(16.dp)).clickable(onClick = onClick),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(106.dp)
                    .background(Brush.linearGradient(listOf(deal.gradientStart, deal.gradientEnd)))
                    .padding(10.dp),
            ) {
                Surface(color = SurfaceWhite, shape = RoundedCornerShape(10.dp), modifier = Modifier.size(44.dp).align(Alignment.TopStart)) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(deal.brand.take(2).uppercase(), fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = deal.gradientStart)
                    }
                }
                if (deal.timer != null) {
                    Surface(color = Color.White.copy(alpha = 0.92f), shape = RoundedCornerShape(10.dp), modifier = Modifier.align(Alignment.TopEnd)) {
                        Row(modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Schedule, contentDescription = null, tint = Color(0xFFDC2626), modifier = Modifier.size(11.dp))
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(deal.timer, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFDC2626))
                        }
                    }
                }
                if (deal.saves != null) {
                    Surface(color = SurfaceWhite, shape = RoundedCornerShape(10.dp), modifier = Modifier.align(Alignment.BottomCenter)) {
                        Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Favorite, contentDescription = null, tint = Color(0xFFDC2626), modifier = Modifier.size(11.dp))
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(deal.saves, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF991B1B))
                        }
                    }
                }
            }
            Column(modifier = Modifier.padding(12.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(deal.brand, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = TextPrimary, maxLines = 1, modifier = Modifier.weight(1f))
                    IconButton(onClick = onToggleSave, modifier = Modifier.size(28.dp)) {
                        Icon(
                            imageVector = if (isSaved) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = "Save offer",
                            tint = if (isSaved) Color(0xFFDC2626) else TextSecondary,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
                Text(deal.tagline, fontSize = 12.sp, color = TextSecondary, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

// =====================================================================
// DEVICE NOT VERIFIED SCREEN (matching Screenshot_20261231-124332)
// =====================================================================
@Composable
fun DeviceVerifyScreen(
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onVerifiedDone: () -> Unit,
) {
    var status by remember { mutableIntStateOf(0) } // 0 = Not verified, 1 = Verifying, 2 = Verified
    val previewPainter = if (LocalInspectionMode.current) painterResource(R.drawable.img_device_verify_hand) else null

    LaunchedEffect(status) {
        if (status == 1) {
            delay(1400L)
            status = 2
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp)

        Spacer(modifier = Modifier.weight(0.75f))

        when (status) {
            0 -> {
                AsyncImage(
                    model = R.drawable.img_device_verify_hand,
                    contentDescription = "Device not verified illustration",
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(220.dp),
                )
                Spacer(modifier = Modifier.height(18.dp))
                Text("Device not verified", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    "To set up UPI, we need to verify your device by sending an SMS from your mobile number.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 32.dp),
                )
            }
            1 -> {
                AnimatedProcessingRing(size = 96.dp)
                Spacer(modifier = Modifier.height(22.dp))
                Text("Verifying your device...", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                Text("Sending encrypted SMS check for PhonePayy UPI", style = MaterialTheme.typography.bodyMedium, color = TextSecondary, modifier = Modifier.padding(top = 6.dp))
            }
            else -> {
                AnimatedSuccessCheck(size = 104.dp)
                Spacer(modifier = Modifier.height(18.dp))
                Text("Device Verified!", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold), color = SuccessGreen)
                Text("Your phone is now bound securely for UPI payments.", style = MaterialTheme.typography.bodyMedium, color = TextSecondary, textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 32.dp, vertical = 6.dp))
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                if (status == 0) status = 1
                else if (status == 2) onVerifiedDone()
            },
            enabled = status != 1,
            colors = ButtonDefaults.buttonColors(containerColor = if (status == 2) SuccessGreen else Color(0xFF6B00D6)),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 20.dp)
                .height(54.dp)
                .testTag("verify_device_action_btn"),
        ) {
            Text(
                text = when (status) {
                    1 -> "Verifying..."
                    2 -> "Continue"
                    else -> "Verify Device"
                },
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
            )
        }
    }
}
