package com.example.splitmate.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.splitmate.viewmodel.SplitViewModel

@Composable
fun InputScreen(
    viewModel: SplitViewModel,
    onCalculateClick: (String) -> Unit
) {
    val total by viewModel.currentTotal.collectAsState()
    val people by viewModel.currentPeople.collectAsState()
    val isValid by derivedStateOf {
        val totalValue = total.toDoubleOrNull() ?: 0.0
        val peopleValue = people.toIntOrNull() ?: 0
        totalValue > 0 && peopleValue > 0
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Введите данные",
            fontSize = 24.sp,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        OutlinedTextField(
            value = total,
            onValueChange = viewModel::setTotal,
            label = { Text("Total (сумма счёта)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            )
        )
        
        OutlinedTextField(
            value = people,
            onValueChange = viewModel::setPeople,
            label = { Text("People (кол-во людей)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        Button(
            onClick = {
                val calcId = viewModel.calculate()
                if (calcId.isNotEmpty()) {
                    onCalculateClick(calcId)
                }
            },
            enabled = isValid,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "Calculate",
                fontSize = 18.sp
            )
        }
    }
}
