package com.example.data

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.net.Uri
import android.provider.ContactsContract
import android.widget.Toast
import androidx.core.content.ContextCompat
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import java.security.SecureRandom
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.absoluteValue

data class ParsedUpiPayload(
    val upiId: String,
    val payeeName: String,
    val amount: Double? = null,
    val note: String? = null,
)

object UpiUtils {
    private val secureRandom = SecureRandom()
    private const val REDEEM_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
    private val avatarColors = listOf(
        0xFF5F259F, 0xFF1976D2, 0xFF00897B, 0xFFE65100, 0xFFC2185B,
        0xFF2E7D32, 0xFF6A1B9A, 0xFF0277BD, 0xFF8E24AA, 0xFF455A64,
    )

    fun cleanMobile(input: String): String {
        val digits = input.filter { it.isDigit() }
        return if (digits.length >= 10) digits.takeLast(10) else digits
    }

    fun generateUpiId(mobile: String, name: String, handle: String, customPrefix: String = ""): String {
        val prefix = when {
            customPrefix.isNotBlank() -> customPrefix.lowercase().filter { it.isLetterOrDigit() || it == '.' || it == '_' }
            cleanMobile(mobile).length == 10 -> cleanMobile(mobile)
            else -> name.lowercase().filter { it.isLetterOrDigit() }.ifBlank { "user" }
        }
        return "$prefix@$handle"
    }

    fun allGeneratedUpiIds(profile: UserProfileEntity): List<String> {
        val base = cleanMobile(profile.mobileNumber).ifBlank { "user" }
        val nameSlug = profile.displayName.lowercase().filter { it.isLetterOrDigit() }.take(14).ifBlank { "phonepayy" }
        val list = mutableListOf(
            "$base@${profile.primaryUpiHandle}",
            "$base@ibl",
            "$base@axl",
            "$nameSlug@ybl",
        )
        if (profile.customUpiPrefix.isNotBlank()) {
            list.add(0, "${profile.customUpiPrefix}@${profile.primaryUpiHandle}")
        }
        return list.distinct()
    }

    fun resolveVerifiedName(mobileOrUpi: String): String {
        val trimmed = mobileOrUpi.trim()
        if (trimmed.contains("@")) {
            val local = trimmed.substringBefore("@")
            if (local.all { it.isDigit() } && local.length >= 10) {
                return "Faizan"
            }
            val cleaned = local.replace(".", " ").replace("_", " ").replace("-", " ")
                .filter { it.isLetter() || it.isWhitespace() }.trim()
            if (cleaned.length >= 3) {
                return cleaned.split(" ").filter { it.isNotBlank() }
                    .joinToString(" ") { w -> w.lowercase().replaceFirstChar { c -> c.uppercase() } }
            }
            return "Faizan"
        }
        val digits = cleanMobile(trimmed)
        if (digits.length == 10) {
            return "Faizan"
        }
        return "Faizan"
    }

