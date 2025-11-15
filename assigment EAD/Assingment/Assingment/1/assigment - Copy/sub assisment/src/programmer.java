 class Programmer extends Employee
 {
    public Programmer(String name, String address, double salary) {
        super(name, address, salary, "Programmer");
    }

    public void debugCode() {
        System.out.println(name + " is debugging code.");
    }
}

