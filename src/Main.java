import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("       EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add Employee");
            System.out.println("2. Show All Employees");
            System.out.println("3. Find Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Remove Employee");
            System.out.println("6. Search Employees");
            System.out.println("7. Exit");
            System.out.println("========================================");

            System.out.print("Enter your choice: ");

            String input = scanner.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                // =========================
                // ADD EMPLOYEE
                // =========================
                case 1:

                    try {

                        System.out.print("Enter Employee ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        // Check duplicate ID
                        if (service.findEmployee(id) != null) {
                            System.out.println("Employee ID already exists.");
                            break;
                        }

                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter Department: ");
                        String department = scanner.nextLine();

                        System.out.print("Enter Designation: ");
                        String designation = scanner.nextLine();

                        System.out.print("Enter Manager ID (0 if no manager): ");
                        int managerId = Integer.parseInt(scanner.nextLine());

                        Integer reportingTo;

                        if (managerId == 0) {
                            reportingTo = null;
                        } else {

                            // Check whether manager exists
                            if (service.findEmployee(managerId) == null) {
                                System.out.println("Manager ID does not exist.");
                                break;
                            }

                            reportingTo = managerId;
                        }

                        Employee employee = new Employee(
                                id,
                                name,
                                age,
                                department,
                                designation,
                                reportingTo
                        );

                        boolean added = service.addEmployee(employee);

                        if (added) {
                            System.out.println("Employee added successfully.");
                        } else {
                            System.out.println("Failed to add employee.");
                        }

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid number entered.");
                    }

                    break;

                // =========================
                // SHOW ALL
                // =========================
                case 2:

                    service.showAll();
                    break;

                // =========================
                // FIND EMPLOYEE
                // =========================
                case 3:

                    try {

                        System.out.print("Enter Employee ID: ");

                        int id = Integer.parseInt(scanner.nextLine());

                        Employee employee = service.findEmployee(id);

                        if (employee == null) {
                            System.out.println("Employee not found.");
                        } else {
                            System.out.println();
                            System.out.println("Employee Found:");
                            System.out.println(employee);
                        }

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid employee ID.");
                    }

                    break;
                case 4:

                    try {

                        System.out.print("Enter Employee ID to update: ");

                        int id = Integer.parseInt(scanner.nextLine());

                        Employee existingEmployee = service.findEmployee(id);

                        if (existingEmployee == null) {

                            System.out.println("Employee not found.");
                            break;
                        }

                        System.out.println("\nCurrent Employee Details:");
                        System.out.println(existingEmployee);

                        System.out.println("\nEnter new details:");

                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter Department: ");
                        String department = scanner.nextLine();

                        System.out.print("Enter Designation: ");
                        String designation = scanner.nextLine();

                        System.out.print("Enter Manager ID (0 if no manager): ");
                        int managerId = Integer.parseInt(scanner.nextLine());

                        Integer reportingTo;

                        if (managerId == 0) {

                            reportingTo = null;

                        } else {

                            if (service.findEmployee(managerId) == null) {

                                System.out.println("Manager ID does not exist.");
                                break;
                            }

                            reportingTo = managerId;
                        }

                        boolean updated = service.updateEmployee(
                                id,
                                name,
                                age,
                                department,
                                designation,
                                reportingTo
                        );

                        if (updated) {
                            System.out.println("Employee updated successfully.");
                        } else {
                            System.out.println("Failed to update employee.");
                        }

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid number entered.");
                    }

                    break;

                case 5:

                    try {

                        System.out.print("Enter Employee ID to remove: ");

                        int id = Integer.parseInt(scanner.nextLine());

                        Employee employee = service.findEmployee(id);

                        if (employee == null) {

                            System.out.println("Employee not found.");
                            break;
                        }

                        System.out.println("\nEmployee to be removed:");
                        System.out.println(employee);

                        System.out.print("Are you sure? (yes/no): ");

                        String confirmation = scanner.nextLine();

                        if (!confirmation.equalsIgnoreCase("yes")) {

                            System.out.println("Employee removal cancelled.");
                            break;
                        }

                        boolean removed = service.removeEmployee(id);

                        if (removed) {
                            System.out.println("Employee removed successfully.");
                        } else {
                            System.out.println("Failed to remove employee.");
                        }

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid employee ID.");
                    }

                    break;


                case 6:

                    System.out.println("\n===== SEARCH EMPLOYEES =====");

                    System.out.println("Available fields:");
                    System.out.println("1. ID");
                    System.out.println("2. Name");
                    System.out.println("3. Age");
                    System.out.println("4. Department");
                    System.out.println("5. Designation");

                    System.out.print("Enter field: ");
                    String field = scanner.nextLine();

                    System.out.print("Enter operator: ");
                    String operator = scanner.nextLine();

                    System.out.print("Enter value: ");
                    String value = scanner.nextLine();

                    String secondValue = null;

                    if (operator.equalsIgnoreCase("between")) {

                        System.out.print("Enter second value: ");
                        secondValue = scanner.nextLine();
                    }

                    SearchCriteria criteria =
                            new SearchCriteria(
                                    field,
                                    operator,
                                    value,
                                    secondValue
                            );

                    String validationMessage =
                            service.validateSearch(criteria);

                    if (validationMessage != null) {

                        System.out.println(
                                "Search Error: " + validationMessage
                        );

                        break;
                    }

                    java.util.List<Employee> results =
                            service.search(criteria);

                    if (results.isEmpty()) {

                        System.out.println("No employees found.");

                    } else {

                        System.out.println("\nSearch Results:");

                        for (Employee employee : results) {
                            System.out.println(employee);
                        }
                    }
                    if (results.isEmpty()) {

                        System.out.println("No employees found.");

                    } else {

                        System.out.println("\nSearch Results:");

                        for (Employee employee : results) {
                            System.out.println(employee);
                        }
                    }

                    break;
                // =========================
                // EXIT
                // =========================
                case 7:

                    System.out.println("Thank you for using Employee Management System.");

                    scanner.close();
                    return;

                default:

                    System.out.println("Invalid choice. Please select 1-7.");
            }
        }
    }
}