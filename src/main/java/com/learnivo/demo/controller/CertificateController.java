package com.learnivo.demo.controller;

import com.learnivo.demo.dto.CertificateRequest;
import com.learnivo.demo.entity.Certificate;
import com.learnivo.demo.entity.CertificateStatus;
import com.learnivo.demo.entity.CertificateType;
import com.learnivo.demo.service.CertificateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/certificates")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CertificateController {

    private final CertificateService certificateService;

    @GetMapping
    public ResponseEntity<List<Certificate>> getAllCertificates() {
        return ResponseEntity.ok(certificateService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Certificate> getCertificateById(@PathVariable Long id) {
        return ResponseEntity.ok(certificateService.findById(id));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<Certificate>> getCertificatesByType(@PathVariable CertificateType type) {
        return ResponseEntity.ok(certificateService.findByType(type));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Certificate>> getCertificatesByStatus(@PathVariable CertificateStatus status) {
        return ResponseEntity.ok(certificateService.findByStatus(status));
    }

    @GetMapping("/verify/{code}")
    public ResponseEntity<Certificate> verifyCertificate(@PathVariable String code) {
        return ResponseEntity.ok(certificateService.findByVerificationCode(code));
    }

    @PostMapping
    public ResponseEntity<Certificate> createCertificate(@Valid @RequestBody CertificateRequest request) {
        Certificate certificate = certificateService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(certificate);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Certificate> updateCertificate(@PathVariable Long id,
                                                         @Valid @RequestBody CertificateRequest request) {
        return ResponseEntity.ok(certificateService.update(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Certificate> updateStatus(@PathVariable Long id,
                                                    @RequestParam CertificateStatus status) {
        return ResponseEntity.ok(certificateService.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCertificate(@PathVariable Long id) {
        certificateService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
