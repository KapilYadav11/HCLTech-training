// public class StaticAndFinal {
//     public static void main(String[] args) {
//         Student s1 = new Student("Kapil", 24, 95);
//         Student s2 = new Student("Kashu", 25, 96);

//         //Student.college = "LNCT";  iski place pr hum static block ka use bhi kr sakte hain

//         System.out.println(s1.name + " , " + s1.age + " , " + s1.rollNumber + " , " + Student.college + " , " + Student.grade);
//         System.out.println(s2.name + " , " + s2.age + " , " + s2.rollNumber + " , " + Student.college + " , " + Student.grade);
//     }
// }

// class Student{
//     String name;
//     int age;
//     int rollNumber;
//     static String college;
//     static int grade;

//     Student(String name, int age, int rollNumber){
//         this.name = name;
//         this.age = age;
//         this.rollNumber = rollNumber;
//     }

//     static{
//         college = "LNCT";
//         grade = 9;
//     }
// }


// complete static + final code 

class Student{
    String name;
    int rollNo;
    static  String college;
    static  final String UNIVERSITY = "RGPV";

     // Static Block - runs once when class loads
    static {
        System.out.println("1. static block executed");
        college = "LNCT Bhopal";
    }

    // ye constructor
    Student(String name, int rollNo){
        System.out.println("2. constructor excecuted for " + name);
        this.name =  name;
        this.rollNo = rollNo;
    }

     // System.out.println(name); // COMPILE ERROR: Cannot access non-static 'name'
    static  void changeCollege(String newCollege){
        college = newCollege;  
    }

    void display(){
        System.out.println(rollNo + " | " + name + " | " + college + " | " + 
        UNIVERSITY);
    }
}

public  class StaticAndFinal {
    public static void main(String[] args) {
        System.out.println("0. main method executed");
        Student s1 = new Student("Kapil", 99);
        Student s2 = new Student("Kashu", 101);


        s1.display();
        s2.display();

        Student.changeCollege("IIT Bombay"); // Changing static variable via class name

        s1.display();
        s2.display();
    }
}
