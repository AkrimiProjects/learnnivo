package com.learnivo.demo.service;

import com.learnivo.demo.dto.InternshipApplicationRequest;
import com.learnivo.demo.entity.*;
import com.learnivo.demo.repository.InternshipApplicationRepository;
import com.learnivo.demo.repository.InternshipOfferRepository;
import com.learnivo.demo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InternshipApplicationService {

    private final InternshipApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final InternshipOfferRepository offerRepository;

    public List<InternshipApplication> findAll() {
        return applicationRepository.findAll();
    }

    public InternshipApplication findById(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found with id: " + id));
    }

    public List<InternshipApplication> findByStudent(Long studentId) {
        return applicationRepository.findByStudentId(studentId);
    }

    public List<InternshipApplication> findByOffer(Long offerId) {
        return applicationRepository.findByOfferId(offerId);
    }

    public List<InternshipApplication> findByStatus(ApplicationStatus status) {
        return applicationRepository.findByStatus(status);
    }

    public InternshipApplication create(InternshipApplicationRequest request) {
        Student student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + request.studentId()));
        InternshipOffer offer = offerRepository.findById(request.offerId())
                .orElseThrow(() -> new RuntimeException("Offer not found with id: " + request.offerId()));

        InternshipApplication application = InternshipApplication.builder()
                .student(student)
                .offer(offer)
                .status(request.status() != null ? request.status() : ApplicationStatus.PENDING)
                .cvUrl(request.cvUrl())
                .motivation(request.motivation())
                .build();
        return applicationRepository.save(application);
    }

    public InternshipApplication update(Long id, InternshipApplicationRequest request) {
        InternshipApplication application = findById(id);
        if (request.status() != null) application.setStatus(request.status());
        application.setCvUrl(request.cvUrl());
        application.setMotivation(request.motivation());
        return applicationRepository.save(application);
    }

    public InternshipApplication updateStatus(Long id, ApplicationStatus status) {
        InternshipApplication application = findById(id);
        application.setStatus(status);
        return applicationRepository.save(application);
    }

    public void delete(Long id) {
        if (!applicationRepository.existsById(id)) {
            throw new RuntimeException("Application not found with id: " + id);
        }
        applicationRepository.deleteById(id);
    }
}
