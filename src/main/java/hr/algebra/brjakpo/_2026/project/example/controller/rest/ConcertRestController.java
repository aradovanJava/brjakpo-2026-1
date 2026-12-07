package hr.algebra.brjakpo._2026.project.example.controller.rest;

import hr.algebra.brjakpo._2026.project.example.model.ConcertForm;
import hr.algebra.brjakpo._2026.project.example.service.ConcertService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("api/concerts")
public class ConcertRestController {

    private ConcertService concertService;

    @GetMapping("/list")
    public ResponseEntity<List<ConcertForm>> getConcerts() {
        return ResponseEntity.ok(concertService.getConcerts());
        //return new ResponseEntity<>(concertService.getConcerts(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConcertForm> getConcert(@PathVariable final Long id) {

        Optional<ConcertForm> concertFormOptional = concertService.getConcertById(id);

        if(concertFormOptional.isPresent()) {
            return ResponseEntity.ok(concertFormOptional.get());
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("new")
    public ResponseEntity<ConcertForm> saveConcert(@RequestBody ConcertForm concertForm) {
        concertService.addConcert(concertForm);
        ConcertForm savedConcertForm = concertService.filterConcerts(concertForm).getFirst();
        return ResponseEntity.ok(savedConcertForm);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConcertForm> updateConcert(@RequestBody ConcertForm concertForm,
                                                     @PathVariable final Long id) {

        Optional<ConcertForm> concertFormToUpdateOptional = concertService.getConcertById(id);

        if(concertFormToUpdateOptional.isPresent()) {
            ConcertForm updatedConcert = concertFormToUpdateOptional.get();
            updatedConcert.setName(concertForm.getName());
            updatedConcert.setVenue(concertForm.getVenue());
            updatedConcert.setStartDateTime(concertForm.getStartDateTime());
            concertService.updateConcert(updatedConcert, id);
            return ResponseEntity.ok(updatedConcert);
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteConcert(@PathVariable final Long id) {
        Optional<ConcertForm> concertFormOptional = concertService.getConcertById(id);

        if(concertFormOptional.isPresent()) {
            concertService.deleteConcert(id);
            return ResponseEntity.noContent().build();
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }
}

