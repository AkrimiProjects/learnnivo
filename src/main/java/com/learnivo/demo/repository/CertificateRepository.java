package com.learnivo.demo.repository;

import com.learnivo.demo.entity.Certificate;
import com.learnivo.demo.entity.CertificateStatus;
import com.learnivo.demo.entity.CertificateType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    List<Certificate> findByType(CertificateType type);

    List<Certificate> findByStatus(CertificateStatus status);

    Optional<Certificate> findByCertificateNumber(String certificateNumber);

    Optional<Certificate> findByVerificationCode(String verificationCode);
}
