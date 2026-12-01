import java.util.function.Function;
//package javaAdvance;

public class LambdaFunc {
    public static void main(String[] args) {
        Function<Integer, Integer> square = n -> n * n;
        System.out.println(square.apply(5));
        System.out.println(square.apply(10));

        // andThen()
        Function<Integer, Integer> multiply = n-> n * 2;
        Function<Integer, Integer> add = n -> n + 10;
        Function<Integer, Integer> result = multiply.andThen(add);
        Function<Integer, Integer> resultt = multiply.compose(add);
        System.out.println(result.apply(5));
        System.out.println(resultt.apply(5));
    }
}
