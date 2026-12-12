package pl.wsb.wypozyczalnia.rental.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.wypozyczalnia.customer.entity.Customer;
import pl.wsb.wypozyczalnia.customer.repository.CustomerRepository;
import pl.wsb.wypozyczalnia.fleet.entity.Car;
import pl.wsb.wypozyczalnia.fleet.entity.CarStatus;
import pl.wsb.wypozyczalnia.fleet.repository.CarRepository;
import pl.wsb.wypozyczalnia.insurance.entity.InsurancePlan;
import pl.wsb.wypozyczalnia.insurance.repository.InsurancePlanRepository;
import pl.wsb.wypozyczalnia.rental.dto.NewRentalRequestDTO;
import pl.wsb.wypozyczalnia.rental.dto.RentalResponseDTO;
import pl.wsb.wypozyczalnia.rental.entity.Rental;
import pl.wsb.wypozyczalnia.rental.entity.RentalStatus;
import pl.wsb.wypozyczalnia.rental.repository.RentalRepository;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class RentalService {

    private final RentalRepository rentals;
    private final CarRepository cars;
    private final CustomerRepository customers;
    private final InsurancePlanRepository plans;

    public RentalService(RentalRepository rentals, CarRepository cars,
                         CustomerRepository customers, InsurancePlanRepository plans) {
        this.rentals = rentals;
        this.cars = cars;
        this.customers = customers;
        this.plans = plans;
    }

    // GET /api/rentals: lista wypożyczeń jako DTO
    public List<RentalResponseDTO> all() {
        return rentals.findAll().stream().map(RentalResponseDTO::from).toList();
    }

    // POST /api/rentals: nowe wypożyczenie
    @Transactional
    public RentalResponseDTO create(NewRentalRequestDTO request) {
        Car car = cars.findById(request.getCarId())
                .orElseThrow(() -> new NotFoundException("Samochód", request.getCarId()));

        // reguła biznesowa: auta w serwisie nie da się wypożyczyć
        if (car.getStatus() == CarStatus.SERVICE) {
            throw new CarNotAvailableException(car.getPlateNumber());
        }

        Customer customer = customers.findById(request.getCustomerId())
                .orElseThrow(() -> new NotFoundException("Klient", request.getCustomerId()));

        InsurancePlan plan = request.getInsurancePlanId() == null ? null
                : plans.findById(request.getInsurancePlanId())
                .orElseThrow(() -> new NotFoundException("Plan ubezpieczenia", request.getInsurancePlanId()));

        long days = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate());
        if (days < 1) {
            throw new InvalidRentalPeriodException();
        }

        // cena = liczba dni x (cena auta za dobę + cena planu za dobę)
        BigDecimal perDay = car.getDailyPrice().add(plan == null ? BigDecimal.ZERO : plan.getDailyPrice());
        BigDecimal total = perDay.multiply(BigDecimal.valueOf(days));

        Rental saved = rentals.save(new Rental(request.getStartDate(), request.getEndDate(), total,
                RentalStatus.RESERVED, car, customer, plan));
        return RentalResponseDTO.from(saved);
    }
}