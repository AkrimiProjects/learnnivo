package com.learnivo.demo.controller;

import com.learnivo.demo.dto.TutorRequest;
import com.learnivo.demo.entity.Tutor;
import com.learnivo.demo.service.TutorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tutors")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TutorController {

    private final TutorService tutorService;

    @GetMapping
    public ResponseEntity<List<Tutor>> getAll() {
        return ResponseEntity.ok(tutorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tutor> getById(@PathVariable Long id) {
        return ResponseEntity.ok(tutorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Tutor> create(@Valid @RequestBody TutorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tutorService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tutor> update(@PathVariable Long id,
                                        @Valid @RequestBody TutorRequest request) {
        return ResponseEntity.ok(tutorService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tutorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
