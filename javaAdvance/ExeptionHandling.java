//import java.util.*;
//public package javaAdvance;

import java.util.ArrayList;

class ExeptionHandling {

    public static void main(String[] args) {

        //code for the eception

        // 1. Program for the ArithmeticEception
        // int a = 10;
        // int b = 0;
        // int result = a / b;
        // System.out.println(result);
        // System.out.println("Program Completed");



        // 2. Program, to handle the ArithmeticException
        // int a = 10;
        // int b = 0;
        // try{
        //     int result = a / b;
        //     System.out.println("Result" + result);
        // } catch(ArithmeticException e){
        //     System.out.println("Error: Cannot divide by zero" + e.getMessage());
        // }
        // System.out.println("Program continues smoothly.....");





        // 3. Program for the NullPointerException
        // String name = null;
        // System.out.println(name.length());



        // 4. Program to handle NullPointereception
        // String name = null;
        // try{
        //     System.out.println(name.length());
        // }catch(NullPointerException e){
        //     System.out.println("Caught NullPointerException" + e.getMessage());
        // }





        // 5. Program for ArrayIndexOutOfBound
        // int [] marks = {50, 60, 70};
        // System.out.println("Accessing Index 1" + marks[1]);
        // System.out.println("Accesing index 5 " + marks[5]);
        // System.out.println("Program Finished");



        // 6. Program to Handle ArrayIndexOutOfBound
        // int[] marks = {50, 60, 70};
        // try{
        //     System.out.println("Accessing Index " + marks[5]);
        // }catch(ArrayIndexOutOfBoundsException e){
        //     System.out.println("Error: You try to access invalid array of index!");
        //     System.out.println("Valid indices are from 0 to " + (marks.length - 1));
        //}



        // 7. code for the NumberFormatException
        // String invalidNumber = "Hello123";        
        // int result = Integer.parseInt(invalidNumber);
        // System.out.println("Converted number: " + result);



        // 8. code to Handle the NumberFormatException
        // String invalidNumber = "Hello123";

        // try {
        //     int result = Integer.parseInt(invalidNumber);
        //     System.out.println("Converted number: " + result);
        // } catch (NumberFormatException e) {
        //     System.out.println("Error: '" + invalidNumber + "' is not a valid integer.");
        // }

        // System.out.println("Program continues running smoothly.");






        // ERROR
        // 1. OutOfMemoryError
        // ArrayList<int[]> list = new ArrayList<>();
        // while(true){
        //     list.add(new int[1000000000]);
        // }

    }
}