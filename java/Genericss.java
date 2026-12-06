// public class Genericss {
//     public static void main(String[] args) {

//         //Generic in java
//         Box<Integer> b1 = new Box<>(10);
//         Box<String> b2 = new Box<>("Hello");
//         Box<Boolean> b3 = new Box<>(false);

//         System.out.println(b1.getValue() + 5);
//         System.out.println(b2.getValue() + "Kapil");
//         System.out.println(b3.getValue() );

//         Box b1 = new Box(10);
//         System.out.println(b1.getValue());
//      }
// }

//learning generics
// class Box<T>{ // type parameter
//     private T value;

//     Box(T value){
//         this.value = value;
//     }

//     public T getValue(){
//         return  this.value = value;
//     }
    
//     public void setValue(){
//         this.value = value;
//     }    
// }


// class Box{
//     private int value;

//     Box(int value){
//         this.value = value;
//     }

//     public int getValue(){
//         return this.value;
//     }

//     public void setValue(){
//         this.value = value;
//     }
//}




//Learning generics class for the two different type of parameter 
// public class Genericss {
//     public static void main(String[] args) {
//         Pair<Integer, String> p1 = new Pair(23, "Kapil");
//         System.out.println(p1.first + " , " + p1.second);
//     }
// }

// class Pair<T, U>{
//     T first;
//     U second;

//     Pair(T first, U second){
//         this.first = first;
//         this.second = second;
//     }
// }



// Generics Method
 