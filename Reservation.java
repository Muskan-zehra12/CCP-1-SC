public class Reservation {
    private int reservationNumber;
    private Room room;
    private ReserverPayer reserver;

    public Reservation(int reservationNumber, Room room, ReserverPayer reserver) {
        this.reservationNumber = reservationNumber;
        this.room = room;
        this.reserver = reserver;
    }

    public int getReservationNumber() {
        return reservationNumber;
    }

    public Room getRoom() {
        return room;
    }

    public ReserverPayer getReserver() {
        return reserver;
    }
}
