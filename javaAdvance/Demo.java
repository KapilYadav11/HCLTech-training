package javaAdvance;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import Student;

public class Demo {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Kapil", 95, 85));
        list.add(new Student("Kashu", 96, 86));
        list.add(new Student("Yadav", 97, 87));

        Collections.sort(list);

        for(Student s : list){
            System.out.println(s.name + " , " + s.rollNo + " , " + s.marks);
        }
    }
}

class Student implements Comparable<Student>{
    String name;
    int rollNo;
    int marks;

    Student(String name, int rollNo, int marks){
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    @Override 
    public int compareTo(Student s){
        return this.marks - s.marks;
    }
}