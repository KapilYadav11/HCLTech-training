//package javaAdvance;

public class ThrowAndThrows {
    public static void main(String[] args) {
        int age = 15;
        if (age < 18) {
            throw new ArithmeticException("You are not eligible");
        }
        System.out.println("You are eligible");
    }
}
