package com.example.data

data class BankCatalogItem(
    val name: String,
    val shortCode: String,
    val ifscPrefix: String,
    val colorHex: Long,
    val popular: Boolean = false,
)

data class TelecomOperator(
    val name: String,
    val shortName: String,
    val colorHex: Long,
)

data class RechargePlan(
    val amount: Int,
    val validity: String,
    val data: String,
    val tag: String,
    val category: String, // "Best Top-ups", "Popular", "Recommended Packs", "Annual Plans"
    val benefits: String,
)

data class PlayAddonItem(
    val title: String,
    val description: String,
    val amount: Int,
    val colorHex: Long,
    val monogram: String,
)

data class LoanOffer(
    val lender: String,
    val interestRate: String,
    val badge: String,
    val note: String,
    val colorHex: Long,
)

data class CreditCardOffer(
    val id: String,
    val name: String,
    val shortLabel: String,
    val issuer: String,
    val joiningFee: String,
    val oldFee: String,
    val cardColorHex: Long,
    val accentHex: Long,
    val isFree: Boolean,
    val benefits: List<Pair<String, String>>,
)

object CatalogData {
    val banks: List<BankCatalogItem> = listOf(
        BankCatalogItem("State Bank of India", "SBI", "SBIN", 0xFF0077D4, popular = true),
        BankCatalogItem("Punjab National Bank", "PNB", "PUNB", 0xFFF6B700, popular = true),
        BankCatalogItem("Bank Of Baroda", "BOB", "BARB", 0xFFF15A24, popular = true),
        BankCatalogItem("Airtel Payments Bank Limited", "APB", "AIRP", 0xFFC40000, popular = true),
        BankCatalogItem("India Post Payment Bank", "IPPB", "IPOS", 0xFF4A102C, popular = true),
        BankCatalogItem("Union Bank Of India", "UBI", "UBIN", 0xFF0057B8, popular = true),
        BankCatalogItem("HDFC Bank", "HDFC", "HDFC", 0xFFED232A, popular = true),
        BankCatalogItem("Canara Bank", "CNRB", "CNRB", 0xFF00A8E8, popular = true),
        BankCatalogItem("Kotak Mahindra Bank", "KMB", "KKBK", 0xFF003B71, popular = true),
        BankCatalogItem("ACE Cooperative Bank Ltd", "ACE", "ACEB", 0xFF9CA3AF),
        BankCatalogItem("Abhinandan Urban Co-Op Bank Ltd", "ABUC", "ABUC", 0xFF9CA3AF),
        BankCatalogItem("Abhyudaya Co-operative Bank", "ABHY", "ABHY", 0xFF1E6FBF),
        BankCatalogItem("Adarsh Co-operative Bank Limited", "ADARSH", "ADCB", 0xFFF15A24),
        BankCatalogItem("Ahmedabad Mercantile Co-operative Bank", "AMCO", "AMCB", 0xFFD32F2F),
        BankCatalogItem("AU Small Finance Bank", "AU", "AUBL", 0xFF6A1B9A),
        BankCatalogItem("Axis Bank", "AXIS", "UTIB", 0xFF97144D),
        BankCatalogItem("Bank of India", "BOI", "BKID", 0xFF0B5AA2),
        BankCatalogItem("Bank of Maharashtra", "BOM", "MAHB", 0xFF0072BC),
        BankCatalogItem("Central Bank of India", "CBI", "CBIN", 0xFF00695C),
        BankCatalogItem("City Union Bank", "CUB", "CIUB", 0xFF1B5E20),
        BankCatalogItem("Federal Bank", "FED", "FDRL", 0xFF004C97),
        BankCatalogItem("Fino Payments Bank", "FINO", "FINO", 0xFF28288F),
        BankCatalogItem("ICICI Bank", "ICICI", "ICIC", 0xFFE65100),
        BankCatalogItem("IDFC FIRST Bank", "IDFC", "IDFB", 0xFF9D1D27),
        BankCatalogItem("Indian Bank", "IB", "IDIB", 0xFF1565C0),
        BankCatalogItem("Indian Overseas Bank", "IOB", "IOBA", 0xFF0D47A1),
        BankCatalogItem("IndusInd Bank", "IND", "INDB", 0xFF832625),
        BankCatalogItem("Karnataka Bank", "KBL", "KARB", 0xFF4A148C),
        BankCatalogItem("Paytm Payments Bank", "PPBL", "PYTM", 0xFF00BAF2),
        BankCatalogItem("Punjab & Sind Bank", "PSB", "PSIB", 0xFF2E7D32),
        BankCatalogItem("RBL Bank", "RBL", "RATN", 0xFFD32F2F),
        BankCatalogItem("South Indian Bank", "SIB", "SIBL", 0xFFB71C1C),
        BankCatalogItem("UCO Bank", "UCO", "UCBA", 0xFF0277BD),
        BankCatalogItem("Yes Bank", "YES", "YESB", 0xFF0052A5),
    )

