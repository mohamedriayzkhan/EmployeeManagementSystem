public class Employee {
    private int id;
    private String name;
    private int age;
    private String department;
    private String designation;
    private Integer reportingTo;

    public Employee(int id, String name, int age,
                    String department, String designation,
                    Integer reportingTo) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.designation = designation;
        this.reportingTo = reportingTo;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public Integer getReportingTo() {
        return reportingTo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setReportingTo(Integer reportingTo) {
        this.reportingTo = reportingTo;
    }

    @Override
    public String toString() {

        String manager = reportingTo == null
                ? "None"
                : String.valueOf(reportingTo);

        return String.format(
                "%-5d %-20s %-5d %-15s %-20s %-10s",
                id,
                name,
                age,
                department,
                designation,
                manager
        );
    }
}
