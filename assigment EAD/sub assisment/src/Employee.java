class Employee
{
    String name, address, jobTitle;
    double salary;

    public Employee(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    public double calculateBonus() {
        return salary * 0.1;
    }

    public void generatePerformanceReport() {
        System.out.println("Generating performance report for " + name);
    }

    public void displayDetails() {
        System.out.println("Name: " + name + "\nAddress: " + address +
                "\nSalary: $" + salary + "\nJob Title: " + jobTitle);
    }
}

