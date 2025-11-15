public class main
{
    public static void main(String[] args) {
        Manager manager = new Manager("Alice", "123 Street", 90000);
        Developer developer = new Developer("Bob", "456 Avenue", 70000);
        Programmer programmer = new Programmer("Charlie", "789 Boulevard", 60000);

        manager.displayDetails();
        manager.manageProjects();
        System.out.println("Bonus: $" + manager.calculateBonus());

        developer.displayDetails();
        developer.writeCode();
        System.out.println("Bonus: $" + developer.calculateBonus());

        programmer.displayDetails();
        programmer.debugCode();
        System.out.println("Bonus: $" + programmer.calculateBonus());
    }
}
