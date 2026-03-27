This is a console-based Java application designed to manage a company's workforce. The project serves as a practical implementation of Object-Oriented Programming (OOP) concepts, including inheritance, polymorphism, abstract classes, and interfaces.

Functions

Allows users to add different types of employees, such as Partners, General Managers, Managers, and Senior/Junior Developers.

1 - Dynamic Salary Calculation: Each employee role implements its own unique salary logic based on specific parameters like base salary, bonuses, overtime hours, or stock options.

2 - Employee Tracking: Features an interactive menu to view the complete list of registered employees or search for a specific staff member by name.

3 - Clean Architecture: Utilizes abstract classes (Employee) and interfaces (Printable) to enforce consistency and clean code practices across all specific employee types.

How to use it 

1 - Registering an Employee (Option 1): The system will first ask you to select the employee's role (Partner, General Manager, Manager, Senior Developer, or Junior Developer). Then, it will prompt you for common details (Name, Age, Base Salary) followed by role-specific data (e.g., bonus amount or overtime hours).

2 - Showing Details (Option 2): Prints a list of all registered employees, displaying their name, age, and dynamically calculated final salary.

3 - Searching (Option 3): Type an employee's exact name to retrieve and view their specific details.

4 - Exiting (Option 4): Safely terminates the program.
