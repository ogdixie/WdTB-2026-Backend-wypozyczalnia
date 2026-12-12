package pl.wsb.wypozyczalnia.rental.application;

public class InvalidRentalPeriodException extends RuntimeException {
    public InvalidRentalPeriodException() {
        super("Data zwrotu musi być późniejsza niż data odbioru");
    }
}