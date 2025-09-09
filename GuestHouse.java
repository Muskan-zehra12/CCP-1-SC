import java.util.HashMap;

public class GuestHouse {
    private HashMap<Integer, Reservation> reservations = new HashMap<>();

    /**
     * Cancels the specified reservation by removing the reservation
     * from the guest house's reservations, removing it from the reserverPayer's
     * reservations and deallocating the room allocated to this reservation.
     *
     * @param reservationNumber the number of the reservation to cancel
     * @return feedback text about the cancelled reservation
     */
    public String cancelReservation(int reservationNumber) {
      
        if (reservationNumber <= 0) {
            return "❌ Invalid reservation number.";
        }

       
        Reservation reservation = reservations.get(reservationNumber);

       
        if (reservation == null) {
            return "❌ Reservation not found.";
        }

        
        if (reservation.getReserver() != null) {
            reservation.getReserver().removeReservation(reservationNumber);
        }

       
        if (reservation.getRoom() != null) {
            reservation.getRoom().deallocateRoom(reservation);
        }

      
        reservations.remove(reservationNumber);

        return "✅ Reservation " + reservationNumber + " has been successfully cancelled.";
    }

   
    public void addReservation(Reservation reservation) {
        reservations.put(reservation.getReservationNumber(), reservation);
    }
}
