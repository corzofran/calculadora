package com.example.corzo.presentation

class CalculatorModel {

    fun calculate(num1: Double, num2: Double, operation: String): Double {
        return when (operation) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "*" -> num1 * num2
            "/" -> {
                if (num2 == 0.0) {
                    throw ArithmeticException("División por cero")
                }
                num1 / num2
            }
            else -> throw IllegalArgumentException("Operación no válida")
        }
    }

    fun isValidNumber(input: String): Boolean {
        return input.toDoubleOrNull() != null
    }
}