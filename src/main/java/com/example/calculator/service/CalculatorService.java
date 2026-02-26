package com.example.calculator.service;

import java.util.List;

public interface CalculatorService {

    double add(List<Double> numbers);

    double subtract(List<Double> numbers);

    double multiply(double a, double b);

    double divide(double a, double b);

    double power(double base, double exponent);

    double squareRoot(double number);

    double modulus(double a, double b);
}