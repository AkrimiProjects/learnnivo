package com.learnivo.demo.controller;

import com.learnivo.demo.dto.InternshipRequest;
import com.learnivo.demo.entity.Internship;
import com.learnivo.demo.entity.InternshipStatus;
import com.learnivo.demo.service.InternshipService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/internships")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InternshipController {

    private final InternshipService internshipService;

    @GetMapping
    public ResponseEntity<List<Internship>> getAll() {
        return ResponseEntity.ok(internshipService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Internship> getById(@PathVariable Long id) {
        return ResponseEntity.ok(internshipService.findById(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Internship>> getByStatus(@PathVariable InternshipStatus status) {
        return ResponseEntity.ok(internshipService.findByStatus(status));
    }

    @PostMapping
    public ResponseEntity<Internship> create(@Valid @RequestBody InternshipRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(internshipService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Internship> update(@PathVariable Long id,
                                             @Valid @RequestBody InternshipRequest request) {
        return ResponseEntity.ok(internshipService.update(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Internship> updateStatus(@PathVariable Long id,
                                                   @RequestParam InternshipStatus status) {
        return ResponseEntity.ok(internshipService.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        internshipService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
