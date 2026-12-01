import java.util.Arrays;
import java.util.List;
import  java.util.function.Predicate;
public class LambdaPredicate {
    public static void main(String[] args) {
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println(isEven.test(10));
        System.out.println(isEven.test(15));

        Predicate<Double> eligible = percentage -> percentage >= 60;
        System.out.println(eligible.test(75.5));
        System.out.println(eligible.test(67.0));

        Predicate<Integer> p1 = n -> n > 10;
        Predicate<Integer> p2 = n -> n % 2 == 0;
        Predicate<Integer> result = p1.and(p2);
        System.out.println(result.test(20));
        System.out.println(result.test(15));


        //find all even from list
        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35);
        Predicate<Integer> issEven = n -> n % 2 == 0;
        numbers.stream()
               .filter(issEven)
               .forEach(System.out::println);
    }
}
