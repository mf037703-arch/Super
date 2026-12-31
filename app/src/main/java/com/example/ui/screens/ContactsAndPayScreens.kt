package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AlternateEmail
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.example.R
import com.example.data.BankAccountEntity
import com.example.data.ContactEntity
import com.example.data.TransactionEntity
import com.example.data.UpiUtils
import com.example.data.UserProfileEntity
import com.example.ui.PaymentRequest
import com.example.ui.components.PhonePayyTopBar
import com.example.ui.components.UpiAppBadge
import com.example.ui.components.UserAvatar
import com.example.ui.components.VerifiedBadgeRow
import com.example.ui.theme.BackgroundSoft
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenBg
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.delay

@Composable
fun ToMobileScreen(
    profile: UserProfileEntity,
    contacts: List<ContactEntity>,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onOpenContactPay: (mobile: String, displayName: String, upiId: String) -> Unit,
    onOwnContactError: () -> Unit,
) {
    var search by remember { mutableStateOf("") }
    var showNewNumberDialog by remember { mutableStateOf(false) }

    val digitsOnly = remember(search) { search.filter { it.isDigit() } }
    val filteredContacts = remember(contacts, search) {
        if (search.isBlank()) contacts else contacts.filter {
            it.displayName.contains(search, ignoreCase = true) ||
                it.bankVerifiedName.contains(search, ignoreCase = true) ||
                it.mobileNumber.contains(search)
        }
    }

    val context = LocalContext.current
    var contactsGranted by remember { mutableStateOf(UpiUtils.hasContactsPermission(context)) }
    val contactsPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        contactsGranted = granted
    }

    // Look up real saved PhonePayy contact or real Android phonebook contact when 10 digits typed
    var verifyingNumber by remember { mutableStateOf(false) }
    var resolvedRealName by remember { mutableStateOf<String?>(null) }
    var resolvedSourceLabel by remember { mutableStateOf<String?>(null) }
    val autoUpiApp = remember(digitsOnly) {
        if (digitsOnly.length == 10) UpiUtils.resolveUpiApp(digitsOnly) else null
    }
    LaunchedEffect(digitsOnly, contactsGranted, contacts) {
        if (digitsOnly.length == 10) {
            verifyingNumber = true
            val dbMatch = contacts.firstOrNull { UpiUtils.cleanMobile(it.mobileNumber) == digitsOnly }
            if (dbMatch != null) {
                resolvedRealName = dbMatch.displayName
                resolvedSourceLabel = "Saved Contact"
            } else {
                val phoneName = if (contactsGranted) UpiUtils.lookupPhoneContactName(context, digitsOnly) else null
                if (!phoneName.isNullOrBlank()) {
                    resolvedRealName = phoneName
                    resolvedSourceLabel = "From Phone Contacts"
                } else {
                    resolvedRealName = null
                    resolvedSourceLabel = null
                }
            }
            verifyingNumber = false
        } else {
            verifyingNumber = false
            resolvedRealName = null
            resolvedSourceLabel = null
        }
    }

    val previewPainter = if (LocalInspectionMode.current) painterResource(R.drawable.img_send_money_banner) else null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite),
    ) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 24.dp),
        ) {
            // Top Send Money header with generated illustration
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.verticalGradient(listOf(BrandPurpleLight, SurfaceWhite))),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("Send Money", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
                    Text("to any UPI app • PhonePayy • GPay • Paytm • BHIM", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    Spacer(modifier = Modifier.height(6.dp))
                    AsyncImage(
                        model = R.drawable.img_send_money_banner,
                        contentDescription = "Send money illustration",
                        placeholder = previewPainter,
                        error = previewPainter,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(125.dp),
                    )
                }
            }

            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    Text("Select Contact", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        placeholder = { Text("Search any mobile number or name") },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = SurfaceMuted,
                            focusedContainerColor = BrandPurpleLight,
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = BrandPurple,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("to_mobile_search_input"),
                    )

                    // Real contact / honest unknown number card when 10 digits typed
                    AnimatedVisibility(visible = digitsOnly.length == 10) {
                        val isOwn = digitsOnly == UpiUtils.cleanMobile(profile.mobileNumber)
                        val appInfo = autoUpiApp ?: UpiUtils.resolveUpiApp(digitsOnly)
                        val resolvedUpi = "$digitsOnly@${appInfo.handle}"
                        val displayTitle = when {
                            isOwn -> "${profile.displayName} (You)"
                            !resolvedRealName.isNullOrBlank() -> resolvedRealName!!
                            else -> "Unknown Number (+91 $digitsOnly)"
                        }
                        Surface(
                            color = when {
                                isOwn -> Color(0xFFFFF3E0)
                                resolvedRealName != null -> SuccessGreenBg
                                else -> BrandPurpleLight
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp)
                                .border(
                                    1.dp,
                                    when {
                                        isOwn -> Color(0xFFFFB74D)
                                        resolvedRealName != null -> SuccessGreen
                                        else -> BrandPurple
                                    },
                                    RoundedCornerShape(14.dp),
                                )
                                .clickable {
                                    if (isOwn) {
                                        onOwnContactError()
                                    } else {
                                        onOpenContactPay(digitsOnly, resolvedRealName ?: "UPI User (${digitsOnly.takeLast(4)})", resolvedUpi)
                                    }
                                }
                                .testTag("verified_number_result_card"),
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (verifyingNumber) {
                                        CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.dp, color = BrandPurple)
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text("Checking phone contacts for +91 $digitsOnly...", style = MaterialTheme.typography.bodyMedium)
                                    } else {
                                        UserAvatar(
                                            name = resolvedRealName ?: digitsOnly,
                                            photoUri = null,
                                            size = 46.dp,
                                            backgroundColor = if (isOwn) Color(0xFF9E6B1E) else Color(UpiUtils.pickAvatarColor(resolvedRealName ?: digitsOnly)),
                                            showUpiBadge = resolvedRealName != null,
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                                Text(
                                                    text = displayTitle,
                                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                                    color = TextPrimary,
                                                    modifier = Modifier.weight(1f, fill = false),
                                                )
                                                if (!isOwn && resolvedRealName != null) {
                                                    UpiAppBadge(appInfo = appInfo, compact = true)
                                                }
                                            }
                                            Text("+91 $digitsOnly • $resolvedUpi", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                            when {
                                                isOwn -> Text(
                                                    stringResource(R.string.error_own_number),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = Color(0xFFE65100),
                                                )
                                                resolvedRealName != null -> Text(
                                                    text = "✓ ${resolvedSourceLabel ?: "Real Contact"}",
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = SuccessGreen,
                                                )
                                                else -> Text(
                                                    text = "Live bank owner name needs an authorized NPCI/UPI API",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = TextSecondary,
                                                )
                                            }
                                        }
                                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                                    }
                                }
                                if (!isOwn && resolvedRealName == null && !contactsGranted) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    OutlinedButton(
                                        onClick = { contactsPermLauncher.launch(android.Manifest.permission.READ_CONTACTS) },
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth().height(40.dp),
                                    ) {
                                        Text("Sync Phone Contacts for Real Names", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = BrandPurple)
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { showNewNumberDialog = true }
                            .padding(vertical = 12.dp, horizontal = 4.dp)
                            .testTag("new_mobile_number_btn"),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(BrandPurpleLight),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Filled.Dialpad, contentDescription = null, tint = BrandPurple)
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Text("New Mobile Number", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = BrandPurple)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "PHONE CONTACTS",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp, fontWeight = FontWeight.Bold),
                        color = TextSecondary,
                    )
                }
            }

            items(filteredContacts, key = { it.mobileNumber }) { contact ->
                val appInfo = remember(contact.upiId) { UpiUtils.resolveUpiApp(contact.upiId) }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (contact.mobileNumber == UpiUtils.cleanMobile(profile.mobileNumber)) {
                                onOwnContactError()
                            } else {
                                onOpenContactPay(contact.mobileNumber, contact.displayName, contact.upiId)
                            }
                        }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                        .testTag("contact_row_${contact.mobileNumber}"),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    UserAvatar(
                        name = contact.displayName,
                        photoUri = contact.photoUri,
                        size = 46.dp,
                        backgroundColor = Color(contact.avatarColorHex),
                        showUpiBadge = contact.isUpiUser,
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(contact.displayName, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
                            UpiAppBadge(appInfo = appInfo, compact = true)
                        }
                        Text("+91 ${contact.mobileNumber} • ${contact.bankVerifiedName}", style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 1)
                    }
                    Text("Pay", color = BrandPurple, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold), modifier = Modifier.padding(end = 6.dp))
                }
                HorizontalDivider(color = DividerSubtle, modifier = Modifier.padding(start = 76.dp))
            }
        }
    }

    if (showNewNumberDialog) {
        EnterMobileNumberFullScreen(
            ownMobile = UpiUtils.cleanMobile(profile.mobileNumber),
            contacts = contacts,
            onDismiss = { showNewNumberDialog = false },
            onProceed = { mobile, verifiedName, resolvedUpi ->
                showNewNumberDialog = false
                if (mobile == UpiUtils.cleanMobile(profile.mobileNumber)) {
                    onOwnContactError()
                } else {
                    onOpenContactPay(mobile, verifiedName, resolvedUpi)
                }
            },
        )
    }
}

