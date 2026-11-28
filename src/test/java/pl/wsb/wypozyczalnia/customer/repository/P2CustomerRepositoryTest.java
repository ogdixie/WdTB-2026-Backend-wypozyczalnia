package pl.wsb.wypozyczalnia.customer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.wypozyczalnia.customer.entity.Customer;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customers;

    @Test
    @DisplayName("P2 Którzy klienci rozpoczęli co najmniej jedno wypożyczenie w podanym okresie? Każdy klient tylko raz.")
    void p2CustomersWithRentalInPeriod() {
        List<Customer> found = customers.customersWithRentalBetween(
                LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 15));

        assertThat(found)
                .extracting(Customer::getFullName)
                .containsExactlyInAnyOrder("Jan Kowalski", "Anna Nowak");
    }
}
