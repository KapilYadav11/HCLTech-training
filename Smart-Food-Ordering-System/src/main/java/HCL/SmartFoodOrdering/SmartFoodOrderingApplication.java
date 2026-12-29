package HCL.SmartFoodOrdering;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "HCL.SmartFoodOrdering")
public class SmartFoodOrderingApplication {

    public static void main(String[] args) {

        SpringApplication.run(SmartFoodOrderingApplication.class, args);

    }
}