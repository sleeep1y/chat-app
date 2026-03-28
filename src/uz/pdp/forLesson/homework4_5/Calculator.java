package uz.pdp.forLesson.homework4_5;

import java.util.concurrent.CompletableFuture;

public class Calculator {

    static void main() {

        IO.print("""
                Which operation do you wanna use?
                \s
                1.+(plus)
                2.-(minus)
                3.*(multiply)
                4./(divide)
                >>\s""");

        int commandForOperation = Integer.parseInt(IO.readln());

        switch (commandForOperation) {
            case 1 -> forPlus().thenAccept(result -> System.out.println("Result: " + result)).join();
            case 2 -> forMinus().thenAccept(result -> System.out.println("Result: " + result)).join();
            case 3 -> forMultiply().thenAccept(result -> System.out.println("Result: " + result)).join();
            case 4 -> forDivide().thenAccept(result -> System.out.println("Result: " + result)).join();
            default -> System.out.println("Enter valuable command!");
        }
    }

    private static CompletableFuture<Double> forDivide() {

        int num1 = Integer.parseInt(IO.readln("Enter first number: "));
        int num2 = Integer.parseInt(IO.readln("Enter second number: "));

        CompletableFuture<Double> future = CompletableFuture.supplyAsync(() -> (double) num1 / num2 );
        return future;
    }

    private static CompletableFuture<Double> forMultiply() {

        int num1 = Integer.parseInt(IO.readln("Enter first number: "));
        int num2 = Integer.parseInt(IO.readln("Enter second number: "));

        CompletableFuture<Double> future = CompletableFuture.supplyAsync(() -> (double) (num1 * num2));
        return future;
    }

    private static CompletableFuture<Double> forMinus() {

        int num1 = Integer.parseInt(IO.readln("Enter first number: "));
        int num2 = Integer.parseInt(IO.readln("Enter second number: "));

        CompletableFuture<Double> future = CompletableFuture.supplyAsync(() -> (double) Math.abs((num1) - num2));
        return future;
    }

    private static CompletableFuture<Double> forPlus() {

        int num1 = Integer.parseInt(IO.readln("Enter first number: "));
        int num2 = Integer.parseInt(IO.readln("Enter second number: "));

        CompletableFuture<Double> future = CompletableFuture.supplyAsync(() -> (double) (num1 + num2));
        return future;
    }
}
