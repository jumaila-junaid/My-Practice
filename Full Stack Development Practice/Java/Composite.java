public class Composite {
    public static void main(String[] args) {
        Hotel obj = new Hotel("FiveStar");
        obj.dis();
    }
}

class Room {
    public void display() {
        System.out.println("room is available");
    }
}

class Hotel {
    String hotelname;
    Room room;

    public Hotel(String hotelname) {
        this.hotelname = hotelname;
        room = new Room();
    }

    public void dis() {
        System.out.println("available");
        room.display();
    }
}
