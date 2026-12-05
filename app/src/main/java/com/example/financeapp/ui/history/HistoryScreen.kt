package com.example.financeapp.ui.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.financeapp.R

@Composable
@Suppress("FunctionNaming")
internal fun HistoryScreen(state: HistoryState, onRetry: () -> Unit, onAdd: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(stringResource(R.string.history_title), style = MaterialTheme.typography.headlineMedium)
        when (state) {
            HistoryState.Loading -> Text(stringResource(R.string.transaction_loading))

            HistoryState.LoadFailed -> {
                Text(stringResource(R.string.load_failed))
                Button(onClick = onRetry) { Text(stringResource(R.string.async_retry)) }
            }

            is HistoryState.Ready -> {
                Text(stringResource(R.string.balance, state.balance), style = MaterialTheme.typography.headlineSmall)
                Button(onClick = onAdd) { Text(stringResource(R.string.add_transaction_button)) }
                if (state.transactions.isEmpty()) Text(stringResource(R.string.history_empty))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(state.transactions, key = { it.id }) { transaction ->
                        Text(stringResource(R.string.history_item, transaction.description, transaction.signedAmount))
                    }
                }
            }
        }
    }
}
