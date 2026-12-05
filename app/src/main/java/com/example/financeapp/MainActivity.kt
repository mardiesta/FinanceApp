package com.example.financeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.example.financeapp.data.DatabaseProvider

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinanceAppTheme {
                FinanceNavigation(DatabaseProvider.repository(applicationContext))
            }
        }
    }
}

@Composable
@Suppress("FunctionNaming")
internal fun FinanceAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(content = content)
}
