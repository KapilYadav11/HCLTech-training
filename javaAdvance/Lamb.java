import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
//package javaAdvance;

public class Lamb {
    public static void main(String[] args) {
        Function<Integer, Integer> square = n -> n * n;
        System.out.println(square.apply(8)); 

        System.out.println();

        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println(isEven.test(15));

        System.out.println();

        Consumer<Integer> printNum = n -> System.out.println( + n);
        printNum.accept(7);

        System.out.println();

        Supplier<Double> randomVal = () -> Math.random() * 10;
        System.out.println(randomVal.get());

    }
}
