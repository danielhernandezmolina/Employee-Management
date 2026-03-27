package prog07__;

import java.util.Scanner;

import prog07__.Employee.JuniorDeveloper;
import prog07__.Employee.SeniorDeveloper;
import prog07__.Employee.Employee;
import prog07__.Employee.GeneralManager;
import prog07__.Employee.Manager;
import prog07__.Employee.Partner;

public class Main {

	static Scanner input = new Scanner(System.in);

	public static Company company = new Company();

	public static void main(String[] args) {

		int opt = 1;

		do {

			// Show the menu
			opt = showMenu();
			if (opt < 0) {
				System.out.println("The option you pressed is incorrect. Type between 1 and 4");
				continue;
			}

			switch (opt) {

			// Register employee
			case 1:
				registerEmployee();
				break;

			// Show employee details
			case 2:
				company.printEmployeeDetails();
				break;

			// Search employee by name
			case 3:
				searchEmployeeByName();
				break;

			// Exit
			case 4:

				System.out.println("Exiting the program...");
				break;

			default:
				break;
			}

		} while (opt != 4);

	}

	private static int showMenu() {

		int opt = 0;

		System.out.println("--- INTERACTIVE MENU ---");
		System.out.println("1.Register employee");
		System.out.println("2.Show employee details");
		System.out.println("3.Search employee by name");
		System.out.println("4.Exit");

		try {
			opt = Integer.parseInt(input.nextLine());
		} catch (NumberFormatException e) {

			System.out.println("Error: You must enter a number.\n");
			opt = -1; // Force an invalid value so the loop repeats
		}

		return opt;
	}

	private static void registerEmployee() {

		// 1. Request employee type
		int employeeType = -1;

		do {

			System.out.println("Select employee type:");
			System.out.println("1.Partner");
			System.out.println("2.GeneralManager");
			System.out.println("3.Manager");
			System.out.println("4.SeniorDeveloper");
			System.out.println("5.JuniorDeveloper");

			employeeType = Integer.parseInt(input.nextLine());

		} while (employeeType < 1 || employeeType > 5);

		// 2. Request common data
		int age = 0;
		double baseSalary = 0;

		System.out.println("Enter your name: ");
		String name = input.nextLine();

		do {
			System.out.println("Enter your age: ");
			age = Integer.parseInt(input.nextLine());
		} while (age < 16);

		do {
			System.out.println("Enter your base salary: ");
			baseSalary = Double.parseDouble(input.nextLine());
		} while (baseSalary <= 0);

		// 3. Request specific data according to the employee type
		Employee employee = requestSpecificData(employeeType, name, age, baseSalary);

		// 4. Save the employee data in the company
		company.addEmployee(employee);

	}

	public static Employee requestSpecificData(int employeeType, String name, int age, double baseSalary) {

		int stockOptions = 0;
		double generalManagerBonus = 0;
		double managerBonus = 0;
		int hoursWorked = 0;
		int overtimeHours = 0;

		switch (employeeType) {

		// 1.Partner
		case 1:
			do {
				// Ask for the specific information of their position
				System.out.println("Enter the Stock options:");
				stockOptions = Integer.parseInt(input.nextLine());

			} while (stockOptions < 0);

			return new Partner(name, age, baseSalary, stockOptions);

		// 2.GeneralManager
		case 2:
			do {
				// Ask for the specific information of their position
				System.out.println("Enter the bonus:");
				generalManagerBonus = Double.parseDouble(input.nextLine());

			} while (generalManagerBonus < 0);

			return new GeneralManager(name, age, baseSalary, generalManagerBonus);

		// 3.Manager
		case 3:
			do {
				// Ask for the specific information of their position
				System.out.println("Enter the bonus:");
				managerBonus = Double.parseDouble(input.nextLine());

			} while (managerBonus < 0);

			return new Manager(name, age, baseSalary, managerBonus);

		// 4.SeniorDeveloper
		case 4:
			do {
				// Ask for the specific information of their position
				System.out.println("Enter the number of hours worked:");
				hoursWorked = Integer.parseInt(input.nextLine());

			} while (hoursWorked < 0);

			return new SeniorDeveloper(name, age, baseSalary, hoursWorked);

		// 5.JuniorDeveloper
		case 5:
			do {
				// Ask for the specific information of their position
				System.out.println("Enter the number of overtime hours worked:");
				overtimeHours = Integer.parseInt(input.nextLine());
			} while (overtimeHours < 0);

			return new JuniorDeveloper(name, age, baseSalary, overtimeHours);

		}
		return null;

	}

	public static void searchEmployeeByName() {

		System.out.println("Enter the name of the employee you want to search for: ");
		String searchedEmployee = input.nextLine();

		// Employee equals what the employee search returns
		Employee employee = company.searchEmployee(searchedEmployee);
		if (employee != null) {
			System.out.println(employee.showInformation());
		} else {
			System.out.println("Employee " + searchedEmployee + " not found");
		}
	}

}
