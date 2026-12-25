public class RentalCar {
    private static int nextId = 1;

    private final int id;
    private String model;
    private double dailyRate;
    private int year;
    private boolean available;

    public RentalCar(String model, double dailyRate, int year) {
        this.id = nextId++;
        setModel(model);
        setDailyRate(dailyRate);
        setYear(year);
        this.available = true;
    }

    public RentalCar(String model, double dailyRate) {
        this(model, dailyRate, 2024);
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Model cannot be null or empty");
        }
        this.model = model.trim();
    }

    public void setDailyRate(double dailyRate) {
        if (dailyRate <= 0) {
            throw new IllegalArgumentException("Daily rate must be positive");
        }
        this.dailyRate = dailyRate;
    }

    public void setYear(int year) {
        if (year < 1990 || year > 2026) {
            throw new IllegalArgumentException("Year must be between 1990 and 2026");
        }
        this.year = year;
    }

    public boolean rent() {
        if (!available) {
            return false;
        }
        available = false;
        return true;
    }

    public boolean returnCar() {
        if (available) {
            return false;
        }
        available = true;
        return true;
    }

    public void applyDiscount(double percent) {
        if (percent <= 0 || percent > 50) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 50");
        }
        this.dailyRate = this.dailyRate * (1.0 - percent / 100.0);
    }

    @Override
    public String toString() {
        return String.format(
                "RentalCar{id=%d, model='%s', year=%d, dailyRate=%.2f, available=%s}",
                id, model, year, dailyRate, available
        );
    }
}