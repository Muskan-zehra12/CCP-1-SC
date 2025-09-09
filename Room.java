import java.util.ArrayList;

public class Room {
    private String roomNumber;
    private ArrayList<Reservation> roomReservations = new ArrayList<>();

    public Room(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void allocateRoom(Reservation reservation) {
        roomReservations.add(reservation);
    }

    
    public void deallocateRoom(Reservation reservation) {
        roomReservations.remove(reservation);
    }
}