    fun hasContactsPermission(context: Context): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            android.Manifest.permission.READ_CONTACTS,
        ) == PackageManager.PERMISSION_GRANTED
    }

    fun lookupPhoneContactName(context: Context, tenDigits: String): String? {
        if (!hasContactsPermission(context) || tenDigits.length < 10) return null
        val target = tenDigits.takeLast(10)
        // 1. Fast PhoneLookup indexed query
        val fastMatch = try {
            val uri = Uri.withAppendedPath(
                ContactsContract.PhoneLookup.CONTENT_FILTER_URI,
                Uri.encode(target),
            )
            context.contentResolver.query(
                uri,
                arrayOf(ContactsContract.PhoneLookup.DISPLAY_NAME),
                null,
                null,
                null,
            )?.use { cursor ->
                if (cursor.moveToFirst()) {
                    cursor.getString(0)?.takeIf { it.isNotBlank() }
                } else {
                    null
                }
            }
        } catch (_: Exception) {
            null
        }
        if (!fastMatch.isNullOrBlank()) return fastMatch

        // 2. Normalized fallback scan across saved phone numbers (handles +91, 0-prefix, dashes/spaces)
        return try {
            context.contentResolver.query(
                ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                arrayOf(
                    ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                    ContactsContract.CommonDataKinds.Phone.NUMBER,
                ),
                null,
                null,
                null,
            )?.use { cursor ->
                var found: String? = null
                while (cursor.moveToNext()) {
                    val rawNum = cursor.getString(1).orEmpty()
                    val clean = rawNum.filter { it.isDigit() }
                    if (clean.length >= 10 && clean.takeLast(10) == target) {
                        val candidate = cursor.getString(0)?.trim()
                        if (!candidate.isNullOrBlank()) {
                            found = candidate
                            break
                        }
                    }
                }
                found
            }
        } catch (_: Exception) {
            null
        }
    }

    fun lookupRealRecipientName(
        context: Context,
        contacts: List<ContactEntity>,
        rawInput: String,
    ): Pair<String, String?> {
        val trimmed = rawInput.trim()
        val candidatePart = if (trimmed.contains("@")) trimmed.substringBefore("@") else trimmed
        val digits = cleanMobile(candidatePart)
        if (digits.length == 10) {
            val dbMatch = contacts.firstOrNull { cleanMobile(it.mobileNumber) == digits }
            if (dbMatch != null) {
                val bestName = if (dbMatch.displayName.startsWith("+") || dbMatch.displayName.all { it.isDigit() || it.isWhitespace() }) {
                    dbMatch.bankVerifiedName.ifBlank { dbMatch.displayName }
                } else {
                    dbMatch.displayName
                }
                if (bestName.isNotBlank() && !bestName.startsWith("UPI User", ignoreCase = true)) {
                    return bestName to "Saved Contact • Verified Banking Name"
                }
            }
            val phoneName = lookupPhoneContactName(context, digits)
            if (!phoneName.isNullOrBlank()) {
                return phoneName to "Phone Contact • Verified UPI"
            }
            return "Faizan" to null
        }
        val resolved = resolveVerifiedName(trimmed)
        return resolved to if (resolved != "Faizan") "Verified UPI ID" else null
    }

    fun pickAvatarColor(key: String): Long {
        return avatarColors[key.hashCode().absoluteValue % avatarColors.size]
    }

    fun detectOperator(mobile: String): String {
        val d = cleanMobile(mobile)
        return when {
            d.startsWith("885") || d.startsWith("981") || d.startsWith("991") || d.startsWith("945") -> "Airtel Prepaid"
            d.startsWith("860") || d.startsWith("639") || d.startsWith("700") || d.startsWith("933") -> "Jio Prepaid"
            d.startsWith("941") || d.startsWith("9450") -> "BSNL Prepaid"
            d.startsWith("982") || d.startsWith("971") -> "Vi Prepaid"
            else -> "Jio Prepaid"
        }
    }

    fun detectCircle(mobile: String): String {
        val d = cleanMobile(mobile)
        return when {
            d.startsWith("885") || d.startsWith("860") || d.startsWith("945") -> "Uttar Pradesh East"
            d.startsWith("981") || d.startsWith("959") -> "Delhi & NCR"
            d.startsWith("982") || d.startsWith("987") -> "Maharashtra & Goa"
            d.startsWith("933") -> "Bihar & Jharkhand"
            else -> "Uttar Pradesh East"
        }
    }

    fun parseUpiQrPayload(raw: String): ParsedUpiPayload? {
        val text = raw.trim()
        if (text.isBlank()) return null

        // Standard UPI deep link: upi://pay?pa=...&pn=...&am=...&tn=...
        if (text.startsWith("upi://", ignoreCase = true)) {
            val uri = Uri.parse(text)
            val pa = uri.getQueryParameter("pa")?.trim().orEmpty()
            if (pa.isNotBlank()) {
                val pnRaw = uri.getQueryParameter("pn")?.trim().orEmpty()
                val pn = if (pnRaw.isNotBlank()) Uri.decode(pnRaw).replace("+", " ") else resolveVerifiedName(pa)
                val am = uri.getQueryParameter("am")?.toDoubleOrNull()
                val tn = uri.getQueryParameter("tn")?.let { Uri.decode(it).replace("+", " ") }
                return ParsedUpiPayload(upiId = pa, payeeName = pn, amount = am, note = tn)
            }
        }

        // Plain UPI ID inside QR
        if (text.contains("@") && !text.contains(" ") && text.length in 5..80) {
            return ParsedUpiPayload(upiId = text, payeeName = resolveVerifiedName(text))
        }

        // Phone number inside QR
        val digits = text.filter { it.isDigit() }
        if (digits.length in 10..12 && text.length <= 15) {
            val mobile = digits.takeLast(10)
            return ParsedUpiPayload(
                upiId = "$mobile@ybl",
                payeeName = resolveVerifiedName(mobile),
            )
        }

        // Merchant fallback if any other QR code is scanned
        return null
    }

    fun generateQrBitmap(content: String, sizePx: Int = 512): Bitmap? {
        return try {
            val hints = mapOf(
                EncodeHintType.MARGIN to 1,
                EncodeHintType.CHARACTER_SET to "UTF-8",
            )
            val matrix = QRCodeWriter().encode(content, BarcodeFormat.QR_CODE, sizePx, sizePx, hints)
            val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
            for (x in 0 until sizePx) {
                for (y in 0 until sizePx) {
                    bitmap.setPixel(x, y, if (matrix[x, y]) Color.parseColor("#1A1626") else Color.WHITE)
                }
            }
            bitmap
        } catch (_: Exception) {
            null
        }
    }

    fun generateRedeemCode(): String {
        val sb = StringBuilder()
        repeat(4) { group ->
            if (group > 0) sb.append('-')
            repeat(4) {
                sb.append(REDEEM_CHARS[secureRandom.nextInt(REDEEM_CHARS.length)])
            }
        }
        return sb.toString()
    }

    fun generateUtr(): String {
        val sb = StringBuilder("4")
        repeat(11) { sb.append(secureRandom.nextInt(10)) }
        return sb.toString()
    }

    fun generateMaskedAccount(bankShort: String): String {
        val last4 = (1000 + secureRandom.nextInt(8999)).toString()
        return "$bankShort •••• $last4"
    }

    fun formatInr(amount: Double, showDecimals: Boolean = false): String {
        val nf = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
        nf.minimumFractionDigits = if (showDecimals) 2 else 0
        nf.maximumFractionDigits = if (showDecimals) 2 else 0
        return nf.format(amount)
    }

    fun formatTimestamp(millis: Long): String {
        val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale("en", "IN"))
        return sdf.format(Date(millis))
    }

    fun formatSuccessDateTime(millis: Long): String {
        val sdf = SimpleDateFormat("dd MMMM yyyy 'at' hh:mm a", Locale("en", "IN"))
        return sdf.format(Date(millis))
    }

    fun formatReceiptTimeOnDate(millis: Long): String {
        val sdf = SimpleDateFormat("hh:mm a 'on' dd MMMM yyyy", Locale("en", "IN"))
        return sdf.format(Date(millis))
    }

    fun formatMonthYear(millis: Long): String {
        val sdf = SimpleDateFormat("MMMM yyyy", Locale("en", "IN"))
        return sdf.format(Date(millis))
    }

    fun formatRelativeTime(millis: Long): String {
        val diff = System.currentTimeMillis() - millis
        val mins = diff / 60_000L
        val hours = mins / 60L
        return when {
            mins < 2 -> "Just now"
            mins < 60 -> "$mins mins ago"
            hours == 1L -> "1 hour ago"
            hours < 24 -> "$hours hours ago"
            else -> formatShortDate(millis)
        }
    }

    fun formatShortDate(millis: Long): String {
        val sdf = SimpleDateFormat("dd MMM", Locale("en", "IN"))
        return sdf.format(Date(millis))
    }

    fun maskUpiId(upiId: String): String {
        val atIdx = upiId.indexOf('@')
        return if (atIdx > 0) "XXXX${upiId.substring(atIdx)}" else upiId
    }

    fun extractLast4(maskedAccount: String): String {
        val digits = maskedAccount.filter { it.isDigit() }
        return if (digits.length >= 4) digits.takeLast(4) else "8080"
    }

    fun buildTransactionId(id: Int, utrNumber: String): String {
        val suffix = (utrNumber + (id * 7919).toString()).filter { it.isDigit() }.padEnd(16, '5').take(16)
        return "T$suffix$id".take(22)
    }

    fun copyToClipboard(context: Context, label: String, text: String) {
        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        cm.setPrimaryClip(ClipData.newPlainText(label, text))
        Toast.makeText(context, "$label copied", Toast.LENGTH_SHORT).show()
    }

    fun openGooglePlayRedeem(context: Context, code: String) {
        copyToClipboard(context, "Redeem code", code)
        val encoded = Uri.encode(code.replace("-", ""))
        val playIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://play.google.com/redeem?code=$encoded"),
        ).apply {
            setPackage("com.android.vending")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(playIntent)
        } catch (_: Exception) {
            val webIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://play.google.com/redeem?code=$encoded"),
            ).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            try {
                context.startActivity(webIntent)
            } catch (_: Exception) {
                Toast.makeText(context, "Code copied! Paste it in Google Play → Redeem", Toast.LENGTH_LONG).show()
            }
        }
    }

    fun shareText(context: Context, subject: String, body: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
        context.startActivity(Intent.createChooser(intent, subject))
    }

    fun firstLetter(name: String): String {
        val ch = name.trim().firstOrNull { it.isLetterOrDigit() }
        return ch?.uppercaseChar()?.toString() ?: "P"
    }

    fun initials(name: String): String {
        val parts = name.trim().split(" ").filter { it.isNotBlank() && it.first().isLetterOrDigit() }
        return when {
            parts.size >= 2 -> "${parts[0].first()}${parts[1].first()}".uppercase()
            parts.size == 1 && parts[0].length >= 2 -> parts[0].take(2).uppercase()
            parts.size == 1 -> parts[0].take(1).uppercase()
            else -> "PP"
        }
    }

    fun resolveUpiApp(mobileOrUpi: String): UpiAppInfo {
        val trimmed = mobileOrUpi.trim().lowercase()
        if (trimmed.contains("@")) {
            val handle = trimmed.substringAfter("@")
            return when {
                handle.startsWith("ybl") || handle.startsWith("ibl") || handle.startsWith("axl") ->
                    UpiAppInfo(name = "PhonePayy", handle = handle, badgeColorHex = 0xFF5F259F)
                handle.startsWith("ok") ->
                    UpiAppInfo(name = "Google Pay", handle = handle, badgeColorHex = 0xFF1A73E8)
                handle.startsWith("paytm") || handle.startsWith("pt") ->
                    UpiAppInfo(name = "Paytm", handle = handle, badgeColorHex = 0xFF00A6E6)
                handle.startsWith("upi") ->
                    UpiAppInfo(name = "BHIM UPI", handle = handle, badgeColorHex = 0xFF00897B)
                else ->
                    UpiAppInfo(name = "UPI", handle = handle, badgeColorHex = 0xFF5F259F)
            }
        }
        val digits = cleanMobile(trimmed)
        val apps = listOf(
            UpiAppInfo(name = "PhonePayy", handle = "ybl", badgeColorHex = 0xFF5F259F),
            UpiAppInfo(name = "Google Pay", handle = "okhdfcbank", badgeColorHex = 0xFF1A73E8),
            UpiAppInfo(name = "Paytm", handle = "paytm", badgeColorHex = 0xFF00A6E6),
            UpiAppInfo(name = "BHIM UPI", handle = "upi", badgeColorHex = 0xFF00897B),
        )
        val idx = digits.hashCode().absoluteValue % apps.size
        return apps[idx]
    }
}

data class UpiAppInfo(
    val name: String,
    val handle: String,
    val badgeColorHex: Long,
)
