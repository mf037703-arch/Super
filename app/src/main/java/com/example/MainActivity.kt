package com.example

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.data.ContactEntity
import com.example.data.UpiUtils
import com.example.ui.MainViewModel
import com.example.ui.PaymentRequest
import com.example.ui.components.BottomTab
import com.example.ui.components.PaymentFlowOverlay
import com.example.ui.components.PhonePayyBottomBar
import com.example.ui.components.RealQrCodeCard
import com.example.ui.navigation.AddBankRoute
import com.example.ui.navigation.AlertsRoute
import com.example.ui.navigation.AppStoreRoute
import com.example.ui.navigation.BrandVouchersRoute
import com.example.ui.navigation.CheckBalanceRoute
import com.example.ui.navigation.ContactPayRoute
import com.example.ui.navigation.CreditCardsRoute
import com.example.ui.navigation.DeviceVerifyRoute
import com.example.ui.navigation.GenericServiceRoute
import com.example.ui.navigation.GoldSavingsRoute
import com.example.ui.navigation.GooglePlayRoute
import com.example.ui.navigation.HistoryRoute
import com.example.ui.navigation.HomeRoute
import com.example.ui.navigation.InsuranceRoute
import com.example.ui.navigation.LoansRoute
import com.example.ui.navigation.MobileRechargeRoute
import com.example.ui.navigation.FdRdHubRoute
import com.example.ui.navigation.InsuranceHubRoute
import com.example.ui.navigation.MutualFundsRoute
import com.example.ui.navigation.OfferZoneRoute
import com.example.ui.navigation.PayWithFingerprintRoute
import com.example.ui.navigation.ProfileRoute
import com.example.ui.navigation.QrScannerRoute
import com.example.ui.navigation.RechargeHubRoute
import com.example.ui.navigation.SearchRoute
import com.example.ui.navigation.SelectPlanRoute
import com.example.ui.navigation.SelectProviderRoute
import com.example.ui.navigation.SendMoneyHubRoute
import com.example.ui.navigation.ToMobileRoute
import com.example.ui.navigation.TravelHubRoute
import com.example.ui.navigation.TravelRoute
import com.example.ui.screens.AddBankScreen
import com.example.ui.screens.AlertsScreen
import com.example.ui.screens.AppStoreScreen
import com.example.ui.screens.BrandVouchersScreen
import com.example.ui.screens.CheckBalanceScreen
import com.example.ui.screens.ContactChatPayScreen
import com.example.ui.screens.CreditCardsScreen
import com.example.ui.screens.DeviceVerifyScreen
import com.example.ui.screens.FdAndRdHubScreen
import com.example.ui.screens.GenericServiceScreen
import com.example.ui.screens.GoldSavingsScreen
import com.example.ui.screens.GooglePlayScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.InsuranceHubScreen
import com.example.ui.screens.InsuranceScreen
import com.example.ui.screens.LoansScreen
import com.example.ui.screens.LoginGateScreen
import com.example.ui.screens.MobileRechargeScreen
import com.example.ui.screens.MutualFundsHubScreen
import com.example.ui.screens.OfferZoneScreen
import com.example.ui.screens.PayWithFingerprintScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QrScannerScreen
import com.example.ui.screens.RechargeHubScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SelectPlanScreen
import com.example.ui.screens.SelectProviderScreen
import com.example.ui.screens.SendMoneyHubScreen
import com.example.ui.screens.ToMobileScreen
import com.example.ui.screens.TravelHubScreen
import com.example.ui.screens.TravelScreen
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.PhonePayyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PhonePayyTheme {
                var isLoggedIn by rememberSaveable { mutableStateOf(false) }
                AnimatedContent(
                    targetState = isLoggedIn,
                    transitionSpec = { fadeIn(tween(320)) togetherWith fadeOut(tween(240)) },
                    label = "login_gate",
                ) { unlocked ->
                    if (unlocked) {
                        PhonePayyApp(onLogout = { isLoggedIn = false })
                    } else {
                        LoginGateScreen(onLoginSuccess = { isLoggedIn = true })
                    }
                }
            }
        }
    }
}

