package com.ps004.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    // GET all users
    @GetMapping
    public List<User> all() {
        return repo.findAll();
    }

    // GET user by ID
    @GetMapping("/{id}")
    public ResponseEntity<User> one(@PathVariable("id") Long id) {

        Optional<User> user = repo.findById(id);

        if (user.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(user.get());
    }

    // POST create user
    @PostMapping
    public ResponseEntity<User> create(@RequestBody User item) {

        User savedUser = repo.save(item);

        return ResponseEntity.ok(savedUser);
    }

    // PUT update user
    @PutMapping("/{id}")
    public ResponseEntity<User> update(
            @PathVariable("id") Long id,
            @RequestBody User item) {

        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        item.setId(id);

        User updatedUser = repo.save(item);

        return ResponseEntity.ok(updatedUser);
    }

    // DELETE user
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {

        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repo.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}