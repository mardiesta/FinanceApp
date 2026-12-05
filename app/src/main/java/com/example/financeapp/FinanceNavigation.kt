package com.example.financeapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.financeapp.domain.TransactionRepository
import com.example.financeapp.ui.editor.EditorScreen
import com.example.financeapp.ui.editor.EditorStatus
import com.example.financeapp.ui.editor.EditorViewModel
import com.example.financeapp.ui.history.HistoryIntent
import com.example.financeapp.ui.history.HistoryScreen
import com.example.financeapp.ui.history.HistoryViewModel

@Composable
@Suppress("FunctionNaming")
internal fun FinanceNavigation(repository: TransactionRepository) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "history") {
        composable("history") {
            val vm: HistoryViewModel = viewModel(
                factory = viewModelFactory { initializer { HistoryViewModel(repository) } },
            )
            val state by vm.state.collectAsStateWithLifecycle()
            HistoryScreen(
                state = state,
                onRetry = { vm.onIntent(HistoryIntent.Retry) },
                onAdd = { navController.navigate("editor") },
            )
        }
        composable("editor") {
            val vm: EditorViewModel = viewModel(
                factory = viewModelFactory { initializer { EditorViewModel(repository) } },
            )
            val state by vm.state.collectAsStateWithLifecycle()
            LaunchedEffect(state.status) {
                if (state.status == EditorStatus.SAVED) navController.popBackStack()
            }
            EditorScreen(state, vm::onIntent, onBack = { navController.popBackStack() })
        }
    }
}
