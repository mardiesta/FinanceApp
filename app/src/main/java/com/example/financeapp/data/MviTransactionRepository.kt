package com.example.financeapp.data

import com.example.financeapp.domain.Transaction
import com.example.financeapp.domain.TransactionRepository
import com.example.financeapp.domain.TransactionType
import com.example.financeapp.domain.TransactionWriteException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class MviTransactionRepository(private val dao: TransactionDao) : TransactionRepository {
    override fun observeTransactions(): Flow<List<Transaction>> = dao.observeAll().map { entities ->
        entities.map { entity ->
            val rubles = entity.amountMinor / MINOR_UNITS
            require(rubles in 1..Int.MAX_VALUE.toLong()) { "Invalid stored transaction amount" }
            Transaction(entity.id, rubles.toInt(), TransactionType.valueOf(entity.type), entity.description)
        }
    }

    @Suppress("TooGenericExceptionCaught")
    override suspend fun add(transaction: Transaction) {
        try {
            dao.insert(
                TransactionEntity(
                    description = transaction.description,
                    amountMinor = transaction.amount.toLong() * MINOR_UNITS,
                    type = transaction.type.name,
                    occurredAt = System.currentTimeMillis(),
                    categoryId = null,
                ),
            )
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            throw TransactionWriteException(exception)
        }
    }
}
