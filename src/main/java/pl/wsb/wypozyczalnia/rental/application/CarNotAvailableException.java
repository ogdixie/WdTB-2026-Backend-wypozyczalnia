package pl.wsb.wypozyczalnia.rental.application;

public class CarNotAvailableException extends RuntimeException {
    public CarNotAvailableException(String plateNumber) {
        super("Samochód " + plateNumber + " jest w serwisie i nie można go wypożyczyć");
    }
}