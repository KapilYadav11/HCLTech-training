import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

class Streamss {
    public static void main(String[] args) {
        // Traditional Approach
        // List<Integer> marks = Arrays.asList(45, 88, 95, 32, 55, 89);

        // List<Integer> result = marks.stream()
        //         .filter(mark -> mark > 60)
        //         .toList();

        // System.out.println(result);

        //Using the Stream
        // List<Integer> marks = Arrays.asList(45, 88, 95, 32, 55, 89);
        // List<Integer> result = marks.stream()
        //                              .filter(mark -> mark > 60)
        //                              .toList();
        // System.out.println(result);  
        
        
        //Stream pipeline
        // List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30);
        // List<Integer> result = numbers.stream()
        //                               .filter(n -> n > 15)
        //                               .map(n -> n * 2)
        //                               .sorted()
        //                               .toList();
        // System.out.println(result);
    
        // Creating Streams
        // 1. From a collection
        List<String> names = Arrays.asList("Amit", "Rahul", "Priya");
        names.stream()
             .forEach(System.out::println);
            
        System.out.println();     
        
        // 2. From an Array
        int[] numbers = {10, 20, 30, 40};
        Arrays.stream(numbers)
              .forEach(System.out::println);
        
        System.out.println();      

        // 3. Using Stream.of()
        Stream<String> language = Stream.of("Java", "Python", "C++");
        language.forEach(System.out::println);    
        
        System.out.println();

        // 4. Empty Stream
        long cnt = Stream.empty().count();

        System.out.println();

        // 5. Stream.builder()
        Stream.Builder<String> builder  = Stream.builder();
        builder.add("Java");
        builder.add("React");
        builder.add("Spring Boot");

        Stream<String> stream = builder.build();
        stream.forEach(System.out::println);

        System.out.println();

        // 6. Stream iterate
        Stream.iterate(2, n -> n + 2)
              .limit(5)
              .forEach(System.out::println);

        System.out.println();
        
        // 7. Stream Generate
        Stream.generate(() -> new Random().nextInt(20))
              .limit(5)
              .forEach(System.out::println);
          
        System.out.println();
        
        // 8. Parallel Stream
        List<Integer> values = Arrays.asList(1, 2, 3, 4);
        values.parallelStream()
              .forEach(System.out::println);
    }
}