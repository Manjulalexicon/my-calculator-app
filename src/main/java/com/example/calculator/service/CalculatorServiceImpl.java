package com.example.calculator.service;

import com.example.calculator.exception.DivisionByZeroException;

import java.util.List;

public class CalculatorServiceImpl implements CalculatorService {

    @Override
    public double add(List<Double> numbers) {
        return numbers.stream()
                .mapToDouble(Double::doubleValue)
                .sum();
    }

    @Override
    public double subtract(List<Double> numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }

        double result = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            result -= numbers.get(i);
        }
        return result;
    }

    @Override
    public double multiply(double a, double b) {
        return a * b;
    }

    @Override
    public double divide(double a, double b) {
        if (b == 0) {
            throw new DivisionByZeroException("Division by zero is not allowed.");
        }
        return a / b;
    }

    @Override
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    @Override
    public double squareRoot(double number) {
        if (number < 0) {
            throw new IllegalArgumentException("Cannot calculate square root of negative number.");
        }
        return Math.sqrt(number);
    }

    @Override
    public double modulus(double a, double b) {
        return a % b;
    }
}