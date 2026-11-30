import java.lang.;
package javaAdvance;

public class lambdaExp {

    public static void main(String[] args) {

        Calculator add = (a, b) -> a + b;
        Calculator subs = (a, b) -> a - b;
        Calculator mult = (a, b) -> a * b;

        System.out.println("Addition: " + add.calculate(10, 5));
        System.out.println("Multiplication: " + mult.calculate(10, 5));
        System.out.println("Subtraction: " + subs.calculate(10, 5));
    }
}

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}
