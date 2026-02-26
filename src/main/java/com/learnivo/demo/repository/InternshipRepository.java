package com.learnivo.demo.repository;

import com.learnivo.demo.entity.Internship;
import com.learnivo.demo.entity.InternshipStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InternshipRepository extends JpaRepository<Internship, Long> {
    List<Internship> findByStatus(InternshipStatus status);
    Optional<Internship> findByApplicationId(Long applicationId);
}
