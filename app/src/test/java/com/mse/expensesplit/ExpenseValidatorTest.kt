package com.mse.expensesplit

import com.mse.expensesplit.data.ExpenseValidator
import com.mse.expensesplit.data.Member
import com.mse.expensesplit.ui.screens.validateExpenseForm
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExpenseValidatorTest {
    private val sara = Member(id = "sara", name = "Sara")
    private val members = listOf(sara)

    @Test
    fun validate_zeroAmount_returnsAmountError() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "0",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(errors.amount)
    }

    @Test
    fun validate_noParticipants_returnsError() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "90000",
            payerId = sara.id, participantIds = emptyList(),
            members = members
        )
        assertNotNull(errors.participants)
    }

    @Test
    fun validate_commaFormattedAmount_isAccepted() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "90,000",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        assertNull(errors.amount)
        assertTrue(validateExpenseForm("Taxi", "1,250,000", sara.id, setOf(sara.id), members).isValid)
    }

    @Test
    fun validate_malformedCommaAmount_returnsAmountError() {
        val doubleComma = ExpenseValidator.validate(
            title = "Taxi", amountText = "90,,000",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        val leadingComma = ExpenseValidator.validate(
            title = "Taxi", amountText = ",500",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(doubleComma.amount)
        assertNotNull(leadingComma.amount)
    }
}