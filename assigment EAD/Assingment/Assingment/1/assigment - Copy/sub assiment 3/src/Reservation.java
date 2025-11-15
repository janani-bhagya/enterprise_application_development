public class Reservation {
    int reservationID;
    String customerName, date;

    public Reservation(int reservationID, String customerName, String date) {
        this.reservationID = reservationID;
        this.customerName = customerName;
        this.date = date;
    }

    public void checkReservationStatus() {
        System.out.println("Reservation " + reservationID + " is confirmed for " + customerName + " on " + date);
    }

    public void modifyReservation(String newDate) {
        this.date = newDate;
        System.out.println("Reservation updated to new date: " + date);
    }
}
