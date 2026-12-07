import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Nth_Highest_Salary {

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

       Optional<Double> employeeSalary = employees
               .stream()
               .map(Employee::salary)
               .sorted(Comparator.reverseOrder())
               .skip(1)
               .findFirst();

        System.out.println(employeeSalary);

    }

}
