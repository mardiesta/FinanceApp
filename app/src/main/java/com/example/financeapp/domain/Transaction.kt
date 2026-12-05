package com.example.financeapp.domain

internal enum class TransactionType { INCOME, EXPENSE }

internal data class Transaction(
    val id: Long = 0,
    val amount: Int,
    val type: TransactionType,
    val description: String,
) {
    val signedAmount: Long
        get() = if (type == TransactionType.INCOME) amount.toLong() else -amount.toLong()
}
