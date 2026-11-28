// Object class in java 

public class ObjJava {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Kapil";
        s1.age = 23;

        System.out.println(s1.toString());
    }
}

class Student{
    String name;
    int age;

    @Override
    public String toString(){
        return (name + " , " + age);
    }
}
