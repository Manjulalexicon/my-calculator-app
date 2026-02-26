package com.example.calculator.ui;

import com.example.calculator.service.CalculatorServiceImpl;

import javax.swing.*;
import java.awt.*;

public class SwingCalculator {

    private final CalculatorServiceImpl service = new CalculatorServiceImpl();

    public SwingCalculator() {
        JFrame frame = new JFrame("Calculator");
        JTextField inputField = new JTextField();
        JButton calculateButton = new JButton("Calculate");
        JLabel resultLabel = new JLabel("Result: ");

        calculateButton.addActionListener(e -> {
            try {
                String input = inputField.getText();
                double result = service.add(
                        java.util.List.of(Double.parseDouble(input))
                );
                resultLabel.setText("Result: " + result);
            } catch (Exception ex) {
                resultLabel.setText("Error");
            }
        });

        frame.setLayout(new GridLayout(3, 1));
        frame.add(inputField);
        frame.add(calculateButton);
        frame.add(resultLabel);

        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}