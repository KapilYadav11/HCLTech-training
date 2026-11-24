public class Func {
    public static void main(String[] args) {
        greet();

        sayHello("Kapil");

        // int x = getNumber();
        // System.out.println(x);
        System.out.println(getNumber());

        // int mul = multiply(5, 10);
        // System.out.println(mul);
        System.out.println(multiply(5, 20));
        
    }

    // no input, no output
    static  void greet(){
        System.out.println("Hello");
        return;
    }

    // input, no output
    static void sayHello(String name){
        System.out.println(name + " Hello");
    }

    // no input, output
    static int getNumber(){
        return  10;
    }

    // input, output
    static int multiply(int a, int b){
        return(a * b);
    }
}
