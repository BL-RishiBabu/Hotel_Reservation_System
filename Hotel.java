public class Hotel {
    private final String name;
    private int rating;
    private int regularWeekdayRate;
    private int regularWeekendRate;
    private int rewardWeekdayRate;
    private int rewardWeekendRate;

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

    public int getRewardWeekdayRate() {
        return rewardWeekdayRate;
    }

    public int getRegularWeekendRate() {
        return regularWeekendRate;
    }

    public int getRewardWeekendRate() {
        return rewardWeekendRate;
    }

    public void setRegularRates(int weekdayRate, int weekendRate) {
        this.regularWeekdayRate = weekdayRate;
        this.regularWeekendRate = weekendRate;
    }

    public void setRewardRates(int weekdayRate, int weekendRate) {
        this.rewardWeekdayRate = weekdayRate;
        this.rewardWeekendRate = weekendRate;
    }

    @Override
    public String toString() {
        return String.format("Hotel{name='%s', rating=%d, regularWeekdayRate=%d, regularWeekendRate=%d, rewardWeekdayRate=%d, rewardWeekendRate=%d}",
                name, rating, regularWeekdayRate, regularWeekendRate, rewardWeekdayRate, rewardWeekendRate);
    }
}
