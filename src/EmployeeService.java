import java.util.List;

public class EmployeeService {
    private final List<Employee> employees;

    public EmployeeService() {
        employees = DataStore.getEmployees();
    }

    // Show all employees
    public void showAll() {

        System.out.println();
        System.out.println("==========================================================================");
        System.out.println("                         ALL EMPLOYEES");
        System.out.println("==========================================================================");

        System.out.printf(
                "%-5s %-20s %-5s %-15s %-20s %-10s%n",
                "ID",
                "Name",
                "Age",
                "Department",
                "Designation",
                "Manager"
        );

        System.out.println("--------------------------------------------------------------------------");

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        System.out.println("==========================================================================");
    }

    // Find employee by ID
    public Employee findEmployee(int id) {

        for (Employee employee : employees) {

            if (employee.getId() == id) {
                return employee;
            }
        }

        return null;
    }

    // Add employee
    public boolean addEmployee(Employee employee) {

        // Check whether ID already exists
        if (findEmployee(employee.getId()) != null) {
            return false;
        }

        employees.add(employee);
        return true;
    }

    public boolean updateEmployee(
            int id,
            String name,
            int age,
            String department,
            String designation,
            Integer reportingTo) {

        Employee employee = findEmployee(id);

        if (employee == null) {
            return false;
        }

        employee.setName(name);
        employee.setAge(age);
        employee.setDepartment(department);
        employee.setDesignation(designation);
        employee.setReportingTo(reportingTo);

        return true;
    }

    public boolean removeEmployee(int id) {

        Employee employee = findEmployee(id);

        // Employee doesn't exist
        if (employee == null) {
            return false;
        }

        // Find employees who report to this employee
        for (Employee e : employees) {

            if (e.getReportingTo() != null &&
                e.getReportingTo() == id) {

                e.setReportingTo(null);
            }
        }

        // Remove employee
        employees.remove(employee);

        return true;
    }

    public List<Employee> search(SearchCriteria criteria) {

        List<Employee> results = new java.util.ArrayList<>();

        for (Employee employee : employees) {

            if (matches(employee, criteria)) {
                results.add(employee);
            }
        }

        return results;
    }

    private boolean matches(
        Employee employee,
        SearchCriteria criteria) {

    String field = criteria.getField().toLowerCase();
    String operator = criteria.getOperator().toLowerCase();
    String value = criteria.getValue();
    String secondValue = criteria.getSecondValue();

    switch (field) {

        case "name":

            return compareString(
                    employee.getName(),
                    operator,
                    value
            );

        case "department":

            return compareString(
                    employee.getDepartment(),
                    operator,
                    value
            );

        case "designation":

            return compareString(
                    employee.getDesignation(),
                    operator,
                    value
            );

        case "age":

            return compareInteger(
                    employee.getAge(),
                    operator,
                    value,
                    secondValue
            );

        case "id":

            return compareInteger(
                    employee.getId(),
                    operator,
                    value,
                    secondValue
            );

        default:

            return false;
    }
}
    private boolean compareString(
            String actual,
            String operator,
            String value) {

        switch (operator) {

            case "=":
                return actual.equalsIgnoreCase(value);

            case "!=":
                return !actual.equalsIgnoreCase(value);

            case "contains":
                return actual.toLowerCase()
                        .contains(value.toLowerCase());

            default:
                return false;
        }
    }

    private boolean compareInteger(
        int actual,
        String operator,
        String value,
        String secondValue) {

    int first;

    try {
        first = Integer.parseInt(value);
    } catch (NumberFormatException e) {
        return false;
    }

    switch (operator) {

        case "=":
            return actual == first;

        case "!=":
            return actual != first;

        case ">":
            return actual > first;

        case "<":
            return actual < first;

        case ">=":
            return actual >= first;

        case "<=":
            return actual <= first;

        case "between":

            if (secondValue == null) {
                return false;
            }

            try {

                int second =
                        Integer.parseInt(secondValue);

                return actual >= first &&
                       actual <= second;

            } catch (NumberFormatException e) {

                return false;
            }

        default:
            return false;
    }
}

    public boolean isValidField(String field) {

        switch (field.toLowerCase()) {

            case "id":
            case "name":
            case "age":
            case "department":
            case "designation":
                return true;

            default:
                return false;
        }
    }
    public boolean isValidOperator(String operator) {

        switch (operator.toLowerCase()) {

            case "=":
            case "!=":
            case ">":
            case "<":
            case ">=":
            case "<=":
            case "contains":
            case "between":
                return true;

            default:
                return false;
        }
    }

    public String validateSearch(SearchCriteria criteria) {

        String field = criteria.getField().toLowerCase();
        String operator = criteria.getOperator().toLowerCase();
        String value = criteria.getValue();

        // Check field
        if (!isValidField(field)) {
            return "Invalid field. Use: id, name, age, department, designation.";
        }

        // Check operator
        if (!isValidOperator(operator)) {
            return "Invalid operator.";
        }

        // Check empty value
        if (value == null || value.trim().isEmpty()) {
            return "Search value cannot be empty.";
        }

        // Numeric fields
        if (field.equals("id") || field.equals("age")) {

            try {

                Integer.parseInt(value);

            } catch (NumberFormatException e) {

                return field + " must be a number.";
            }
        }

        // BETWEEN validation
        if (operator.equals("between")) {

            if (criteria.getSecondValue() == null ||
                criteria.getSecondValue().trim().isEmpty()) {

                return "BETWEEN requires two values.";
            }

            if (field.equals("id") || field.equals("age")) {

                try {

                    int first = Integer.parseInt(value);
                    int second =
                            Integer.parseInt(criteria.getSecondValue());

                    if (first > second) {
                        return "First value cannot be greater than second value.";
                    }

                } catch (NumberFormatException e) {

                    return "BETWEEN values must be numbers.";
                }
            }
        }

        return null;
    }
}
