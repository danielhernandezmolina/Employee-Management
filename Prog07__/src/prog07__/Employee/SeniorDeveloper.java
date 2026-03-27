package prog07__.Employee;

import prog07__.Printable;

public class SeniorDeveloper extends Employee implements Printable {

	public int hoursWorked;

	public SeniorDeveloper(String name, int age, double baseSalary, int hoursWorked) {
		super(name, age, baseSalary);
		this.hoursWorked = hoursWorked;
	}

	@Override
	protected double calculateSalary() {

		return baseSalary + (hoursWorked * 35);
	}

    // Calls the method below and prints it on the screen
	@Override
	public void printDetails() {
		System.out.println(showInformation());
	}
	
}
