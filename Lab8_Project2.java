import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

// Interface for student operations
interface StudentOperations {
    void enterMarks(Scanner scanner);
    void displayMarksInfo();
    void displayStudentDetails();
}

// Abstract class for common student properties and methods
abstract class Student implements StudentOperations {
    protected String kkuId;
    protected String name;
    protected int numCourses;
    protected int[] marks;
    
    public Student(String kkuId, String name, int numCourses) {
        this.kkuId = kkuId;
        this.name = name;
        this.numCourses = numCourses;
        this.marks = new int[numCourses];
    }
    
    // Abstract method for pass percentage (to be implemented by subclasses)
    public abstract double getPassPercentage();
    
    // Getters and setters (Encapsulation)
    public String getKkuId() { return kkuId; }
    public String getName() { return name; }
    public int getNumCourses() { return numCourses; }
    public int[] getMarks() { return marks; }
    
    public void setMarks(int[] marks) { 
        if (marks.length == numCourses) {
            this.marks = marks;
        }
    }
    
    public void editMark(int courseIndex, int newMark) {
        if (courseIndex >= 0 && courseIndex < numCourses && newMark >= 0 && newMark <= 100) {
            marks[courseIndex] = newMark;
        }
    }
    
    // Common implementation for entering marks
    @Override
    public void enterMarks(Scanner scanner) {
        System.out.println("Enter Marks for " + numCourses + " subjects:");
        for (int i = 0; i < numCourses; i++) {
            while (true) {
                try {
                    System.out.print("Mark for course " + (i + 1) + ": ");
                    int mark = scanner.nextInt();
                    if (mark >= 0 && mark <= 100) {
                        marks[i] = mark;
                        break;
                    } else {
                        System.out.println("Invalid mark! Please enter between 0-100.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Please enter a number.");
                    scanner.next(); // clear invalid input
                }
            }
        }
    }
    
    // Common implementation for displaying marks info
    @Override
    public void displayMarksInfo() {
        System.out.println("\n--- Marks Information ---");
        System.out.println("Name: " + name);
        System.out.println("KKU ID: " + kkuId);
        
        int total = 0;
        int max = marks[0];
        int min = marks[0];
        
        System.out.println("Course Marks:");
        for (int i = 0; i < numCourses; i++) {
            System.out.println("Course " + (i + 1) + ": " + marks[i] + 
                             " (" + (marks[i] >= getPassPercentage() * 100 ? "P" : "F") + ")");
            total += marks[i];
            if (marks[i] > max) max = marks[i];
            if (marks[i] < min) min = marks[i];
        }
        
        double average = (double) total / numCourses;
        System.out.printf("Average: %.1f\n", average);
        System.out.println("Maximum Mark: " + max);
        System.out.println("Minimum Mark: " + min);
    }
    
    // Common implementation for displaying student details
    @Override
    public void displayStudentDetails() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("KKU ID: " + kkuId);
        System.out.println("Number of Courses: " + numCourses);
        System.out.println("Student Type: " + this.getClass().getSimpleName());
        System.out.println("Pass Percentage Required: " + (getPassPercentage() * 100) + "%");
    }
}

// Undergraduate Student class
class UndergradStudent extends Student {
    public UndergradStudent(String kkuId, String name, int numCourses) {
        super(kkuId, name, numCourses);
    }
    
    @Override
    public double getPassPercentage() {
        return 0.60; // 60% for undergraduate
    }
}

// Graduate Student class
class GradStudent extends Student {
    public GradStudent(String kkuId, String name, int numCourses) {
        super(kkuId, name, numCourses);
    }
    
    @Override
    public double getPassPercentage() {
        return 0.80; // 80% for graduate
    }
}

// Registration System class
class RegistrationSystem {
    private List<Student> students;
    
    public RegistrationSystem() {
        this.students = new ArrayList<>();
    }
    
    public void addStudent(Student student) {
        students.add(student);
    }
    
    public List<Student> getStudents() {
        return students;
    }
    
    public Student getStudent(int index) {
        if (index >= 0 && index < students.size()) {
            return students.get(index);
        }
        return null;
    }
    
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        
        System.out.println("\n--- All Registered Students ---");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName() + 
                             " (" + students.get(i).getKkuId() + ") - " + 
                             students.get(i).getClass().getSimpleName());
        }
    }
}

// Main class
public class Lab8_Project2 {
    private static RegistrationSystem registrationSystem = new RegistrationSystem();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== Student Management System ===");
        
