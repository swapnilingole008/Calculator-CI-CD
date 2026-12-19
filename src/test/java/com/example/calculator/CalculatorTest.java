package com.example.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void testAddition() {
        assertEquals(30, calculator.add(20, 10));
    }

    @Test
    void testSubtraction() {
        assertEquals(10, calculator.subtract(20, 10));
    }

    @Test
    void testMultiplication() {
        assertEquals(200, calculator.multiply(20, 10));
    }

    @Test
    void testDivision() {
        assertEquals(2.0, calculator.divide(20, 10));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(20, 0)
        );
    }
}
