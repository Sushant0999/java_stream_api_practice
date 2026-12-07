
import java.util.*;

public class Second_Highest_Salary {

    public static void main(String[] args) {

        record Employee(int id, String name, double salary) {
        }

        List<Employee> employees = List.of(
                new Employee(1, "Sushant", 24000),
                new Employee(2, "Raj", 14000),
                new Employee(3, "Prince", 9000),
                new Employee(4, "Viktor", 12000),
                new Employee(5, "Ranger", 10000),
                new Employee(6, "Samuel", 44000)
        );

        Optional<Double> secondHighest = employees.stream()
                .map(Employee::salary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        System.out.println(secondHighest.orElse(null));
    }
}