        while (true) {
            displayMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    enterStudentDetails();
                    break;
                case 2:
                    enterMarks();
                    break;
                case 3:
                    displayMarksInfo();
                    break;
                case 4:
                    displayStudentDetails();
                    break;
                case 5:
                    editMarks();
                    break;
                case 6:
                    System.out.println("Thank you for using the system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n=== Menu ===");
        System.out.println("1. Enter Student Details");
        System.out.println("2. Enter Marks");
        System.out.println("3. Display Marks Info.");
        System.out.println("4. Display Student Details");
        System.out.println("5. Edit Marks");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static int getChoice() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.next(); // clear invalid input
            return -1;
        }
    }
    
    private static void enterStudentDetails() {
        scanner.nextLine(); // clear buffer
        
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();
        
        // Convert to title case
        name = toTitleCase(name);
        
        String kkuId;
        while (true) {
            System.out.print("Enter KKU ID Number: ");
            kkuId = scanner.nextLine().trim();
            
            if (isValidKkuId(kkuId)) {
                break;
            } else {
                System.out.println("Invalid KKU ID! Must start with 4 and be 9 digits.");
            }
        }
        
        int numCourses;
        while (true) {
            System.out.print("How many courses last semester? ");
            try {
                numCourses = scanner.nextInt();
                if (numCourses > 0 && numCourses <= 5) {
                    break;
                } else {
                    System.out.println("Number of courses must be between 1-5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next();
            }
        }
        
        // Ask for student type
        System.out.print("Student Type (1 for Undergraduate, 2 for Graduate): ");
        int studentType = scanner.nextInt();
        
        Student student;
        if (studentType == 2) {
            student = new GradStudent(kkuId, name, numCourses);
        } else {
            student = new UndergradStudent(kkuId, name, numCourses);
        }
        
        registrationSystem.addStudent(student);
        System.out.println("Student registered successfully!");
    }
    
    private static void enterMarks() {
        if (registrationSystem.getStudents().isEmpty()) {
            System.out.println("No students registered. Please enter student details first.");
            return;
        }
        
        registrationSystem.displayAllStudents();
        System.out.print("Select student (enter number): ");
        int studentIndex = scanner.nextInt() - 1;
        
        Student student = registrationSystem.getStudent(studentIndex);
        if (student != null) {
            student.enterMarks(scanner);
        } else {
            System.out.println("Invalid student selection!");
        }
    }
    
    private static void displayMarksInfo() {
        if (registrationSystem.getStudents().isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        
        registrationSystem.displayAllStudents();
        System.out.print("Select student (enter number): ");
        int studentIndex = scanner.nextInt() - 1;
        
        Student student = registrationSystem.getStudent(studentIndex);
        if (student != null) {
            student.displayMarksInfo();
        } else {
            System.out.println("Invalid student selection!");
        }
    }
    
    private static void displayStudentDetails() {
        if (registrationSystem.getStudents().isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        
        registrationSystem.displayAllStudents();
        System.out.print("Select student (enter number): ");
        int studentIndex = scanner.nextInt() - 1;
        
        Student student = registrationSystem.getStudent(studentIndex);
        if (student != null) {
            student.displayStudentDetails();
        } else {
            System.out.println("Invalid student selection!");
        }
    }
    
    private static void editMarks() {
        if (registrationSystem.getStudents().isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        
        registrationSystem.displayAllStudents();
        System.out.print("Select student (enter number): ");
        int studentIndex = scanner.nextInt() - 1;
        
        Student student = registrationSystem.getStudent(studentIndex);
        if (student != null) {
            System.out.print("Enter course number to edit (1-" + student.getNumCourses() + "): ");
            int courseIndex = scanner.nextInt() - 1;
            
            if (courseIndex >= 0 && courseIndex < student.getNumCourses()) {
                System.out.print("Enter new mark: ");
                int newMark = scanner.nextInt();
                student.editMark(courseIndex, newMark);
                System.out.println("Mark updated successfully!");
            } else {
                System.out.println("Invalid course number!");
            }
        } else {
            System.out.println("Invalid student selection!");
        }
    }
    
    private static String toTitleCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        
        String[] words = str.split("\\s+");
        StringBuilder titleCase = new StringBuilder();
        
        for (String word : words) {
            if (!word.isEmpty()) {
                titleCase.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase())
                        .append(" ");
            }
        }
        
        return titleCase.toString().trim();
    }
    
    private static boolean isValidKkuId(String kkuId) {
        return kkuId.matches("4\\d{8}"); // Starts with 4 and has 9 digits total
    }
}