package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.model.Currency
import com.example.viewmodel.WealthViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Liquid Aurora", appName)
  }

  @Test
  fun `wealth viewmodel currency toggle and transfer test`() {
    val viewModel = WealthViewModel()
    assertEquals(Currency.BOB, viewModel.uiState.value.currency)

    // Toggle currency to USD
    viewModel.toggleCurrency()
    assertEquals(Currency.USD, viewModel.uiState.value.currency)

    // Toggle back to BOB
    viewModel.toggleCurrency()
    assertEquals(Currency.BOB, viewModel.uiState.value.currency)

    // Test card freeze toggle
    assertFalse(viewModel.uiState.value.virtualCard.isFrozen)
    viewModel.toggleCardFreeze()
    assertTrue(viewModel.uiState.value.virtualCard.isFrozen)
    viewModel.toggleCardFreeze()
    assertFalse(viewModel.uiState.value.virtualCard.isFrozen)

    // Test send money
    val initialBalance = viewModel.uiState.value.liquidBalanceBob
    val success = viewModel.sendMoney(
      contact = null,
      recipientName = "Test User",
      amountInput = 500.0,
      concept = "Test Payment"
    )
    assertTrue(success)
    assertEquals(initialBalance - 500.0, viewModel.uiState.value.liquidBalanceBob, 0.01)

    // Test deposit to vault
    val vaultId = viewModel.uiState.value.vaults.first().id
    val vaultInitial = viewModel.uiState.value.vaults.first().balanceBob
    val depositSuccess = viewModel.depositToVault(vaultId, 200.0)
    assertTrue(depositSuccess)
    assertEquals(vaultInitial + 200.0, viewModel.uiState.value.vaults.first().balanceBob, 0.01)
  }
}

