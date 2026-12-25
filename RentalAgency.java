public class RentalAgency {
    private final RentalCar[] cars;
    private int count;

    public RentalAgency(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.cars = new RentalCar[capacity];
        this.count = 0;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return cars.length;
    }

    public boolean add(RentalCar car) {
        if (car == null) {
            throw new IllegalArgumentException("Car cannot be null");
        }
        if (count >= cars.length) {
            System.out.println("Agency is full! Cannot add: " + car.getModel());
            return false;
        }
        cars[count++] = car;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    cars[j] = cars[j + 1];
                }
                cars[--count] = null;
                return true;
            }
        }
        return false;
    }

    public RentalCar findById(int id) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getId() == id) {
                return cars[i];
            }
        }
        return null;
    }

    public RentalCar findByModel(String model) {
        if (model == null) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            if (cars[i].getModel().equalsIgnoreCase(model.trim())) {
                return cars[i];
            }
        }
        return null;
    }

    public double averageDailyRate() {
        if (count == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += cars[i].getDailyRate();
        }
        return sum / count;
    }

    public RentalCar[] getAvailableCars() {
        int availableCount = 0;
        for (int i = 0; i < count; i++) {
            if (cars[i].isAvailable()) {
                availableCount++;
            }
        }

        RentalCar[] result = new RentalCar[availableCount];
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (cars[i].isAvailable()) {
                result[index++] = cars[i];
            }
        }
        return result;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Agency has no cars.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(cars[i]);
        }
    }
}