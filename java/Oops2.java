public class Oops2 {
    public static void main(String[] args) {
    //     Student s1 = new Student("Kapil", 23, 95, "LNCT");

    //     System.out.println(s1.name);
    //     System.out.println(s1.age);
    //     System.out.println(s1.rollNum);
    //     System.out.println(s1.college);


    // from here this keyword code 
    Student s1 = new Student();
    Student s2 = new Student("Kapil");
    Student s3 = new Student("Karishma", 25);
    Student s4 = new Student("Ram", 21, 102);
    Student s5 = new Student("Sourabh", 19, 100, "Career clg");
     }
}

// class Student{ // jo class ke andar variable hote hain unko hum instance variable bolte hain
//     String name;
//     int age;
//     int rollNum;
//     String college;

//     //default constructor
//     Student(){

//     }

    //parameterized constructor
    // Student(String naam, int ag, int rollN, String clg){
    //     name = naam;
    //     age = ag;
    //     rollNum = rollN;
    //     college = clg;
    // }

    //  Student(){
    //     name = "Kapil";
    //     age = 23;
    //     rollNum = 95;
    //     college = "LNCT";

    // }

    // void markAttendece(){
    //     System.out.println("Attendance marked by:" + name);
    // }



//}

    // from here  this keyword code is written
    class Student{
        String name;
        int age;
        int rollNo;
        String college;

        Student(){

        }

        Student(String name){
            this.name = name;
        }

        Student(String name, int age){
            this.name = name;
            this.age = age;
        }

        Student(String name, int age, int rollNo){
            this.name = name;
            this.age = age;
            this.rollNo = rollNo;
        }

        Student(String name, int age, int rollNo, String college){
            this.name = name;
            this.age = age;
            this.rollNo = rollNo;
            this.college = college;
        }
    }
