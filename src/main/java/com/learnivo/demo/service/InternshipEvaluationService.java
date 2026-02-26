package com.learnivo.demo.service;

import com.learnivo.demo.dto.InternshipEvaluationRequest;
import com.learnivo.demo.entity.Internship;
import com.learnivo.demo.entity.InternshipEvaluation;
import com.learnivo.demo.repository.InternshipEvaluationRepository;
import com.learnivo.demo.repository.InternshipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InternshipEvaluationService {

    private final InternshipEvaluationRepository evaluationRepository;
    private final InternshipRepository internshipRepository;

    public List<InternshipEvaluation> findAll() {
        return evaluationRepository.findAll();
    }

    public InternshipEvaluation findById(Long id) {
        return evaluationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evaluation not found with id: " + id));
    }

    public InternshipEvaluation findByInternship(Long internshipId) {
        return evaluationRepository.findByInternshipId(internshipId)
                .orElseThrow(() -> new RuntimeException("No evaluation found for internship: " + internshipId));
    }

    public InternshipEvaluation create(InternshipEvaluationRequest request) {
        Internship internship = internshipRepository.findById(request.internshipId())
                .orElseThrow(() -> new RuntimeException("Internship not found with id: " + request.internshipId()));

        InternshipEvaluation evaluation = InternshipEvaluation.builder()
                .internship(internship)
                .score(request.score())
                .feedback(request.feedback())
                .build();
        return evaluationRepository.save(evaluation);
    }

    public InternshipEvaluation update(Long id, InternshipEvaluationRequest request) {
        InternshipEvaluation evaluation = findById(id);
        evaluation.setScore(request.score());
        evaluation.setFeedback(request.feedback());
        return evaluationRepository.save(evaluation);
    }

    public void delete(Long id) {
        if (!evaluationRepository.existsById(id)) {
            throw new RuntimeException("Evaluation not found with id: " + id);
        }
        evaluationRepository.deleteById(id);
    }
}
