package com.codebar.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CalculatorService Tests with Mockito")
class CalculatorServiceTest {

    @Mock
    private Calculator calculator;

    @InjectMocks
    private CalculatorService calculatorService;

    @BeforeEach
    void setUp() {
        // Mockito annotations will initialize mocks automatically
        // Additional setup can be done here if needed
    }

    // TODO: Write test for calculateTotal with mocked Calculator
    @Test
    @DisplayName("Should calculate total of multiple numbers")
    void testCalculateTotal() {
        // Given
        // Use when(calculator.add(...)).thenReturn(...) to mock behavior

        // When

        // Then
        // Use verify(calculator).add(...) to verify interactions
    }

    // TODO: Write test for calculateTotal with empty array
    @Test
    @DisplayName("Should return 0 for empty array")
    void testCalculateTotalEmptyArray() {
        // Given

        // When

        // Then
    }

    // TODO: Write test for calculateAverage
    @Test
    @DisplayName("Should calculate average of numbers")
    void testCalculateAverage() {
        // Given
        // Mock the calculator methods that will be used

        // When

        // Then
    }

    // TODO: Write test for multiplyAll
    @Test
    @DisplayName("Should multiply all numbers")
    void testMultiplyAll() {
        // Given
        // Mock calculator.multiply() method

        // When

        // Then
    }

    // TODO: Write test to verify Calculator is called correct number of times
    @Test
    @DisplayName("Should call calculator add method correct number of times")
    void testCalculatorInteractions() {
        // Given

        // When

        // Then
        // Use verify(calculator, times(n)).add(...) to verify number of calls
    }
}
