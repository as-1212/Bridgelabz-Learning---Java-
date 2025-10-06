import java.util.Scanner;

class Room {
    String roomNumber;
    String roomType;
    double pricePerNight;
    boolean isAvailable;
    int maxOccupancy;

    Room(String roomNumber, String roomType, double pricePerNight, int maxOccupancy) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.maxOccupancy = maxOccupancy;
        this.isAvailable = true;
    }
}

class Guest {
    String guestId;
    String guestName;
    String phoneNumber;
    String email;
    List<String> bookingHistory;

    Guest(String guestId, String guestName, String phoneNumber, String email) {
        this.guestId = guestId;
        this.guestName = guestName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.bookingHistory = new ArrayList<>();
    }
}

class Booking {
    String bookingId;
    Guest guest;
    Room room;
    String checkInDate;
    String checkOutDate;
    double totalAmount;

    static int totalBookings = 0;
    static double hotelRevenue = 0;
    static String hotelName = "Grand Palace Hotel";

    Booking(String bookingId, Guest guest, Room room, String checkInDate, String checkOutDate, int nights) {
        this.bookingId = bookingId;
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalAmount = nights * room.pricePerNight;

        totalBookings++;
        hotelRevenue += this.totalAmount;
        guest.bookingHistory.add(bookingId);
        room.isAvailable = false;
    }

    static double getTotalRevenue() {
        return hotelRevenue;
    }
}

class HotelSystem {
    List<Room> rooms = new ArrayList<>();
    List<Guest> guests = new ArrayList<>();
    List<Booking> bookings = new ArrayList<>();

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void registerGuest(Guest guest) {
        guests.add(guest);
    }

    public Room checkAvailability(String roomType) {
        for (Room r : rooms) {
            if (r.roomType.equalsIgnoreCase(roomType) && r.isAvailable) {
                return r;
            }
        }
        return null;
    }

    public Booking makeReservation(String bookingId, Guest guest, String roomType,
                                   String checkIn, String checkOut, int nights) {
        Room availableRoom = checkAvailability(roomType);
        if (availableRoom != null) {
            Booking b = new Booking(bookingId, guest, availableRoom, checkIn, checkOut, nights);
            bookings.add(b);
            System.out.println("✅ Reservation successful! Booking ID: " + bookingId);
            return b;
        } else {
            System.out.println("❌ No available rooms of type: " + roomType);
            return null;
        }
    }

    public void cancelReservation(String bookingId) {
        for (Booking b : bookings) {
            if (b.bookingId.equals(bookingId)) {
                b.room.isAvailable = true;
                bookings.remove(b);
                System.out.println("⚠️ Booking " + bookingId + " cancelled.");
                return;
            }
        }
        System.out.println("❌ Booking not found!");
    }

    public void calculateBill(String bookingId) {
        for (Booking b : bookings) {
            if (b.bookingId.equals(bookingId)) {
                System.out.println("💰 Total bill for " + bookingId + ": ₹" + b.totalAmount);
                return;
            }
        }
        System.out.println("❌ Booking not found!");
    }
}

public class HotelReservation {
    public static void main(String[] args) {
        HotelSystem hotel = new HotelSystem();

        // Adding rooms
        hotel.addRoom(new Room("101", "Single", 2000, 1));
        hotel.addRoom(new Room("102", "Double", 3500, 2));
        hotel.addRoom(new Room("201", "Suite", 6000, 4));

        // Register guests
        Guest g1 = new Guest("G01", "Rahul Sharma", "9876543210", "rahul@gmail.com");
        Guest g2 = new Guest("G02", "Priya Verma", "8765432109", "priya@gmail.com");
        hotel.registerGuest(g1);
        hotel.registerGuest(g2);

        // Make bookings
        Booking b1 = hotel.makeReservation("B001", g1, "Single", "2025-09-01", "2025-09-03", 2);
        Booking b2 = hotel.makeReservation("B002", g2, "Suite", "2025-09-05", "2025-09-08", 3);

        // Calculate bills
        hotel.calculateBill("B001");
        hotel.calculateBill("B002");

        // Cancel one booking
        hotel.cancelReservation("B001");

        // Show hotel revenue
        System.out.println("🏨 Total Revenue of " + Booking.hotelName + ": ₹" + Booking.getTotalRevenue());
    }
}
