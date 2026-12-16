class Employee {
    protected int employeeId;
    protected String employeeName;
    protected double basicSalary;

    Employee(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary;
    }

    void displayDetails() {
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.printf("Salary        : %.2f%n", calculateSalary());
    }
}

class Manager extends Employee {
    private double allowance;

    Manager(int employeeId, String employeeName, double basicSalary, double allowance) {
        super(employeeId, employeeName, basicSalary);
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }

    @Override
    void displayDetails() {
        System.out.println("\\n--- MANAGER DETAILS ---");
        super.displayDetails();
        System.out.printf("Allowance     : %.2f%n", allowance);
    }
}

public class EmployeeInheritance {
    public static void main(String[] args) {
        Employee employee = new Employee(101, "Arun", 25000);
        Manager manager = new Manager(201, "Priya", 45000, 10000);

        System.out.println("--- EMPLOYEE DETAILS ---");
        employee.displayDetails();

        manager.displayDetails();
    }
}
