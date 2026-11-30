package hr.algebra.brjakpo._2026.project.example.controller.rest;

import hr.algebra.brjakpo._2026.project.example.model.ConcertForm;
import hr.algebra.brjakpo._2026.project.example.service.ConcertService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
