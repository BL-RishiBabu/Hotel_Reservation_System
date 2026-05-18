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

    public void addHotel(String name) {
        hotels.add(new Hotel(name));
    }

    public void addRatingToHotel(String hotelName, int rating) {
        Hotel hotel = hotels.stream()
                .filter(h -> h.getName().equalsIgnoreCase(hotelName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Hotel not found: " + hotelName));
        hotel.setRating(rating);
    }

    public void addRatesToHotel(String hotelName, int regularWeekdayRate, int regularWeekendRate) {
        Hotel hotel = hotels.stream()
                .filter(h -> h.getName().equalsIgnoreCase(hotelName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Hotel not found: " + hotelName));
        hotel.setRegularRates(regularWeekdayRate, regularWeekendRate);
    }

    public void addRewardRatesToHotel(String hotelName, int rewardWeekdayRate, int rewardWeekendRate) {
        Hotel hotel = hotels.stream()
                .filter(h -> h.getName().equalsIgnoreCase(hotelName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Hotel not found: " + hotelName));
        hotel.setRewardRates(rewardWeekdayRate, rewardWeekendRate);
    }

    public List<Hotel> getHotels() {
        return new ArrayList<>(hotels);
    }

    public Hotel findCheapestHotelForDateRange(LocalDate startDate, LocalDate endDate) {
        return hotels.stream()
                .min(Comparator.comparingInt(hotel -> calculateRegularCustomerCost(hotel, startDate, endDate)))
                .orElse(null);
    }

    public Hotel findCheapestBestRatedHotelForDateRange(LocalDate startDate, LocalDate endDate) {
        return hotels.stream()
                .min(Comparator.comparingInt((Hotel hotel) -> calculateRegularCustomerCost(hotel, startDate, endDate))
                        .thenComparing(Comparator.comparingInt(Hotel::getRating).reversed()))
                .orElse(null);
    }

    public Hotel findBestRatedHotelForDateRange(LocalDate startDate, LocalDate endDate) {
        return hotels.stream()
                .max(Comparator.comparingInt(Hotel::getRating)
                        .thenComparing(Comparator.comparingInt(hotel -> -calculateRegularCustomerCost(hotel, startDate, endDate))))
                .orElse(null);
    }

    public Hotel findCheapestHotelForDateRangeReward(LocalDate startDate, LocalDate endDate) {
        return hotels.stream()
                .min(Comparator.comparingInt(hotel -> calculateRewardCustomerCost(hotel, startDate, endDate)))
                .orElse(null);
    }

    public Hotel findCheapestBestRatedHotelForDateRangeReward(LocalDate startDate, LocalDate endDate) {
        return hotels.stream()
                .min(Comparator.comparingInt((Hotel hotel) -> calculateRewardCustomerCost(hotel, startDate, endDate))
                        .thenComparing(Comparator.comparingInt(Hotel::getRating).reversed()))
                .orElse(null);
    }

    public Hotel findCheapestBestRatedHotelForDateRangeRewardStreams(LocalDate startDate, LocalDate endDate) {
        int minCost = hotels.stream()
                .mapToInt(h -> calculateRewardCustomerCost(h, startDate, endDate))
                .min()
                .orElse(Integer.MAX_VALUE);

        return hotels.stream()
                .filter(h -> calculateRewardCustomerCost(h, startDate, endDate) == minCost)
                .max(Comparator.comparingInt(Hotel::getRating))
                .orElse(null);
    }

    public int calculateRewardCustomerCost(Hotel hotel, LocalDate startDate, LocalDate endDate) {
        int totalCost = 0;
        LocalDate currentDate = startDate;

        while (!currentDate.isAfter(endDate)) {
            DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
            if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                totalCost += hotel.getRewardWeekendRate();
            } else {
                totalCost += hotel.getRewardWeekdayRate();
            }
            currentDate = currentDate.plusDays(1);
        }

        return totalCost;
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

        reservation.addHotel("Lakewood");
        reservation.addHotel("Bridgewood");
        reservation.addHotel("Ridgewood");

        reservation.addRatingToHotel("Lakewood", 3);
        reservation.addRatingToHotel("Bridgewood", 4);
        reservation.addRatingToHotel("Ridgewood", 5);

        reservation.addRatesToHotel("Lakewood", 110, 90);
        reservation.addRatesToHotel("Bridgewood", 160, 60);
        reservation.addRatesToHotel("Ridgewood", 220, 150);

        reservation.addRewardRatesToHotel("Lakewood", 80, 80);
        reservation.addRewardRatesToHotel("Bridgewood", 110, 50);
        reservation.addRewardRatesToHotel("Ridgewood", 150, 100);

        System.out.println("Welcome to Hotel Reservation Program");
        System.out.println();

        System.out.println("Hotels in the system:");
        reservation.getHotels().forEach(System.out::println);
        System.out.println();

        LocalDate startDate = parseDate("15Sep2020");
        LocalDate endDate = parseDate("16Sep2020");
        Hotel cheapestHotel = reservation.findCheapestHotelForDateRange(startDate, endDate);
        int cheapestCost = cheapestHotel != null ? reservation.calculateRegularCustomerCost(cheapestHotel, startDate, endDate) : 0;

        Hotel cheapestBestRatedHotel = reservation.findCheapestBestRatedHotelForDateRange(startDate, endDate);
        int cheapestBestRatedCost = cheapestBestRatedHotel != null ? reservation.calculateRegularCustomerCost(cheapestBestRatedHotel, startDate, endDate) : 0;

        Hotel bestRatedHotel = reservation.findBestRatedHotelForDateRange(startDate, endDate);
        int bestRatedCost = bestRatedHotel != null ? reservation.calculateRegularCustomerCost(bestRatedHotel, startDate, endDate) : 0;

        Hotel cheapestRewardHotel = reservation.findCheapestHotelForDateRangeReward(startDate, endDate);
        int cheapestRewardCost = cheapestRewardHotel != null ? reservation.calculateRewardCustomerCost(cheapestRewardHotel, startDate, endDate) : 0;

        Hotel cheapestBestRatedRewardHotel = reservation.findCheapestBestRatedHotelForDateRangeReward(startDate, endDate);
        int cheapestBestRatedRewardCost = cheapestBestRatedRewardHotel != null ? reservation.calculateRewardCustomerCost(cheapestBestRatedRewardHotel, startDate, endDate) : 0;

        System.out.println("Search dates: " + startDate + " to " + endDate);
        System.out.println("Cheapest hotel for regular customer: " + (cheapestHotel != null ? cheapestHotel.getName() : "None"));
        System.out.println("Total cost: " + cheapestCost);
        System.out.println("Cheapest best rated hotel for regular customer: " + (cheapestBestRatedHotel != null ? cheapestBestRatedHotel.getName() : "None"));
        System.out.println("Total cost for cheapest best rated hotel: " + cheapestBestRatedCost);
        System.out.println("Best rated hotel for regular customer: " + (bestRatedHotel != null ? bestRatedHotel.getName() : "None"));
        System.out.println("Total cost for best rated hotel: " + bestRatedCost);
        System.out.println("Cheapest hotel for reward customer: " + (cheapestRewardHotel != null ? cheapestRewardHotel.getName() : "None"));
        System.out.println("Total cost for reward customer: " + cheapestRewardCost);
        System.out.println("Find the cheapest best rated hotel for a reward customer");
        System.out.println("Cheapest best rated hotel for reward customer: " + (cheapestBestRatedRewardHotel != null ? cheapestBestRatedRewardHotel.getName() : "None"));
        System.out.println("Total cost for cheapest best rated reward hotel: " + cheapestBestRatedRewardCost);

        Hotel cheapestBestRatedRewardHotelStreams = reservation.findCheapestBestRatedHotelForDateRangeRewardStreams(startDate, endDate);
        int cheapestBestRatedRewardCostStreams = cheapestBestRatedRewardHotelStreams != null ? reservation.calculateRewardCustomerCost(cheapestBestRatedRewardHotelStreams, startDate, endDate) : 0;
        System.out.println("UC-10: Find the cheapest best rated hotel for a reward customer using Java Streams");
        System.out.println("Cheapest best rated (streams) for reward customer: " + (cheapestBestRatedRewardHotelStreams != null ? cheapestBestRatedRewardHotelStreams.getName() : "None"));
        System.out.println("Total cost (streams): " + cheapestBestRatedRewardCostStreams);
    }
}
