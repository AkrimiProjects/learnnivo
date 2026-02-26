package com.learnivo.demo.service;

import com.learnivo.demo.dto.CertificateRequest;
import com.learnivo.demo.entity.Certificate;
import com.learnivo.demo.entity.CertificateStatus;
import com.learnivo.demo.entity.CertificateType;
import com.learnivo.demo.repository.CertificateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CertificateService {

    private final CertificateRepository certificateRepository;

    public List<Certificate> findAll() {
        return certificateRepository.findAll();
    }

    public Certificate findById(Long id) {
        return certificateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found with id: " + id));
    }

    public List<Certificate> findByType(CertificateType type) {
        return certificateRepository.findByType(type);
    }

    public List<Certificate> findByStatus(CertificateStatus status) {
        return certificateRepository.findByStatus(status);
    }

    public Certificate findByVerificationCode(String code) {
        return certificateRepository.findByVerificationCode(code)
                .orElseThrow(() -> new RuntimeException("Certificate not found with verification code: " + code));
    }

    public Certificate create(CertificateRequest request) {
        Certificate certificate = Certificate.builder()
                .certificateNumber(request.certificateNumber())
                .type(request.type())
                .status(request.status() != null ? request.status() : CertificateStatus.ISSUED)
                .url(request.url())
                .isValidated(request.isValidated())
                .pdfUrl(request.pdfUrl())
                .verificationCode(request.verificationCode())
                .qrCodeUrl(request.qrCodeUrl())
                .build();
        return certificateRepository.save(certificate);
    }

    public Certificate update(Long id, CertificateRequest request) {
        Certificate certificate = findById(id);
        certificate.setCertificateNumber(request.certificateNumber());
        certificate.setType(request.type());
        if (request.status() != null) {
            certificate.setStatus(request.status());
        }
        certificate.setUrl(request.url());
        certificate.setValidated(request.isValidated());
        certificate.setPdfUrl(request.pdfUrl());
        certificate.setVerificationCode(request.verificationCode());
        certificate.setQrCodeUrl(request.qrCodeUrl());
        return certificateRepository.save(certificate);
    }

    public Certificate updateStatus(Long id, CertificateStatus status) {
        Certificate certificate = findById(id);
        certificate.setStatus(status);
        return certificateRepository.save(certificate);
    }

    public void delete(Long id) {
        if (!certificateRepository.existsById(id)) {
            throw new RuntimeException("Certificate not found with id: " + id);
        }
        certificateRepository.deleteById(id);
    }
}
