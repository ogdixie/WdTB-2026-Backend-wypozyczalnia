package pl.wsb.wypozyczalnia.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.wypozyczalnia.customer.entity.Customer;

import java.time.LocalDate;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("""
            select distinct c
            from Rental r join r.customer c
            where r.startDate between :dateFrom and :dateTo
            """)
    List<Customer> customersWithRentalBetween(@Param("dateFrom") LocalDate dateFrom,
                                              @Param("dateTo") LocalDate dateTo);
}