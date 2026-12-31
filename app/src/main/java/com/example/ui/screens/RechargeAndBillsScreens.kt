package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Router
import androidx.compose.material.icons.filled.SatelliteAlt
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.Traffic
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CatalogData
import com.example.data.ContactEntity
import com.example.data.RechargePlan
import com.example.data.UpiUtils
import com.example.data.UserProfileEntity
import com.example.ui.PaymentRequest
import com.example.ui.components.GooglePlayTriangleIcon
import com.example.ui.components.PhonePayyTopBar
import com.example.ui.components.SectionGridCard
import com.example.ui.components.ServiceTileSpec
import com.example.ui.theme.BackgroundSoft
import com.example.ui.theme.BrandIndigoDark
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun RechargeHubScreen(
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onMobileRecharge: () -> Unit,
    onGooglePlay: () -> Unit,
    onAppStore: () -> Unit,
    onOpenProviders: () -> Unit = {},
    onBrandVouchers: () -> Unit = {},
    onGenericService: (String, String, Double) -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize().background(BackgroundSoft)) {
        PhonePayyTopBar(title = "Recharge & Bills", onBack = onBack, onHelp = onHelp)
        LazyColumn(
            contentPadding = PaddingValues(vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                SectionGridCard(
                    title = "Suggested for you",
                    items = listOf(
                        ServiceTileSpec("FASTag\nRecharge", Icons.Filled.DirectionsCar, Color(0xFF0284C7), onClick = { onGenericService("FASTag Recharge", "BILL", 500.0) }),
                        ServiceTileSpec("LIC /\nInsurance", Icons.Filled.HealthAndSafety, Color(0xFF1565C0), onClick = { onGenericService("LIC Premium", "BILL", 1500.0) }),
                        ServiceTileSpec("Fees via\nCredit Card", Icons.Filled.School, BrandPurple, badge = "INSTANT", badgeColor = Color(0xFFD32F2F), onClick = { onGenericService("Education Fees", "BILL", 2500.0) }),
                        ServiceTileSpec("Credit\nCard Bill", Icons.Filled.CreditCard, BrandPurple, onClick = { onGenericService("Credit Card Bill", "BILL", 3200.0) }),
                    ),
                )
            }

            item {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Text("Telecom & Recharges", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                        Row(modifier = Modifier.fillMaxWidth()) {
                            HubMiniTile("Mobile\nRecharge", Icons.Filled.PhoneAndroid, BrandPurple, Modifier.weight(1f)) { onMobileRecharge() }
                            HubMiniTile("DTH", Icons.Filled.SatelliteAlt, BrandPurple, Modifier.weight(1f)) { onGenericService("DTH Recharge", "RECHARGE", 300.0) }
                            HubMiniTile("Mobile\nPostpaid", Icons.Filled.ReceiptLong, BrandPurple, Modifier.weight(1f)) { onGenericService("Mobile Postpaid", "BILL", 499.0) }
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable(onClick = onGooglePlay)
                                    .padding(vertical = 4.dp)
                                    .testTag("hub_google_play"),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(Color(0xFFF3F4F6)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    GooglePlayTriangleIcon(size = 26.dp)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text("Google\nPlay", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), textAlign = TextAlign.Center, maxLines = 2)
                            }
                        }
                        Row(modifier = Modifier.fillMaxWidth()) {
                            HubMiniTile("Cable\nTV", Icons.Filled.Tv, BrandPurple, Modifier.weight(1f)) { onGenericService("Cable TV", "BILL", 280.0) }
                            HubMiniTile("Broadband /\nLandline", Icons.Filled.Router, BrandPurple, Modifier.weight(1f)) { onGenericService("Broadband Bill", "BILL", 699.0) }
                            HubMiniTile("Electricity", Icons.Filled.Lightbulb, Color(0xFFF59E0B), Modifier.weight(1f)) { onGenericService("Electricity Bill", "BILL", 850.0) }
                            HubMiniTile("App\nStore", Icons.Filled.Store, Color(0xFF0284C7), Modifier.weight(1f), testTag = "hub_app_store") { onAppStore() }
                        }
                    }
                }
            }

            item {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Text("Utilities", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                        Row(modifier = Modifier.fillMaxWidth()) {
                            HubMiniTile("Book\nCylinder", Icons.Filled.LocalGasStation, Color(0xFFEA580C), Modifier.weight(1f)) { onGenericService("LPG Cylinder", "BILL", 903.0) }
                            HubMiniTile("Water", Icons.Filled.WaterDrop, Color(0xFF0284C7), Modifier.weight(1f)) { onGenericService("Water Bill", "BILL", 340.0) }
                            HubMiniTile("Prepaid\nMeter", Icons.Filled.ElectricBolt, BrandPurple, Modifier.weight(1f)) { onGenericService("Prepaid Meter", "BILL", 500.0) }
                            HubMiniTile("Loan\nRepay", Icons.Filled.Money, BrandPurple, Modifier.weight(1f)) { onGenericService("Loan Repayment", "BILL", 2400.0) }
                        }
                    }
                }
            }

            item {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Text("Vehicle Payments", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                        Row(modifier = Modifier.fillMaxWidth()) {
                            HubMiniTile("FASTag", Icons.Filled.DirectionsCar, BrandPurple, Modifier.weight(1f)) { onGenericService("FASTag Recharge", "BILL", 500.0) }
                            HubMiniTile("Car\nInsurance", Icons.Filled.DirectionsCar, Color(0xFF0284C7), Modifier.weight(1f)) { onGenericService("Car Insurance", "BILL", 3499.0) }
                            HubMiniTile("Bike\nInsurance", Icons.Filled.TwoWheeler, BrandPurple, Modifier.weight(1f)) { onGenericService("Bike Insurance", "BILL", 699.0) }
                            HubMiniTile("eChallan", Icons.Filled.Traffic, Color(0xFFD32F2F), Modifier.weight(1f)) { onGenericService("Traffic eChallan", "BILL", 1000.0) }
                        }
                    }
                }
            }

            item {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Housing & Society", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                        Row(modifier = Modifier.fillMaxWidth()) {
                            HubMiniTile("Society\nMaint.", Icons.Filled.AccountBalance, BrandPurple, Modifier.weight(1f)) { onGenericService("Society Maintenance", "BILL", 2500.0) }
                            HubMiniTile("Municipal\nTax", Icons.Filled.ReceiptLong, Color(0xFF0284C7), Modifier.weight(1f)) { onGenericService("Municipal Tax", "BILL", 1800.0) }
                            HubMiniTile("Rent\nPayment", Icons.Filled.CreditCard, Color(0xFFD84315), Modifier.weight(1f)) { onGenericService("House Rent", "BILL", 8000.0) }
                            HubMiniTile("Browse\nBillers", Icons.Filled.Search, SuccessGreen, Modifier.weight(1f), testTag = "hub_select_providers") { onOpenProviders() }
                        }
                    }
                }
            }

            item {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("Brand Vouchers", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                            Text("See all →", color = BrandPurple, fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.clickable(onClick = onBrandVouchers))
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("Uber" to Color(0xFF111827), "Flipkart" to Color(0xFF2874F0), "Amazon" to Color(0xFFFF9900), "Myntra" to Color(0xFFE11D48)).forEach { (brand, bg) ->
                                Surface(
                                    color = bg.copy(alpha = 0.1f),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.weight(1f).clickable(onClick = onBrandVouchers),
                                ) {
                                    Text(brand, color = bg, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(vertical = 12.dp))
                                }
                            }
                        }
                    }
                }
            }

            item {
                Surface(
                    color = Color(0xFFEFF6FF),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp).clickable(onClick = onMobileRecharge),
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        OperatorBadge("Jio", Color(0xFF0A2885))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Account found via SMS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1D4ED8))
                            Text("Jio Prepaid • Recharge due soon", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                        }
                        Text("Recharge", color = BrandPurple, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                    }
                }
            }

            item {
                Text(
                    "Powered by Bharat Connect • Tap to browse providers",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFF1E40AF),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onOpenProviders)
                        .padding(vertical = 10.dp),
                )
            }
        }
    }
}

