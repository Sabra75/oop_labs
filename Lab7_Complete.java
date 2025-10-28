// Lab7_Complete.java
interface CurrencyStrategy {
    float changeTo(float amount);
    String getSymbol();
}

class USDollar implements CurrencyStrategy {
    @Override
    public float changeTo(float amount) {
        return amount * 3.75f;
    }
    
    @Override
    public String getSymbol() {
        return "$";
    }
}

class Euro implements CurrencyStrategy {
    @Override
    public float changeTo(float amount) {
        return amount * 4.10f;
    }
    
    @Override
    public String getSymbol() {
        return "€";
    }
}

abstract class Person {
    protected String name;
    
    public Person(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return name;
    }
}

class Employee extends Person {
    private float salary;
    public CurrencyStrategy currency;
    
    public Employee(String name) {
        super(name);
    }
    
    public float getSalary() {
        return salary;
    }
    
    public void setSalary(float salary) {
        this.salary = salary;
    }
    
    @Override
    public String toString() {
        if (currency != null) {
            float convertedSalary = currency.changeTo(salary);
            return name + ": " + currency.getSymbol() + convertedSalary;
        }
        return name + ": " + salary;
    }
}

class Student extends Person {
    private String major;
    
    public Student(String name, String major) {
        super(name);
        this.major = major;
    }
    
    public String getMajor() {
        return major;
    }
    
    public void setMajor(String major) {
        this.major = major;
    }
    
    @Override
    public String toString() {
        return name + " - " + major;
    }
}

class HR {
    private java.util.ArrayList<Person> people;
    
    public HR() {
        people = new java.util.ArrayList<>();
    }
    
    public void addPerson(Person person) {
        people.add(person);
    }
    
    public void displayAll() {
        for (Person person : people) {
            System.out.println(person.toString());
        }
    }
}

public class Lab7_Complete {
    public static void main(String[] args) {
        HR hr = new HR();
        
        Employee emp1 = new Employee("John");
        emp1.setSalary(5000);
        emp1.currency = new USDollar();
        
        Employee emp2 = new Employee("Sarah");
        emp2.setSalary(7000);
        emp2.currency = new Euro();
        
        Employee emp3 = new Employee("Mike");
        emp3.setSalary(6000);
        
        Student student1 = new Student("David", "Computer Science");
        Student student2 = new Student("Emma", "Engineering");
        
        hr.addPerson(emp1);
        hr.addPerson(emp2);
        hr.addPerson(emp3);
        hr.addPerson(student1);
        hr.addPerson(student2);
        
        System.out.println("=== All People in System ===");
        hr.displayAll();
        
        System.out.println("\n=== Currency Test ===");
        System.out.println("John with USD: " + emp1.toString());
        System.out.println("Sarah with Euro: " + emp2.toString());
        System.out.println("Mike without currency: " + emp3.toString());
    }
}