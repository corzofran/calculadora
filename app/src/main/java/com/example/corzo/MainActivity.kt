package com.example.corzo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.corzo.presentation.CalculatorScreen
import com.example.corzo.ui.theme.CorzoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CorzoTheme {
                CalculatorScreen()
            }
        }
    }
}