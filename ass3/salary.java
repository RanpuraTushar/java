package ass3;

public class salary {
	    String name;
	    double basicSalary;

	    salary(String name, double basicSalary) {
	        this.name = name;
	        this.basicSalary = basicSalary;
	    }

	    double calculateHRA() {
	        return basicSalary > 50000 ? basicSalary * 0.20 : basicSalary * 0.10;
	    }

	    double calculateNetSalary() {
	        double hra = calculateHRA();
	        double da = 8000;
	        return basicSalary + hra + da;
	    }

	    void displaySalary() {
	        System.out.println(name + " - Net Salary: ₹" + calculateNetSalary());
	    }
	
    public static void main(String[] args) {

        salary[] employees = {
            new salary("Tushar", 60000),
            new salary("Ravi", 45000),
            new salary("Sneha", 52000),
            new salary("Mehul", 30000),
            new salary("Kiran", 70000)
        };

        for (salary e : employees) {
            e.displaySalary();
        }
    }
}