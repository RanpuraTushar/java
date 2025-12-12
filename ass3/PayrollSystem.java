//que_2


package ass3;

interface SalaryRules {
    double calculateGross();
    double calculateNet();
}

class Employee {
    int id;
    String name;
    double basicSalary;

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }
}

class FullTimeEmployee extends Employee implements SalaryRules {
    FullTimeEmployee(int id, String name, double basicSalary) {
        super(id, name, basicSalary);
    }

    public double calculateGross() {
        return basicSalary + 10000; // Allowance
    }

    public double calculateNet() {
        return calculateGross() - 2000; // Tax
    }
}

class PartTimeEmployee extends Employee implements SalaryRules {
    PartTimeEmployee(int id, String name, double basicSalary) {
        super(id, name, basicSalary);
    }

    public double calculateGross() {
        return basicSalary + 3000;
    }

    public double calculateNet() {
        return calculateGross() - 500;
    }
}

public class PayrollSystem {
    public static void main(String[] args) {
        SalaryRules e1 = new FullTimeEmployee(101, "Amit", 50000);
        SalaryRules e2 = new FullTimeEmployee(102, "Neha", 55000);
        SalaryRules e3 = new PartTimeEmployee(201, "Raj", 20000);
        SalaryRules e4 = new PartTimeEmployee(202, "Simran", 25000);

        System.out.println("Full-Time Gross: ₹" + e1.calculateGross() + ", Net: ₹" + e1.calculateNet());
        System.out.println("Full-Time Gross: ₹" + e2.calculateGross() + ", Net: ₹" + e2.calculateNet());
        System.out.println("Part-Time Gross: ₹" + e3.calculateGross() + ", Net: ₹" + e3.calculateNet());
        System.out.println("Part-Time Gross: ₹" + e4.calculateGross() + ", Net: ₹" + e4.calculateNet());
    }
}