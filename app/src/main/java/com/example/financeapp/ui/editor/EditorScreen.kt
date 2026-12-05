package com.example.financeapp.ui.editor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.financeapp.R
import com.example.financeapp.domain.TransactionType

@Composable
@Suppress("FunctionNaming", "LongMethod")
internal fun EditorScreen(state: EditorState, onIntent: (EditorIntent) -> Unit, onBack: () -> Unit) {
    val editing = state.status != EditorStatus.SAVING && state.status != EditorStatus.SAVED
    Column(
        modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing)
            .verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        TextButton(onClick = onBack, enabled = editing) { Text(stringResource(R.string.settings_back)) }
        Text(stringResource(R.string.add_transaction_button), style = MaterialTheme.typography.headlineMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = state.type == TransactionType.INCOME,
                onClick = { onIntent(EditorIntent.TypeChanged(TransactionType.INCOME)) },
                enabled = editing,
                label = { Text(stringResource(R.string.type_income)) },
            )
            FilterChip(
                selected = state.type == TransactionType.EXPENSE,
                onClick = { onIntent(EditorIntent.TypeChanged(TransactionType.EXPENSE)) },
                enabled = editing,
                label = { Text(stringResource(R.string.type_expense)) },
            )
        }
        OutlinedTextField(
            value = state.amount,
            onValueChange = { onIntent(EditorIntent.AmountChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            enabled = editing,
            label = { Text(stringResource(R.string.transaction_amount)) },
            isError = state.amountError,
            supportingText = if (state.amountError) ({ Text(stringResource(R.string.amount_error)) }) else null,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
        )
        OutlinedTextField(
            value = state.description,
            onValueChange = { onIntent(EditorIntent.DescriptionChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            enabled = editing,
            label = { Text(stringResource(R.string.transaction_description)) },
            isError = state.descriptionError,
            supportingText = if (state.descriptionError) {
                { Text(stringResource(R.string.description_error)) }
            } else {
                null
            },
            singleLine = true,
        )
        if (state.status == EditorStatus.SAVE_FAILED) {
            Text(stringResource(R.string.save_failed), color = MaterialTheme.colorScheme.error)
        }
        Button(onClick = { onIntent(EditorIntent.Save) }, enabled = editing, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.save))
        }
    }
}
