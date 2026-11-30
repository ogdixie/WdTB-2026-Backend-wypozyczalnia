package pl.wsb.wypozyczalnia.rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.wypozyczalnia.rental.entity.Rental;

import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByCustomer_FullName(String fullName);

    List<Rental> findByCar_Brand(String brand);

    @Query("""
            select p.name as planName, count(r) as rentals, sum(r.totalPrice) as totalValue
            from Rental r join r.insurancePlan p
            group by p.name
            order by sum(r.totalPrice) desc
            """)
    List<InsurancePlanSummary> insurancePlanSummary();
}