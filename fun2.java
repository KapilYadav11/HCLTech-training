public class fun2 {
    public static void main(String[] args) {
        //function overloaading

        int x = sum(5, 6);
        System.out.println(x);

        int k = sum(9, 3);
        System.out.println(k);

        int r = sum(4, 8, 9);
        System.out.println(r);

        int s = sum(9.8, 7.6);
        System.out.println(s);

        greet("kapil", 23);

        // function chaining
        fun1();
        System.out.println("BYE");
    }



    // function overloading
    static int sum(int a, int b){
        return (a+b);
    }

    static  int sum(int a, int b, int c){// in this there is a differnt number of parameters
        return (a + b + c);
    }

    static  int sum(double a, double b){ // there is a different type of parameter
        return (int)(a + b);
    }

    static void greet(String name, int age){
       System.out.println("Hi " + name + ". Your age is " + age);
    }


    // function chaining
    static  void fun1(){
        funn2();
        System.out.println("HI");
    }

    static void  funn2(){
        fun3();
        System.out.println("HELLO");
    }

    static void fun3(){
        System.out.println("How are you");
    }

    
}
