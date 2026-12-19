package com.example.calculator;

public class Main {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        int a = 20;
        int b = 10;

        System.out.println("Addition = " + calculator.add(a, b));

        System.out.println("Subtraction = " + calculator.subtract(a, b));

        System.out.println("Multiplication = " + calculator.multiply(a, b));

        System.out.println("Division = " + calculator.divide(a, b));
    }
}
