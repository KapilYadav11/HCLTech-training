import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Random;
import java.util.stream.Collectors;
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
      //   List<String> names = Arrays.asList("Amit", "Rahul", "Priya");
      //   names.stream()
      //        .forEach(System.out::println);
            
      //   System.out.println();     
        
        // 2. From an Array
      //   int[] numbers = {10, 20, 30, 40};
      //   Arrays.stream(numbers)
      //         .forEach(System.out::println);
        
      //   System.out.println();      

        // 3. Using Stream.of()
      //   Stream<String> language = Stream.of("Java", "Python", "C++");
      //   language.forEach(System.out::println);    
        
      //   System.out.println();

        // 4. Empty Stream
      //   long cnt = Stream.empty().count();

      //   System.out.println();

        // 5. Stream.builder()
      //   Stream.Builder<String> builder  = Stream.builder();
      //   builder.add("Java");
      //   builder.add("React");
      //   builder.add("Spring Boot");

      //   Stream<String> stream = builder.build();
      //   stream.forEach(System.out::println);

      //   System.out.println();

        // 6. Stream iterate
      //   Stream.iterate(2, n -> n + 2)
      //         .limit(5)
      //         .forEach(System.out::println);

      //   System.out.println();
        
        // 7. Stream Generate
      //   Stream.generate(() -> new Random().nextInt(20))
      //         .limit(5)
      //         .forEach(System.out::println);
          
      //   System.out.println();
        
        // 8. Parallel Stream
      //   List<Integer> values = Arrays.asList(1, 2, 3, 4);
      //   values.parallelStream()
      //         .forEach(System.out::println);


      //Inermediate Operations

      // 1. filter() -> select elements or a conditoon
      // List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35);
      // List<Integer> even = numbers.stream()
      //                             .filter(n -> n % 2 == 0)
      //                             .toList();
      // System.out.println(even);
      
      // 2. map() - Transform element
      // List<String> names = Arrays.asList("amit", "rahul", "priya");
      // List<String> upper = names.stream()
      //                           .map(name -> name.toUpperCase())
      //                           .toList();
                                
      // System.out.println(upper);

      // 3. flatMap() -> Flatten nested loop
      // List<List<Integer>> nested = Arrays.asList(
      //       Arrays.asList(1, 2, 3),
      //       Arrays.asList(4, 5, 6),
      //       Arrays.asList(7, 8, 9)
      // );
      // List<Integer> flat = nested.stream()
      //                            .flatMap(list -> list.stream())
      //                            .toList();
      // System.out.println(flat);
      
      // 4. distinct() -> Remove duplicates
      // List<Integer> values = Arrays.asList(10, 20, 30, 10, 20);
      // List<Integer> removeDup = values.stream()
      //                                 .distinct()
      //                                 .toList();
      // System.out.println(removeDup); 
      
      
      // 5. sorted() - Sort Element
      // List<Integer> values = Arrays.asList(50, 20, 40, 10, 30);
      // List<Integer> sortVal = values.stream()
      //                               .sorted()
      //                               .toList();
      // List<Integer> sortVal2 = values.stream()
      //                                .sorted(Comparator.reverseOrder())
      //                                .toList();
      // System.out.println(sortVal);
      // System.out.println(sortVal2);





      List<Student> students = Arrays.asList(
            new Student(1, "Amit", "CSE", 85),
            new Student(2, "Rahul", "IT", 65),
            new Student(3, "Priya", "CSE", 95),
            new Student(4, "Neha", "ECE", 75),
            new Student(5, "Karan", "IT", 55),
            new Student(6, "Riya", "CSE", 90)
        );
 
        // 1. Students scoring above 75
        students.stream()
                .filter(s -> s.marks > 75)
                .forEach(System.out::println);
 
        // 2. Extract student names
        List<String> names = students.stream()
                .map(s -> s.name)
                .toList();
 
        // 3. Sort by marks, highest first
        students.stream()
                .sorted(Comparator.comparingInt(
                    (Student s) -> s.marks).reversed())
                .forEach(System.out::println);
 
        // 4. Highest marks
        OptionalInt highest = students.stream()
                .mapToInt(s -> s.marks)
                .max();
 
        // 5. Average marks
        double average = students.stream()
                .mapToInt(s -> s.marks)
                .average()
                .orElse(0);
 
        // 6. Group by department
        Map<String, List<Student>> grouped = students.stream()
                .collect(Collectors.groupingBy(s -> s.department));
 
        // 7. Count students in each department
        Map<String, Long> counts = students.stream()
                .collect(Collectors.groupingBy(
                    s -> s.department,
                    Collectors.counting()));
 
        // 8. Students who passed (40 or above)
        List<Student> passed = students.stream()
                .filter(s -> s.marks >= 40)
                .toList();
 
        // 9. Any student scoring above 95?
        boolean above95 = students.stream()
                .anyMatch(s -> s.marks > 95);
 
        System.out.println("Names: " + names);
        System.out.println("Highest: " + highest.orElse(-1));
        System.out.println("Average: " + average);
        System.out.println("Groups: " + grouped);
        System.out.println("Department counts: " + counts);
        System.out.println("Passed: " + passed);
        System.out.println("Any above 95: " + above95);
    }
}

class Student {
    int id;
    String name;
    String department;
    int marks;
 
    Student(int id, String name, String department, int marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }
 
    public String toString() {
        return id + " " + name + " " + department + " " + marks;
    }
}
