public class Main {
    public static void main(String[] args) {
        RentalAgency agency = new RentalAgency(4);

        RentalCar car1 = new RentalCar("Toyota Camry", 55.0, 2022);
        RentalCar car2 = new RentalCar("Hyundai Tucson", 70.0);
        RentalCar car3 = new RentalCar("Kia K5", 60.0, 2023);

        agency.add(car1);
        agency.add(car2);
        agency.add(car3);

        System.out.println("=== All cars ===");
        agency.printAll();

        System.out.println("\n=== Rent & discount ===");
        System.out.println("Renting Camry: " + car1.rent());
        System.out.println("Renting Camry again: " + car1.rent());
        car2.applyDiscount(10);
        System.out.println("Tucson after 10% discount: " + car2);

        System.out.println("\n=== Available cars ===");
        for (RentalCar c : agency.getAvailableCars()) {
            System.out.println(c);
        }

        System.out.printf("%nAverage daily rate: %.2f%n", agency.averageDailyRate());

        System.out.println("\n=== Search & remove ===");
        System.out.println("Found by model 'Kia K5': " + agency.findByModel("Kia K5"));
        System.out.println("Remove ID " + car3.getId() + ": " + agency.removeById(car3.getId()));
        agency.printAll();

        System.out.println("\n=== Validation demo ===");
        try {
            new RentalCar("Bad Car", -50.0, 2020);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            car1.setYear(1800);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}