package ru.liga;

import ru.liga.model.Employee;
import ru.liga.service.CalculatorService;

public class Main {
    public static void main(String[] args) {
        CalculatorService calculator = new CalculatorService();

        System.out.println("CalculatorService actions:");

        try {
            double result1 = calculator.calculate(10, 5, "add");
            System.out.println("Result: " + result1);

            double result2 = calculator.calculate(20, 4, "divide");
            System.out.println("Result: " + result2);

            double result3 = calculator.calculate(10, 0, "divide");
            System.out.println("Result: " + result3);

        } catch (Exception e) {
            System.out.println("Catch exception: " + e.getMessage());
        }

        System.out.println("\nEmployee actions:");
        Employee emp1 = new Employee();
        System.out.println("Emp 1: " + emp1.getName());
        Employee emp2 = new Employee("Maxim", 18);
        System.out.println("Emp 2: " + emp2.getName());
    }
}