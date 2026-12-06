// public class DataCollect {
//     public static void main(String[] args) {
//         //lets understand first array
//         int[] numbers = new int[3];
//         numbers[0] = 5;
//         numbers[1] = 10;
//         numbers[2] = 15;

//         for(int i = 0;  i < numbers.length; i++){
//             System.out.println(numbers[i]);
//         }
//     }
// }

// in the array we cannot add direct element in the array bcoz it has a limited size

import java.util.ArrayList;

public class DataCollect {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

       // System.out.println(numbers);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> numb = new ArrayList<>();
        ArrayList<Double> price = new ArrayList<>();
        ArrayList<Character> letters = new ArrayList<>();
        
        ArrayList<String> namesOfStudent = new ArrayList<>();
        namesOfStudent.add("Kapil");
        namesOfStudent.add("Aman bona");
        namesOfStudent.add("Rohit");

       // System.out.println(namesOfStudent);

        //name at a praticular index
        //namesOfStudent.add(1, "Rupesh");// adding a name

        //System.out.println(namesOfStudent);
        //System.out.println(namesOfStudent.get(2));// getting a name at a particular index name

        //namesOfStudent.set(1, "Amani boni");// used to update an existing element
        //System.out.println(namesOfStudent);

        //namesOfStudent.remove(2);
        //System.out.println(namesOfStudent);

        //System.out.println(namesOfStudent.size());// to find the size of the array


        // to find ki vo array m hai ya nhi hai
        //System.out.println(namesOfStudent.contains("Kapil"));
        //System.out.println(namesOfStudent.contains("kapil"));


        //System.out.println(namesOfStudent.isEmpty());

        //namesOfStudent.clear();
        //System.out.println("ArrayList is clear -> ");



        // lets understand how to iterate on arraylist
        // 1. we use a traditional for loop
        // for(int i = 0; i < namesOfStudent.size(); i++){
        //     System.out.println(namesOfStudent.get(i));
        // }


        //2. Enhaced for loop
        // for(String naam : namesOfStudent){
        //     System.out.println(naam);
        // }


        //3. forEach()
        //namesOfStudent.forEach(naam -> System.out.println(naam));


        // 4. by using the method reference
        namesOfStudent.forEach(System.out::println);
    }
}