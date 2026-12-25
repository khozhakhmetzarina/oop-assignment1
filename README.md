# Assignment 1 — RentalCar & RentalAgency

Variant 6 project for Object-Oriented Programming.

## Structure
- `src/RentalCar.java` — car entity (`id`, `model`, `dailyRate`, `year`, `available`), input checks, `rent()`, `returnCar()`, `applyDiscount()`, `toString()`.
- `src/RentalAgency.java` — array-based storage (`RentalCar[]`) with `add()`, `removeById()`, `findById()`, `findByModel()`, `averageDailyRate()`, `getAvailableCars()`, `printAll()`.
- `src/Main.java` — basic scenario and error cases.
- `src/RentalCarTest.java` — checks for normal, boundary, and invalid inputs.

## Build and Run
From the project root:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out RentalCarTest  