@Composable
private fun EnterMobileNumberFullScreen(
    ownMobile: String,
    contacts: List<ContactEntity>,
    onDismiss: () -> Unit,
    onProceed: (mobile: String, verifiedName: String, upiId: String) -> Unit,
) {
    val context = LocalContext.current
    var number by remember { mutableStateOf("") }
    var customPayeeName by remember { mutableStateOf("") }
    var verifying by remember { mutableStateOf(false) }
    var foundRealName by remember { mutableStateOf<String?>(null) }
    var foundSourceLabel by remember { mutableStateOf<String?>(null) }
    var contactsGranted by remember { mutableStateOf(UpiUtils.hasContactsPermission(context)) }
    val contactsPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        contactsGranted = granted
    }
    val focusRequester = remember { FocusRequester() }
    val upiApp = remember(number) {
        if (number.length == 10) UpiUtils.resolveUpiApp(number) else null
    }
    val matchingContacts = remember(contacts, number) {
        if (number.isBlank()) emptyList()
        else contacts.filter {
            it.mobileNumber.contains(number) || it.displayName.contains(number, ignoreCase = true)
        }
    }

    LaunchedEffect(Unit) {
        delay(80L)
        runCatching { focusRequester.requestFocus() }
    }

    LaunchedEffect(number, contactsGranted, contacts) {
        if (number.length == 10) {
            verifying = true
            val dbMatch = contacts.firstOrNull { UpiUtils.cleanMobile(it.mobileNumber) == number }
            if (dbMatch != null) {
                foundRealName = dbMatch.displayName
                foundSourceLabel = "Saved Contact"
            } else {
                val phoneName = if (contactsGranted) UpiUtils.lookupPhoneContactName(context, number) else null
                if (!phoneName.isNullOrBlank()) {
                    foundRealName = phoneName
                    foundSourceLabel = "From Phone Contacts"
                } else {
                    foundRealName = null
                    foundSourceLabel = null
                }
            }
            verifying = false
        } else {
            verifying = false
            foundRealName = null
            foundSourceLabel = null
            customPayeeName = ""
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(SurfaceWhite)
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding(),
        ) {
            // Minimal borderless top input bar matching Screenshot_20261231-000118
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("new_mobile_back_btn"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = TextPrimary,
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    if (number.isEmpty()) {
                        Text(
                            text = "Enter mobile number",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium),
                            color = Color(0xFFA1A1AA),
                        )
                    }
                    BasicTextField(
                        value = number,
                        onValueChange = { raw ->
                            val filtered = raw.filter { c -> c.isDigit() }.take(10)
                            number = filtered
                        },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.titleLarge.copy(
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                        ),
                        cursorBrush = SolidColor(BrandPurple),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(focusRequester)
                            .testTag("new_mobile_input"),
                    )
                }
                if (number.isNotEmpty()) {
                    IconButton(onClick = { number = "" }) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Clear number",
                            tint = TextSecondary,
                        )
                    }
                }
            }
            HorizontalDivider(color = DividerSubtle)

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                if (verifying) {
                    item {
                        Surface(
                            color = BrandPurpleLight,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(22.dp),
                                    strokeWidth = 2.5.dp,
                                    color = BrandPurple,
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    "Checking saved & phone contacts...",
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                    color = TextPrimary,
                                )
                            }
                        }
                    }
                } else if (number.length == 10) {
                    val isOwn = number == ownMobile
                    val appInfo = upiApp ?: UpiUtils.resolveUpiApp(number)
                    val resolvedUpi = "$number@${appInfo.handle}"
                    val effectiveName = when {
                        !foundRealName.isNullOrBlank() -> foundRealName!!
                        customPayeeName.isNotBlank() -> customPayeeName.trim()
                        else -> "UPI User (${number.takeLast(4)})"
                    }
                    item {
                        Surface(
                            color = when {
                                isOwn -> Color(0xFFFFF3E0)
                                foundRealName != null -> SuccessGreenBg
                                else -> BrandPurpleLight
                            },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    1.2.dp,
                                    when {
                                        isOwn -> Color(0xFFFFB74D)
                                        foundRealName != null -> SuccessGreen
                                        else -> BrandPurple
                                    },
                                    RoundedCornerShape(16.dp),
                                )
                                .testTag("new_mobile_verified_card"),
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    UserAvatar(
                                        name = effectiveName,
                                        photoUri = null,
                                        size = 50.dp,
                                        backgroundColor = Color(UpiUtils.pickAvatarColor(effectiveName)),
                                        showUpiBadge = !isOwn && foundRealName != null,
                                    )
                                    Spacer(modifier = Modifier.width(14.dp))
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(3.dp),
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        ) {
                                            Text(
                                                text = if (isOwn) "$effectiveName (You)" else if (foundRealName != null) foundRealName!! else "Not in your contacts",
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                                color = TextPrimary,
                                            )
                                            if (!isOwn && foundRealName != null) {
                                                UpiAppBadge(appInfo = appInfo, compact = true)
                                            }
                                        }
                                        Text(
                                            text = "+91 $number • $resolvedUpi",
                                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMono),
                                            color = TextSecondary,
                                        )
                                        when {
                                            isOwn -> Text(
                                                stringResource(R.string.error_own_number),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color(0xFFE65100),
                                            )
                                            foundRealName != null -> Text(
                                                text = "✓ ${foundSourceLabel ?: "Real Contact"}",
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = SuccessGreen,
                                            )
                                            else -> Text(
                                                text = "Real unknown bank name requires an authorized NPCI/UPI API. No fake name is generated.",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = TextSecondary,
                                            )
                                        }
                                    }
                                }
                                if (!isOwn && foundRealName == null) {
                                    if (!contactsGranted) {
                                        OutlinedButton(
                                            onClick = { contactsPermLauncher.launch(android.Manifest.permission.READ_CONTACTS) },
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier.fillMaxWidth().height(44.dp),
                                        ) {
                                            Text("Allow Phone Contacts Lookup", fontWeight = FontWeight.Bold, color = BrandPurple)
                                        }
                                    }
                                    OutlinedTextField(
                                        value = customPayeeName,
                                        onValueChange = { customPayeeName = it.take(40) },
                                        label = { Text("Enter recipient name (optional)") },
                                        singleLine = true,
                                        shape = RoundedCornerShape(12.dp),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            unfocusedContainerColor = SurfaceWhite,
                                            focusedContainerColor = SurfaceWhite,
                                            focusedBorderColor = BrandPurple,
                                        ),
                                        modifier = Modifier.fillMaxWidth().testTag("new_mobile_custom_name_input"),
                                    )
                                }
                            }
                        }
                        if (!isOwn) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = { onProceed(number, effectiveName, resolvedUpi) },
                                colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("new_mobile_proceed_btn"),
                            ) {
                                Text(
                                    text = "Continue to Pay",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White,
                                )
                            }
                        }
                    }
                }

                if (matchingContacts.isNotEmpty()) {
                    item {
                        Text(
                            text = "MATCHING CONTACTS",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
                            color = TextSecondary,
                            modifier = Modifier.padding(top = 6.dp),
                        )
                    }
                    items(matchingContacts, key = { it.mobileNumber }) { contact ->
                        val cApp = remember(contact.upiId) { UpiUtils.resolveUpiApp(contact.upiId) }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onProceed(contact.mobileNumber, contact.displayName, contact.upiId) }
                                .padding(vertical = 10.dp, horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            UserAvatar(
                                name = contact.displayName,
                                photoUri = contact.photoUri,
                                size = 44.dp,
                                backgroundColor = Color(contact.avatarColorHex),
                                showUpiBadge = contact.isUpiUser,
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(contact.displayName, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
                                    UpiAppBadge(appInfo = cApp, compact = true)
                                }
                                Text("+91 ${contact.mobileNumber} • ${contact.bankVerifiedName}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                        }
                        HorizontalDivider(color = DividerSubtle)
                    }
                }
            }
        }
    }
}

