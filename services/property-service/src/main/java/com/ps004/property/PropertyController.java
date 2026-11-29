package com.ps004.property;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/properties")
public class PropertyController {
 private final PropertyRepository repo;
 public PropertyController(PropertyRepository repo) { this.repo=repo; }
 @GetMapping public List<Property> all() { return repo.findAll(); }
 @GetMapping("/{id}") public Property one(@PathVariable Long id) { return repo.findById(id).orElseThrow(); }
 @PostMapping public Property create(@RequestBody Property item) { return repo.save(item); }
 @PutMapping("/{id}") public Property update(@PathVariable Long id,@RequestBody Property item) { item.setId(id); return repo.save(item); }
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
