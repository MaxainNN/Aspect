package ru.liga.service;

public class CalculatorService {

    public double calculate(double a, double b, String operation) {
        System.out.println("Operation: " + operation);

        String op = operation.toLowerCase();

        switch (op) {
            case "add":
                return a + b;
            case "subtract":
                return a - b;
            case "multiply":
                return a * b;
            case "divide":
                return divide(a, b);
            default:
                throw new IllegalArgumentException("Unknown operation: " + operation);
        }
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero!");
        }
        return a / b;
    }
}
