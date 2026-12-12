package pl.wsb.wypozyczalnia.rental.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class NewRentalRequestDTO {

    @NotNull
    private Long carId;

    @NotNull
    private Long customerId;

    // opcjonalne: wypożyczenie bez pakietu ubezpieczenia
    private Long insurancePlanId;

    @NotNull
    @FutureOrPresent
    private LocalDate startDate;

    @NotNull
    @Future
    private LocalDate endDate;

    public Long getCarId() { return carId; }
    public void setCarId(Long carId) { this.carId = carId; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public Long getInsurancePlanId() { return insurancePlanId; }
    public void setInsurancePlanId(Long insurancePlanId) { this.insurancePlanId = insurancePlanId; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}