package javaAdvance;
// Before java 8 code 
// public class Interf {
//     public static void main(String[] args) {
//         Addition aobj = new Addition();
//         System.out.println(aobj.add(10,20));
//     }
// }

// interface Calculator{
//     int add (int a, int b);
// }

// class Addition implements  Calculator{
//     public int add(int a, int b){
//         return  a + b;
//     }
// }


// after the java 8 code, In the below code we use lambda  

@FunctionalInterface 
interface Calculator{
    int add(int a, int b);
}

public class Interf {
    public static void main(String[] args) {
        Calculator obj = (a , b) -> a + b;
        System.out.println(obj.add(10, 20));
    }
}