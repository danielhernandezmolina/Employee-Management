package prog07__;

import java.util.ArrayList;
import prog07__.Employee.Employee;

public class Company {

	ArrayList<Employee> employees = new ArrayList<Employee>();

	/**
	 * Adds the employee to the list and returns true if added successfully.
	 * * @param e
	 * @return
	 */
	public boolean addEmployee(Employee e) {

		// Add employee to the array and check that it was added successfully
		employees.add(e);

		if (employees.contains(e)) {
			return true;
		}

		return false;
	}

	/**
	 * Returns the employee if it exists or null otherwise.
	 * * @param name
	 * @return
	 */
	public Employee searchEmployee(String name) {

		for (Employee employee : employees) {

			// Iterates through the array and when the name matches, returns the employee
			if (employee.name.equalsIgnoreCase(name)) {
				return employee;
			}

		}

		return null;
	}

	/**
	 * Iterates through the list and invokes printDetails() for each employee.
	 * */
	public void printEmployeeDetails() {

		System.out.println("Printing employee details: ");
		for (Employee employee : employees) {

			System.out.println(" - " + employee.showInformation()); 

		}

	}

}