package com.example.ui.navigation

import kotlinx.serialization.Serializable

@Serializable data object HomeRoute
@Serializable data object SearchRoute
@Serializable data object AlertsRoute
@Serializable data object HistoryRoute
@Serializable data object QrScannerRoute
@Serializable data object ProfileRoute
@Serializable data object ToMobileRoute
@Serializable data class ContactPayRoute(
    val mobileNumber: String,
    val displayName: String = "",
    val upiId: String = "",
)
@Serializable data object SendMoneyHubRoute
@Serializable data object AddBankRoute
@Serializable data object CheckBalanceRoute
@Serializable data object RechargeHubRoute
@Serializable data object MobileRechargeRoute
@Serializable data class SelectPlanRoute(val mobileNumber: String)
@Serializable data object GooglePlayRoute
@Serializable data object AppStoreRoute
@Serializable data class GoldSavingsRoute(val initialMetal: String = "GOLD", val mode: String = "DAILY")
@Serializable data class LoansRoute(val initialType: String = "PERSONAL")
@Serializable data class CreditCardsRoute(val selectedCardId: String = "axis_neo")
@Serializable data class TravelRoute(val mode: String = "FLIGHTS")
@Serializable data class InsuranceRoute(val initialType: String = "HEALTH")
@Serializable data object BrandVouchersRoute
@Serializable data object OfferZoneRoute
@Serializable data object DeviceVerifyRoute
@Serializable data object PayWithFingerprintRoute
@Serializable data object MutualFundsRoute
@Serializable data object FdRdHubRoute
@Serializable data object TravelHubRoute
@Serializable data object InsuranceHubRoute
@Serializable data class SelectProviderRoute(val initialQuery: String = "")
@Serializable data class GenericServiceRoute(val title: String, val category: String, val defaultAmount: Double = 499.0)
