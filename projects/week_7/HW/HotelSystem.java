class Hotel {
    void book(String type, int nights) {
        int price = nights * 1000;
        System.out.println("Standard Booking: " + type + " for " + nights + " nights = " + price);
    }
    void book(String type, int nights, double multiplier) {
        double price = nights * 1000 * multiplier;
        System.out.println("Seasonal Booking: " + type + " = " + price);
    }
    void book(String type, int nights, double discount, int meals) {
        double base = nights * 1000;
        double finalPrice = base - base * discount / 100 + meals * 200;
        System.out.println("Corporate Booking: " + type + " = " + finalPrice);
    }
    void book(String type, int nights, int guests, int decor, int catering) {
        double cost = nights * 1000 + guests * 500 + decor + catering;
        System.out.println("Wedding Package: " + type + " = " + cost);
    }
}
public class HotelSystem {
    public static void main(String[] args) {
        Hotel h = new Hotel();
        h.book("Deluxe", 3);
        h.book("Suite", 2, 1.5);
        h.book("Business", 5, 10, 3);
        h.book("Banquet Hall", 1, 200, 5000, 10000);
    }
}
