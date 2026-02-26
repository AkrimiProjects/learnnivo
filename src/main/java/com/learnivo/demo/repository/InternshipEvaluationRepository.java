package com.learnivo.demo.repository;

import com.learnivo.demo.entity.InternshipEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InternshipEvaluationRepository extends JpaRepository<InternshipEvaluation, Long> {
    Optional<InternshipEvaluation> findByInternshipId(Long internshipId);
}
