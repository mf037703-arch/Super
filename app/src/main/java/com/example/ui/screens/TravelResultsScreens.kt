package com.example.ui.screens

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarOutline
import androidx.compose.material.icons.filled.Train
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.UpiUtils
import com.example.ui.PaymentRequest
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlin.math.absoluteValue

private data class FlightResult(
    val id: String,
    val airline: String,
    val airlineColor: Color,
    val flightNo: String,
    val depTime: String,
    val arrTime: String,
    val nextDay: Boolean,
    val duration: String,
    val stops: Int,
    val stopInfo: String,
    val changeTerminal: Boolean,
    val oldFare: Int,
    val fare: Int,
)

private data class BusResult(
    val id: String,
    val operator: String,
    val busType: String,
    val depTime: String,
    val arrTime: String,
    val duration: String,
    val seatsLeft: Int,
    val singleSeats: Int,
    val fare: Int,
    val rating: Double,
    val reviews: Int,
    val comfortScore: Double,
    val isPrimo: Boolean,
    val isAc: Boolean,
    val onTimePct: Int,
    val isNewBus: Boolean,
)

private data class TrainClassOption(
    val code: String,
    val fare: Int,
    val status: String,
    val available: Boolean,
)

private data class TrainResult(
    val number: String,
    val name: String,
    val depTime: String,
    val arrTime: String,
    val duration: String,
    val runningDays: String,
    val classes: List<TrainClassOption>,
)

private fun airportCode(city: String, fallback: String): String {
    val paren = Regex("\\(([A-Z]{3})\\)").find(city)?.groupValues?.get(1)
    if (paren != null) return paren
    val letters = city.filter { it.isLetter() }.uppercase()
    return if (letters.length >= 3) letters.take(3) else fallback
}

private fun cleanCityName(city: String, fallback: String): String {
    val c = city.substringBefore("(").trim()
    return if (c.isNotBlank()) c else fallback
}

