public class Demo{
    public static void main(String[] args){
        // float b = 0.7f;
        // System.out.printf("%.20f%n",b);

        // byte a = 24;
        // int i;
        // i = a;
        // System.out.println(i);
        // the above of conversion is implicit type conversion which is done by java

        //int b = 100;
       // byte i ;
        //i = b; we cannot convert a higher bit to lower bit directly we need to use casting
        //i = (byte) b;// here we use a cating 
        //System.out.println(b);


        // char to int 
        // char k = 'a';
        // int i ;
        // i = k;
        // System.out.println(i);


        //explicit conversion
        // char c = 'a';
        // int k = c;
        // System.out.println(k);


        // truncating conversion
        // float f = 16.254f;
        // int i ;
        // i = (int)f;
        // System.out.println(i);

        //operators in java
    //     int a = 5;
    //     int b = 10;

    //     int c = a + b;
    //     int d = a - b;
    //     int e = a * b;
    //     int f = b / a;
    //     int g = a / b;
    //     int h = b % a;
    //     int i = a % b;

    //     System.out.println(c + ", " + d + ", " + e + ", " + f + ", " + g + ", " + h + ", " + i);

    //     int j = a + 2;
    //    // System.out.println(j);

    //     j = j + 2;
    //     j += 2; // this line of code is equal to j = j + 2;
    //     j -= 3;
    //     j *= 3;
    //     j /= 2;
    //     j %= 2;

    //     System.out.println(j);

    //     int k = 6;
    //     k++; // k = k + 1; and it may also k += 1;\
        
    //     //k = 7
    //      int l = k++; 
    //      int m = ++k; 
    //      //• l = k++ -> = pehle aata hai ++ se -> Assign first, increment later.
    //      //• m = ++k -> ++ pehle aata hai k se -> Increment first, assign later.
         

    //     System.out.println(k + " , " + l + " , " + m);
        // we don not have a ** and // pre&post operators 

        // int a = 5;
        // int b = 10;
        // boolean c = (a == b);
        // System.out.println(c);

        // boolean d = (a != b);
        // System.out.println(d);

        // boolean e =  (a < b);
        // System.out.println(e);

        // boolean f = (a > b);
        // System.out.println(f);

        // boolean g = ( a <= b);
        // System.out.println(g);

        // boolean h = ( a >= b);
        // System.out.println(h);

        int a = 5;
        int b = 10;
        int c = 15;
        boolean d = (a < b) && (b < c);
        System.out.println(d);
        
        int e = 40;
        int f = 20;
        int g = 25;

        boolean h = (e < f) && (f < g);
        System.out.println(h);



        int i = 5;
        int j = 10;
        int k = 15;
        boolean l = (i < j) || (j < k);
        System.out.println(l);
        
        int m = 15;
        int n = 20;
        int o = 25;

        boolean p = (m < n) || (n < o);
        System.out.println(p);

    }
}