@Composable
private fun HubMiniTile(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    modifier: Modifier,
    testTag: String = "",
    onClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp)
            .then(if (testTag.isNotEmpty()) Modifier.testTag(testTag) else Modifier),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(tint.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, contentDescription = title, tint = tint, modifier = Modifier.size(24.dp))
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(title, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), textAlign = TextAlign.Center, maxLines = 2)
    }
}

@Composable
fun MobileRechargeScreen(
    profile: UserProfileEntity,
    contacts: List<ContactEntity>,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onSelectNumber: (String) -> Unit,
) {
    var search by remember { mutableStateOf("") }
    val digits = search.filter { it.isDigit() }
    val filtered = remember(contacts, search) {
        if (search.isBlank()) contacts else contacts.filter {
            it.displayName.contains(search, ignoreCase = true) || it.mobileNumber.contains(search)
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(SurfaceWhite)) {
        PhonePayyTopBar(title = "Mobile Recharge", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().clickable { onSelectNumber(profile.mobileNumber) },
                ) {
                    Row(
                        modifier = Modifier
                            .background(Brush.horizontalGradient(listOf(BrandIndigoDark, BrandPurple)))
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Recharge with Annual Plans & get", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.85f))
                            Text("Up to ₹700 Cashback", style = MaterialTheme.typography.titleLarge, color = Color.White)
                            Text("on an E-Voucher purchase", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.8f))
                        }
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color.White)
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        placeholder = { Text("Search by Number") },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        shape = RoundedCornerShape(28.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = SurfaceMuted,
                            focusedContainerColor = BrandPurpleLight,
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = BrandPurple,
                        ),
                        modifier = Modifier.weight(1f).testTag("recharge_number_input"),
                    )
                    if (digits.length == 10) {
                        Surface(
                            color = BrandPurple,
                            shape = CircleShape,
                            modifier = Modifier
                                .size(50.dp)
                                .clickable { onSelectNumber(digits.takeLast(10)) }
                                .testTag("recharge_go_btn"),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Go", tint = Color.White)
                            }
                        }
                    } else {
                        Box(
                            modifier = Modifier.size(48.dp).clip(CircleShape).background(SurfaceMuted),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Filled.Dialpad, contentDescription = null, tint = TextPrimary)
                        }
                    }
                }
            }

            item {
                Text("Quick Data Top-up", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    color = BackgroundSoft,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.clickable { onSelectNumber(profile.mobileNumber) },
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        OperatorBadge("airtel", Color(0xFFE40000))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(profile.displayName, style = MaterialTheme.typography.titleSmall)
                            Text("1 GB for ₹22", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        Box(modifier = Modifier.size(34.dp).clip(CircleShape).background(BrandPurple), contentAlignment = Alignment.Center) {
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    color = Color(0xFFEFF6FF),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().clickable { onSelectNumber(profile.mobileNumber) },
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        OperatorBadge("Jio", Color(0xFF0A2885))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Found Via SMS", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1D4ED8))
                            Text("Jio Prepaid • Popular ₹299 pack ready", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = TextPrimary)
                        }
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color(0xFF1D4ED8))
                    }
                }
            }

            item {
                Text("Recent Recharges", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
            }

            items(filtered.take(5), key = { it.mobileNumber }) { c ->
                val opName = UpiUtils.detectOperator(c.mobileNumber)
                val opColor = if (opName.contains("Airtel")) Color(0xFFE40000) else if (opName.contains("Jio")) Color(0xFF0A2885) else Color(0xFFEE2737)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectNumber(c.mobileNumber) }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    OperatorBadge(opName.substringBefore(" "), opColor)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(c.displayName, style = MaterialTheme.typography.titleSmall)
                        Text(c.mobileNumber, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = TextSecondary)
                }
                HorizontalDivider(color = DividerSubtle)
            }
        }
    }
}

