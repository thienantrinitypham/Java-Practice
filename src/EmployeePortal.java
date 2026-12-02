class Employee {
    public static String companyName = "TechCorp";

    static {
        System.out.println("Class loaded! Company: " + companyName);
    }

    private String empId;
    private double salary;

    public Employee(String empId, double salary) {
        this.empId = empId;
        this.salary = salary;
    }

    public static void displayCompany() {
        System.out.println("Current Company: " + companyName);
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

public class EmployeePortal {
    public static void main(String[] args) {
        Employee.displayCompany();
        System.out.println();

        System.out.println("--- StringBuilder Demo ---");
        StringBuilder logBuilder = new StringBuilder();
        logBuilder.append("System Start");
        logBuilder.append(" -> ");
        logBuilder.append("User Logged In");
        System.out.println("Log Message: " + logBuilder.toString());
        System.out.println();

        System.out.println("--- Encapsulation Demo ---");
        Employee emp = new Employee("E101", 1.0);
        System.out.println("Employee ID: " + emp.getEmpId());
        System.out.println("Employee Salary: $" + emp.getSalary());
    }
}