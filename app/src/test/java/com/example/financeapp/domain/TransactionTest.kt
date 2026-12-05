package com.example.financeapp.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class TransactionTest {
    @Test
    fun balance_usesLongBeforeSumming() {
        val transactions = listOf(
            Transaction(amount = Int.MAX_VALUE, type = TransactionType.INCOME, description = "One"),
            Transaction(amount = Int.MAX_VALUE, type = TransactionType.INCOME, description = "Two"),
            Transaction(amount = 1, type = TransactionType.EXPENSE, description = "Expense"),
        )
        assertEquals(4_294_967_293L, transactions.sumOf(Transaction::signedAmount))
    }
}
