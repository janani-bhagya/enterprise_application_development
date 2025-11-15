
class Employee {
    private String name;
    private int id;
    private double baseSalary;

    // Constructor
    public Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    // Method to calculate salary
    public double calculateSalary() {
        return baseSalary;
    }

    // Method to display employee details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Base Salary: " + baseSalary);
    }

    // Method to promote the employee
    public void promote() {
        baseSalary += 1000; // Increase salary by 1000
        System.out.println(name + " has been promoted! New Base Salary: " + baseSalary);
    }
}

// Derived Class: Manager
class Manager extends Employee {
    private double bonus;

    // Constructor
    public Manager(String name, int id, double baseSalary, double bonus) {
        super(name, id, baseSalary);
        this.bonus = bonus;
    }

    // Getter and Setter for bonus
    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    // Override calculateSalary
    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }

    // Override displayDetails
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }

    // Override promote
    @Override
    public void promote() {
        setBaseSalary(getBaseSalary() + 2000); // Increase base salary
        bonus += 500; // Increase bonus
        System.out.println(getName() + " has been promoted! New Base Salary: " + getBaseSalary() + ", New Bonus: " + bonus);
    }
}

// Derived Class: Developer
class Developer extends Employee {
    private double projectAllowance;

    // Constructor
    public Developer(String name, int id, double baseSalary, double projectAllowance) {
        super(name, id, baseSalary);
        this.projectAllowance = projectAllowance;
    }

    // Getter and Setter for projectAllowance
    public double getProjectAllowance() {
        return projectAllowance;
    }

    public void setProjectAllowance(double projectAllowance) {
        this.projectAllowance = projectAllowance;
    }

    // Override calculateSalary
    @Override
    public double calculateSalary() {
        return getBaseSalary() + projectAllowance;
    }

    // Override displayDetails
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Project Allowance: " + projectAllowance);
        System.out.println("Total Salary: " + calculateSalary());
    }

    // Override promote
    @Override
    public void promote() {
        setBaseSalary(getBaseSalary() + 1500); 
        projectAllowance += 300; 
        System.out.println(getName() + " has been promoted! New Base Salary: " + getBaseSalary() + ", New Project Allowance: " + projectAllowance);
    }
}

// Main Class
public class EmployeeManagementSystem {
    public static void main(String[] args) {
        
        Manager manager = new Manager("Alice", 101, 5000, 2000);
        Developer developer = new Developer("Bob", 102, 4000, 1000);

        
        System.out.println("Manager Details:");
        manager.displayDetails();

        
        System.out.println("\nDeveloper Details:");
        developer.displayDetails();

        
        System.out.println("\nPromoting Manager...");
        manager.promote();

        
        System.out.println("\nPromoting Developer...");
        developer.promote();

       
        System.out.println("\nUpdated Manager Details:");
        manager.displayDetails();

        System.out.println("\nUpdated Developer Details:");
        developer.displayDetails();
    }
}


