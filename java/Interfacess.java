public class Interfacess {
     public static void main(String[] args) {
        // Car c = new Thar();
        // c.drive();
 
        Payment c = new CreditCard();
        c.pay();
        Payment d = new DebitCard();
        d.pay();
     }
}

// interface Car{
//     void drive();
// }

// class Thar implements  Car{
//     @Override 
//     public void drive(){
//         System.out.println("Thar is driving");

//     }
// }

interface Payment{
    void pay();
}

class CreditCard implements  Payment{
    @Override 
    public  void pay(){
        System.out.println("Paying via Credit Card");
    }
}

class DebitCard implements Payment{
    @Override 
    public void pay(){
        System.out.println("Paying via Debit");
    }
}

 
 
