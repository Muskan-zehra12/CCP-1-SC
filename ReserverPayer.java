import java.util.HashMap;

public class ReserverPayer {
    private String name;
    private HashMap<Integer, Reservation> myReservations = new HashMap<>();

    public ReserverPayer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addReservation(Reservation reservation) {
        myReservations.put(reservation.getReservationNumber(), reservation);
    }

  
    public void removeReservation(int reservationNumber) {
        if (reservationNumber > 0 && myReservations.containsKey(reservationNumber)) {
            myReservations.remove(reservationNumber);
        }
    }
}
