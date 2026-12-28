package com.mse.expensesplit.data

data class ExpenseErrors(
    val title: String? = null,
    val amount: String? = null,
    val payer: String? = null,
    val participants: String? = null
)

object ExpenseValidator {
    private val plainDigitsRegex = Regex("^\\d+$")
    private val commaGroupedRegex = Regex("^\\d{1,3}(,\\d{3})*$")

    fun parseAmount(amountText: String): Long? {
        val trimmed = amountText.trim()
        if (!plainDigitsRegex.matches(trimmed) && !commaGroupedRegex.matches(trimmed)) {
            return null
        }
        return trimmed.replace(",", "").toLongOrNull()
    }

    fun validate(
        title: String,
        amountText: String,
        payerId: String?,
        participantIds: List<String>,
        members: List<Member>
    ): ExpenseErrors {
        val amount = parseAmount(amountText)
        val memberIds = members.map { it.id }.toSet()
        val validParticipants = participantIds.filter { it in memberIds }.distinct()

        return ExpenseErrors(
            title = if (title.isBlank()) "Enter a title" else null,
            amount = if (amount == null || amount <= 0L) "Enter a positive whole-toman amount" else null,
            payer = if (payerId == null || payerId !in memberIds) "Choose a payer from the group" else null,
            participants = if (validParticipants.isEmpty()) "Choose at least one participant from the group" else null
        )
    }
}