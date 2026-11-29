package com.ps004.notification;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
 private final NotificationRepository repo;
 public NotificationController(NotificationRepository repo) { this.repo=repo; }
 @GetMapping public List<Notification> all() { return repo.findAll(); }
 @GetMapping("/{id}") public Notification one(@PathVariable Long id) { return repo.findById(id).orElseThrow(); }
 @PostMapping public Notification create(@RequestBody Notification item) { return repo.save(item); }
 @PutMapping("/{id}") public Notification update(@PathVariable Long id,@RequestBody Notification item) { item.setId(id); return repo.save(item); }
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { repo.deleteById(id); 
                                                                   }
}
