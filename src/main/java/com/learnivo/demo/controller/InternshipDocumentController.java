package com.learnivo.demo.controller;

import com.learnivo.demo.dto.InternshipDocumentRequest;
import com.learnivo.demo.entity.InternshipDocument;
import com.learnivo.demo.entity.InternshipDocumentType;
import com.learnivo.demo.service.InternshipDocumentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/internship-documents")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InternshipDocumentController {

    private final InternshipDocumentService documentService;

    @GetMapping
    public ResponseEntity<List<InternshipDocument>> getAll() {
        return ResponseEntity.ok(documentService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InternshipDocument> getById(@PathVariable Long id) {
        return ResponseEntity.ok(documentService.findById(id));
    }

    @GetMapping("/internship/{internshipId}")
    public ResponseEntity<List<InternshipDocument>> getByInternship(@PathVariable Long internshipId) {
        return ResponseEntity.ok(documentService.findByInternship(internshipId));
    }

    @GetMapping("/internship/{internshipId}/type/{type}")
    public ResponseEntity<List<InternshipDocument>> getByInternshipAndType(
            @PathVariable Long internshipId,
            @PathVariable InternshipDocumentType type) {
        return ResponseEntity.ok(documentService.findByInternshipAndType(internshipId, type));
    }

    @PostMapping
    public ResponseEntity<InternshipDocument> create(@Valid @RequestBody InternshipDocumentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(documentService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InternshipDocument> update(@PathVariable Long id,
                                                     @Valid @RequestBody InternshipDocumentRequest request) {
        return ResponseEntity.ok(documentService.update(id, request));
    }

    @PatchMapping("/{id}/validate")
    public ResponseEntity<InternshipDocument> validate(@PathVariable Long id) {
        return ResponseEntity.ok(documentService.validate(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        documentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
