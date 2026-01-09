package index;

abstract class Employee{
	
	int id;
	String name;
	
	Employee(int id, String name){
		this.id = id;
		this.name = name;
	}
	
	abstract double calculateSalary();
	
}

class FullTimeEmployee extends Employee{
	
	double monthlySalary;
	
	FullTimeEmployee(int id, String name, double salary){
		super(id,name);
		this.monthlySalary = salary;
	}
	
	double calculateSalary() {
		return monthlySalary;
	}
}

class PartTimeEmployee extends Employee{
	
	int hoursWorked;
	double ratePerHour;
	
	PartTimeEmployee(int id, String name, int hours, double rate){
		super(id,name);
		this.hoursWorked = hours;
		this.ratePerHour = rate;
	}
	
	double calculateSalary() {
		return hoursWorked * ratePerHour;
	}
}

public class EmpMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e1 = new FullTimeEmployee(1, "Hari", 60000);
		Employee e2 = new PartTimeEmployee(2, "Hardik", 40, 250);
		
		System.out.println("Full Time Salary: " + e1.calculateSalary());
		System.out.println("Part Time Salary: " + e2.calculateSalary());

	}

}
