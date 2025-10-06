import java.util.Scanner;
public class Employee {
    private String empId, empName, department, empType;
    private double baseSalary;
    private static int totalEmployees = 0, counter = 1;

    public Employee(String name, String dept, double salary, String type) {
        this.empId = "E" + counter++;
        this.empName = name;
        this.department = dept;
        this.baseSalary = salary;
        this.empType = type;
        totalEmployees++;
    }

    public double calculateSalary(double bonus) { // Full-time
        return baseSalary + bonus;
    }

    public double calculateSalary(int hours, double rate) { // Part-time
        return hours * rate;
    }

    public double calculateSalary() { // Contract
        return baseSalary;
    }

    public double calculateTax(double salary) {
        if (empType.equals("FullTime")) return salary * 0.2;
        else if (empType.equals("PartTime")) return salary * 0.1;
        else return salary * 0.05;
    }

    public void generatePaySlip() {
        double salary;
        if (empType.equals("FullTime")) salary = calculateSalary(5000);
        else if (empType.equals("PartTime")) salary = calculateSalary(40, 200);
        else salary = calculateSalary();

        double tax = calculateTax(salary);
        System.out.println(empName + " (" + empType + ") Salary: " + salary + ", Tax: " + tax);
    }

    public static int getTotalEmployees() {
        return totalEmployees;
    }
}

public class PayrollSystem {
    public static void main(String[] args) {
        Employee e1 = new Employee("Alice", "IT", 50000, "FullTime");
        Employee e2 = new Employee("Bob", "HR", 0, "PartTime");
        Employee e3 = new Employee("Charlie", "Sales", 30000, "Contract");

        e1.generatePaySlip();
        e2.generatePaySlip();
        e3.generatePaySlip();

        System.out.println("Total Employees: " + Employee.getTotalEmployees());
    }
}
