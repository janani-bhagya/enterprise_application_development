 class ResortReservation extends Reservation {
    String roomNumber;

    public ResortReservation(int reservationID, String customerName, String date, String roomNumber) {
         super(reservationID, customerName, date);
         this.roomNumber = roomNumber;
     }
}
