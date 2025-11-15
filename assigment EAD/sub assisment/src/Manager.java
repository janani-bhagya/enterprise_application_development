class Manager extends Employee {
    public Manager(String name, String address, double salary) {
        super(name, address, salary, "Manager");
    }

    public void manageProjects() {
        System.out.println(name + " is managing projects.");
    }
}