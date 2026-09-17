package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.ChartDataPoint
import com.example.model.ContactItem
import com.example.model.Currency
import com.example.model.SavingsVault
import com.example.model.TimeFrame
import com.example.model.TransactionItem
import com.example.model.TransactionStatus
import com.example.model.TransactionType
import com.example.model.VirtualCard
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

data class WealthUiState(
  val currency: Currency = Currency.BOB,
  val totalWealthBob: Double = 284950.40,
  val liquidBalanceBob: Double = 148200.00,
  val monthlyYieldBob: Double = 18420.00,
  val monthlyYieldPercent: Double = 14.8,
  val vaultsBalanceBob: Double = 84500.00,
  val investmentsBalanceBob: Double = 52250.40,
  val selectedTimeFrame: TimeFrame = TimeFrame.MONTH_1,
  val selectedFilter: TransactionType = TransactionType.ALL,
  val transactions: List<TransactionItem> = emptyList(),
  val contacts: List<ContactItem> = emptyList(),
  val virtualCard: VirtualCard = VirtualCard(
    id = "card_aurora_01",
    cardNumber = "4532 •••• •••• 8920",
    holderName = "ADRIAN DAVID P S",
    expiry = "09/29",
    cvv = "742",
    isFrozen = false,
    dailyLimitBob = 8000.0,
    spentTodayBob = 1240.0
  ),
  val vaults: List<SavingsVault> = emptyList(),
  val chartData: List<ChartDataPoint> = emptyList(),
  val isTransferSuccess: Boolean = false,
  val lastTransferMessage: String? = null
)

class WealthViewModel : ViewModel() {

  private val _uiState = MutableStateFlow(WealthUiState())
  val uiState: StateFlow<WealthUiState> = _uiState.asStateFlow()

  private val decimalFormat: DecimalFormat = DecimalFormat("#,##0.00", DecimalFormatSymbols(Locale.US))

  init {
    loadInitialData()
    startLiveYieldSimulation()
  }

  private fun loadInitialData() {
    val initialContacts = listOf(
      ContactItem(
        id = "c1",
        name = "Sofia Rodriguez",
        bank = "Banco Unión",
        accountOrPhone = "+591 7123-4567",
        avatarUrl = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150&auto=format&fit=crop&q=80"
      ),
      ContactItem(
        id = "c2",
        name = "Carlos Méndez",
        bank = "BNB Neo",
        accountOrPhone = "+591 7234-5678",
        avatarUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=150&auto=format&fit=crop&q=80"
      ),
      ContactItem(
        id = "c3",
        name = "Lucía Fernández",
        bank = "Mercantil Santa Cruz",
        accountOrPhone = "+591 7345-6789",
        avatarUrl = "https://images.unsplash.com/photo-1517841905240-472988babdf9?w=150&auto=format&fit=crop&q=80"
      ),
      ContactItem(
        id = "c4",
        name = "Mateo Morales",
        bank = "Banco Bisa",
        accountOrPhone = "+591 7456-7890",
        avatarUrl = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=150&auto=format&fit=crop&q=80"
      ),
      ContactItem(
        id = "c5",
        name = "Elena Vargas",
        bank = "Banco Ganadero",
        accountOrPhone = "+591 7567-8901",
        avatarUrl = "https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=150&auto=format&fit=crop&q=80"
      )
    )

    val initialTransactions = listOf(
      TransactionItem(
        id = "tx1",
        title = "Rendimiento Bóveda Líquida",
        category = "Interés APY 6.2%",
        counterparty = "Bóveda Aurora",
        amountBob = 425.80,
        type = TransactionType.YIELD,
        status = TransactionStatus.YIELD,
        date = "Hoy, 10:45 AM",
        avatarUrl = "https://images.unsplash.com/photo-1621416894569-0f39ed31d247?w=120&auto=format&fit=crop&q=80",
        isPositive = true
      ),
      TransactionItem(
        id = "tx2",
        title = "Transferencia Recibida",
        category = "Depósito Inmediato",
        counterparty = "Carlos Méndez",
        amountBob = 3500.00,
        type = TransactionType.INFLOW,
        status = TransactionStatus.COMPLETED,
        date = "Ayer, 04:20 PM",
        avatarUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=120&auto=format&fit=crop&q=80",
        isPositive = true
      ),
      TransactionItem(
        id = "tx3",
        title = "Suscripción Cloud Workspace",
        category = "Software & Tech",
        counterparty = "Google Cloud",
        amountBob = 285.50,
        type = TransactionType.OUTFLOW,
        status = TransactionStatus.COMPLETED,
        date = "15 Sep, 02:15 PM",
        avatarUrl = "https://images.unsplash.com/photo-1579389083078-4e7018379f7e?w=120&auto=format&fit=crop&q=80",
        isPositive = false
      ),
      TransactionItem(
        id = "tx4",
        title = "Inversión Staking Ethereum",
        category = "Activos Digitales",
        counterparty = "Aurora Pool DeFi",
        amountBob = 12000.00,
        type = TransactionType.INVESTMENT,
        status = TransactionStatus.COMPLETED,
        date = "14 Sep, 11:30 AM",
        avatarUrl = "https://images.unsplash.com/photo-1622979135225-d2ba269bc1df?w=120&auto=format&fit=crop&q=80",
        isPositive = false
      ),
      TransactionItem(
        id = "tx5",
        title = "Envío a Sofia Rodriguez",
        category = "Transferencia QR",
        counterparty = "Banco Unión",
        amountBob = 750.00,
        type = TransactionType.OUTFLOW,
        status = TransactionStatus.COMPLETED,
        date = "12 Sep, 07:18 PM",
        avatarUrl = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=120&auto=format&fit=crop&q=80",
        isPositive = false
      ),
      TransactionItem(
        id = "tx6",
        title = "Aporte de Capital Proyecto",
        category = "Pago de Honorarios",
        counterparty = "Global Ventures Inc",
        amountBob = 15800.00,
        type = TransactionType.INFLOW,
        status = TransactionStatus.COMPLETED,
        date = "10 Sep, 09:00 AM",
        avatarUrl = "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=120&auto=format&fit=crop&q=80",
        isPositive = true
      )
    )

    val initialVaults = listOf(
      SavingsVault(
        id = "v1",
        name = "Bóveda Líquida Smart",
        description = "Retiro instantáneo sin penalizaciones",
        apyPercentage = 6.2,
        balanceBob = 52000.00,
        targetBob = 60000.00,
        accentEmerald = true
      ),
      SavingsVault(
        id = "v2",
        name = "Fondo de Libertad & Emergencia",
        description = "Interés compuesto diario garantizado",
        apyPercentage = 7.5,
        balanceBob = 32500.00,
        targetBob = 50000.00,
        accentEmerald = false
      ),
      SavingsVault(
        id = "v3",
        name = "Meta de Expansión Global",
        description = "Bloqueo trimestral de alto rendimiento",
        apyPercentage = 8.8,
        balanceBob = 12000.00,
        targetBob = 30000.00,
        accentEmerald = true
      )
    )

    _uiState.update {
      it.copy(
        contacts = initialContacts,
        transactions = initialTransactions,
        vaults = initialVaults,
        chartData = getChartPointsForTimeframe(TimeFrame.MONTH_1)
      )
    }
  }