@Composable
private fun OperatorBadge(label: String, color: Color) {
    Box(
        modifier = Modifier
            .size(42.dp)
            .clip(CircleShape)
            .background(color),
        contentAlignment = Alignment.Center,
    ) {
        Text(label.take(4), color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectPlanScreen(
    mobileNumber: String,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    var selectedOperator by remember { mutableStateOf(UpiUtils.detectOperator(mobileNumber)) }
    var selectedCircle by remember { mutableStateOf(UpiUtils.detectCircle(mobileNumber)) }
    var showOperatorSheet by remember { mutableStateOf(false) }
    var showCircleSheet by remember { mutableStateOf(false) }
    var planSearch by remember { mutableStateOf("") }

    val categories = remember { listOf("Best Top-ups", "Popular", "Recommended Packs", "Annual Plans") }
    var activeTab by remember { mutableStateOf(0) }

    val opColor = remember(selectedOperator) {
        CatalogData.operators.firstOrNull { it.name == selectedOperator }?.colorHex ?: 0xFFE40000
    }

    val plans = remember(planSearch, activeTab) {
        val base = if (planSearch.isBlank()) {
            CatalogData.rechargePlans.filter { it.category == categories[activeTab] }
        } else {
            CatalogData.rechargePlans.filter {
                it.amount.toString().contains(planSearch) || it.data.contains(planSearch, true) || it.benefits.contains(planSearch, true)
            }
        }
        base
    }

    Column(modifier = Modifier.fillMaxSize().background(SurfaceWhite)) {
        PhonePayyTopBar(title = "Select a recharge plan", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Operator promo banner
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().clickable {
                        onStartPayment(
                            PaymentRequest(
                                title = "Mobile Recharge",
                                subtitle = "$selectedOperator • $mobileNumber",
                                category = "RECHARGE",
                                recipientName = selectedOperator,
                                recipientUpi = "$mobileNumber@recharge",
                                initialAmount = 399.0,
                                amountEditable = false,
                            ),
                        )
                    },
                ) {
                    Row(
                        modifier = Modifier
                            .background(Color(opColor))
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Enjoy Unlimited 5G+4G & Calls", color = Color.White, style = MaterialTheme.typography.titleMedium)
                            Text("28 days validity", color = Color.White.copy(alpha = 0.85f), style = MaterialTheme.typography.bodySmall)
                        }
                        Surface(color = Color.White.copy(alpha = 0.2f), shape = RoundedCornerShape(10.dp)) {
                            Text("₹399", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp))
                        }
                    }
                }
            }

            // Number & Operator/Circle row with Change trigger
            item {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    OperatorBadge(selectedOperator.substringBefore(" "), Color(opColor))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("******${mobileNumber.takeLast(4)} • $mobileNumber", style = MaterialTheme.typography.titleSmall)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("$selectedOperator • $selectedCircle ", style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f, fill = false))
                            Text(
                                "Change",
                                color = BrandPurple,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                modifier = Modifier
                                    .clickable { showOperatorSheet = true }
                                    .padding(horizontal = 4.dp)
                                    .testTag("change_operator_btn"),
                            )
                        }
                    }
                }
            }

            // Suggested plans
            item {
                Text("Suggested Plans", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                Spacer(modifier = Modifier.height(6.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf(CatalogData.rechargePlans[1], CatalogData.rechargePlans[5]).forEach { p ->
                        Surface(
                            color = BackgroundSoft,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    onStartPayment(
                                        PaymentRequest(
                                            title = "Mobile Recharge",
                                            subtitle = "$selectedOperator • ${p.validity} • ${p.data}",
                                            category = "RECHARGE",
                                            recipientName = "$selectedOperator ($mobileNumber)",
                                            recipientUpi = "$mobileNumber@recharge",
                                            initialAmount = p.amount.toDouble(),
                                            amountEditable = false,
                                        ),
                                    )
                                },
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Text("₹${p.amount}", style = MaterialTheme.typography.titleLarge)
                                    Box(modifier = Modifier.size(26.dp).clip(CircleShape).background(BrandPurple), contentAlignment = Alignment.Center) {
                                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                                    }
                                }
                                Text(p.tag, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                Text(p.data, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), maxLines = 2)
                            }
                        }
                    }
                }
            }

            // Search plans
            item {
                OutlinedTextField(
                    value = planSearch,
                    onValueChange = { planSearch = it },
                    placeholder = { Text("Search for a plan, eg 349 or 28...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(28.dp),
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            item {
                ScrollableTabRow(selectedTabIndex = activeTab, edgePadding = 0.dp, containerColor = SurfaceWhite) {
                    categories.forEachIndexed { i, title ->
                        Tab(
                            selected = activeTab == i,
                            onClick = { activeTab = i },
                            text = { Text(title, maxLines = 1, fontWeight = if (activeTab == i) FontWeight.Bold else FontWeight.Medium) },
                        )
                    }
                }
            }

            items(plans) { plan ->
                PlanCard(plan) {
                    onStartPayment(
                        PaymentRequest(
                            title = "Mobile Recharge",
                            subtitle = "$selectedOperator • ${plan.validity} • ${plan.data}",
                            category = "RECHARGE",
                            recipientName = "$selectedOperator ($mobileNumber)",
                            recipientUpi = "$mobileNumber@recharge",
                            initialAmount = plan.amount.toDouble(),
                            amountEditable = false,
                        ),
                    )
                }
            }
        }
    }

    if (showOperatorSheet) {
        ModalBottomSheet(onDismissRequest = { showOperatorSheet = false }) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Select your Operator", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(12.dp))
                CatalogData.operators.forEach { op ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedOperator = op.name
                                showOperatorSheet = false
                                showCircleSheet = true
                            }
                            .padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        OperatorBadge(op.shortName, Color(op.colorHex))
                        Spacer(modifier = Modifier.width(14.dp))
                        Text(op.name, style = MaterialTheme.typography.titleSmall)
                    }
                    HorizontalDivider(color = DividerSubtle)
                }
                Spacer(modifier = Modifier.height(18.dp))
            }
        }
    }

    if (showCircleSheet) {
        ModalBottomSheet(onDismissRequest = { showCircleSheet = false }) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Select your Circle", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(10.dp))
                LazyColumn(modifier = Modifier.height(340.dp)) {
                    items(CatalogData.circles) { circle ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedCircle = circle
                                    showCircleSheet = false
                                }
                                .padding(vertical = 14.dp),
                        ) {
                            Text(circle, style = MaterialTheme.typography.titleSmall)
                        }
                        HorizontalDivider(color = DividerSubtle)
                    }
                }
            }
        }
    }
}

@Composable
private fun PlanCard(plan: RechargePlan, onSelect: () -> Unit) {
    Surface(
        color = BackgroundSoft,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onSelect),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Surface(color = BrandPurple, shape = RoundedCornerShape(6.dp)) {
                Text(
                    plan.tag,
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("₹${plan.amount}", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.weight(0.9f))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Validity", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                    Text(plan.validity, style = MaterialTheme.typography.titleSmall)
                }
                Column(modifier = Modifier.weight(1.4f)) {
                    Text("Data", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                    Text(plan.data, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Select plan", tint = BrandPurple)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(plan.benefits, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
    }
}
