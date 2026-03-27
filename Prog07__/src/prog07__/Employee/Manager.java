package prog07__.Employee;

import prog07__.Printable;

public class Manager extends Employee implements Printable {
	
	public double bonus;

	public Manager(String name, int age, double baseSalary, double bonus) {
		super(name, age, baseSalary);
		this.bonus = bonus;
	} 	

	@Override
	protected double calculateSalary() {

		return baseSalary + bonus;
	}

	// Calls the method below and prints it on the screen
	@Override
	public void printDetails() {
		System.out.println(showInformation());
	}

}


