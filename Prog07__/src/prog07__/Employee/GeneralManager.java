package prog07__.Employee;

import prog07__.Printable;

public class GeneralManager extends Employee implements Printable {

	private double bonus;

	public GeneralManager(String name, int age, double baseSalary, double bonus) {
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
