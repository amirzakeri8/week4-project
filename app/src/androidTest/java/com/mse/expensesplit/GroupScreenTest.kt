package com.mse.expensesplit

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mse.expensesplit.data.Expense
import com.mse.expensesplit.data.GroupStore
import com.mse.expensesplit.ui.screens.GroupScreen
import com.mse.expensesplit.ui.theme.ExpenseSplitTheme
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GroupScreenTest {

    @get:Rule
    val rule = createComposeRule()

    @Before
    fun setUp() {
        GroupStore.clear()
    }

    @Test
    fun saveIncompleteExpense_showsFieldErrorsAndKeepsReceiptEmpty() {
        val group = GroupStore.createGroup("Trip")
        GroupStore.addMember(group.id, "Sara")

        rule.setContent { ExpenseSplitTheme { GroupScreen(group.id) } }

        rule.onNodeWithTag("saveExpense").performScrollTo().performClick()

        rule.onNodeWithTag("titleError").performScrollTo().assertIsDisplayed()
        rule.onNodeWithTag("amountError").performScrollTo().assertIsDisplayed()
        rule.onNodeWithTag("payerError").performScrollTo().assertIsDisplayed()
        rule.onNodeWithTag("participantsError").performScrollTo().assertIsDisplayed()
        rule.onNodeWithTag("receiptEmpty").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun removeExpenseButton_removesExpenseFromReceipt() {
        val group = GroupStore.createGroup("Trip")
        val sara = GroupStore.addMember(group.id, "Sara")
        val ali = GroupStore.addMember(group.id, "Ali")
        GroupStore.addExpense(
            group.id,
            Expense(
                title = "Taxi",
                amount = 90000L,
                paidById = sara.id,
                participantIds = listOf(sara.id, ali.id)
            )
        )

        rule.setContent { ExpenseSplitTheme { GroupScreen(group.id) } }

        rule.onNodeWithTag("removeExpense_Taxi").performScrollTo().performClick()

        rule.onNodeWithTag("receiptEmpty").performScrollTo().assertIsDisplayed()
        assertTrue(GroupStore.groupById(group.id)!!.expenses.isEmpty())
    }
}