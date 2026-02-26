package com.learnivo.demo.controller;

import com.learnivo.demo.dto.AdministratorRequest;
import com.learnivo.demo.entity.Administrator;
import com.learnivo.demo.service.AdministratorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/administrators")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AdministratorController {

    private final AdministratorService administratorService;

    @GetMapping
    public ResponseEntity<List<Administrator>> getAll() {
        return ResponseEntity.ok(administratorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Administrator> getById(@PathVariable Long id) {
        return ResponseEntity.ok(administratorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Administrator> create(@Valid @RequestBody AdministratorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(administratorService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Administrator> update(@PathVariable Long id,
                                                @Valid @RequestBody AdministratorRequest request) {
        return ResponseEntity.ok(administratorService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        administratorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