  private fun startLiveYieldSimulation() {
    viewModelScope.launch {
      while (true) {
        delay(4000)
        _uiState.update { current ->
          val microYield = 0.08
          current.copy(
            totalWealthBob = current.totalWealthBob + microYield,
            liquidBalanceBob = current.liquidBalanceBob + microYield,
            monthlyYieldBob = current.monthlyYieldBob + microYield
          )
        }
      }
    }
  }

  fun toggleCurrency() {
    _uiState.update {
      val next = if (it.currency == Currency.BOB) Currency.USD else Currency.BOB
      it.copy(currency = next)
    }
  }

  fun formatAmount(amountBob: Double): String {
    val currency = _uiState.value.currency
    val converted = if (currency == Currency.USD) {
      amountBob * Currency.BOB.rateToUsd
    } else {
      amountBob
    }
    return decimalFormat.format(converted)
  }

  fun setTimeFrame(timeFrame: TimeFrame) {
    _uiState.update {
      it.copy(
        selectedTimeFrame = timeFrame,
        chartData = getChartPointsForTimeframe(timeFrame)
      )
    }
  }

  fun setTransactionFilter(filter: TransactionType) {
    _uiState.update { it.copy(selectedFilter = filter) }
  }

  fun toggleCardFreeze() {
    _uiState.update {
      val updatedCard = it.virtualCard.copy(isFrozen = !it.virtualCard.isFrozen)
      it.copy(virtualCard = updatedCard)
    }
  }

  fun updateCardLimit(newLimit: Double) {
    _uiState.update {
      it.copy(virtualCard = it.virtualCard.copy(dailyLimitBob = newLimit))
    }
  }

