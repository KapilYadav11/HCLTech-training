import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.Consumer;

// Employee Management System
// Use Lambda Expressions, Predicate, Function, Consumer, Supplier and Method References.
// Problem statement: Create an Employee Management System that performs the following operations:
// 1. Store employee records.
// 2. Filter employees whose salary is greater than ₹40,000.
// 3. Convert employee names into uppercase.
// 4. Display employee details.
// 5. Supply a default employee name.
// 6. Display all employee names using Method Reference.

public class Test {

    public static void main(String[] args) {

        // 1. Store employee records
        List<Employees> employee = new ArrayList<>();

        employee.add(new Employees("amit", 1, 35000.0));
        employee.add(new Employees("rahul", 2, 40000.0));
        employee.add(new Employees("ram", 3, 45000.0));
        employee.add(new Employees("kapil", 4, 55000.0));

        // 2. Predicate: Filter salary greater than 40000
        Predicate<Employees> greaterSalary =
                emp -> emp.salary > 40000;

        System.out.println("Employees with salary greater than 40000:");

        for (Employees emp : employee) {
            if (greaterSalary.test(emp)) {
                System.out.println(emp.name + " - " + emp.salary);
            }
        }

        // 3. Function: Convert employee names into uppercase
        Function<String, String> upperCaseName =
                name -> name.toUpperCase();

        System.out.println("\nEmployee names in uppercase:");

        for (Employees emp : employee) {
            System.out.println(upperCaseName.apply(emp.name));
        }

        // 4. Consumer: Display employee details
        Consumer<Employees> display = e -> {
            System.out.println(
                "Name: " + e.name +
                ", ID: " + e.id +
                ", Salary: " + e.salary
            );
        };

        System.out.println("\nEmployee Details:");

        for (Employees emp : employee) {
            display.accept(emp);
        }

        // 5. Supplier: Supply default employee name
        Supplier<String> defaultEmployeeName =
                () -> "Kapil";

        System.out.println("\nDefault Employee Name: "
                + defaultEmployeeName.get());

        // 6. Method Reference: Display all employee names
        System.out.println("\nAll Employee Names:");

        employee.stream()
                .map(Employees::getName)
                .forEach(System.out::println);
    }
}

class Employees {

    String name;
    int id;
    double salary;

    Employees(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }
}
