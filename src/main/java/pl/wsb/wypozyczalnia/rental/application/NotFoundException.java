package pl.wsb.wypozyczalnia.rental.application;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String what, Long id) {
        super(what + " o id " + id + " nie istnieje");
    }
}