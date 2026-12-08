import java.util.Arrays;
import java.util.List;

public class ParallelStream {
    public static void main(String[] args) {
        // Learning about the Sequential Stream
    //    List<Integer> numbers =
    //             Arrays.asList(10, 20, 30, 40, 50);

    //     numbers.stream()
    //            .forEach(num -> {

    //                System.out.println(
    //                    num + " : " +
    //                    Thread.currentThread().getName()
    //                );

    //            });



    //Parallel Stream
    // List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
    // numbers.parallelStream()
    //        .forEach(num ->{
    //         System.out.println(num + " : " + Thread.currentThread().getName());
    //        }); 



    //Stateless Operation
    // List<Integer> numbers =
    //     Arrays.asList(10, 20, 30, 40, 50);

    //     numbers.stream()
    //    .map(n -> n * 2)
    //    .forEach(System.out::println);



       //Stateful Operation
       List<Integer> numbers =
        Arrays.asList(10, 20, 10, 30, 20, 40);

       numbers.stream()
       .distinct()
       .forEach(System.out::println);
    }
}
