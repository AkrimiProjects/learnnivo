package com.learnivo.demo.controller;

import com.learnivo.demo.dto.InternshipEvaluationRequest;
import com.learnivo.demo.entity.InternshipEvaluation;
import com.learnivo.demo.service.InternshipEvaluationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/internship-evaluations")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InternshipEvaluationController {

    private final InternshipEvaluationService evaluationService;

    @GetMapping
    public ResponseEntity<List<InternshipEvaluation>> getAll() {
        return ResponseEntity.ok(evaluationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InternshipEvaluation> getById(@PathVariable Long id) {
        return ResponseEntity.ok(evaluationService.findById(id));
    }

    @GetMapping("/internship/{internshipId}")
    public ResponseEntity<InternshipEvaluation> getByInternship(@PathVariable Long internshipId) {
        return ResponseEntity.ok(evaluationService.findByInternship(internshipId));
    }

    @PostMapping
    public ResponseEntity<InternshipEvaluation> create(@Valid @RequestBody InternshipEvaluationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(evaluationService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InternshipEvaluation> update(@PathVariable Long id,
                                                       @Valid @RequestBody InternshipEvaluationRequest request) {
        return ResponseEntity.ok(evaluationService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        evaluationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
