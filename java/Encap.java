// eNCAPSULATION
// public class Encap {
//     public static void main(String[] args) {
//         BankAccount ba = new BankAccount();
//         ba.deposit(500);
//         ba.withdraw(300);
//         System.out.println(ba.getBalance());
//     }
// }

// class BankAccount{
//     private double balance;

//     public void deposit(int amount){
//         balance += amount;
//     }

//     public  void withdraw(int amount){
//         balance -= amount;
//     }

//     public double getBalance(){
//         return  balance;
//     }
// }


// // Learning getters and setters
// class Student{
//     private String name;
//     private int rollNumber;
//     private int age;
//     private String college;

//     Student(String name, int rollNumber, int age, String college){
//         this.name =  name;
//         this.rollNumber = rollNumber;
//         this.age = age;
//         this.college = college;
//     }

//     //getters
//     public  String getName(){
//         return name;
//     }

//     // setters
//     public void setName(String name){
//         this.name = name;
//     }

//     public String getCollege(){
//         return  college;
//     }

//     public void setCollege(String college){
//         this.college = college;
//     }


// }


//Complete Encapsulation (BankAccount with Validation)

// 1. Private fields(data Hiding/security)
class BankAccount{
    private  String accountHolder;
    private  double balance;

    //constructor
    BankAccount(String accountHolder, double intialdeposit){
        this.accountHolder = accountHolder;
        if(intialdeposit >= 0){
            this.balance = intialdeposit;
        }
    }

    //2. Public Getter(Read only access to balance)
    public double getBalance(){
        return  balance;
    }

    // 3.Controlled behavioural Method with validation
    public void deposit(double amount){
        if(amount <= 0){
            System.out.println("Invalid deposit amount");
            return ;
        }
        balance += amount;
         System.out.println("Deposited: " + amount + " | New Balance: " + balance);
    }

    public void withDraw(double amount){
        if(amount <= 0){
             System.out.println("Invalid withdrawal amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient funds! Available: " + balance);
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | Remaining Balance: " + balance);
        }
    }
} 

public class Encap {
    public static void main(String[] args) {
       BankAccount acc = new BankAccount("Kapil", 1000.0);
        // acc.balance = 500000; // Compile Error: balance has private access
        acc.deposit(500.0);
        acc.withDraw(2000.0); // Rejected by validation
        acc.withDraw(300.0);
        System.out.println("Final Balance: " + acc.getBalance());
    }
}