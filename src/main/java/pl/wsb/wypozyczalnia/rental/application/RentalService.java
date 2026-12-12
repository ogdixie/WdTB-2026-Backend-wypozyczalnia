package pl.wsb.wypozyczalnia.rental.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.wypozyczalnia.rental.repository.RentalRepository;

@Service
@Transactional(readOnly = true)
public class RentalService {

    private final RentalRepository rentals;

    public RentalService(RentalRepository rentals) {
        this.rentals = rentals;
    }
}