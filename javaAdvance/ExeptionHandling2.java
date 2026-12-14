package javaAdvance;

public class ExeptionHandling2 {
    public static void main(String[] args) {
        Throwable t = new Throwable("Something went wrong");
        System.out.println(t.getMessage());
        System.out.println(t.toString());
    }
}
