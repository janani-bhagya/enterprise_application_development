class Developer extends Employee {
    public Developer(String name, String address, double salary) {
        super(name, address, salary, "Developer");
    }

    public void writeCode() {
        System.out.println(name + " is writing code.");
    }
}

