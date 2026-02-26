package com.learnivo.demo.controller;

import com.learnivo.demo.dto.CertificateRuleRequest;
import com.learnivo.demo.entity.CertificateRule;
import com.learnivo.demo.entity.CertificateType;
import com.learnivo.demo.service.CertificateRuleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/certificate-rules")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CertificateRuleController {

    private final CertificateRuleService certificateRuleService;

    @GetMapping
    public ResponseEntity<List<CertificateRule>> getAllRules() {
        return ResponseEntity.ok(certificateRuleService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CertificateRule> getRuleById(@PathVariable Long id) {
        return ResponseEntity.ok(certificateRuleService.findById(id));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<CertificateRule>> getRulesByType(@PathVariable CertificateType type) {
        return ResponseEntity.ok(certificateRuleService.findByType(type));
    }

    @GetMapping("/active")
    public ResponseEntity<List<CertificateRule>> getActiveRules() {
        return ResponseEntity.ok(certificateRuleService.findActive());
    }

    @PostMapping
    public ResponseEntity<CertificateRule> createRule(@Valid @RequestBody CertificateRuleRequest request) {
        CertificateRule rule = certificateRuleService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(rule);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CertificateRule> updateRule(@PathVariable Long id,
                                                      @Valid @RequestBody CertificateRuleRequest request) {
        return ResponseEntity.ok(certificateRuleService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRule(@PathVariable Long id) {
        certificateRuleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
