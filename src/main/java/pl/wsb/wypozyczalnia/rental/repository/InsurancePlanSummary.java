package pl.wsb.wypozyczalnia.rental.repository;

import java.math.BigDecimal;

public interface InsurancePlanSummary {

    String getPlanName();

    long getRentals();

    BigDecimal getTotalValue();
}