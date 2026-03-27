package prog07__.Employee;

import prog07__.Printable;

public class JuniorDeveloper extends Employee implements Printable {
	
	public int overtimeHours;

	public JuniorDeveloper(String name, int age, double baseSalary, int overtimeHours) {
		super(name, age, baseSalary);
		this.overtimeHours = overtimeHours;
	}
	
	@Override
	protected double calculateSalary() {

		double salary = baseSalary + (overtimeHours * 18);
		return salary;
	}

	// Calls the method below and prints it on the screen
	@Override
	public void printDetails() {
		System.out.println(showInformation());
	}

}
