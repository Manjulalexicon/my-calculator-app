package com.example.calculator.service;

import com.example.calculator.exception.DivisionByZeroException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    private final CalculatorService service = new CalculatorServiceImpl();

    @Test
    void testAddition() {
        assertEquals(12, service.add(List.of(5.0, 4.0, 3.0)));
    }

    @Test
    void testSubtraction() {
        assertEquals(-2, service.subtract(List.of(5.0, 4.0, 3.0)));
    }

    @Test
    void testMultiplication() {
        assertEquals(20, service.multiply(4, 5));
    }

    @Test
    void testDivision() {
        assertEquals(2, service.divide(10, 5));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(DivisionByZeroException.class,
                () -> service.divide(10, 0));
    }
}