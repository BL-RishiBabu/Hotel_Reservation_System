public class Hotel {
    private final String name;
    private final int rating;
    private final int regularWeekdayRate;
    private final int regularWeekendRate;

    public Hotel(String name, int rating, int regularWeekdayRate, int regularWeekendRate) {
        this.name = name;
        this.rating = rating;
        this.regularWeekdayRate = regularWeekdayRate;
        this.regularWeekendRate = regularWeekendRate;
    }

    public String getName() {
        return name;
    }

    public int getRating() {
        return rating;
    }

    public int getRegularWeekdayRate() {
        return regularWeekdayRate;
    }

    public int getRegularWeekendRate() {
        return regularWeekendRate;
    }

    @Override
    public String toString() {
        return String.format("Hotel{name='%s', rating=%d, regularWeekdayRate=%d, regularWeekendRate=%d}",
                name, rating, regularWeekdayRate, regularWeekendRate);
    }
}
