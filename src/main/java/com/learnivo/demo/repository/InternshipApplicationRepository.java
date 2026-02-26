package com.learnivo.demo.repository;

import com.learnivo.demo.entity.ApplicationStatus;
import com.learnivo.demo.entity.InternshipApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternshipApplicationRepository extends JpaRepository<InternshipApplication, Long> {
    List<InternshipApplication> findByStudentId(Long studentId);
    List<InternshipApplication> findByOfferId(Long offerId);
    List<InternshipApplication> findByStatus(ApplicationStatus status);
}
