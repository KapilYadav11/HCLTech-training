// single inheritance 

// parent class
// class Animal{
//     void eat(){
//         System.out.println("This animal eats food.");
//     }
// }

// // child class(subclass) inherit properties from animal
// class Dog extends Animal{
//     void bark(){
//         System.out.println("The dog bark");
//     }
// }

// public class Inherit {
//     public static void main(String[] args) {
//         Dog myDog = new Dog();

//         myDog.eat();// Calling from the parent class
//         myDog.bark();// Calling from the child class
//     }
// }



//multilevel inhertiance

// GrandParent class
// class Animal{
//     void eat(){
//         System.out.println("Animal kiks eating");
//     }
// }

// Parent class
// class Dog extends Animal{
//     void bark(){
//         System.out.println("Dog is barking");
//     }
// }

// Child class
// class Puppy extends Dog{
//     void weep(){
//         System.out.println("Puppy is weeping");
//     }
// }

// public class Inherit {
//     public static void main(String[] args) {
//         Puppy pp = new Puppy();

//         pp.eat();
//         pp.bark();
//         pp.weep();
//     }
// }


//Hierarchical inheritance
// class Animal{ // Parent 
//     void eat(){
//         System.out.println("Animal is eating");
//     }
// }

// class Dog extends Animal{ // Child 1
//     void bark(){
//         System.out.println("Dog is barking");
//     }
// }

// class Cat extends Animal{ // Child 2
//     void meow(){
//         System.out.println("Cat is meowing");
//     }
// }

// public class Inherit {
//     public static void main(String[] args) {
//         Dog myDog = new Dog();
//         myDog.eat();
//         myDog.bark();

//         Cat myCat = new Cat();
//         myCat.eat();
//         myCat.meow();
//     }
// }




// multiple inheritance 
// Java does not support multiple inheritnce through class
// java support multiple inheritanc ethrough INTERFACES

// class A{
//     void show(){
//         System.out.println("Class A");
//     }
// }

// class B{
//     void  show(){
//         System.out.println("Class B");
//     }
// }

// // java yeh support nhi karti 
// class A extend A, B {

// }


interface A{
    void show();
}

interface B{
    void display();
}

class C implements A, B{
    public void show(){
        System.out.println("Interface A method");
    }
    public void display(){
        System.out.println("Interface B method");
    }
}

public class Inherit {
    public static void main(String[] args) {
        C obj = new C();

        obj.show();;
        obj.display();
    }
}


