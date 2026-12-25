public class RentalCarTest {
    public static void main(String[] args) {
        RentalCar c1 = new RentalCar("Honda Civic", 45.0, 2021);
        check("normal: model saved", c1.getModel().equals("Honda Civic"));
        check("normal: rent succeeds", c1.rent());
        check("normal: car becomes unavailable", !c1.isAvailable());
        check("normal: return car succeeds", c1.returnCar());

        RentalCar minYearCar = new RentalCar("Oldtimer", 0.01, 1990);
        check("boundary: min valid year 1990 accepted", minYearCar.getYear() == 1990);

        RentalAgency emptyAgency = new RentalAgency(2);
        check("boundary: average on empty agency is 0", emptyAgency.averageDailyRate() == 0.0);

        emptyAgency.add(c1);
        emptyAgency.add(minYearCar);
        check(
                "boundary: adding to full agency returns false",
                !emptyAgency.add(new RentalCar("Extra", 30.0))
        );

        try {
            new RentalCar("", 50.0);
            check("invalid: empty model rejected", false);
        } catch (IllegalArgumentException e) {
            check("invalid: empty model rejected", true);
        }

        try {
            new RentalCar("BMW", 0.0);
            check("invalid: zero daily rate rejected", false);
        } catch (IllegalArgumentException e) {
            check("invalid: zero daily rate rejected", true);
        }

        try {
            c1.applyDiscount(60);
            check("invalid: discount > 50% rejected", false);
        } catch (IllegalArgumentException e) {
            check("invalid: discount > 50% rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}