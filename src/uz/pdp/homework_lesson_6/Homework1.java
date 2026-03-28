package uz.pdp.homework_lesson_6;

import java.math.BigInteger;

public class Homework1 {
    static void main() {

        IO.print("Enter first number: ");
        double firstNumber = Double.parseDouble(IO.readln());

        IO.print("Enter second number: ");
        double secondNumber = Double.parseDouble(IO.readln());

        forCalculator(firstNumber, secondNumber);
    }

    public static void forCalculator(double firstNumber, double secondNumber) {

        IO.print("""
                Which operation do you wanna use?
                \s
                1 -> '+'
                2 -> '-'
                3 -> '/'
                4 -> '*'
                \s
                >>""");

        int command = Integer.parseInt(IO.readln());

        switch (command) {
            case 1 -> IO.println("Result: " + add(firstNumber, secondNumber));
            case 2 -> IO.println("Result: " + subtract(firstNumber, secondNumber));
            case 3 -> IO.println("Result: " + divide(firstNumber, secondNumber));
            case 4 -> IO.println("Result: " + multiply(firstNumber, secondNumber));
        }
    }

    private static BigInteger multiply(double a, double b) {
        return BigInteger.valueOf((long) ((long) a * b));
    }

    private static BigInteger divide(double a, double b) {
        return BigInteger.valueOf((long) (a / b));
    }

    private static BigInteger subtract(double a, double b) {
        return BigInteger.valueOf((long) (a - b));
    }

    private static BigInteger add(double a, double b) {
        return BigInteger.valueOf((long) (a + b));
    }
}
