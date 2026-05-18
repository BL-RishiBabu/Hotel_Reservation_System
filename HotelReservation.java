import java.util.ArrayList;
import java.util.List;

public class HotelReservation {
    private final List<Hotel> hotels = new ArrayList<>();

    public void addHotel(String name, int rating, int regularWeekdayRate, int regularWeekendRate) {
        hotels.add(new Hotel(name, rating, regularWeekdayRate, regularWeekendRate));
    }

    public List<Hotel> getHotels() {
        return new ArrayList<>(hotels);
    }

    public static void main(String[] args) {
        HotelReservation reservation = new HotelReservation();

        reservation.addHotel("Lakewood", 3, 110, 90);
        reservation.addHotel("Bridgewood", 4, 160, 60);
        reservation.addHotel("Ridgewood", 5, 220, 150);

        System.out.println("Welcome to Hotel Reservation Program");
        System.out.println("UC-1: Add hotel details with regular customer rates");
        System.out.println();
        System.out.println("Hotels in the system:");
        reservation.getHotels().forEach(System.out::println);
    }
}
