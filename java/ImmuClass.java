// immutable classes

import javaAdvance.Student;

class ImmuClass {
    public static void main(String[] args) {
        Student s1 = new Student(24, "Kapil", "LNCT");

        System.out.println(s1.getAge());
        System.out.println(s1.getName());
        System.out.println(s1.getCollege());
    }
}

class Student{
    private final int age;
    private final String name;
    private final String college;

    Student(int age, String name, String college){
        this.age = age;
        this.name = name;
        this.college = college;
    }


    public int getAge() {
        return this.age;
    }

    public String getName() {
        return this.name;
    }

    public  String getCollege() {
        return this.college;
    }
}    