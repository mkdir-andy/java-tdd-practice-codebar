package com.codebar.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Tests")
class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // TODO: Write test for adding two positive numbers
    @Test
    @DisplayName("Should add two positive numbers")
    void testAddPositiveNumbers() {
        // Given
        int a = 5;
        int b = 10;
        // When
        int result = calculator.add(a, b);
        // Then
        assertEquals(15, result, "5 + 10 should equal 15");
    }

    // TODO: Write test for adding negative numbers
    @Test
    @DisplayName("Should add negative numbers")
    void testAddNegativeNumbers() {
        // Given

        // When

        // Then
    }

    // TODO: Write test for subtracting two numbers
    @Test
    @DisplayName("Should subtract two numbers")
    void testSubtract() {
        // Given

        // When

        // Then
    }

    // TODO: Write test for multiplying two numbers
    @Test
    @DisplayName("Should multiply two numbers")
    void testMultiply() {
        // Given

        // When

        // Then
    }

    // TODO: Write test for multiplying by zero
    @Test
    @DisplayName("Should return zero when multiplying by zero")
    void testMultiplyByZero() {
        // Given

        // When

        // Then
    }

    // TODO: Write test for dividing two numbers
    @Test
    @DisplayName("Should divide two numbers")
    void testDivide() {
        // Given

        // When

        // Then
    }

    // TODO: Write test for division by zero (should throw exception or handle appropriately)
    @Test
    @DisplayName("Should handle division by zero")
    void testDivideByZero() {
        // Given

        // When & Then
        // Use assertThrows for exception testing
    }
}
