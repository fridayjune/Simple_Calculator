package com.uop.simplecalculator

/**
 * Enum class representing the four basic arithmetic operations.
 */
enum class Operations {
    ADD,
    SUBTRACT,
    MULTIPLY,
    DIVIDE
}

/**
 * Calculator class that demonstrates OOP principles.
 *
 * @property operand1 The first operand for the calculation
 * @property operand2 The second operand for the calculation
 */
class Calculator(val operand1: Double, val operand2: Double) {

    /**
     * Performs the specified arithmetic operation on operand1 and operand2.
     *
     * @param operation The operation to perform (ADD, SUBTRACT, MULTIPLY, DIVIDE)
     * @return The result of the calculation
     * @throws ArithmeticException if division by zero is attempted
     */
    fun performOperation(operation: Operations): Double {
        return when (operation) {
            Operations.ADD -> operand1 + operand2
            Operations.SUBTRACT -> operand1 - operand2
            Operations.MULTIPLY -> operand1 * operand2
            Operations.DIVIDE -> {
                if (operand2 == 0.0) {
                    throw ArithmeticException("Cannot divide by zero")
                }
                operand1 / operand2
            }
        }
    }
}
