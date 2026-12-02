public class Stringg2 {
    public static void main(String[] args) {
        // char[] arr = {'K','a','p','i','l',' ','Y','a','d','a','v'};
        // String s1 = new String();
        // //arr[0] = 'B';
        // //System.out.println(s1);
        // String s2 = new String(arr, 0, 6);
        // System.out.println(s2);


        //Learning about the differnt methods of String in java
        String s3 = new String("   Kapil   ");
        String s4 = new String("KAPIL Y");

        //Length Emptiness
        System.out.println(s3.length());
        System.out.println(s3.isEmpty());
        System.out.println(s3.isBlank());

        System.out.println();

        //Character access
        System.out.println(s3.charAt(3));
        char[] arr = s3.toCharArray(); // it convert string like {'K','a','p','i','l'};
        System.out.println(arr);

        System.out.println();


        //Comparison
        System.out.println(s3.equals(s4)); // equals() => compares characters
        System.out.println(s3 == s4);
        System.out.println(s3.equalsIgnoreCase(s4));

        System.out.println();

        //Lexicographical Comparison -> Like a Dictionary
        System.out.println(s3.compareTo(s4));

        System.out.println();

        //Searching
        System.out.println(s3.contains("pil"));
        System.out.println(s3.indexOf("il"));
        System.out.println(s3.lastIndexOf("api"));
        System.out.println(s3.startsWith("Ka"));
        System.out.println(s4.endsWith("Y"));

        System.out.println();

        //Extraction/Traansformation
        System.out.println(s3.substring(1, 5));
        System.out.println(s3.toUpperCase());
        System.out.println(s4.toLowerCase());
        System.out.println(s3.trim());
        System.out.println(s3.repeat(2));
        System.out.println(s3.replace('a', 'k'));
        System.out.println(s3.replace("api", "ppp"));

    }
}