  fun sendMoney(
    contact: ContactItem?,
    recipientName: String,
    amountInput: Double,
    concept: String
  ): Boolean {
    if (amountInput <= 0) return false
    val amountBob = if (_uiState.value.currency == Currency.USD) {
      amountInput / Currency.BOB.rateToUsd
    } else {
      amountInput
    }

    if (_uiState.value.liquidBalanceBob < amountBob) {
      return false
    }

    val finalName = contact?.name ?: recipientName.ifBlank { "Transferencia Inmediata" }
    val finalAvatar = contact?.avatarUrl ?: "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=120&auto=format&fit=crop&q=80"

    val newTx = TransactionItem(
      id = "tx_${System.currentTimeMillis()}",
      title = "Envío a $finalName",
      category = concept.ifBlank { "Transferencia Aurora Direct" },
      counterparty = contact?.bank ?: "Red Neo Aurora",
      amountBob = amountBob,
      type = TransactionType.OUTFLOW,
      status = TransactionStatus.COMPLETED,
      date = "Hoy, hace un momento",
      avatarUrl = finalAvatar,
      isPositive = false
    )

    _uiState.update { current ->
      current.copy(
        totalWealthBob = current.totalWealthBob - amountBob,
        liquidBalanceBob = current.liquidBalanceBob - amountBob,
        transactions = listOf(newTx) + current.transactions,
        isTransferSuccess = true,
        lastTransferMessage = "Transferencia de ${formatAmount(amountBob)} enviada con éxito a $finalName"
      )
    }
    return true
  }

  fun depositToVault(vaultId: String, amountInput: Double): Boolean {
    if (amountInput <= 0) return false
    val amountBob = if (_uiState.value.currency == Currency.USD) {
      amountInput / Currency.BOB.rateToUsd
    } else {
      amountInput
    }

    if (_uiState.value.liquidBalanceBob < amountBob) return false

    _uiState.update { current ->
      val updatedVaults = current.vaults.map { vault ->
        if (vault.id == vaultId) {
          vault.copy(balanceBob = vault.balanceBob + amountBob)
        } else vault
      }
      val targetVault = current.vaults.find { it.id == vaultId }

      val newTx = TransactionItem(
        id = "tx_vault_${System.currentTimeMillis()}",
        title = "Depósito en Bóveda",
        category = targetVault?.name ?: "Bóveda Inteligente",
        counterparty = "Reserva Alto Rendimiento",
        amountBob = amountBob,
        type = TransactionType.INVESTMENT,
        status = TransactionStatus.COMPLETED,
        date = "Hoy, hace un momento",
        avatarUrl = "https://images.unsplash.com/photo-1621416894569-0f39ed31d247?w=120&auto=format&fit=crop&q=80",
        isPositive = false
      )

      current.copy(
        liquidBalanceBob = current.liquidBalanceBob - amountBob,
        vaultsBalanceBob = current.vaultsBalanceBob + amountBob,
        vaults = updatedVaults,
        transactions = listOf(newTx) + current.transactions
      )
    }
    return true
  }

  fun clearTransferStatus() {
    _uiState.update { it.copy(isTransferSuccess = false, lastTransferMessage = null) }
  }

  private fun getChartPointsForTimeframe(timeFrame: TimeFrame): List<ChartDataPoint> {
    return when (timeFrame) {
      TimeFrame.DAY_1 -> listOf(
        ChartDataPoint("00:00", 283800.0),
        ChartDataPoint("04:00", 283920.0),
        ChartDataPoint("08:00", 284150.0),
        ChartDataPoint("12:00", 284600.0),
        ChartDataPoint("16:00", 284780.0),
        ChartDataPoint("20:00", 284950.4)
      )
      TimeFrame.WEEK_1 -> listOf(
        ChartDataPoint("Lun", 278500.0),
        ChartDataPoint("Mar", 280100.0),
        ChartDataPoint("Mie", 279800.0),
        ChartDataPoint("Jue", 282400.0),
        ChartDataPoint("Vie", 283200.0),
        ChartDataPoint("Sab", 284100.0),
        ChartDataPoint("Dom", 284950.4)
      )
      TimeFrame.MONTH_1 -> listOf(
        ChartDataPoint("Sem 1", 266530.0),
        ChartDataPoint("Sem 2", 271200.0),
        ChartDataPoint("Sem 3", 278900.0),
        ChartDataPoint("Sem 4", 284950.4)
      )
      TimeFrame.YEAR_1 -> listOf(
        ChartDataPoint("Ene", 210000.0),
        ChartDataPoint("Mar", 228000.0),
        ChartDataPoint("May", 242000.0),
        ChartDataPoint("Jul", 260000.0),
        ChartDataPoint("Sep", 284950.4)
      )
      TimeFrame.ALL -> listOf(
        ChartDataPoint("2023", 140000.0),
        ChartDataPoint("2024", 195000.0),
        ChartDataPoint("2025", 250000.0),
        ChartDataPoint("2026", 284950.4)
      )
    }
  }
}
