package com.example.model

enum class Currency(val symbol: String, val code: String, val rateToUsd: Double) {
  BOB(symbol = "Bs", code = "BOB", rateToUsd = 0.145),
  USD(symbol = "$", code = "USD", rateToUsd = 1.0)
}

enum class TransactionType {
  ALL, INFLOW, OUTFLOW, INVESTMENT, YIELD
}

enum class TransactionStatus(val label: String) {
  COMPLETED("Acreditado"),
  PENDING("Procesando"),
  YIELD("Rendimiento")
}

data class TransactionItem(
  val id: String,
  val title: String,
  val category: String,
  val counterparty: String,
  val amountBob: Double,
  val type: TransactionType,
  val status: TransactionStatus,
  val date: String,
  val avatarUrl: String? = null,
  val isPositive: Boolean = false
)

data class ContactItem(
  val id: String,
  val name: String,
  val bank: String,
  val accountOrPhone: String,
  val avatarUrl: String
)

data class VirtualCard(
  val id: String,
  val cardNumber: String,
  val holderName: String,
  val expiry: String,
  val cvv: String,
  val isFrozen: Boolean = false,
  val dailyLimitBob: Double = 5000.0,
  val spentTodayBob: Double = 840.0
)

data class SavingsVault(
  val id: String,
  val name: String,
  val description: String,
  val apyPercentage: Double,
  val balanceBob: Double,
  val targetBob: Double,
  val accentEmerald: Boolean = true
)

data class ChartDataPoint(
  val label: String,
  val valueBob: Double
)

enum class TimeFrame(val label: String) {
  DAY_1("1D"),
  WEEK_1("1S"),
  MONTH_1("1M"),
  YEAR_1("1A"),
  ALL("TODO")
}
