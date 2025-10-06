import java.util.Scanner;

abstract class Employee {
    String empId;
    String name;
    double basicSalary;

    public Employee(String empId, String name, double basicSalary) {
        this.empId = empId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    abstract double calculateSalary();

    public void showDetails() {
        System.out.println("ID: " + empId + " | Name: " + name + " | Basic: Rs." + basicSalary);
    }
}

class Manager extends Employee {
    double allowance;

    public Manager(String empId, String name, double basicSalary, double allowance) {
        super(empId, name, basicSalary);
        this.allowance = allowance;
    }

    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class Developer extends Employee {
    double bonus;

    public Developer(String empId, String name, double basicSalary, double bonus) {
        super(empId, name, basicSalary);
        this.bonus = bonus;
    }

    double calculateSalary() {
        return basicSalary + bonus;
    }
}

class Intern extends Employee {
    public Intern(String empId, String name, double basicSalary) {
        super(empId, name, basicSalary);
    }

    double calculateSalary() {
        return basicSalary;
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {
        Employee e1 = new Manager("E101", "Priya", 40000, 15000);
        Employee e2 = new Developer("E102", "Rahul", 30000, 10000);
        Employee e3 = new Intern("E103", "Sneha", 15000);

        Employee employees[] = {e1, e2, e3};

        System.out.println("----- Employee Payroll -----");
        for (Employee e : employees) {
            e.showDetails();
            System.out.println("Total Salary: Rs." + e.calculateSalary());
            System.out.println("----------------------------");
        }
    }
}
