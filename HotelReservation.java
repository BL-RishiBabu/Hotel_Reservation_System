import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class HotelReservation {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dMMMyyyy", Locale.ENGLISH);
    private final List<Hotel> hotels = new ArrayList<>();

    public void addHotel(String name, int rating) {
        hotels.add(new Hotel(name, rating));
    }

    public void addRatesToHotel(String hotelName, int regularWeekdayRate, int regularWeekendRate) {
        Hotel hotel = hotels.stream()
                .filter(h -> h.getName().equalsIgnoreCase(hotelName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Hotel not found: " + hotelName));
        hotel.setRegularRates(regularWeekdayRate, regularWeekendRate);
    }

    public List<Hotel> getHotels() {
        return new ArrayList<>(hotels);
    }

    public Hotel findCheapestHotelForDateRange(LocalDate startDate, LocalDate endDate) {
        return hotels.stream()
                .min(Comparator.comparingInt(hotel -> calculateRegularCustomerCost(hotel, startDate, endDate)))
                .orElse(null);
    }

    public int calculateRegularCustomerCost(Hotel hotel, LocalDate startDate, LocalDate endDate) {
        int totalCost = 0;
        LocalDate currentDate = startDate;

        while (!currentDate.isAfter(endDate)) {
            DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
            if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                totalCost += hotel.getRegularWeekendRate();
            } else {
                totalCost += hotel.getRegularWeekdayRate();
            }
            currentDate = currentDate.plusDays(1);
        }

        return totalCost;
    }

    public static LocalDate parseDate(String dateString) {
        try {
            return LocalDate.parse(dateString, DATE_FORMAT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date: " + dateString + ". Expected format is ddMMMyyyy.", e);
        }
    }

    public static void main(String[] args) {
        HotelReservation reservation = new HotelReservation();

        reservation.addHotel("Lakewood", 3);
        reservation.addHotel("Bridgewood", 4);
        reservation.addHotel("Ridgewood", 5);

        reservation.addRatesToHotel("Lakewood", 110, 90);
        reservation.addRatesToHotel("Bridgewood", 160, 60);
        reservation.addRatesToHotel("Ridgewood", 220, 150);

        System.out.println("Welcome to Hotel Reservation Program");
        System.out.println();

        System.out.println("Hotels in the system:");
        reservation.getHotels().forEach(System.out::println);
        System.out.println();

        LocalDate startDate = parseDate("15Sep2020");
        LocalDate endDate = parseDate("16Sep2020");
        Hotel cheapestHotel = reservation.findCheapestHotelForDateRange(startDate, endDate);
        int cheapestCost = cheapestHotel != null ? reservation.calculateRegularCustomerCost(cheapestHotel, startDate, endDate) : 0;

        System.out.println("UC-4: Find the cheapest hotel for a given date range based on weekday and weekend rates");
        System.out.println("Search dates: " + startDate + " to " + endDate);
        System.out.println("Cheapest hotel for regular customer: " + (cheapestHotel != null ? cheapestHotel.getName() : "None"));
        System.out.println("Total cost: " + cheapestCost);
    }
}
