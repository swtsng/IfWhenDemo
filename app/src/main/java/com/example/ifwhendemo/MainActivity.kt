package com.example.ifwhendemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ifwhendemo.ui.theme.IfWhenDemoTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.material3.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            IfWhenDemoTheme {
                BranchingScreen()
            }
        }
    }
}

@Composable
fun BranchingScreen() {
    var symbol by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Определение растения")

        OutlinedTextField(
            value = symbol,
            onValueChange = {
                symbol = it
                result = ""
            },
            label = { Text("Введите букву") }
        )

        Button(
            onClick = {
                if (symbol.isBlank()) {
                    result = "Введите букву"
                } else {
                    result = when (symbol.trim().lowercase()) {
                        "d" -> "Это Дуб"
                        else -> "Неизвестное растение"
                    }
                }
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Проверить")
        }

        Text(
            text = result,
            modifier = Modifier.padding(top = 20.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BranchingScreenPreview() {
    IfWhenDemoTheme {
        BranchingScreen()
    }
}