@Composable
fun PhonePayyApp(
    vm: MainViewModel = viewModel(),
    onLogout: () -> Unit = {},
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val destination = backStackEntry?.destination

    val profile by vm.profile.collectAsStateWithLifecycle()
    val banks by vm.banks.collectAsStateWithLifecycle()
    val contacts by vm.contacts.collectAsStateWithLifecycle()
    val transactions by vm.transactions.collectAsStateWithLifecycle()
    val redeemCodes by vm.redeemCodes.collectAsStateWithLifecycle()
    val alerts by vm.alerts.collectAsStateWithLifecycle()
    val paymentFlow by vm.paymentFlow.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    var showHomeQrDialog by remember { mutableStateOf(false) }
    var homeBannerIndex by remember { mutableStateOf(0) }
    var homeScrollTrigger by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        vm.toastMessage.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    val activeBottomTab: BottomTab? = when {
        destination?.hasRoute(HomeRoute::class) == true -> BottomTab.HOME
        destination?.hasRoute(SearchRoute::class) == true -> BottomTab.SEARCH
        destination?.hasRoute(AlertsRoute::class) == true -> BottomTab.ALERTS
        destination?.hasRoute(HistoryRoute::class) == true -> BottomTab.HISTORY
        else -> null
    }
    val unreadAlerts = remember(alerts) { alerts.count { !it.isRead } }

    val onHelp: () -> Unit = {
        vm.emitToast("PhonePayy 24×7 Support • Instant UPI help ready")
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (activeBottomTab != null) {
                PhonePayyBottomBar(
                    activeTab = activeBottomTab,
                    unreadAlerts = unreadAlerts,
                    onSelectTab = { tab ->
                        if (tab == BottomTab.HOME) {
                            homeBannerIndex += 1
                            homeScrollTrigger += 1
                        }
                        val target: Any = when (tab) {
                            BottomTab.HOME -> HomeRoute
                            BottomTab.SEARCH -> SearchRoute
                            BottomTab.ALERTS -> AlertsRoute
                            BottomTab.HISTORY -> HistoryRoute
                        }
                        if (tab != activeBottomTab) {
                            navController.navigate(target) {
                                popUpTo(HomeRoute) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    onScanQr = { navController.navigate(QrScannerRoute) },
                )
            }
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = if (activeBottomTab != null) innerPadding.calculateBottomPadding() else 0.dp),
        ) {
            NavHost(
                navController = navController,
                startDestination = HomeRoute,
                enterTransition = {
                    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(240)) + fadeIn(tween(220))
                },
                exitTransition = {
                    fadeOut(tween(180))
                },
                popEnterTransition = {
                    fadeIn(tween(220))
                },
                popExitTransition = {
                    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(240)) + fadeOut(tween(180))
                },
            ) {
                composable<HomeRoute>(
                    enterTransition = { fadeIn(tween(200)) },
                    exitTransition = { fadeOut(tween(180)) },
                ) {
                    HomeScreen(
                        profile = profile,
                        banks = banks,
                        heroBannerIndex = homeBannerIndex,
                        scrollToTopTrigger = homeScrollTrigger,
                        onProfileClick = { navController.navigate(ProfileRoute) },
                        onHelpClick = onHelp,
                        onToMobile = { navController.navigate(ToMobileRoute) },
                        onToBankSelf = { navController.navigate(SendMoneyHubRoute) },
                        onWallet = { navController.navigate(CheckBalanceRoute) },
                        onCheckBalance = { navController.navigate(CheckBalanceRoute) },
                        onAddBank = { navController.navigate(AddBankRoute) },
                        onMobileRecharge = { navController.navigate(MobileRechargeRoute) },
                        onRechargeHub = { navController.navigate(RechargeHubRoute) },
                        onGooglePlay = { navController.navigate(GooglePlayRoute) },
                        onGoldSavings = { metal, mode -> navController.navigate(GoldSavingsRoute(metal, mode)) },
                        onLoans = { type -> navController.navigate(LoansRoute(type)) },
                        onCreditCard = { id -> navController.navigate(CreditCardsRoute(id)) },
                        onTravel = { mode -> navController.navigate(TravelRoute(mode)) },
                        onInsurance = { type -> navController.navigate(InsuranceRoute(type)) },
                        onBrandVouchers = { navController.navigate(BrandVouchersRoute) },
                        onOfferZone = { navController.navigate(OfferZoneRoute) },
                        onGenericService = { title, cat, amt ->
                            navController.navigate(GenericServiceRoute(title, cat, amt))
                        },
                        onActivateUpiLite = {
                            if (!profile.upiLiteActivated) vm.activateUpiLite()
                            else navController.navigate(CheckBalanceRoute)
                        },
                        onShowMyQr = { showHomeQrDialog = true },
                        onMutualFundsHub = { navController.navigate(MutualFundsRoute) },
                        onFdRdHub = { navController.navigate(FdRdHubRoute) },
                        onTravelHub = { navController.navigate(TravelHubRoute) },
                        onInsuranceHub = { navController.navigate(InsuranceHubRoute) },
                    )
                }

                composable<SearchRoute>(
                    enterTransition = { fadeIn(tween(200)) },
                    exitTransition = { fadeOut(tween(180)) },
                ) {
                    SearchScreen(
                        onHelp = onHelp,
                        onMobileRecharge = { navController.navigate(MobileRechargeRoute) },
                        onGooglePlay = { navController.navigate(GooglePlayRoute) },
                        onLoans = { type -> navController.navigate(LoansRoute(type)) },
                        onAddBank = { navController.navigate(AddBankRoute) },
                        onCheckBalance = { navController.navigate(CheckBalanceRoute) },
                        onToMobile = { navController.navigate(ToMobileRoute) },
                        onTravel = { mode -> navController.navigate(TravelRoute(mode)) },
                        onCreditCards = { navController.navigate(CreditCardsRoute("axis_neo")) },
                        onGoldSavings = { navController.navigate(GoldSavingsRoute("GOLD", "BUY")) },
                    )
                }

                composable<AlertsRoute>(
                    enterTransition = { fadeIn(tween(200)) },
                    exitTransition = { fadeOut(tween(180)) },
                ) {
                    AlertsScreen(
                        alerts = alerts,
                        onHelp = onHelp,
                        onMarkAllRead = { vm.markAllAlertsRead() },
                        onOpenOffers = { navController.navigate(GooglePlayRoute) },
                    )
                }

                composable<HistoryRoute>(
                    enterTransition = { fadeIn(tween(200)) },
                    exitTransition = { fadeOut(tween(180)) },
                ) {
                    HistoryScreen(
                        transactions = transactions,
                        onHelp = onHelp,
                        onSendAgain = { tx ->
                            vm.startPayment(
                                PaymentRequest(
                                    title = "Pay ${tx.recipientName}",
                                    subtitle = tx.subtitle,
                                    category = tx.category,
                                    recipientName = tx.recipientName,
                                    recipientUpi = tx.recipientUpi,
                                    initialAmount = tx.amount,
                                    amountEditable = true,
                                ),
                            )
                        },
                    )
                }

                composable<QrScannerRoute> {
                    QrScannerScreen(
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onQrDecoded = { payload ->
                            navController.popBackStack()
                            vm.startPayment(
                                PaymentRequest(
                                    title = "Pay via QR",
                                    subtitle = payload.note ?: "UPI QR Payment",
                                    category = "TRANSFER",
                                    recipientName = payload.payeeName,
                                    recipientUpi = payload.upiId,
                                    initialAmount = payload.amount,
                                    amountEditable = true,
                                ),
                            )
                        },
                    )
                }

                composable<ProfileRoute> {
                    ProfileScreen(
                        profile = profile,
                        banks = banks,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onAddBank = { navController.navigate(AddBankRoute) },
                        onCreditCards = { cardId -> navController.navigate(CreditCardsRoute(cardId)) },
                        onGooglePlay = { navController.navigate(GooglePlayRoute) },
                        onOpenFingerprint = { navController.navigate(PayWithFingerprintRoute) },
                        onOpenWallet = { navController.navigate(CheckBalanceRoute) },
                        onLogout = {
                            vm.emitToast("Logged out • Your key is saved for quick login")
                            onLogout()
                        },
                        onSaveProfile = { name, mobile, handle, customPrefix, photoUri ->
                            vm.updateProfile(name, mobile, handle, customPrefix, photoUri)
                        },
                        onPickUserPhoto = { uri -> vm.updateUserPhoto(uri) },
                        onToggleFingerprint = { vm.toggleFingerprint(it) },
                        onToggleShake = { vm.toggleShakeToScan(it) },
                        onShowMessage = { vm.emitToast(it) },
                    )
                }

                composable<ToMobileRoute> {
                    ToMobileScreen(
                        profile = profile,
                        contacts = contacts,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onOpenContactPay = { mobile, name, upi ->
                            vm.ensureContact(mobile, name, upi) {
                                navController.navigate(ContactPayRoute(mobile, name, upi))
                            }
                        },
                        onOwnContactError = {
                            vm.emitToast("Can not perform this action with own contact")
                        },
                    )
                }

                composable<ContactPayRoute> { entry ->
                    val route = entry.toRoute<ContactPayRoute>()
                    val contactFlow = remember(route.mobileNumber) { vm.observeContact(route.mobileNumber) }
                    val contactDb by contactFlow.collectAsStateWithLifecycle(initialValue = null)
                    val contact = contactDb ?: ContactEntity(
                        mobileNumber = route.mobileNumber,
                        displayName = route.displayName.ifBlank { UpiUtils.resolveVerifiedName(route.mobileNumber) },
                        bankVerifiedName = UpiUtils.resolveVerifiedName(route.mobileNumber),
                        upiId = route.upiId.ifBlank { "${route.mobileNumber}@ybl" },
                        avatarColorHex = UpiUtils.pickAvatarColor(route.mobileNumber),
                    )
                    val txFlow = remember(contact.upiId, contact.mobileNumber) {
                        vm.observeTransactionsForRecipient(contact.upiId, contact.mobileNumber)
                    }
                    val contactTxs by txFlow.collectAsStateWithLifecycle(initialValue = emptyList())

                    ContactChatPayScreen(
                        contact = contact,
                        transactions = contactTxs,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onUpdateContact = { newName, photoUri ->
                            vm.updateContactProfile(contact.mobileNumber, newName, photoUri)
                        },
                        onPersistImage = { uri, cb -> vm.persistPickedImage(uri, "contact_${contact.mobileNumber}", cb) },
                        onStartPayment = { req -> vm.startPayment(req) },
                    )
                }

                composable<SendMoneyHubRoute> {
                    SendMoneyHubScreen(
                        banks = banks,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onAddBank = { navController.navigate(AddBankRoute) },
                        onStartPayment = { vm.startPayment(it) },
                    )
                }

                composable<AddBankRoute> {
                    AddBankScreen(
                        initialMobile = profile.mobileNumber,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onLinkBank = { bankItem, done -> vm.linkBank(bankItem, done) },
                        onBankLinkedDone = { navController.popBackStack() },
                    )
                }

                composable<CheckBalanceRoute> {
                    CheckBalanceScreen(
                        profile = profile,
                        banks = banks,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onAddBank = { navController.navigate(AddBankRoute) },
                        onDeviceVerify = { navController.navigate(DeviceVerifyRoute) },
                        onCreditCard = { navController.navigate(CreditCardsRoute("phonepayy_sbi")) },
                        onGoldSavings = { navController.navigate(GoldSavingsRoute("GOLD", "BUY")) },
                        onGooglePlay = { navController.navigate(GooglePlayRoute) },
                        onMobileRecharge = { navController.navigate(MobileRechargeRoute) },
                        onActivateWallet = { vm.activateWallet() },
                        onTopUpWallet = { vm.topUpWallet(it) },
                        onActivateUpiLite = { vm.activateUpiLite() },
                        onUpdateBankBalance = { id, newBal -> vm.updateBankBalance(id, newBal) },
                        onRemoveBank = { vm.removeBank(it) },
                    )
                }

                composable<RechargeHubRoute> {
                    RechargeHubScreen(
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onMobileRecharge = { navController.navigate(MobileRechargeRoute) },
                        onGooglePlay = { navController.navigate(GooglePlayRoute) },
                        onAppStore = { navController.navigate(AppStoreRoute) },
                        onOpenProviders = { navController.navigate(SelectProviderRoute()) },
                        onBrandVouchers = { navController.navigate(BrandVouchersRoute) },
                        onGenericService = { title, cat, amt ->
                            navController.navigate(GenericServiceRoute(title, cat, amt))
                        },
                    )
                }

                composable<MobileRechargeRoute> {
                    MobileRechargeScreen(
                        profile = profile,
                        contacts = contacts,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onSelectNumber = { num -> navController.navigate(SelectPlanRoute(num)) },
                    )
                }

                composable<SelectPlanRoute> { entry ->
                    val route = entry.toRoute<SelectPlanRoute>()
                    SelectPlanScreen(
                        mobileNumber = route.mobileNumber,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onStartPayment = { vm.startPayment(it) },
                    )
                }

                composable<GooglePlayRoute> {
                    GooglePlayScreen(
                        redeemCodes = redeemCodes,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onStartPayment = { vm.startPayment(it) },
                        onMarkRedeemClicked = { vm.markRedeemClicked(it) },
                    )
                }

                composable<AppStoreRoute> {
                    AppStoreScreen(
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onStartPayment = { vm.startPayment(it) },
                    )
                }

                composable<GoldSavingsRoute> { entry ->
                    val route = entry.toRoute<GoldSavingsRoute>()
                    GoldSavingsScreen(
                        initialMetal = route.initialMetal,
                        initialMode = route.mode,
                        profile = profile,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onStartPayment = { vm.startPayment(it) },
                    )
                }

                composable<LoansRoute> { entry ->
                    val route = entry.toRoute<LoansRoute>()
                    LoansScreen(
                        initialType = route.initialType,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onShowMessage = { vm.emitToast(it) },
                    )
                }

                composable<CreditCardsRoute> { entry ->
                    val route = entry.toRoute<CreditCardsRoute>()
                    CreditCardsScreen(
                        selectedCardId = route.selectedCardId,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onShowMessage = { vm.emitToast(it) },
                    )
                }

                composable<TravelRoute> { entry ->
                    val route = entry.toRoute<TravelRoute>()
                    TravelScreen(
                        initialMode = route.mode,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onShowMessage = { vm.emitToast(it) },
                        onStartPayment = { vm.startPayment(it) },
                    )
                }

                composable<InsuranceRoute> { entry ->
                    val route = entry.toRoute<InsuranceRoute>()
                    InsuranceScreen(
                        initialType = route.initialType,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onStartPayment = { vm.startPayment(it) },
                        onShowMessage = { vm.emitToast(it) },
                    )
                }

                composable<BrandVouchersRoute> {
                    BrandVouchersScreen(
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onStartPayment = { vm.startPayment(it) },
                    )
                }

                composable<OfferZoneRoute> {
                    OfferZoneScreen(
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onShowMessage = { vm.emitToast(it) },
                    )
                }

                composable<DeviceVerifyRoute> {
                    DeviceVerifyScreen(
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onVerifiedDone = {
                            vm.emitToast("Device verified for PhonePayy UPI!")
                            navController.popBackStack()
                        },
                    )
                }

                composable<PayWithFingerprintRoute> {
                    PayWithFingerprintScreen(
                        hasBank = banks.isNotEmpty(),
                        isEnabled = profile.fingerprintEnabled,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onAddBank = { navController.navigate(AddBankRoute) },
                        onEnableFingerprint = { enabled ->
                            vm.toggleFingerprint(enabled)
                            vm.emitToast(if (enabled) "Fingerprint Pay enabled!" else "Fingerprint Pay turned off")
                        },
                    )
                }

                composable<MutualFundsRoute> {
                    MutualFundsHubScreen(
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onLoansMf = { navController.navigate(LoansRoute("MF")) },
                        onGoldSavings = { metal, mode -> navController.navigate(GoldSavingsRoute(metal, mode)) },
                        onStartPayment = { vm.startPayment(it) },
                        onShowMessage = { vm.emitToast(it) },
                    )
                }

                composable<FdRdHubRoute> {
                    FdAndRdHubScreen(
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onStartPayment = { vm.startPayment(it) },
                        onShowMessage = { vm.emitToast(it) },
                    )
                }

                composable<TravelHubRoute> {
                    TravelHubScreen(
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onTravelMode = { mode -> navController.navigate(TravelRoute(mode)) },
                        onGenericService = { title, cat, amt ->
                            navController.navigate(GenericServiceRoute(title, cat, amt))
                        },
                        onShowMessage = { vm.emitToast(it) },
                    )
                }

                composable<InsuranceHubRoute> {
                    InsuranceHubScreen(
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onOpenInsuranceType = { type -> navController.navigate(InsuranceRoute(type)) },
                        onGenericService = { title, cat, amt ->
                            navController.navigate(GenericServiceRoute(title, cat, amt))
                        },
                        onShowMessage = { vm.emitToast(it) },
                    )
                }

                composable<SelectProviderRoute> { entry ->
                    val route = entry.toRoute<SelectProviderRoute>()
                    SelectProviderScreen(
                        initialQuery = route.initialQuery,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onSelectProvider = { title, cat, amt ->
                            navController.navigate(GenericServiceRoute(title, cat, amt))
                        },
                    )
                }

                composable<GenericServiceRoute> { entry ->
                    val route = entry.toRoute<GenericServiceRoute>()
                    GenericServiceScreen(
                        title = route.title,
                        category = route.category,
                        defaultAmount = route.defaultAmount,
                        onBack = { navController.popBackStack() },
                        onHelp = onHelp,
                        onStartPayment = { vm.startPayment(it) },
                    )
                }
            }
        }
    }

    // Global UPI Payment Flow Dialog (Pay -> Total Payable -> 6-digit PIN -> Orange Pill Processing -> Confetti Success -> Details)
    PaymentFlowOverlay(
        state = paymentFlow,
        banks = banks,
        onConfirmProceed = { amount, note, bankId -> vm.proceedToPin(amount, note, bankId) },
        onSubmitPin = { pin -> vm.submitPinAndPay(pin) },
        onAddBankClick = { navController.navigate(AddBankRoute) },
        onViewHistory = {
            navController.navigate(HistoryRoute) {
                popUpTo(HomeRoute) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        },
        onDismiss = { vm.dismissPaymentFlow() },
    )

    if (showHomeQrDialog) {
        val upiId = UpiUtils.generateUpiId(profile.mobileNumber, profile.displayName, profile.primaryUpiHandle, profile.customUpiPrefix)
        val upiUri = "upi://pay?pa=$upiId&pn=${Uri.encode(profile.displayName)}&cu=INR"
        Dialog(onDismissRequest = { showHomeQrDialog = false }) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                RealQrCodeCard(upiUri = upiUri, displayName = profile.displayName, upiId = upiId)
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = { showHomeQrDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                ) {
                    Text("Close")
                }
            }
        }
    }
}