    val operators: List<TelecomOperator> = listOf(
        TelecomOperator("Airtel Prepaid", "airtel", 0xFFE40000),
        TelecomOperator("BSNL Prepaid", "BSNL", 0xFF1976D2),
        TelecomOperator("Jio Prepaid", "Jio", 0xFF0A2885),
        TelecomOperator("MTNL Prepaid", "MTNL", 0xFF2E7D32),
        TelecomOperator("Vi Prepaid", "Vi", 0xFFEE2737),
    )

    val circles: List<String> = listOf(
        "Andhra Pradesh & Telangana",
        "Assam",
        "Bihar & Jharkhand",
        "Chennai",
        "Delhi & NCR",
        "Gujarat",
        "Haryana",
        "Himachal Pradesh",
        "Jammu & Kashmir",
        "Karnataka",
        "Kerala",
        "Kolkata",
        "Madhya Pradesh & Chhattisgarh",
        "Maharashtra & Goa",
        "Mumbai",
        "North East",
        "Odisha",
        "Punjab",
        "Rajasthan",
        "Tamil Nadu",
        "Uttar Pradesh East",
        "Uttar Pradesh West",
        "West Bengal",
    )

    val rechargePlans: List<RechargePlan> = listOf(
        RechargePlan(29, "30 day", "500.0 MB/pack", "Unlimited Hellotunes", "Best Top-ups", "Caller tune pack + 500 MB high speed data"),
        RechargePlan(33, "1 Day", "2.0 GB/pack", "Data Pack", "Best Top-ups", "Extra 2 GB data valid till midnight"),
        RechargePlan(49, "1 Day", "Unlimited", "Data Booster", "Best Top-ups", "Unlimited 4G/5G data for 24 hours"),
        RechargePlan(199, "28 day", "2 GB total", "Value Pack", "Popular", "Unlimited local, STD & roaming calls + 300 SMS"),
        RechargePlan(299, "28 day", "1.5 GB/day", "Best Seller", "Popular", "Unlimited calls + 100 SMS/day + Free Hellotunes"),
        RechargePlan(349, "28 day", "Unlimited 5G + 2.0 GB/day", "Validity Plan", "Popular", "Unlimited 5G data + Calls + 100 SMS/day"),
        RechargePlan(399, "28 day", "Unlimited 5G + 2.5 GB/day", "Top Pick", "Recommended Packs", "Unlimited 5G + OTT mini pack + Calls"),
        RechargePlan(579, "56 day", "1.5 GB/day", "2 Months", "Recommended Packs", "Unlimited voice + 100 SMS/day + Wynk Music"),
        RechargePlan(859, "84 day", "Unlimited 5G + 2 GB/day", "3 Months", "Recommended Packs", "Unlimited 5G + Xstream Play + Free tunes"),
        RechargePlan(3599, "365 day", "Unlimited 5G + 2.0 GB/day", "Annual", "Annual Plans", "Calls: Unlimited local STD & Roaming • Data: Unlimited 5G + 2GB/day"),
        RechargePlan(3999, "365 day", "Unlimited", "Annual VIP", "Annual Plans", "Calls: Unlimited • Data: Unlimited 5G + Free Disney+ & Xstream"),
    )

    val playAddons: List<PlayAddonItem> = listOf(
        PlayAddonItem("BGMI", "Boost your Battlegrounds experience with the 325 UC pack", 380, 0xFF3E4E50, "BG"),
        PlayAddonItem("Google One", "Keep your photos safe with more storage from Google One", 130, 0xFF4285F4, "1"),
        PlayAddonItem("Clash of Clans", "Buy the Gold Pass today!", 599, 0xFFD99A1E, "CoC"),
        PlayAddonItem("Pokemon Go", "Grab 100 PokeCoins at just ₹29 and get raid passes", 29, 0xFFD32F2F, "PG"),
        PlayAddonItem("Google Gemini", "Get higher access to Pro productivity features", 199, 0xFF673AB7, "★"),
        PlayAddonItem("Truecaller", "Upgrade to Premium for spam protection & caller ID", 99, 0xFF0087FF, "T"),
        PlayAddonItem("8 ball pool", "Get Pool Pass & legendary cues instantly", 180, 0xFF1F2937, "8"),
        PlayAddonItem("Bullet Echo", "Unlock tactical chests & hero upgrade packs", 160, 0xFF7C2D12, "BE"),
    )

