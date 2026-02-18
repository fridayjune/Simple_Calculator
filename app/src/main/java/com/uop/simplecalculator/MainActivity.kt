package com.uop.simplecalculator

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.uop.simplecalculator.databinding.ActivityMainBinding

/**
 * Main Activity - Entry point of the Simple Calculator app.
 * Handles user input, creates Calculator object, and displays results.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupOperationDropdown()
        setupCalculateButton()
    }

    /**
     * Setup the operation dropdown with the four arithmetic operations.
     */
    private fun setupOperationDropdown() {
        val operations = resources.getStringArray(R.array.operation_options)
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, operations)
        binding.actvOperation.setAdapter(adapter)
    }

    /**
     * Setup the Calculate button click listener.
     */
    private fun setupCalculateButton() {
        binding.btnCalculate.setOnClickListener {
            calculate()
        }
    }

    /**
     * Main calculation method - validates input, creates Calculator object,
     * calls performOperation(), and displays the result.
     */
    private fun calculate() {
        // Clear previous errors
        clearErrors()

        // Get input values
        val operand1Str = binding.etOperand1.text.toString().trim()
        val operand2Str = binding.etOperand2.text.toString().trim()
        val operationStr = binding.actvOperation.text.toString().trim()

        // Validate inputs
        if (!validateInputs(operand1Str, operand2Str, operationStr)) {
            return
        }

        // Parse operands
        val operand1 = operand1Str.toDoubleOrNull()
        val operand2 = operand2Str.toDoubleOrNull()

        // Check for invalid number format
        if (operand1 == null) {
            binding.tilOperand1.error = getString(R.string.error_invalid_number)
            return
        }
        if (operand2 == null) {
            binding.tilOperand2.error = getString(R.string.error_invalid_number)
            return
        }

        // Map the selected operation string to the Operations enum
        val operation = parseOperation(operationStr)
        if (operation == null) {
            binding.tilOperation.error = getString(R.string.error_select_operation)
            return
        }

        // Create Calculator object using OOP (constructor initializes operands)
        val calculator = Calculator(operand1, operand2)

        // Perform the operation and handle errors
        try {
            val result = calculator.performOperation(operation)
            displayResult(calculator, operation, result)
        } catch (e: ArithmeticException) {
            binding.tvResult.text = getString(R.string.error_divide_by_zero)
            Toast.makeText(this, e.message, Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Validate that all required inputs are provided.
     */
    private fun validateInputs(
        operand1: String,
        operand2: String,
        operation: String
    ): Boolean {
        var isValid = true

        if (operand1.isEmpty()) {
            binding.tilOperand1.error = getString(R.string.error_empty_operand)
            isValid = false
        }

        if (operand2.isEmpty()) {
            binding.tilOperand2.error = getString(R.string.error_empty_operand)
            isValid = false
        }

        if (operation.isEmpty()) {
            binding.tilOperation.error = getString(R.string.error_select_operation)
            isValid = false
        }

        return isValid
    }

    /**
     * Parse the operation string to the Operations enum.
     */
    private fun parseOperation(operationStr: String): Operations? {
        return when (operationStr) {
            "Add (+)" -> Operations.ADD
            "Subtract (−)" -> Operations.SUBTRACT
            "Multiply (×)" -> Operations.MULTIPLY
            "Divide (÷)" -> Operations.DIVIDE
            else -> null
        }
    }

    /**
     * Display the calculation result with a formatted expression.
     */
    private fun displayResult(calculator: Calculator, operation: Operations, result: Double) {
        val operatorSymbol = when (operation) {
            Operations.ADD -> "+"
            Operations.SUBTRACT -> "−"
            Operations.MULTIPLY -> "×"
            Operations.DIVIDE -> "÷"
        }

        // Format result: show integer if whole number, otherwise 2 decimal places
        val formattedResult = if (result == result.toLong().toDouble()) {
            result.toLong().toString()
        } else {
            String.format("%.2f", result)
        }

        val expression = "${formatNumber(calculator.operand1)} $operatorSymbol ${formatNumber(calculator.operand2)} = $formattedResult"
        binding.tvResult.text = expression
    }

    /**
     * Format a number: show as integer if whole number, otherwise 2 decimal places.
     */
    private fun formatNumber(value: Double): String {
        return if (value == value.toLong().toDouble()) {
            value.toLong().toString()
        } else {
            String.format("%.2f", value)
        }
    }

    /**
     * Clear all error messages from input fields.
     */
    private fun clearErrors() {
        binding.tilOperand1.error = null
        binding.tilOperand2.error = null
        binding.tilOperation.error = null
    }
}