// =====================================================================
// FLIGHT RESULTS SCREEN (Matching Screenshot_20261231-150425)
// =====================================================================
@Composable
fun FlightResultsScreen(
    fromCity: String,
    toCity: String,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    val fromName = remember(fromCity) { cleanCityName(fromCity, "Lucknow") }
    val toName = remember(toCity) { cleanCityName(toCity, "Mumbai") }
    val fromCode = remember(fromCity) { airportCode(fromCity, "LKO") }
    val toCode = remember(toCity) { airportCode(toCity, "BOM") }
    val seed = remember(fromCode, toCode) { "$fromCode-$toCode".hashCode().absoluteValue }

    var selectedDayIdx by remember { mutableIntStateOf(0) }
    var sortCheapest by remember { mutableStateOf(true) }
    var nonStopOnly by remember { mutableStateOf(false) }

    val dayFares = remember(seed) {
        val base = 4200 + (seed % 5800)
        listOf(
            Triple("Fri, Jan 1", base, "DEC/JAN"),
            Triple("Sat, Jan 2", base + 1583, ""),
            Triple("Sun, Jan 3", base + 2864, ""),
            Triple("Mon, Jan 4", base + 640, ""),
            Triple("Tue, Jan 5", (base - 450).coerceAtLeast(3199), ""),
        )
    }

    val allFlights = remember(fromCode, toCode, selectedDayIdx) {
        val offset = selectedDayIdx * 420
        val baseFare = 4500 + (seed % 4600) + offset
        listOf(
            FlightResult("f1", "IndiGo", Color(0xFF0A39A8), "6E-2142", "07:10", "12:05", false, "4h 55m", 1, "Stop at New Delhi (1h 5m)", false, baseFare + 396, baseFare),
            FlightResult("f2", "IndiGo", Color(0xFF0A39A8), "6E-618", "18:10", "00:25", true, "6h 15m", 1, "Stop at New Delhi (2h 30m)", true, baseFare + 396, baseFare),
            FlightResult("f3", "IndiGo", Color(0xFF0A39A8), "6E-5104", "21:55", "05:55", true, "8h", 1, "Stop at New Delhi (4h 15m)", false, baseFare + 396, baseFare),
            FlightResult("f4", "Air India", Color(0xFFD32F2F), "AI-812", "09:45", "12:00", false, "2h 15m", 0, "Non-stop • Free meal", false, baseFare + 1650, baseFare + 1290),
            FlightResult("f5", "Akasa Air", Color(0xFFFF6D00), "QP-1305", "14:20", "16:30", false, "2h 10m", 0, "Non-stop • Cabin bag 7kg", false, baseFare + 1120, baseFare + 880),
            FlightResult("f6", "Air India Express", Color(0xFFB71C1C), "IX-1182", "06:15", "11:40", false, "5h 25m", 1, "Stop at Bengaluru (1h 50m)", false, baseFare + 740, baseFare + 450),
        )
    }

    val displayed = remember(allFlights, sortCheapest, nonStopOnly) {
        allFlights
            .filter { if (nonStopOnly) it.stops == 0 else true }
            .let { list -> if (sortCheapest) list.sortedBy { it.fare } else list.sortedBy { it.depTime } }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F6))
            .navigationBarsPadding(),
    ) {
        // White top header matching Screenshot_20261231-150425
        Surface(color = SurfaceWhite, shadowElevation = 1.dp) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(bottom = 10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("flight_results_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                    }
                    Surface(
                        color = Color(0xFFF3F4F6),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.padding(end = 6.dp),
                    ) {
                        Text(
                            text = "Schedule Preview",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = BrandPurple,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        )
                    }
                    IconButton(onClick = onHelp) {
                        Icon(Icons.Filled.HelpOutline, contentDescription = "Help", tint = TextPrimary)
                    }
                }

                // Route Summary Pill with Edit icon
                Surface(
                    color = Color(0xFFF4F6FA),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp)
                        .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(14.dp))
                        .clickable(onClick = onBack),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("$fromName to $toName", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            Text("${dayFares[selectedDayIdx].first.substringAfter(", ")}, 1 Adult, Economy", fontSize = 12.sp, color = TextSecondary, fontWeight = FontWeight.SemiBold)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Filled.Edit, contentDescription = "Edit route", tint = Color(0xFF1976D2), modifier = Modifier.size(18.dp))
                            Text("Edit", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1976D2))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Date Fare Strip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        dayFares.forEachIndexed { idx, (label, price, _) ->
                            val selected = idx == selectedDayIdx
                            Surface(
                                color = if (selected) Color(0xFFE8F1FC) else SurfaceWhite,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .border(
                                        width = if (selected) 1.5.dp else 1.dp,
                                        color = if (selected) Color(0xFF2563EB) else Color(0xFFE5E7EB),
                                        shape = RoundedCornerShape(10.dp),
                                    )
                                    .clickable { selectedDayIdx = idx },
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    Text(
                                        text = label,
                                        fontSize = 12.sp,
                                        fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold,
                                        color = if (selected) Color(0xFF1976D2) else TextPrimary,
                                    )
                                    Text(
                                        text = UpiUtils.formatInr(price.toDouble()),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (selected) Color(0xFF1976D2) else TextSecondary,
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(10.dp))
                            .background(SurfaceWhite),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Filled.CalendarMonth, contentDescription = "Calendar", tint = Color(0xFF1976D2), modifier = Modifier.size(22.dp))
                    }
                }
            }
        }

        // Filter Chips Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF3F4F6))
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Surface(
                color = Color(0xFFE8F1FC),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .border(1.2.dp, Color(0xFF2563EB), RoundedCornerShape(10.dp))
                    .clickable { sortCheapest = !sortCheapest },
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.Filled.Sort, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Column {
                        Text("Sorted by :", fontSize = 10.sp, color = TextSecondary, fontWeight = FontWeight.SemiBold)
                        Text(if (sortCheapest) "Cheapest" else "Earliest", fontSize = 12.sp, color = TextPrimary, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }
            ResultToggleChip("Non Stop", selected = nonStopOnly) { nonStopOnly = !nonStopOnly }
            ResultToggleChip("Hide Nearby", selected = false) {}
            ResultToggleChip("Filter", selected = false) { nonStopOnly = !nonStopOnly }
        }

        // Flight Cards
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(start = 14.dp, end = 14.dp, bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(displayed, key = { it.id }) { flight ->
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(16.dp),
                    shadowElevation = 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onStartPayment(
                                PaymentRequest(
                                    title = "${flight.airline} • $fromCode → $toCode",
                                    subtitle = "${flight.flightNo} • ${flight.depTime} - ${flight.arrTime} (${flight.duration})",
                                    category = "FLIGHTS",
                                    recipientName = "Goibibo PhonePayy Flights",
                                    recipientUpi = "goibibo@phonepayy",
                                    initialAmount = flight.fare.toDouble(),
                                    amountEditable = false,
                                ),
                            )
                        }
                        .testTag("flight_card_${flight.id}"),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(RoundedCornerShape(7.dp))
                                    .background(flight.airlineColor),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    Icons.Filled.Flight,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp).rotate(45f),
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(flight.airline, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(flight.flightNo, fontSize = 11.sp, color = TextSecondary, fontWeight = FontWeight.SemiBold)
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column {
                                Text(flight.depTime, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                Text(fromCode, fontSize = 12.sp, color = TextSecondary, fontWeight = FontWeight.SemiBold)
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Text(flight.duration, fontSize = 12.sp, color = TextSecondary, fontWeight = FontWeight.SemiBold)
                                HorizontalDivider(
                                    color = Color(0xFFD1D5DB),
                                    thickness = 1.4.dp,
                                    modifier = Modifier.padding(vertical = 4.dp),
                                )
                                Text(
                                    text = if (flight.stops == 0) "Non stop" else "${flight.stops} stop",
                                    fontSize = 11.sp,
                                    color = if (flight.stops == 0) SuccessGreen else TextSecondary,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(horizontalAlignment = Alignment.End) {
                                Row(verticalAlignment = Alignment.Top) {
                                    Text(flight.arrTime, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                    if (flight.nextDay) {
                                        Text("+1\nDAY", fontSize = 8.sp, lineHeight = 9.sp, color = TextPrimary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 2.dp))
                                    }
                                }
                                Text(toCode, fontSize = 12.sp, color = TextSecondary, fontWeight = FontWeight.SemiBold)
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = UpiUtils.formatInr(flight.oldFare.toDouble()),
                                    fontSize = 12.sp,
                                    color = TextSecondary,
                                    textDecoration = TextDecoration.LineThrough,
                                )
                                Text(
                                    text = UpiUtils.formatInr(flight.fare.toDouble()),
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TextPrimary,
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(flight.stopInfo, fontSize = 12.sp, color = TextSecondary, fontWeight = FontWeight.Medium)

                        if (flight.changeTerminal) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Surface(color = Color(0xFFF3F4F6), shape = RoundedCornerShape(6.dp)) {
                                Text(
                                    "Change of Terminals",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF4B5563),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        HorizontalDivider(color = Color(0xFFF1F1F5))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Get Flat 6% Instant Discount with code PHONEPEDOM",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF15803D),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ResultToggleChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        color = if (selected) Color(0xFFE8F1FC) else SurfaceWhite,
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier
            .border(1.dp, if (selected) Color(0xFF2563EB) else Color(0xFFE5E7EB), RoundedCornerShape(10.dp))
            .clickable(onClick = onClick),
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = if (selected) Color(0xFF1976D2) else TextPrimary,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
        )
    }
}

// =====================================================================
// BUS RESULTS SCREEN (Matching Screenshot_20261231-150448)
// =====================================================================
@Composable
fun BusResultsScreen(
    fromCity: String,
    toCity: String,
    dateLabel: String,
    womenBooking: Boolean,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    val from = remember(fromCity) { fromCity.trim().ifBlank { "Hyderabad" } }
    val to = remember(toCity) { toCity.trim().ifBlank { "Tirupati" } }
    val seed = remember(from, to) { "$from-$to".hashCode().absoluteValue }

    var primoOnly by remember { mutableStateOf(false) }
    var acOnly by remember { mutableStateOf(false) }
    var sortMode by remember { mutableStateOf("Cheapest") }

    val buses = remember(from, to, seed) {
        val base = 699 + (seed % 450)
        listOf(
            BusResult("b1", "Madesh Travels", "Volvo 9600 SLX Multi-Axle AC Sleeper...", "21:15", "07:00", "9h 45m", 12, 8, base + 400, 4.9, 891, 9.6, true, true, 82, true),
            BusResult("b2", "Jagan Travels", "Volvo 9600 Multi-Axle A/C Sleeper (2+1)", "19:20", "05:30", "10h 10m", 15, 9, base + 190, 4.8, 591, 9.3, false, true, 88, true),
            BusResult("b3", "Orange Tours & Travels", "Scania Multi-Axle A/C Sleeper (2+1)", "22:00", "07:35", "9h 35m", 9, 4, base + 290, 4.7, 1240, 9.1, true, true, 90, false),
            BusResult("b4", "VRL Travels", "AC Semi Sleeper (2+2)", "20:45", "06:15", "9h 30m", 18, 6, base, 4.4, 712, 8.6, false, true, 79, false),
            BusResult("b5", "Zingbus Plus", "Bharat Benz A/C Sleeper (2+1)", "23:10", "08:40", "9h 30m", 7, 3, base + 90, 4.6, 408, 9.0, true, true, 92, true),
        )
    }

    val displayed = remember(buses, primoOnly, acOnly, sortMode) {
        buses
            .filter { (!primoOnly || it.isPrimo) && (!acOnly || it.isAc) }
            .let { list ->
                when (sortMode) {
                    "Top Rated" -> list.sortedByDescending { it.rating }
                    "Early Departure" -> list.sortedBy { it.depTime }
                    else -> list.sortedBy { it.fare }
                }
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F6))
            .navigationBarsPadding(),
    ) {
        // Dark PhonePayy top bar matching Screenshot_20261231-150448
        Surface(color = Color(0xFF111111), modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable(onClick = onBack)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("PhonePayy", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                }
                Surface(color = Color.White.copy(alpha = 0.18f), shape = RoundedCornerShape(16.dp), modifier = Modifier.clickable(onClick = onHelp)) {
                    Text("About ▾", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp))
                }
            }
        }

        // White Route Header + Filter + Sort rows
        Surface(color = SurfaceWhite, shadowElevation = 1.dp) {
            Column(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("bus_results_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(from, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color(0xFF9CA3AF), modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(to, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                        }
                        Text(
                            text = "${displayed.size} sample buses${if (womenBooking) " • Women seats" else ""}",
                            fontSize = 13.sp,
                            color = TextSecondary,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(end = 10.dp)) {
                        Surface(color = Color(0xFFF3E8FF), shape = RoundedCornerShape(18.dp)) {
                            Text(
                                text = dateLabel,
                                color = TextPrimary,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            )
                        }
                        Text("Thu", fontSize = 11.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
                    }
                }

                // Filter chips row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    BusFilterChip("Filter & Sort", Icons.Filled.Tune, false) { sortMode = "Cheapest" }
                    BusFilterChip("Primo Bus (3)", Icons.Filled.StarOutline, primoOnly) { primoOnly = !primoOnly }
                    BusFilterChip("AC (5)", Icons.Filled.AcUnit, acOnly) { acOnly = !acOnly }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Sort by row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text("Sort by", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    listOf("Cheapest", "Top Rated", "Early Departure").forEach { option ->
                        val active = sortMode == option
                        Surface(
                            color = if (active) Color(0xFFF3E8FF) else SurfaceWhite,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .border(1.dp, if (active) BrandPurple else Color(0xFFD1D5DB), RoundedCornerShape(10.dp))
                                .clickable { sortMode = option },
                        ) {
                            Text(
                                text = option,
                                fontSize = 13.sp,
                                fontWeight = if (active) FontWeight.ExtraBold else FontWeight.SemiBold,
                                color = if (active) BrandPurple else TextPrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            )
                        }
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(displayed, key = { it.id }) { bus ->
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    shadowElevation = 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onStartPayment(
                                PaymentRequest(
                                    title = "${bus.operator} • $from → $to",
                                    subtitle = "${bus.depTime} - ${bus.arrTime} • ${bus.busType}",
                                    category = "BUS",
                                    recipientName = "redBus PhonePayy Tickets",
                                    recipientUpi = "redbus@phonepayy",
                                    initialAmount = bus.fare.toDouble(),
                                    amountEditable = false,
                                ),
                            )
                        }
                        .testTag("bus_card_${bus.id}"),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        if (bus.isPrimo) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 10.dp)) {
                                Text("Primo", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1E3A8A))
                                Icon(Icons.Filled.Star, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("On Time\nGuarantee", fontSize = 10.sp, lineHeight = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E3A8A))
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top,
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(bus.depTime, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                    Text("  —  ", color = Color(0xFF9CA3AF), fontWeight = FontWeight.Bold)
                                    Text(bus.arrTime, fontSize = 19.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
                                }
                                Text(
                                    text = "${bus.duration} • ${bus.seatsLeft} Seats (${bus.singleSeats} Single)",
                                    fontSize = 12.sp,
                                    color = TextSecondary,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(UpiUtils.formatInr(bus.fare.toDouble()), fontSize = 19.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                Text("Onwards", fontSize = 11.sp, color = TextSecondary)
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(bus.operator, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(Icons.Filled.DirectionsBus, contentDescription = null, tint = Color(0xFF6B7280), modifier = Modifier.size(16.dp))
                                }
                                Text(bus.busType, fontSize = 12.sp, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(8.dp)),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .background(Color(0xFF15803D))
                                        .padding(horizontal = 8.dp, vertical = 3.dp),
                                ) {
                                    Text("★ ${bus.rating}", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                                }
                                Text("${bus.reviews}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextPrimary, modifier = Modifier.padding(vertical = 2.dp, horizontal = 8.dp))
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Surface(color = Color(0xFFEDE9FE), shape = RoundedCornerShape(8.dp)) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(Icons.Filled.Cloud, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(13.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Comfort score: ${bus.comfortScore}/10", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4C1D95))
                                }
                            }
                            if (bus.isNewBus) {
                                Surface(color = Color(0xFFE0ECFF), shape = RoundedCornerShape(8.dp)) {
                                    Text("New Bus", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextPrimary, modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp))
                                }
                            }
                            Surface(color = Color(0xFFE0ECFF), shape = RoundedCornerShape(8.dp)) {
                                Text("${bus.onTimePct}% On Time", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextPrimary, modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BusFilterChip(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean, onClick: () -> Unit) {
    Surface(
        color = if (selected) Color(0xFFF3E8FF) else SurfaceWhite,
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier
            .border(1.dp, if (selected) BrandPurple else Color(0xFFD1D5DB), RoundedCornerShape(10.dp))
            .clickable(onClick = onClick),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(icon, contentDescription = null, tint = if (selected) BrandPurple else TextPrimary, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(label, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = if (selected) BrandPurple else TextPrimary)
        }
    }
}

// =====================================================================
// TRAIN RESULTS SCREEN (ConfirmTkt PhonePayy style)
// =====================================================================
@Composable
fun TrainResultsScreen(
    fromStation: String,
    toStation: String,
    dateLabel: String,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    val from = remember(fromStation) { fromStation.trim().ifBlank { "NDLS" } }
    val to = remember(toStation) { toStation.trim().ifBlank { "LKO" } }
    val seed = remember(from, to) { "$from-$to".hashCode().absoluteValue }

    val trains = remember(from, to, seed) {
        listOf(
            TrainResult(
                number = "22426",
                name = "Vande Bharat Express",
                depTime = "06:10",
                arrTime = "12:35",
                duration = "6h 25m",
                runningDays = "Daily except Wed",
                classes = listOf(
                    TrainClassOption("CC", 1255 + (seed % 180), "AVL 42", true),
                    TrainClassOption("EC", 2380 + (seed % 220), "AVL 11", true),
                ),
            ),
            TrainResult(
                number = "12004",
                name = "Swarna Shatabdi Exp",
                depTime = "06:15",
                arrTime = "12:55",
                duration = "6h 40m",
                runningDays = "Runs Daily",
                classes = listOf(
                    TrainClassOption("CC", 1120 + (seed % 150), "AVL 18", true),
                    TrainClassOption("EC", 2045 + (seed % 200), "RAC 4", true),
                ),
            ),
            TrainResult(
                number = "12430",
                name = "AC Superfast Express",
                depTime = "23:25",
                arrTime = "07:25",
                duration = "8h 00m",
                runningDays = "Runs Daily",
                classes = listOf(
                    TrainClassOption("3A", 865 + (seed % 140), "AVL 29", true),
                    TrainClassOption("2A", 1245 + (seed % 160), "AVL 8", true),
                    TrainClassOption("1A", 2130 + (seed % 180), "WL 2", false),
                ),
            ),
            TrainResult(
                number = "12230",
                name = "Lucknow Mail SF",
                depTime = "22:00",
                arrTime = "06:40",
                duration = "8h 40m",
                runningDays = "Runs Daily",
                classes = listOf(
                    TrainClassOption("SL", 345 + (seed % 80), "AVL 64", true),
                    TrainClassOption("3A", 885 + (seed % 110), "RAC 12", true),
                    TrainClassOption("2A", 1275 + (seed % 140), "AVL 5", true),
                ),
            ),
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F6))
            .navigationBarsPadding(),
    ) {
        Surface(color = SurfaceWhite, shadowElevation = 1.dp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 6.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("train_results_back_btn")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(from.uppercase(), fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(to.uppercase(), fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                    }
                    Text("$dateLabel • Sample Schedule", fontSize = 12.sp, color = TextSecondary, fontWeight = FontWeight.SemiBold)
                }
                IconButton(onClick = onHelp) {
                    Icon(Icons.Filled.HelpOutline, contentDescription = "Help", tint = TextPrimary)
                }
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(trains, key = { it.number }) { train ->
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(16.dp),
                    shadowElevation = 1.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier.size(34.dp).clip(CircleShape).background(Color(0xFFF3E8FF)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(Icons.Filled.Train, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(18.dp))
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${train.number} • ${train.name}", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                Text(train.runningDays, fontSize = 11.sp, color = TextSecondary, fontWeight = FontWeight.SemiBold)
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column {
                                Text(train.depTime, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                Text(from.uppercase(), fontSize = 11.sp, color = TextSecondary)
                            }
                            Text("— ${train.duration} —", fontSize = 12.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
                            Column(horizontalAlignment = Alignment.End) {
                                Text(train.arrTime, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                Text(to.uppercase(), fontSize = 11.sp, color = TextSecondary)
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            train.classes.forEach { cls ->
                                Surface(
                                    color = if (cls.available) Color(0xFFF0FDF4) else Color(0xFFFFF7ED),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .border(
                                            1.dp,
                                            if (cls.available) Color(0xFF86EFAC) else Color(0xFFFDBA74),
                                            RoundedCornerShape(10.dp),
                                        )
                                        .clickable {
                                            onStartPayment(
                                                PaymentRequest(
                                                    title = "${train.name} (${cls.code})",
                                                    subtitle = "${train.number} • $from → $to • $dateLabel",
                                                    category = "TRAINS",
                                                    recipientName = "IRCTC ConfirmTkt",
                                                    recipientUpi = "confirmtkt@phonepayy",
                                                    initialAmount = cls.fare.toDouble(),
                                                    amountEditable = false,
                                                ),
                                            )
                                        },
                                ) {
                                    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Text(cls.code, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                            Text(UpiUtils.formatInr(cls.fare.toDouble()), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                                        }
                                        Text(
                                            text = cls.status,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = if (cls.available) Color(0xFF15803D) else Color(0xFFC2410C),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
