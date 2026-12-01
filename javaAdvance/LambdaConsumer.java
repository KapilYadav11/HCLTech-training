import java.util.function.Consumer;
//package javaAdvance;

public class LambdaConsumer {
    public static void main(String[] args) {
        Consumer<Student> display = s -> {
            System.out.println("Name: " + s.name);
            System.out.println("Age: " + s.age);
        };
        Student s = new Student("Amit", 22);
        display.accept(s);
    
    }
}

class Student{
    String name;
    int age;

    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
}
