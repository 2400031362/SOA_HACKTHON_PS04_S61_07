package com.ps004.payment;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/payments")
public class PaymentController {
 private final PaymentRepository repo;
 public PaymentController(PaymentRepository repo) { this.repo=repo; }
 @GetMapping public List<Payment> all() { return repo.findAll(); }
 @GetMapping("/{id}") public Payment one(@PathVariable Long id) { return repo.findById(id).orElseThrow(); }
 @PostMapping public Payment create(@RequestBody Payment item) { return repo.save(item); }
 @PutMapping("/{id}") public Payment update(@PathVariable Long id,@RequestBody Payment item) { item.setId(id); return repo.save(item); }
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
