package com.learnivo.demo.service;

import com.learnivo.demo.dto.CertificateRuleRequest;
import com.learnivo.demo.entity.CertificateRule;
import com.learnivo.demo.entity.CertificateType;
import com.learnivo.demo.repository.CertificateRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CertificateRuleService {

    private final CertificateRuleRepository certificateRuleRepository;

    public List<CertificateRule> findAll() {
        return certificateRuleRepository.findAll();
    }

    public CertificateRule findById(Long id) {
        return certificateRuleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate rule not found with id: " + id));
    }

    public List<CertificateRule> findByType(CertificateType type) {
        return certificateRuleRepository.findByCertificateType(type);
    }

    public List<CertificateRule> findActive() {
        return certificateRuleRepository.findByActive(true);
    }

    public CertificateRule create(CertificateRuleRequest request) {
        CertificateRule rule = CertificateRule.builder()
                .name(request.name())
                .certificateType(request.certificateType())
                .minScore(request.minScore())
                .minAttendanceRate(request.minAttendanceRate())
                .minHours(request.minHours())
                .active(request.active())
                .build();
        return certificateRuleRepository.save(rule);
    }

    public CertificateRule update(Long id, CertificateRuleRequest request) {
        CertificateRule rule = findById(id);
        rule.setName(request.name());
        rule.setCertificateType(request.certificateType());
        rule.setMinScore(request.minScore());
        rule.setMinAttendanceRate(request.minAttendanceRate());
        rule.setMinHours(request.minHours());
        rule.setActive(request.active());
        return certificateRuleRepository.save(rule);
    }

    public void delete(Long id) {
        if (!certificateRuleRepository.existsById(id)) {
            throw new RuntimeException("Certificate rule not found with id: " + id);
        }
        certificateRuleRepository.deleteById(id);
    }
}
