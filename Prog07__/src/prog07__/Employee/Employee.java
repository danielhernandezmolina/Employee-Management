package prog07__.Employee;

public abstract class Employee  {

	public String name;
	protected int age; 
	protected double baseSalary;
	
	protected Employee(String name, int age, double baseSalary) {
		this.name = name;
		this.age = age;
		this.baseSalary = baseSalary;
	}
	
	protected abstract double calculateSalary();
	
	public String showInformation() {
		return "[Name=" + name + ", Final salary=" + calculateSalary() + ", Age=" + age + "]";
	};
	
}


