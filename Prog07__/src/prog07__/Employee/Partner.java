package prog07__.Employee;

import prog07__.Printable;

public class Partner extends Employee implements Printable {

	private int stockOptions;

	public Partner(String name, int age, double baseSalary, int stockOptions) { 
        super(name, age, baseSalary);
        this.stockOptions = stockOptions;
    }

	@Override
	protected double calculateSalary() {
		return baseSalary + (stockOptions * 122);
	}

	// Calls the method below and prints it on the screen
	@Override
	public void printDetails() {
		System.out.println(showInformation());
	}

}
