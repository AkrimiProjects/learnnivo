package com.learnivo.demo.controller;

import com.learnivo.demo.dto.InternshipApplicationRequest;
import com.learnivo.demo.entity.ApplicationStatus;
import com.learnivo.demo.entity.InternshipApplication;
import com.learnivo.demo.service.InternshipApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/internship-applications")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InternshipApplicationController {

    private final InternshipApplicationService applicationService;

    @GetMapping
    public ResponseEntity<List<InternshipApplication>> getAll() {
        return ResponseEntity.ok(applicationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InternshipApplication> getById(@PathVariable Long id) {
        return ResponseEntity.ok(applicationService.findById(id));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<InternshipApplication>> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(applicationService.findByStudent(studentId));
    }

    @GetMapping("/offer/{offerId}")
    public ResponseEntity<List<InternshipApplication>> getByOffer(@PathVariable Long offerId) {
        return ResponseEntity.ok(applicationService.findByOffer(offerId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<InternshipApplication>> getByStatus(@PathVariable ApplicationStatus status) {
        return ResponseEntity.ok(applicationService.findByStatus(status));
    }

    @PostMapping
    public ResponseEntity<InternshipApplication> create(@Valid @RequestBody InternshipApplicationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InternshipApplication> update(@PathVariable Long id,
                                                        @Valid @RequestBody InternshipApplicationRequest request) {
        return ResponseEntity.ok(applicationService.update(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<InternshipApplication> updateStatus(@PathVariable Long id,
                                                              @RequestParam ApplicationStatus status) {
        return ResponseEntity.ok(applicationService.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        applicationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
