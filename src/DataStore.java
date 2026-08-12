import java.util.ArrayList;
import java.util.List;
public class DataStore {
    private static final List<Employee> employees = new ArrayList<>();

    static {

        addEmployee(new Employee(
                101,
                "John",
                25,
                "IT",
                "Developer",
                null
        ));

        addEmployee(new Employee(
                102,
                "Alex",
                28,
                "IT",
                "Senior Developer",
                101
        ));

        addEmployee(new Employee(
                103,
                "Sarah",
                26,
                "HR",
                "HR Executive",
                null
        ));

        addEmployee(new Employee(
                104,
                "David",
                30,
                "Finance",
                "Accountant",
                null
        ));

        addEmployee(new Employee(
                105,
                "Mike",
                24,
                "IT",
                "Junior Developer",
                101
        ));
    }

    public static List<Employee> getEmployees() {
        return employees;
    }

    public static void addEmployee(Employee employee) {
        employees.add(employee);
    }
    
}
