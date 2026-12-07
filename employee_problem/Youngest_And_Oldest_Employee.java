import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Youngest_And_Oldest_Employee {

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
                new Employee(8, "Rahul", "CSE", "Mumbai", "Male", 25, 30000.0),
                new Employee(9, "Priya", "HR", "Pune", "Female", 27, 32000.0),
                new Employee(10, "Neha", "HR", "Delhi", "Female", 29, 28000.0),
                new Employee(11, "Karan", "IT", "Mumbai", "Male", 30, 45000.0),
                new Employee(12, "Sneha", "CSE", "Pune", "Female", 23, 26000.0),
                new Employee(13, "Arjun", "MECH", "Goa", "Male", 32, 36000.0),
                new Employee(14, "Pooja", "HR", "Jaipur", "Female", 25, 40000.0),
                new Employee(15, "Deepak", "MECH", "Delhi", "Male", 27, 31000.0),
                new Employee(16, "Anjali", "IT", "Mumbai", "Female", 26, 38000.0),
                new Employee(17, "Rohit", "CSE", "Delhi", "Male", 29, 35000.0),
                new Employee(18, "Kavita", "MECH", "Pune", "Female", 24, 30000.0),
                new Employee(19, "Manish", "HR", "Goa", "Male", 31, 25000.0),
                new Employee(20, "Simran", "IT", "Patna", "Female", 22, 42000.0)
        );

        Optional<Employee> oldestMale = employees.stream()
                .max(Comparator.comparingInt(Employee::age));

        Optional<Employee> oldestFemale = employees.stream().filter(ele -> ele.gender.equalsIgnoreCase("FEMALE"))
                .max(Comparator.comparingInt(Employee::age));



        Optional<Employee> youngestMale = employees.stream()
                .min(Comparator.comparingInt(Employee::age));

        Optional<Employee> youngestFemale = employees.stream().filter(ele -> ele.gender.equalsIgnoreCase("FEMALE"))
                .min(Comparator.comparingInt(Employee::age));

        System.out.println(oldestMale);
        System.out.println(youngestMale);
        System.out.println(oldestFemale);
        System.out.println(youngestFemale);
    }


}
