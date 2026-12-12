package pl.wsb.wypozyczalnia.rental.dto;

import pl.wsb.wypozyczalnia.rental.entity.Rental;
import pl.wsb.wypozyczalnia.rental.entity.RentalStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RentalResponseDTO {

    private final Long id;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final BigDecimal totalPrice;
    private final RentalStatus status;
    private final String car;
    private final String customer;
    private final String insurancePlan;

    public RentalResponseDTO(Long id, LocalDate startDate, LocalDate endDate, BigDecimal totalPrice,
                             RentalStatus status, String car, String customer, String insurancePlan) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;
        this.status = status;
        this.car = car;
        this.customer = customer;
        this.insurancePlan = insurancePlan;
    }

    // mapowanie encja -> DTO w jednym miejscu (wołane w serwisie)
    public static RentalResponseDTO from(Rental r) {
        return new RentalResponseDTO(
                r.getId(),
                r.getStartDate(),
                r.getEndDate(),
                r.getTotalPrice(),
                r.getStatus(),
                r.getCar().getBrand() + " " + r.getCar().getModel(),
                r.getCustomer().getFullName(),
                r.getInsurancePlan() == null ? null : r.getInsurancePlan().getName());
    }

    public Long getId() { return id; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public RentalStatus getStatus() { return status; }
    public String getCar() { return car; }
    public String getCustomer() { return customer; }
    public String getInsurancePlan() { return insurancePlan; }
}