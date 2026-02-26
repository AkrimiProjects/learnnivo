package com.learnivo.demo.repository;

import com.learnivo.demo.entity.CertificateRule;
import com.learnivo.demo.entity.CertificateType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CertificateRuleRepository extends JpaRepository<CertificateRule, Long> {

    List<CertificateRule> findByCertificateType(CertificateType type);

    List<CertificateRule> findByActive(boolean active);
}
