package pl.wsb.wypozyczalnia.rental.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.wypozyczalnia.rental.application.CarNotAvailableException;
import pl.wsb.wypozyczalnia.rental.application.InvalidRentalPeriodException;
import pl.wsb.wypozyczalnia.rental.application.NotFoundException;

// wspólna obsługa błędów dla wszystkich kontrolerów
@RestControllerAdvice
public class ApiErrors {

    // brak auta, klienta, planu albo wypożyczenia -> 404
    @ExceptionHandler(NotFoundException.class)
    public ProblemDetail notFound(NotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    // reguła biznesowa: auto w serwisie -> 409
    @ExceptionHandler(CarNotAvailableException.class)
    public ProblemDetail carNotAvailable(CarNotAvailableException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    // zły okres wypożyczenia -> 400
    @ExceptionHandler(InvalidRentalPeriodException.class)
    public ProblemDetail invalidPeriod(InvalidRentalPeriodException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
    }
}