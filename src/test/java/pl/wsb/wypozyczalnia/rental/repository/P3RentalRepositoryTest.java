package pl.wsb.wypozyczalnia.rental.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3RentalRepositoryTest {

    @Autowired
    private RentalRepository rentals;

    @Test
    @DisplayName("P3 Ile wypożyczeń i jaka łączna wartość wypożyczeń przypada na każdy plan ubezpieczenia? Od największej sumy.")
    void p3InsurancePlanSummary() {
        List<InsurancePlanSummary> summary = rentals.insurancePlanSummary();

        assertThat(summary)
                .extracting(InsurancePlanSummary::getPlanName)
                .containsExactly("Premium", "Standard", "Basic");

        assertThat(summary.get(0).getRentals()).isEqualTo(1);
        assertThat(summary.get(0).getTotalValue()).isEqualByComparingTo("4767.00");
    }
}