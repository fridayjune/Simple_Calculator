package com.uop.simplecalculator

import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        val calculator = Calculator(2.0, 3.0)
        assertEquals(5.0, calculator.performOperation(Operations.ADD), 0.001)
    }

    @Test
    fun subtraction_isCorrect() {
        val calculator = Calculator(10.0, 4.0)
        assertEquals(6.0, calculator.performOperation(Operations.SUBTRACT), 0.001)
    }

    @Test
    fun multiplication_isCorrect() {
        val calculator = Calculator(3.0, 7.0)
        assertEquals(21.0, calculator.performOperation(Operations.MULTIPLY), 0.001)
    }

    @Test
    fun division_isCorrect() {
        val calculator = Calculator(20.0, 4.0)
        assertEquals(5.0, calculator.performOperation(Operations.DIVIDE), 0.001)
    }

    @Test(expected = ArithmeticException::class)
    fun divisionByZero_throwsException() {
        val calculator = Calculator(10.0, 0.0)
        calculator.performOperation(Operations.DIVIDE)
    }
}
