package com.example.corzo.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = viewModel()
) {
    val displayText by viewModel.displayText.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Display
            Text(
                text = displayText,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(
                        Color(0xFF2C2C2C),
                        RoundedCornerShape(12.dp)
                    )
                    .padding(24.dp),
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.End,
                maxLines = 2
            )

            // Botones
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Fila 1: C, DEL, /, *
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CalculatorButton("C", Color(0xFFFF6B6B), Modifier.weight(1f)) {
                        viewModel.onClearClick()
                    }
                    CalculatorButton("DEL", Color(0xFFFF6B6B), Modifier.weight(1f)) {
                        viewModel.onDeleteClick()
                    }
                    CalculatorButton("/", Color(0xFFFFA500), Modifier.weight(1f)) {
                        viewModel.onOperationClick("/")
                    }
                    CalculatorButton("*", Color(0xFFFFA500), Modifier.weight(1f)) {
                        viewModel.onOperationClick("*")
                    }
                }

                // Fila 2: 7, 8, 9, -
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CalculatorButton("7", Color(0xFF4A4A4A), Modifier.weight(1f)) {
                        viewModel.onNumberClick("7")
                    }
                    CalculatorButton("8", Color(0xFF4A4A4A), Modifier.weight(1f)) {
                        viewModel.onNumberClick("8")
                    }
                    CalculatorButton("9", Color(0xFF4A4A4A), Modifier.weight(1f)) {
                        viewModel.onNumberClick("9")
                    }
                    CalculatorButton("-", Color(0xFFFFA500), Modifier.weight(1f)) {
                        viewModel.onOperationClick("-")
                    }
                }

                // Fila 3: 4, 5, 6, +
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CalculatorButton("4", Color(0xFF4A4A4A), Modifier.weight(1f)) {
                        viewModel.onNumberClick("4")
                    }
                    CalculatorButton("5", Color(0xFF4A4A4A), Modifier.weight(1f)) {
                        viewModel.onNumberClick("5")
                    }
                    CalculatorButton("6", Color(0xFF4A4A4A), Modifier.weight(1f)) {
                        viewModel.onNumberClick("6")
                    }
                    CalculatorButton("+", Color(0xFFFFA500), Modifier.weight(1f)) {
                        viewModel.onOperationClick("+")
                    }
                }

                // Fila 4: 1, 2, 3, =
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CalculatorButton("1", Color(0xFF4A4A4A), Modifier.weight(1f)) {
                        viewModel.onNumberClick("1")
                    }
                    CalculatorButton("2", Color(0xFF4A4A4A), Modifier.weight(1f)) {
                        viewModel.onNumberClick("2")
                    }
                    CalculatorButton("3", Color(0xFF4A4A4A), Modifier.weight(1f)) {
                        viewModel.onNumberClick("3")
                    }
                    CalculatorButton("=", Color(0xFF4CAF50), Modifier.weight(1f)) {
                        viewModel.onEqualsClick()
                    }
                }

                // Fila 5: 0, .
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CalculatorButton("0", Color(0xFF4A4A4A), Modifier.weight(2f)) {
                        viewModel.onNumberClick("0")
                    }
                    CalculatorButton(".", Color(0xFF4A4A4A), Modifier.weight(1f)) {
                        viewModel.onDecimalClick()
                    }
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(70.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = text,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}