package com.example.calculator.ui;

import com.example.calculator.exception.InvalidOperatorException;
import com.example.calculator.service.CalculatorService;
import com.example.calculator.service.CalculatorServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ConsoleCalculator {

    private final CalculatorService calculatorService;
    private final Scanner scanner;

    public ConsoleCalculator() {
        this.calculatorService = new CalculatorServiceImpl();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        while (running) {
            try {
                System.out.println("Enter expression (example: 5 + 4 + 3): ");
                String input = scanner.nextLine();

                double result = evaluate(input);
                System.out.println("Result: " + result);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("Do you want to continue? (yes/no)");
            running = scanner.nextLine().equalsIgnoreCase("yes");
        }

        System.out.println("Calculator exited.");
    }

    private double evaluate(String input) {

        if (input.contains("+")) {
            List<Double> numbers = parseMultipleOperands(input, "\\+");
            return calculatorService.add(numbers);
        } else if (input.contains("-")) {
            List<Double> numbers = parseMultipleOperands(input, "-");
            return calculatorService.subtract(numbers);
        } else if (input.contains("*")) {
            String[] parts = input.split("\\*");
            return calculatorService.multiply(parse(parts[0]), parse(parts[1]));
        } else if (input.contains("/")) {
            String[] parts = input.split("/");
            return calculatorService.divide(parse(parts[0]), parse(parts[1]));
        } else if (input.contains("^")) {
            String[] parts = input.split("\\^");
            return calculatorService.power(parse(parts[0]), parse(parts[1]));
        } else if (input.startsWith("sqrt")) {
            double number = parse(input.replace("sqrt", "").trim());
            return calculatorService.squareRoot(number);
        } else if (input.contains("%")) {
            String[] parts = input.split("%");
            return calculatorService.modulus(parse(parts[0]), parse(parts[1]));
        }

        throw new InvalidOperatorException("Invalid operator.");
    }

    private List<Double> parseMultipleOperands(String input, String operator) {
        return Arrays.stream(input.split(operator))
                .map(String::trim)
                .map(this::parse)
                .collect(Collectors.toList());
    }

    private double parse(String value) {
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number: " + value);
        }
    }
}