@Composable
fun ContactChatPayScreen(
    contact: ContactEntity,
    transactions: List<TransactionEntity>,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onUpdateContact: (newName: String, photoUri: String?) -> Unit,
    onPersistImage: (android.net.Uri, (String) -> Unit) -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    var quickAmount by remember { mutableStateOf("") }
    var showEditContact by remember { mutableStateOf(false) }

    val contactPhotoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        if (uri != null) {
            onPersistImage(uri) { savedPath ->
                onUpdateContact(contact.displayName, savedPath)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundSoft)
            .navigationBarsPadding()
            .imePadding(),
    ) {
        // Header with editable Name & PFP!
        Surface(color = SurfaceWhite, shadowElevation = 2.dp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 34.dp, bottom = 10.dp, start = 4.dp, end = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("contact_back_btn")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                    )
                }
                Box(
                    modifier = Modifier
                        .clickable {
                            contactPhotoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                        }
                        .testTag("contact_pfp_edit_btn"),
                ) {
                    UserAvatar(
                        name = contact.displayName,
                        photoUri = contact.photoUri,
                        size = 44.dp,
                        backgroundColor = Color(contact.avatarColorHex),
                    )
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(18.dp)
                            .clip(CircleShape)
                            .background(BrandPurple)
                            .border(1.5.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Filled.PhotoCamera, contentDescription = "Edit contact photo", tint = Color.White, modifier = Modifier.size(10.dp))
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { showEditContact = true }
                        .testTag("contact_edit_header"),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(contact.displayName, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(Icons.Filled.Edit, contentDescription = "Edit name", tint = BrandPurple, modifier = Modifier.size(14.dp))
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Verified, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(13.dp))
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(contact.bankVerifiedName, style = MaterialTheme.typography.labelSmall, color = SuccessGreen)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(contact.upiId, style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMono), color = TextSecondary)
                        UpiAppBadge(appInfo = UpiUtils.resolveUpiApp(contact.upiId), compact = true)
                    }
                }
                IconButton(onClick = { showEditContact = true }) {
                    Icon(Icons.Filled.Edit, contentDescription = "Edit contact details", tint = BrandPurple)
                }
            }
        }

        // Chat / payment bubbles
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 14.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item {
                Surface(
                    color = BrandPurpleLight,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        VerifiedBadgeRow(contact.bankVerifiedName)
                        Text(
                            "Tap the photo or pencil icon above to edit name & PFP",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary,
                        )
                    }
                }
            }
            if (transactions.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 60.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            "No payments with ${contact.displayName} yet.\nEnter an amount below to send money instantly!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        )
                    }
                }
            } else {
                items(transactions, key = { it.id }) { tx ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (tx.isDebit) Arrangement.End else Arrangement.Start,
                    ) {
                        Surface(
                            color = if (tx.isDebit) BrandPurple else SurfaceWhite,
                            shape = RoundedCornerShape(18.dp),
                            tonalElevation = 1.dp,
                            modifier = Modifier.width(220.dp),
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = if (tx.isDebit) "Paid to ${contact.displayName}" else "Received",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (tx.isDebit) Color.White.copy(alpha = 0.8f) else TextSecondary,
                                )
                                Text(
                                    text = UpiUtils.formatInr(tx.amount),
                                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = if (tx.isDebit) Color.White else TextPrimary,
                                )
                                if (tx.subtitle.isNotBlank()) {
                                    Text(
                                        text = tx.subtitle,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (tx.isDebit) Color.White.copy(alpha = 0.85f) else TextSecondary,
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "✓ Completed • ${UpiUtils.formatShortDate(tx.timestamp)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (tx.isDebit) Color(0xFFB9F6CA) else SuccessGreen,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Bottom Pay Input Bar
        Surface(color = SurfaceWhite, shadowElevation = 8.dp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                OutlinedTextField(
                    value = quickAmount,
                    onValueChange = { quickAmount = it.filter { c -> c.isDigit() || c == '.' }.take(8) },
                    placeholder = { Text("Enter amount") },
                    prefix = { Text("₹ ") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("contact_amount_input"),
                )
                Button(
                    onClick = {
                        val amt = quickAmount.toDoubleOrNull()
                        onStartPayment(
                            PaymentRequest(
                                title = "Pay ${contact.displayName}",
                                subtitle = "To Mobile Number",
                                category = "TRANSFER",
                                recipientName = contact.bankVerifiedName,
                                recipientUpi = contact.upiId,
                                initialAmount = amt,
                                amountEditable = true,
                            ),
                        )
                    },
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                    modifier = Modifier
                        .height(52.dp)
                        .testTag("contact_pay_send_btn"),
                ) {
                    Text("Pay", color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send money", tint = Color.White, modifier = Modifier.size(18.dp))
                }
            }
        }
    }

    if (showEditContact) {
        var newName by remember { mutableStateOf(contact.displayName) }
        Dialog(onDismissRequest = { showEditContact = false }) {
            Surface(color = SurfaceWhite, shape = RoundedCornerShape(22.dp)) {
                Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Edit Contact", style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(modifier = Modifier.clickable {
                        contactPhotoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                    }) {
                        UserAvatar(name = newName, photoUri = contact.photoUri, size = 72.dp, backgroundColor = Color(contact.avatarColorHex))
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .size(26.dp)
                                .clip(CircleShape)
                                .background(BrandPurple)
                                .border(2.dp, Color.White, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Filled.PhotoCamera, contentDescription = "Pick photo", tint = Color.White, modifier = Modifier.size(14.dp))
                        }
                    }
                    Text("Tap to change PFP", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = BrandPurple, modifier = Modifier.padding(top = 6.dp))
                    if (!contact.photoUri.isNullOrBlank()) {
                        Text(
                            text = "Remove photo",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = Color(0xFFD32F2F),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable {
                                    onUpdateContact(newName, null)
                                }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                .testTag("remove_contact_pfp_btn"),
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = newName,
                        onValueChange = { newName = it },
                        label = { Text("Display Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("edit_contact_name_input"),
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    VerifiedBadgeRow(contact.bankVerifiedName)
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(onClick = { showEditContact = false }, modifier = Modifier.weight(1f)) { Text("Cancel") }
                        Button(
                            onClick = {
                                onUpdateContact(newName, contact.photoUri)
                                showEditContact = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                            modifier = Modifier.weight(1f).testTag("edit_contact_save_btn"),
                        ) { Text("Save") }
                    }
                }
            }
        }
    }
}

@Composable
fun SendMoneyHubScreen(
    banks: List<BankAccountEntity>,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onAddBank: () -> Unit,
    onStartPayment: (PaymentRequest) -> Unit,
) {
    var showUpiVerify by remember { mutableStateOf(false) }
    var showAccountIfsc by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite),
    ) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp, backgroundColor = Color(0xFFEAF7EE))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color(0xFFEAF7EE), SurfaceWhite)))
                .padding(horizontal = 20.dp, vertical = 12.dp),
        ) {
            Text("Send Money", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Zero wait time • Zero fee", style = MaterialTheme.typography.titleSmall, color = SuccessGreen)
            Text("Add recipient and pay up to ₹1 lakh per day instantly.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }

        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Surface(
                    color = BackgroundSoft,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(140.dp)
                        .clickable {
                            if (banks.isEmpty()) onAddBank() else onStartPayment(
                                PaymentRequest(
                                    title = "To Self Account",
                                    subtitle = banks.first().bankName,
                                    category = "BANK",
                                    recipientName = banks.first().bankName,
                                    recipientUpi = banks.first().maskedAccount,
                                ),
                            )
                        },
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.SpaceBetween) {
                        Box(modifier = Modifier.size(48.dp).clip(CircleShape).background(BrandPurple), contentAlignment = Alignment.Center) {
                            Icon(Icons.Filled.Person, contentDescription = null, tint = Color.White)
                        }
                        Text("To Self Bank\nAccount", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                    }
                }
                Surface(
                    color = BackgroundSoft,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(140.dp)
                        .clickable { showAccountIfsc = true },
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.SpaceBetween) {
                        Box(modifier = Modifier.size(48.dp).clip(CircleShape).background(BrandPurple), contentAlignment = Alignment.Center) {
                            Icon(Icons.Filled.AccountBalance, contentDescription = null, tint = Color.White)
                        }
                        Text("To Account\nNumber & IFSC", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                    }
                }
            }

            Surface(
                color = BackgroundSoft,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showUpiVerify = true }
                    .testTag("send_to_upi_id_card"),
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(44.dp).clip(CircleShape).background(BrandPurpleLight), contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.AlternateEmail, contentDescription = null, tint = BrandPurple)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("To UPI ID or Number", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text("Transfer to any UPI app", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = TextSecondary)
                }
            }
        }
    }

    if (showUpiVerify) {
        var upiInput by remember { mutableStateOf("") }
        var verified by remember { mutableStateOf<String?>(null) }
        Dialog(onDismissRequest = { showUpiVerify = false }) {
            Surface(color = SurfaceWhite, shape = RoundedCornerShape(22.dp)) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("To new UPI ID/Number", style = MaterialTheme.typography.titleLarge)
                    Text("Enter any UPI ID or 10-digit mobile number", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = upiInput,
                        onValueChange = {
                            upiInput = it
                            verified = null
                        },
                        label = { Text("UPI ID / Number") },
                        trailingIcon = {
                            Button(
                                onClick = { verified = UpiUtils.resolveVerifiedName(upiInput) },
                                enabled = upiInput.length >= 5,
                                colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                modifier = Modifier.padding(end = 6.dp),
                            ) { Text("Verify", fontSize = 12.sp) }
                        },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("verify_upi_input"),
                    )
                    if (verified != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(color = SuccessGreenBg, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                VerifiedBadgeRow(verified!!)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = {
                            val name = verified ?: UpiUtils.resolveVerifiedName(upiInput)
                            val finalUpi = if (upiInput.contains("@")) upiInput.trim() else "${UpiUtils.cleanMobile(upiInput)}@ybl"
                            showUpiVerify = false
                            onStartPayment(
                                PaymentRequest(
                                    title = "Pay $name",
                                    subtitle = "UPI ID Transfer",
                                    category = "TRANSFER",
                                    recipientName = name,
                                    recipientUpi = finalUpi,
                                ),
                            )
                        },
                        enabled = upiInput.length >= 5,
                        colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Proceed to Pay") }
                }
            }
        }
    }

    if (showAccountIfsc) {
        var accNo by remember { mutableStateOf("") }
        var ifsc by remember { mutableStateOf("") }
        var holder by remember { mutableStateOf("") }
        Dialog(onDismissRequest = { showAccountIfsc = false }) {
            Surface(color = SurfaceWhite, shape = RoundedCornerShape(22.dp)) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Bank Account Transfer", style = MaterialTheme.typography.titleLarge)
                    OutlinedTextField(value = accNo, onValueChange = { accNo = it.filter { c -> c.isDigit() } }, label = { Text("Account Number") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = ifsc, onValueChange = { ifsc = it.uppercase().take(11) }, label = { Text("IFSC Code") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = holder, onValueChange = { holder = it }, label = { Text("Account Holder Name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    Button(
                        onClick = {
                            showAccountIfsc = false
                            onStartPayment(
                                PaymentRequest(
                                    title = "Bank Transfer",
                                    subtitle = "IFSC: $ifsc",
                                    category = "BANK",
                                    recipientName = holder.ifBlank { "Verified Account" },
                                    recipientUpi = "A/c •••• ${accNo.takeLast(4).ifBlank { "0000" }}",
                                ),
                            )
                        },
                        enabled = accNo.length >= 6,
                        colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Proceed") }
                }
            }
        }
    }
}
