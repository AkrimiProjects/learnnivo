package com.learnivo.demo.controller;

import com.learnivo.demo.dto.InternshipOfferRequest;
import com.learnivo.demo.entity.InternshipOffer;
import com.learnivo.demo.entity.OfferStatus;
import com.learnivo.demo.service.InternshipOfferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/internship-offers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InternshipOfferController {

    private final InternshipOfferService offerService;

    @GetMapping
    public ResponseEntity<List<InternshipOffer>> getAll() {
        return ResponseEntity.ok(offerService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InternshipOffer> getById(@PathVariable Long id) {
        return ResponseEntity.ok(offerService.findById(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<InternshipOffer>> getByStatus(@PathVariable OfferStatus status) {
        return ResponseEntity.ok(offerService.findByStatus(status));
    }

    @GetMapping("/tutor/{tutorId}")
    public ResponseEntity<List<InternshipOffer>> getByTutor(@PathVariable Long tutorId) {
        return ResponseEntity.ok(offerService.findByTutor(tutorId));
    }

    @PostMapping
    public ResponseEntity<InternshipOffer> create(@Valid @RequestBody InternshipOfferRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(offerService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InternshipOffer> update(@PathVariable Long id,
                                                  @Valid @RequestBody InternshipOfferRequest request) {
        return ResponseEntity.ok(offerService.update(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<InternshipOffer> updateStatus(@PathVariable Long id,
                                                        @RequestParam OfferStatus status) {
        return ResponseEntity.ok(offerService.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        offerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
