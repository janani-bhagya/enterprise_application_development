public class Main {
    public static void main(String[] args) {
        ResortReservation resort = new ResortReservation(101, "Alice", "2024-12-25", "R23");
        RailwayReservation railway = new RailwayReservation(202, "Bob", "2024-12-30", "S12");

        resort.checkReservationStatus();
        resort.modifyReservation("2024-12-26");

        railway.checkReservationStatus();
        railway.modifyReservation("2024-12-31");
    }
}