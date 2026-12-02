import java.util.function.Function;
//package javaAdvance;

public class FuncInter {
    public static void main(String[] args) {
        Function<Integer, Integer> equation = x -> ((x+2) * 3);
        System.out.println(equation.apply(8));
    }
}
