package com.example.corzo.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CalculatorViewModel : ViewModel() {

    private val model = CalculatorModel()

    private val _displayText = MutableStateFlow("0")
    val displayText: StateFlow<String> = _displayText.asStateFlow()

    private var firstNumber = ""
    private var secondNumber = ""
    private var currentOperation = ""
    private var isNewOperation = true

    fun onNumberClick(number: String) {
        if (isNewOperation) {
            _displayText.value = number
            isNewOperation = false
        } else {
            if (_displayText.value == "0") {
                _displayText.value = number
            } else {
                _displayText.value += number
            }
        }
    }

    fun onOperationClick(operation: String) {
        if (firstNumber.isNotEmpty() && !isNewOperation) {
            calculateResult()
        }

        firstNumber = _displayText.value
        currentOperation = operation
        isNewOperation = true
    }

    fun onEqualsClick() {
        calculateResult()
    }

    private fun calculateResult() {
        if (firstNumber.isEmpty() || currentOperation.isEmpty()) return

        secondNumber = _displayText.value

        try {
            val num1 = firstNumber.toDouble()
            val num2 = secondNumber.toDouble()
            val result = model.calculate(num1, num2, currentOperation)

            _displayText.value = if (result % 1.0 == 0.0) {
                result.toInt().toString()
            } else {
                String.format("%.2f", result)
            }

            firstNumber = _displayText.value
            secondNumber = ""
            currentOperation = ""
            isNewOperation = true

        } catch (e: ArithmeticException) {
            _displayText.value = "Error"
            clear()
        } catch (e: Exception) {
            _displayText.value = "Error"
            clear()
        }
    }

    fun onClearClick() {
        clear()
    }

    fun onDecimalClick() {
        if (!_displayText.value.contains(".")) {
            _displayText.value += "."
            isNewOperation = false
        }
    }

    fun onDeleteClick() {
        if (_displayText.value.length > 1) {
            _displayText.value = _displayText.value.dropLast(1)
        } else {
            _displayText.value = "0"
            isNewOperation = true
        }
    }

    private fun clear() {
        _displayText.value = "0"
        firstNumber = ""
        secondNumber = ""
        currentOperation = ""
        isNewOperation = true
    }
}