package pl.wsb.wypozyczalnia.insurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.wypozyczalnia.insurance.entity.InsurancePlan;

public interface InsurancePlanRepository extends JpaRepository<InsurancePlan, Long> {
}