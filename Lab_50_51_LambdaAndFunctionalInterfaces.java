import java.util.*;
import java.util.function.*;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " ($" + salary + ")";
    }
}

public class Lab_50_51_LambdaAndFunctionalInterfaces {
    public static void main(String[] args) {
        // 1. Supplier: Generates default employee data
        Supplier<Employee> defaultEmp = () -> new Employee("Trainee", 25000);

        List<Employee> list = new ArrayList<>();
        list.add(new Employee("Rahul", 55000));
        list.add(new Employee("Priya", 75000));
        list.add(defaultEmp.get());

        // 2. Sort using lambda expression (ascending)
        list.sort((e1, e2) -> Double.compare(e1.salary, e2.salary));

        // 3. Sort using lambda expression (descending)
        list.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));

        // 4. Predicate: Test condition (salary > 50000)
        Predicate<Employee> highEarner = e -> e.salary > 50000;

        // 5. Function: Transform Employee to uppercase name
        Function<Employee, String> getUpperName = e -> e.name.toUpperCase();

        // 6. Consumer: Display output (using Method Reference)
        Consumer<String> printer = System.out::println;

        System.out.println("--- High Earners ---");
        for (Employee e : list) {
            if (highEarner.test(e)) {
                printer.accept(getUpperName.apply(e));
            }
        }
    }
}
