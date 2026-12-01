import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;
import java.util.function.Function;
//package javaAdvance;

//generate random number
public class LambdaSupplier {
    public static void main(String[] args) {
        Supplier<Integer> randomNumber = () -> new Random().nextInt(100);
        System.out.println(randomNumber.get());

        //print current date and time
        Supplier<LocalDateTime> currentDateTime = () -> LocalDateTime.now();
        System.out.println(currentDateTime.get());


        //type -1 refernce to a static method
        Function<String, Integer> convert = Integer::parseInt;
        System.out.println(convert.apply("100"));


        // sort String
        List<String> names = Arrays.asList("Rahul", "Amit", "Priya", "Vikas");
        names.sort(String::compareToIgnoreCase);
        System.out.println(names);
    }
}
