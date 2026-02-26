package com.example.calculator;

import com.example.calculator.ui.ConsoleCalculator;
import com.example.calculator.ui.SwingCalculator;

public class CalculatorApplication {

    public static void main(String[] args) {

        if (args.length > 0 && args[0].equalsIgnoreCase("gui")) {
            new SwingCalculator();
        } else {
            new ConsoleCalculator().start();
        }
    }
}