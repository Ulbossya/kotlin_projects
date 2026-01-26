package com.example.firstproject.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.firstproject.model.UiState
import com.example.firstproject.viewmodel.MainViewModel
import androidx.compose.runtime.livedata.observeAsState


class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DiscountCalculatorApp(viewModel)
        }
    }
}

@Composable
fun DiscountCalculatorApp(viewModel: MainViewModel) {
    var amount by remember { mutableStateOf("") }
    var discount by remember { mutableStateOf("") }

    // LiveData бақылау Compose ішінде
    val uiState by viewModel.state.observeAsState(UiState())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Сумма (₸)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = discount,
            onValueChange = { discount = it },
            label = { Text("Скидка (%)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.calculate(amount, discount) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Рассчитать")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Қате және нәтиже
        if (uiState.errorText.isNotEmpty()) {
            Text(text = uiState.errorText, color = MaterialTheme.colorScheme.error)
        } else if (uiState.resultText.isNotEmpty()) {
            Text(text = uiState.resultText, color = MaterialTheme.colorScheme.onBackground)
        }
    }
}