    val loanOffers: List<LoanOffer> = listOf(
        LoanOffer("Money View", "Interest starts at 14% p.a", "Recommended", "Get up to ₹10 Lakhs in 10 mins!", 0xFF009688),
        LoanOffer("InstaMoney", "Interest starts at 30% p.a", "", "One time Application fee applicable", 0xFF1976D2),
        LoanOffer("Kredit Bee", "Interest starts at 12% p.a", "", "Instant digital approval", 0xFFFBC02D),
        LoanOffer("Ring", "Interest starts at 22% p.a", "", "Zero collateral credit line", 0xFF1565C0),
    )

    val creditCards: List<CreditCardOffer> = listOf(
        CreditCardOffer(
            id = "axis_neo",
            name = "Axis Bank NEO RuPay Credit Card",
            shortLabel = "Axis Credit Card",
            issuer = "Axis Bank",
            joiningFee = "₹0",
            oldFee = "₹250",
            cardColorHex = 0xFF5D0D32,
            accentHex = 0xFFE91E63,
            isFree = true,
            benefits = listOf(
                "Lifetime free card" to "No joining and renewal fee",
                "Flat ₹120 off" to "On Zomato orders*",
                "10% off" to "On BookMyShow & Blinkit*",
            ),
        ),
        CreditCardOffer(
            id = "phonepayy_hdfc",
            name = "PhonePayy HDFC Card",
            shortLabel = "PhonePayy HDFC",
            issuer = "HDFC Bank",
            joiningFee = "₹0",
            oldFee = "₹499",
            cardColorHex = 0xFF16161D,
            accentHex = 0xFFDC1E3C,
            isFree = true,
            benefits = listOf(
                "10% Cashback" to "On Recharge, Bills & Utilities*",
                "5% Reward Points" to "On online shopping spends",
                "Zero Joining Fee" to "Limited period PhonePayy offer",
            ),
        ),
        CreditCardOffer(
            id = "phonepayy_sbi",
            name = "PhonePayy SBI Card SELECT BLACK",
            shortLabel = "PhonePayy SBI",
            issuer = "SBI Card",
            joiningFee = "₹0*",
            oldFee = "₹1499",
            cardColorHex = 0xFF0A0A12,
            accentHex = 0xFF00BCD4,
            isFree = false,
            benefits = listOf(
                "Save up to ₹80,000 a year" to "Join with ₹1499 → Get ₹1500 back",
                "Airport Lounge Access" to "4 complimentary domestic visits/year",
                "Fuel Surcharge Waiver" to "1% waiver across India",
            ),
        ),
        CreditCardOffer(
            id = "wish_card",
            name = "Wish Credit Card",
            shortLabel = "Credit Builder",
            issuer = "Utkarsh Small Finance Bank",
            joiningFee = "₹0",
            oldFee = "₹499",
            cardColorHex = 0xFF3E1C78,
            accentHex = 0xFFFF5722,
            isFree = true,
            benefits = listOf(
                "FD-backed instant card" to "No credit score needed",
                "Build CIBIL fast" to "Guaranteed approval in 2 mins",
                "Up to 7% interest" to "On your linked Fixed Deposit",
            ),
        ),
    )

    val cities: List<Pair<String, String>> = listOf(
        "LKO" to "Lucknow",
        "BOM" to "Mumbai",
        "DEL" to "New Delhi",
        "BLR" to "Bengaluru",
        "HYD" to "Hyderabad",
        "MAA" to "Chennai",
        "CCU" to "Kolkata",
        "PNQ" to "Pune",
        "AMD" to "Ahmedabad",
        "JAI" to "Jaipur",
        "PRYJ" to "Prayagraj",
    )

    val pincodeCities: Map<String, String> = mapOf(
        "230204" to "Allahabad, Uttar Pradesh",
        "226001" to "Lucknow, Uttar Pradesh",
        "110001" to "New Delhi, Delhi",
        "400001" to "Mumbai, Maharashtra",
        "560001" to "Bengaluru, Karnataka",
        "500001" to "Hyderabad, Telangana",
        "600001" to "Chennai, Tamil Nadu",
        "700001" to "Kolkata, West Bengal",
    )
}
