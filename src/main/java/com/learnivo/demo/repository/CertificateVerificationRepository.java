package com.learnivo.demo.repository;

import com.learnivo.demo.entity.CertificateVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CertificateVerificationRepository extends JpaRepository<CertificateVerification, Long> {

    List<CertificateVerification> findByCertificateId(Long certificateId);
}
