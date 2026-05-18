public class Hotel {
    private final String name;
    private int rating;
    private int regularWeekdayRate;
    private int regularWeekendRate;

    public Hotel(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public int getRegularWeekdayRate() {
        return regularWeekdayRate;
    }

    public int getRegularWeekendRate() {
        return regularWeekendRate;
    }

    public void setRegularRates(int weekdayRate, int weekendRate) {
        this.regularWeekdayRate = weekdayRate;
        this.regularWeekendRate = weekendRate;
    }

    @Override
    public String toString() {
        return String.format("Hotel{name='%s', rating=%d, regularWeekdayRate=%d, regularWeekendRate=%d}",
                name, rating, regularWeekdayRate, regularWeekendRate);
    }
}
