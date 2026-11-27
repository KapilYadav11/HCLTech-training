public class Oops1 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        
        s1.name = "Kapil";
        s1.age = 24;
        s1.rollNo = 95;
        s1.college = "LNCT";

        s2.name = "Karishma";
        s2.age = 25;
        s2.rollNo = 25;
        s2.college = "LNCT";

        s1.markAttendence();
        s2.markAttendence();

        s1.printData();
        s2.printData();
        
    }
}    

    class Student{
        String name;
        int age;
        int rollNo;
        String college;

        void markAttendence(){
            System.out.println("Attendance marked by " + name);
        }

        void printData(){
            System.out.println(name + " , " + age + " , " + rollNo + " , " + college);
        }
    }

