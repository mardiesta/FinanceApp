package com.example.financeapp.ui.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.financeapp.domain.Transaction
import com.example.financeapp.domain.TransactionRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

internal sealed interface HistoryState {
    data object Loading : HistoryState
    data class Ready(val transactions: List<Transaction>, val balance: Long) : HistoryState
    data object LoadFailed : HistoryState
}

internal sealed interface HistoryIntent {
    data object Retry : HistoryIntent
}

internal class HistoryViewModel(private val repository: TransactionRepository) : ViewModel() {
    private val mutableState = MutableStateFlow<HistoryState>(HistoryState.Loading)
    val state = mutableState.asStateFlow()
    private var subscription: Job? = null

    init {
        observe()
    }

    fun onIntent(intent: HistoryIntent) {
        when (intent) {
            HistoryIntent.Retry -> observe()
        }
    }

    @Suppress("TooGenericExceptionCaught", "SwallowedException")
    private fun observe() {
        subscription?.cancel()
        mutableState.value = HistoryState.Loading
        subscription = viewModelScope.launch {
            try {
                repository.observeTransactions().collect { transactions ->
                    mutableState.value = HistoryState.Ready(transactions, transactions.sumOf(Transaction::signedAmount))
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                mutableState.value = HistoryState.LoadFailed
            }
        }
    }
}
