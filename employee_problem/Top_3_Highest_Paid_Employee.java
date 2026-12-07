import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Top_3_Highest_Paid_Employee {

    public static void main(String[] args) {

        record Employee(int id, String name, String department, String location, String gender, int age,
                        double salary) {
        }

        List<Employee> employees = List.of(
                new Employee(1, "Sushant", "IT", "Goa", "Male", 24, 24000.0),
                new Employee(2, "Raj", "CSE", "Patna", "Male", 21, 14000.0),
                new Employee(3, "Prince", "MECH", "Java", "Male", 19, 9000.0),
                new Employee(4, "Viktor", "IT", "Oslo", "Male", 26, 35000.0),
                new Employee(5, "Ranger", "CSE", "Tokyo", "Male", 18, 10000.0),
                new Employee(6, "Samuel", "MECH", "Java", "Male", 26, 44000.0),
                new Employee(7, "Amit", "IT", "Delhi", "Male", 28, 40000.0),
                new Employee(8, "Rahul", "CSE", "Mumbai", "Male", 25, 30000.0)
        );

        Map<Double, List<Employee>> doubleListMap = employees.stream().collect(Collectors.groupingBy(Employee::salary));

        List<Map.Entry<Double, List<Employee>>> entryList = doubleListMap
                .entrySet()
                .stream()
                .sorted((a, b) -> b.getKey().compareTo(a.getKey()))
                .limit(3).toList();

        entryList.stream().map(Map.Entry::getValue).forEach(System.out::println);



    }

}
