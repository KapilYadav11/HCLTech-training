import java.util.Optional;

public class Optionall {
    public static void main(String[] args) {
      Optional<String> name = getName();
      System.out.println(name.get());  
    }

    public static Optional<String> getName(){
    return Optional.of("Kapil");
    }
}    