public class Main {
    public static void main(String[] args) {
        GuestHouse guestHouse = new GuestHouse();
        ReserverPayer reserver = new ReserverPayer("Ali");
        Room room = new Room("Room101");

        Reservation r1 = new Reservation(1, room, reserver);

      
        reserver.addReservation(r1);
        room.allocateRoom(r1);
        guestHouse.addReservation(r1);

        System.out.println("Reservation created: #" + r1.getReservationNumber());

       
        String result = guestHouse.cancelReservation(1);
        System.out.println(result);

      
        System.out.println(guestHouse.cancelReservation(1));
    }
}
