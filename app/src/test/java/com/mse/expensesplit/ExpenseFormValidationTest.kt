package com.mse.expensesplit

import com.mse.expensesplit.data.ExpenseValidator
import com.mse.expensesplit.data.Member
import com.mse.expensesplit.ui.screens.validateExpenseForm
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExpenseFormValidationTest {
    private val sara = Member(id = "sara", name = "Sara")
    private val members = listOf(sara)

    @Test
    fun validateExpenseForm_trimmedAmount_isValid() {
        val errors = validateExpenseForm(
            title = "Taxi",
            amountText = " 90000 ",
            payerId = sara.id,
            participantIds = setOf(sara.id),
            members = members
        )
        assertTrue(errors.isValid)
    }

    @Test
    fun validateExpenseForm_matchesExpenseValidatorMessages() {
        val formErrors = validateExpenseForm(
            title = "",
            amountText = "0",
            payerId = null,
            participantIds = emptySet(),
            members = members
        )
        val validatorErrors = ExpenseValidator.validate(
            title = "",
            amountText = "0",
            payerId = null,
            participantIds = emptyList(),
            members = members
        )
        assertEquals(validatorErrors.title, formErrors.title)
        assertEquals(validatorErrors.amount, formErrors.amount)
        assertEquals(validatorErrors.payer, formErrors.payer)
        assertEquals(validatorErrors.participants, formErrors.participants)
    }
}