package com.ps004.reservation;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationRepository repo;

    public ReservationController(ReservationRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Reservation> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Reservation one(@PathVariable("id") Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PostMapping
    public Reservation create(@RequestBody Reservation item) {
        return repo.save(item);
    }

    @PutMapping("/{id}")
    public Reservation update(
            @PathVariable("id") Long id,
            @RequestBody Reservation item) {

        item.setId(id);
        return repo.save(item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        repo.deleteById(id);
    }
}