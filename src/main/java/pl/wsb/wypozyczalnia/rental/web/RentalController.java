package pl.wsb.wypozyczalnia.rental.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.wypozyczalnia.rental.application.RentalService;
import pl.wsb.wypozyczalnia.rental.dto.NewRentalRequestDTO;
import pl.wsb.wypozyczalnia.rental.dto.RentalResponseDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService service;

    public RentalController(RentalService service) {
        this.service = service;
    }

    // GET /api/rentals: lista wypożyczeń (na 3)
    @GetMapping
    public List<RentalResponseDTO> all() {
        return service.all();
    }

    // POST /api/rentals: nowe wypożyczenie (na 4)
    // @Valid sprawdza adnotacje w DTO; złe dane -> 400, zanim serwis w ogóle ruszy
    @PostMapping
    public ResponseEntity<RentalResponseDTO> create(@Valid @RequestBody NewRentalRequestDTO request) {
        RentalResponseDTO saved = service.create(request);
        // odpowiedź 201 z adresem nowego elementu, np. /api/rentals/5
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}