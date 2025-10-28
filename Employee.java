package lab4.myWork;

import java.util.Scanner;

// Employee class
class Employee {
    // Private fields
    private String name;
    private int employeeId;
    private String role;
    private double basicSalary;
    private double bonus;

    // Constructors
    public Employee() {
        this.basicSalary = 5000; // Default salary
    }

    public Employee(String name, int employeeId) {
        this();
        this.name = name;
        this.employeeId = employeeId;
    }

    public Employee(String name, int employeeId, String role) {
        this(name, employeeId);
        this.role = role;
    }

    public Employee(String name, int employeeId, String role, double basicSalary) {
        this(name, employeeId, role);
        this.basicSalary = basicSalary;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    // equals method to compare based on id
    public boolean equals(Employee emp) {
        return this.employeeId == emp.getEmployeeId();
    }

    // toString method
    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", employeeId=" + employeeId +
                ", role='" + role + '\'' +
                ", basicSalary=" + basicSalary +
                ", bonus=" + bonus +
                '}';
    }

    // Calculate total salary
    public double calculateTotalSalary() {
        return basicSalary + bonus;
    }

    // Display employee details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + employeeId);
        System.out.println("Role: " + role);
        System.out.println("Total Salary: " + calculateTotalSalary());
        System.out.println("----------------------");
    }
}

// Main class
public class Q0 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create employee objects
        Employee emp1 = null;
        Employee emp2 = null;

        while (true) {
            System.out.println("\n--- Employee Menu ---");
            System.out.println("1. Enter Employee Info");
            System.out.println("2. Display All Employees");
            System.out.println("3. Update Bonus or Salary");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    if (emp1 == null) {
                        System.out.println("Enter info for Employee 1:");
                        System.out.print("Name: ");
                        String name1 = scanner.nextLine();
                        System.out.print("ID: ");
                        int id1 = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Role: ");
                        String role1 = scanner.nextLine();
                        System.out.print("Salary: ");
                        double salary1 = scanner.nextDouble();
                        System.out.print("Bonus: ");
                        double bonus1 = scanner.nextDouble();
                        scanner.nextLine();
                        
                        emp1 = new Employee(name1, id1, role1, salary1);
                        emp1.setBonus(bonus1);
                        System.out.println("Employee 1 added.");
                    } else if (emp2 == null) {
                        System.out.println("Enter info for Employee 2:");
                        System.out.print("Name: ");
                        String name2 = scanner.nextLine();
                        System.out.print("ID: ");
                        int id2 = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Role: ");
                        String role2 = scanner.nextLine();
                        System.out.print("Salary: ");
                        double salary2 = scanner.nextDouble();
                        System.out.print("Bonus: ");
                        double bonus2 = scanner.nextDouble();
                        scanner.nextLine();
                        
                        emp2 = new Employee(name2, id2, role2, salary2);
                        emp2.setBonus(bonus2);
                        System.out.println("Employee 2 added.");
                    } else {
                        System.out.println("Both employee slots are filled.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Employee Info ---");
                    if (emp1 != null) {
                        emp1.displayDetails();
                    }
                    if (emp2 != null) {
                        emp2.displayDetails();
                    }
                    if (emp1 == null && emp2 == null) {
                        System.out.println("No employees entered yet.");
                    }
                    break;

                case 3:
                    System.out.print("Enter employee ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    boolean updated = false;

                    if (emp1 != null && emp1.getEmployeeId() == updateId) {
                        System.out.println("1. Update Salary");
                        System.out.println("2. Update Bonus");
                        int updateChoice = scanner.nextInt();
                        scanner.nextLine();
                        if (updateChoice == 1) {
                            System.out.print("New Salary: ");
                            emp1.setBasicSalary(scanner.nextDouble());
                            scanner.nextLine();
                            System.out.println("Salary updated.");
                        } else if (updateChoice == 2) {
                            System.out.print("New Bonus: ");
                            emp1.setBonus(scanner.nextDouble());
                            scanner.nextLine();
                            System.out.println("Bonus updated.");
                        }
                        updated = true;
                    } else if (emp2 != null && emp2.getEmployeeId() == updateId) {
                        System.out.println("1. Update Salary");
                        System.out.println("2. Update Bonus");
                        int updateChoice = scanner.nextInt();
                        scanner.nextLine();
                        if (updateChoice == 1) {
                            System.out.print("New Salary: ");
                            emp2.setBasicSalary(scanner.nextDouble());
                            scanner.nextLine();
                            System.out.println("Salary updated.");
                        } else if (updateChoice == 2) {
                            System.out.print("New Bonus: ");
                            emp2.setBonus(scanner.nextDouble());
                            scanner.nextLine();
                            System.out.println("Bonus updated.");
                        }
                        updated = true;
                    }

                    if (!updated) {
                        System.out.println("Employee ID not found.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}