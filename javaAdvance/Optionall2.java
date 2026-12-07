//package javaAdvance;


import java.util.Arrays;
import java.util.List;
import java.util.Optional;

//public class Optionall2 {
    //public static void main(String[] args) {
        // String name = null;
        // System.out.println(name.length());

        // Creating optional boject
        // A.l Optional.Of()
        // String name = "Kapil";
        // Optional<String> optionalName = Optional.of(name);
        // System.out.println(optionalName);

        //B. Optional.empty()
        // Optional<String> naam =Optional.empty();
        // System.out.println(naam);

        // C. Optional.ofNullable()
        // if the value is null
        // String name = null;
        // Optional<String> optionalName = Optional.ofNullable(name);
        // System.out.println(name);

        // if the value is not null
        //  stem.out.println(optionalName);


        //Optional Methods
        // A. isPresent()
       // Optional<String> name = Optional.of("Kapil");
        //System.out.println(name.isPresent());
        
        //System.out.println();
    
        
        //Optional<String> naam = Optional.empty();
        //System.out.println(naam.isPresent());
        
        //empty
        //Optional<String> nama = Optional.empty();
        //System.out.println(nama);

        //get()
       // Optional<String> name = Optional.of("Kapil");
        //System.out.println(name.get());

        // what happen when Optional is empty
        //Optional<String> naam = Optional.empty();
        //System.out.println(naam.get());


        //ifPresent()
        //Optional<String> name = Optional.of("Kapil");
        //name.ifPresent(value -> System.out.println(value));

        // if optional is empty, nothing happens
        //name.ifPresent(System.out::println);

        //orElse()
        // in this case the value does not exist
        // Optional<String> name = Optional.empty();
        // String result = name.orElse("Guest");
        // System.out.println(result);

        // when a value exists
        // Optional<String> naam = Optional.of("Kapil");
        // String res = naam.orElse("Guest");
        // System.out.println(res);


        //orElseGet()
        // Optional<String> name = Optional.empty();
        // String result = name.orElseGet(() -> "Guest");
        // System.out.println(result);





        //Transforming values Using Optional
        // A. map()
        //
        // Optional<String> name = Optional.of("kapil");
        // Optional<String> result = name.map(
        //     value -> value.toUpperCase()
        // );
        // System.out.println(result);

        // another example to find the length
        // Optional<String> name = Optional.of("Kapil");
        // Optional<Integer> length = name.map(String::length);
        // System.out.println(length);



        //B. filter()
        
        // Optional<Integer> age = Optional.of(15);
        // Optional<Integer> res = age.filter(
        //     value -> value >= 18
        // );
        // System.out.println(res);


    //}
//}    







        //Using the Optional Method with the Streams
        // Example 1: Find an employee and provide a default value
//         class Employee{
//             private String name;

//             Employee(String name){
//                 this.name = name;
//             }

//             public String getName(){
//                 return name;
//             }
//         }
// public class Optionall2{
//     public static void main(String[] args){
//         List<Employee> employee = Arrays.asList(
//             new Employee("Kapil"),
//             new Employee("Kashu"),
//             new Employee("Ram"),
//             new Employee("Sourabh")
//         );

//         String result = employee.stream()
//                                 .filter(e -> e.getName().equals("Karishma"))
//                                 .findFirst()
//                                 .map(Employee::getName)
//                                 .orElse("Employee Not found");
//         System.out.println(result);                        
//     }
// }




// Example 2: Find the highest salary